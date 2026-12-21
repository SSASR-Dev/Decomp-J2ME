"""Command line interface: python ssasr.py <command>."""
from __future__ import annotations

import argparse
from pathlib import Path
import concurrent.futures as cf
import sys
from typing import List

from . import paths, toolchain


def _selected(args) -> List[str]:
    builds = paths.list_builds()
    if not getattr(args, "builds", None):
        return builds
    out = []
    for pat in args.builds:
        hit = [b for b in builds if pat == b] or [b for b in builds if pat.lower() in b.lower()]
        if not hit:
            raise SystemExit("error: no build matches %r" % pat)
        out += [b for b in hit if b not in out]
    return out


def cmd_setup(args) -> int:
    toolchain.setup(args.tools or None, repin=args.repin)
    return 0


def _all_orig_files():
    """The original JARs (orig/*.jar). JADs are optional and never hashed or required."""
    for p in sorted(paths.ORIG.glob("*.jar")):
        yield p


def cmd_hash(args) -> int:
    lines = ["%s  %s" % (toolchain.sha256_file(p), p.relative_to(paths.ORIG).as_posix())
             for p in _all_orig_files()]
    paths.ORIG_HASHES.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print("wrote %s (%d JARs)" % (paths.ORIG_HASHES.name, len(lines)))
    return 0


def verify_originals():
    """(ok, changed, absent) lists of file names. Only the JARs are listed in orig.sha256; a JAR that is absent is not an
    error, any JAR that is present must have the recorded hash."""
    ok, bad, absent = [], [], []
    for line in paths.ORIG_HASHES.read_text(encoding="utf-8").splitlines():
        digest, _, rel = line.partition("  ")
        if not rel:
            continue
        p = paths.ORIG / rel
        if not p.exists():
            absent.append(rel)
        elif toolchain.sha256_file(p) != digest:
            bad.append(rel)
        else:
            ok.append(rel)
    return ok, bad, absent


def cmd_verify(args) -> int:
    if not paths.ORIG_HASHES.exists():
        print("error: %s missing" % paths.ORIG_HASHES.name)
        return 2
    ok, bad, absent = verify_originals()
    for rel in bad:
        print("CHANGED", rel)
    if args.strict:
        for rel in absent:
            print("MISSING", rel)
    print("ok=%d changed=%d absent=%d (JADs are not required or hashed; a JAR you do not have is simply skipped)"
          % (len(ok), len(bad), len(absent)))
    if not ok and not bad:
        print("error: no JAR from orig.sha256 found in orig/")
        return 2
    have = {Path(r).stem for r in ok}
    for key in ("W810_EN", "KU990"):
        if not any(key in h for h in have):
            print("note: the %s JAR is absent; it is needed for the decompilation stages (`rebuild`), not for `buildall`"
                  % key.split("_")[0])
    return 1 if bad or (args.strict and absent) else 0


def cmd_inventory(args) -> int:
    from . import inventory
    inventory.run()
    return 0


def _parallel(fn, items, jobs):
    fails = 0
    with cf.ThreadPoolExecutor(max_workers=jobs) as ex:
        futs = {ex.submit(fn, i): i for i in items}
        for fut in cf.as_completed(futs):
            try:
                print("done  %s %s" % (futs[fut], fut.result() or ""))
            except Exception as e:  # noqa: BLE001
                fails += 1
                print("FAIL  %s: %s" % (futs[fut], e))
    return fails


def cmd_uniq(args) -> int:
    from . import uniq
    return 1 if _parallel(uniq.run_build, _selected(args), args.jobs) else 0


def cmd_decompile(args) -> int:
    from . import decompile
    return decompile.run(_selected(args), args.tool, args.jobs)


def cmd_baseline(args) -> int:
    from . import fixups

    def one(b):
        dst, log = fixups.build_baseline(b)
        rem = [ln for ln in log if ln.startswith("compile:")]
        return "%d fixups; %s" % (len(log) - 1, rem[-1] if rem else "")
    return 1 if _parallel(one, _selected(args), args.jobs) else 0


def cmd_compile(args) -> int:
    from . import compile as comp
    rc = 0
    for b in _selected(args):
        tree = paths.WORK / args.tree / b if args.tree != "src" else paths.ROOT / "src" / "main" / "java"
        code, log = comp.compile_tree(tree, b, source=args.source, target=args.target)
        (paths.WORK / "compiled").mkdir(parents=True, exist_ok=True)
        (paths.WORK / "compiled" / (b + ".log")).write_text(log, encoding="utf-8")
        print("%s: javac exit %d" % (b, code))
        if code:
            rc = 1
            print(comp.summarise(log))
    return rc


def cmd_verify_build(args) -> int:
    from . import verify
    for b in _selected(args):
        report, st = verify.compare(b)
        print("\n".join(report.splitlines()[:40]))
    return 0


def cmd_patch_save(args) -> int:
    from . import patching
    for b in _selected(args):
        print("%s: %d patch files saved" % (b, patching.save(b)))
    return 0


def cmd_patch_apply(args) -> int:
    from . import patching
    for b in _selected(args):
        print("%s: %d patch files applied -> work/manual" % (b, patching.apply(b)))
    return 0


def cmd_package(args) -> int:
    from . import package
    for b in _selected(args):
        print("wrote", package.package(b, preverify=not args.no_preverify))
    return 0


def cmd_smoke(args) -> int:
    from . import smoke
    for b in _selected(args):
        res = smoke.run(b, desktop=args.desktop, script=args.script)
        print(b)
        for k, v in res.items():
            print("  %-24s %s%s" % (k, v, "" if k.startswith(("audio_", "rms_", "exceptions_", "frames_")) else " differing pixels"))
    return 0


def cmd_name(args) -> int:
    from . import naming
    from . import compile as comp
    rc = 0
    for b in _selected(args):
        src, log = naming.apply(b)
        n = len(list(src.rglob("*.java")))
        if not any("compile:" in ln for ln in log):
            print("%s: %d files in %s (decompiled from original bytecode, not compile-checked)" % (b, n, src))
            continue
        code, out = naming.compile_named(b, src)
        print("%s: %d files in %s; named source compile exit %d" % (b, n, src, code))
        if code:
            rc = 1
            print(comp.summarise(out))
    return rc


def cmd_names_check(args) -> int:
    from . import naming
    rc = 0
    for b in _selected(args):
        probs = naming.check(b, args.file or None)
        print("%s: %s" % (b, "ok" if not probs else "%d problems" % len(probs)))
        for p_ in probs[:60]:
            print("  " + p_)
        rc |= 1 if probs else 0
    return rc


def cmd_propagate(args) -> int:
    from . import match
    ref = _selected(argparse.Namespace(builds=[args.reference]))[0]
    for b in _selected(args):
        if b == ref:
            continue
        pivot = _selected(argparse.Namespace(builds=[args.pivot]))[0] if args.pivot else None
        print(match.propagate(ref, b, pivot_build=pivot))
    return 0


def cmd_packs(args) -> int:
    from . import packs
    for b in _selected(args):
        if args.action == "verify":
            print(b, packs.verify_unpack_repack(b, paths.WORK / "packs" / b))
        elif args.action == "roundtrip":
            print(b, packs.roundtrip(b))
        elif args.action == "census":
            print(b)
            for name, status, n, c, size, types in packs.census(b):
                print("  %-8s %-6s entries=%-4d compressed=%-4d decoded=%-8d types=%s" % (
                    name, status[:40], n, c, size, dict(sorted(types.items()))))
        else:
            out = paths.WORK / "packs" / b
            print("%s: %d entries -> %s" % (b, packs.unpack(b, out), out))
    return 0


def cmd_sprites(args) -> int:
    from . import sprites
    for b in _selected(args):
        out = paths.WORK / "sprites" / b
        print(b, sprites.export(b, out, args.pack, args.palette), "->", out)
    return 0


def cmd_texts(args) -> int:
    from . import texts
    for b in _selected(args):
        out = paths.WORK / "texts" / b
        print(b, texts.export(b, out), "->", out)
    return 0


def cmd_unify(args) -> int:
    from . import unify, groups
    if args.group:
        rec = groups.recommend()[args.group]
        builds = [d["build"] for d in rec["devices"]]
        base = rec["base"]["build"]
        out = paths.ROOT / "src" / "groups" / args.group
        print("group width %s: %d devices, base %s" % (args.group, len(builds), rec["base"]["key"]))
    else:
        builds = _selected(args)
        base = _selected(argparse.Namespace(builds=[args.base]))[0]
        if base not in builds:
            builds.insert(0, base)
        out = paths.ROOT / "src" / "main" / "java"
    print(unify.unify(builds, base, out))
    from . import devices, features
    keys = [unify.device_key(b) for b in builds]
    sym = None
    if all((devices.DEVICES / (k + ".json")).exists() for k in keys):
        print("feature switches:", features.apply(out, keys))
        if not args.group:
            (paths.DOCS / "feature-switches.md").write_text(features.table(keys), encoding="utf-8")
        sym = features.symbols_for
    bad = 0
    for b, r in unify.verify(builds, out, paths.WORK / "preprocessed", sym).items():
        bad += not r.startswith("identical")
        if not args.group or not r.startswith("identical"):
            print("  %-60s %s" % (b, r))
    print("lossless for all builds" if not bad else "%d builds DIFFER" % bad)
    return 0


def cmd_preprocess(args) -> int:
    from . import unify
    b = _selected(args)[0]
    from . import features
    n = unify.preprocess(paths.ROOT / "src" / "main" / "java", features.symbols_for(unify.device_key(b)),
                         paths.WORK / "preprocessed" / unify.device_key(b))
    print("%s: %d files -> work/preprocessed/%s" % (b, n, unify.device_key(b)))
    return 0


def cmd_build(args) -> int:
    """Build dist/<build>.jar from the unified tree. With --source, the code variant of ANOTHER device is used and only the
    configuration, layout data and resources of the target build are applied (tests 'reference source + device profile')."""
    import shutil
    from . import unify, compile as comp, package, devices, features
    rc = 0
    src_build = _selected(argparse.Namespace(builds=[args.source]))[0] if args.source else None
    for b in _selected(args):
        key = unify.device_key(b)
        if args.reference:
            ref = paths.ROOT / "reference" / args.reference
            dest = paths.WORK / "preprocessed" / (key + "_ref_" + args.reference)
            if dest.exists():
                shutil.rmtree(dest)
            shutil.copytree(ref, dest)
            n = len(list(dest.rglob("*.java")))
            if (devices.DEVICES / (key + ".json")).exists():
                prof = devices.load(key)
                (dest / devices.CONFIG_FILE).write_text(
                    devices.render((ref / devices.CONFIG_FILE).read_text(encoding="utf-8"), prof), encoding="utf-8", newline="\n")
                for lf in ref.glob("*" + devices.LAYOUT_SUFFIX):
                    (dest / lf.name).write_text(
                        devices.render_layout(lf.read_text(encoding="utf-8"), prof.get("layout", {}).get(lf.stem, [])),
                        encoding="utf-8", newline="\n")
        else:
            code_key = unify.device_key(src_build) if src_build else key
            dest = paths.WORK / "preprocessed" / (key if not src_build else key + "_from_" + code_key)
            n = unify.preprocess(paths.ROOT / "src" / "main" / "java", features.symbols_for(code_key), dest)
            if (devices.DEVICES / (key + ".json")).exists():
                tpl = (paths.ROOT / "src" / "main" / "java" / devices.CONFIG_FILE).read_text(encoding="utf-8")
                prof = devices.load(key)
                (dest / devices.CONFIG_FILE).write_text(devices.render(tpl, prof), encoding="utf-8", newline="\n")
                for lf in (paths.ROOT / "src" / "main" / "java").glob("*" + devices.LAYOUT_SUFFIX):
                    (dest / lf.name).write_text(devices.render_layout(lf.read_text(encoding="utf-8"),
                                                                      prof.get("layout", {}).get(lf.stem, [])),
                                                encoding="utf-8", newline="\n")
        built = paths.WORK / "built" / b      # not work/compiled: that holds the recompiled originals used for naming
        code, log = comp.javac(sorted(dest.rglob("*.java")), built)
        if code:
            rc = 1
            print("%s: compile failed\n%s" % (b, comp.summarise(log)))
            continue
        print("%s: %d files compiled; wrote %s" % (b, n, package.package(b, classes=built)))
    return rc


def cmd_locals(args) -> int:
    """Rename varN locals/parameters in reference/<key> to readable names (behaviour-neutral), then compile-check."""
    from . import locals as loc, compile as comp
    dirs = [paths.ROOT / "reference" / k for k in args.keys]
    for d in dirs:
        if not d.exists():
            print("no such reference:", d.name)
            return 1
    rc = 0
    for d, (name, n) in zip(dirs, loc.run(dirs).items()):
        code, log = comp.javac(sorted(d.glob("*.java")), paths.WORK / "locals" / d.name)
        print("%-14s %5d locals renamed; compile %s" % (name, n, "ok" if not code else "FAILED"))
        if code:
            rc = 1
            print(comp.summarise(log))
    return rc


TIERS = {"lite": "lite", "semc": "semc", "s40v2": "s40v2"}      # tier name -> src/<dir> and devices/<name>-tier.json


def _lite_cfg(tier: str = "lite"):
    import json
    return json.loads((paths.ROOT / "devices" / (tier + "-tier.json")).read_text(encoding="utf-8"))


def _lite_source(key: str, dest: Path, tier: str = "lite") -> None:
    """Regenerate the readable source of one merged-tier device: preprocess src/<tier> for DEV_<key>, then the locals pass."""
    import shutil
    from . import unify, locals as loc
    if dest.exists():
        shutil.rmtree(dest)
    unify.preprocess(paths.ROOT / "src" / TIERS[tier], {"DEV_" + key}, dest)
    loc.run([dest])


def cmd_rebuild(args) -> int:
    """Regenerate everything derived from the original JARs (see docs/BUILDING.md)."""
    from . import pipeline
    stages = args.stages.split(",") if args.stages else pipeline.STAGES
    return pipeline.run(stages, args.jobs)


def cmd_lite(args) -> int:
    """merge: unify the lite-tier builds' named sources into src/lite; check: every reference is reproduced by the merged
    tree; build: compile and package lite devices straight from src/lite."""
    import shutil
    from . import unify, compile as comp, package
    tier = args.tier
    cfg = _lite_cfg(tier)
    bs = {unify.device_key(b): b for b in paths.list_builds()}
    if args.action == "merge":
        builds = [bs[k] for k in cfg["devices"]]
        out = paths.ROOT / "src" / TIERS[tier]
        if out.exists():
            shutil.rmtree(out)
        print(unify.unify(builds, bs[cfg["base"]], out, merge_config=True))
        bad = [b for b, r in unify.verify(builds, out, paths.WORK / ("preprocessed_" + tier), merge_config=True).items() if not r.startswith("identical")]
        print("lossless for all %d %s builds" % (len(builds), tier) if not bad else "DIFFER: %s" % bad)
        return 1 if bad else 0
    keys = args.keys or cfg["devices"]
    rc = 0
    for k in keys:
        dest = paths.WORK / "lite" / tier / k
        _lite_source(k, dest, tier)
        if args.action == "check":
            ref = paths.ROOT / "reference" / k
            same = (sorted(p.name for p in dest.glob("*.java")) == sorted(p.name for p in ref.glob("*.java"))
                    and all((dest / p.name).read_text(encoding="utf-8") == p.read_text(encoding="utf-8") for p in ref.glob("*.java")))
            print("%-14s %s" % (k, "reproduces reference/%s" % k if same else "DIFFERS from reference/%s" % k))
            rc |= not same
        else:
            b = bs[k]
            built = paths.WORK / "built" / b
            code, log = comp.javac(sorted(dest.glob("*.java")), built)
            if code:
                print("%s: compile failed\n%s" % (k, comp.summarise(log)))
                rc = 1
                continue
            print("%-14s wrote %s" % (k, package.package(b, classes=built).name))
    return rc


def cmd_buildall(args) -> int:
    """Build dist/<build>.jar for every build from reference/<device key> and check the jar against the original."""
    import io, contextlib, zipfile
    from . import unify
    builds = _selected(args)
    bad = 0
    for b in builds:
        key = unify.device_key(b)
        if not (paths.ROOT / "reference" / key).exists():
            print("%-60s no reference/%s" % (b, key))
            bad += 1
            continue
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            rc = cmd_build(argparse.Namespace(builds=[b], source=None, reference=key))
        if rc:
            print("%-60s BUILD FAILED" % b)
            bad += 1
            continue
        with zipfile.ZipFile(paths.jar_path(b)) as zo, zipfile.ZipFile(paths.ROOT / "dist" / (b + ".jar")) as zn:
            res_o = {n: zo.read(n) for n in zo.namelist() if not n.endswith((".class", "/"))}
            res_n = {n: zn.read(n) for n in zn.namelist() if not n.endswith((".class", "/"))}
            ncls_o = sum(n.endswith(".class") for n in zo.namelist())
            ncls_n = sum(n.endswith(".class") for n in zn.namelist())
        problems = []
        if res_o != {k: v for k, v in res_n.items() if k in res_o} or set(res_n) - set(res_o):
            problems.append("resources differ")
        if ncls_n < ncls_o:
            problems.append("fewer classes (%d < %d)" % (ncls_n, ncls_o))
        print("%-60s %s  (%d classes, %d KB)" % (b, "ok" if not problems else "; ".join(problems), ncls_n,
                                                  (paths.ROOT / "dist" / (b + ".jar")).stat().st_size // 1024))
        bad += bool(problems)
    print("%d/%d builds ok" % (len(builds) - bad, len(builds)))
    return 1 if bad else 0


def cmd_devices(args) -> int:
    from . import devices
    rc = 0
    for b in _selected(args):
        if args.action == "extract":
            print("wrote", devices.extract(b))
        else:
            ok = devices.check(b)
            rc |= 0 if ok else 1
            print("%s: generated DeviceConfig %s the build's own" % (b, "equals" if ok else "DIFFERS from"))
    return rc


def cmd_tracks(args) -> int:
    from . import tracks
    for b in _selected(args):
        out = paths.WORK / "tracks" / b
        print(b, tracks.export(b, out))
    return 0


def cmd_selftest(args) -> int:
    from . import selftest
    return selftest.run(args.only)


def cmd_snapshot(args) -> int:
    """Copy the named, compile-checked source of reference builds into reference/<key>/ (committed)."""
    import shutil
    from . import unify, compile as comp
    for b in _selected(args):
        src = paths.WORK / "named" / b / "src"
        if not src.exists():
            print("%s: run `ssasr.py name` first" % b)
            return 1
        code, log = comp.javac(sorted(src.rglob("*.java")), paths.WORK / "named" / b / "classes")
        if code:
            print("%s: named source does not compile, not snapshotting" % b)
            return 1
        dst = paths.ROOT / "reference" / unify.device_key(b)
        if dst.exists():
            shutil.rmtree(dst)
        shutil.copytree(src, dst, ignore=shutil.ignore_patterns("fixups.log"))
        from . import locals as _loc
        _loc.run([dst])                      # readable local names; compile-checked by `selftest`
        print("%s -> %s (%d files)" % (b, dst.relative_to(paths.ROOT), len(list(dst.rglob("*.java")))))
    return 0


def cmd_flags(args) -> int:
    from . import flags
    text, res = flags.classify()
    (paths.DOCS / "config-flag-classes.md").write_text(text, encoding="utf-8")
    print(text.split("\n")[-2])
    return 0


def cmd_groups(args) -> int:
    from . import groups
    text = groups.analyse()
    (paths.DOCS / "resource-groups.md").write_text(text, encoding="utf-8")
    print("\n".join(ln for ln in text.split("\n") if ln.startswith("## ") or ln.startswith("Asset-format")))
    return 0


def main(argv=None) -> int:
    p = argparse.ArgumentParser(prog="ssasr.py", description=__doc__)
    sub = p.add_subparsers(dest="cmd", required=True)

    s = sub.add_parser("setup", help="download the pinned external tools")
    s.add_argument("tools", nargs="*")
    s.add_argument("--repin", action="store_true", help="accept the downloaded file of the named tools as the new pin")
    s.set_defaults(fn=cmd_setup)

    sub.add_parser("hash", help="write orig.sha256 for everything in orig/").set_defaults(fn=cmd_hash)
    s = sub.add_parser("verify", help="check the JARs in orig/ against orig.sha256 (absent JARs are skipped)")
    s.add_argument("--strict", action="store_true", help="also fail when a listed JAR is absent")
    s.set_defaults(fn=cmd_verify)
    sub.add_parser("inventory", help="write docs/variants.* and docs/resources.csv").set_defaults(fn=cmd_inventory)

    for name, fn, helptext in (("uniq", cmd_uniq, "give every class/field/method a unique name"),
                               ("decompile", cmd_decompile, "decompile the uniquely named JARs")):
        s = sub.add_parser(name, help=helptext)
        s.add_argument("builds", nargs="*", help="build names or substrings (default: all)")
        s.add_argument("-j", "--jobs", type=int, default=4)
        if name == "decompile":
            s.add_argument("-t", "--tool", action="append",
                           choices=["vineflower", "cfr", "procyon"],
                           help="decompiler(s) to run (default: all)")
        s.set_defaults(fn=fn)

    s = sub.add_parser("baseline", help="copy Vineflower output to work/baseline and apply mechanical fixups")
    s.add_argument("builds", nargs="*")
    s.add_argument("-j", "--jobs", type=int, default=4)
    s.set_defaults(fn=cmd_baseline)

    s = sub.add_parser("compile", help="compile a source tree with JDK 8 against the CLDC/MIDP stubs")
    s.add_argument("builds", nargs="*")
    s.add_argument("--tree", default="manual", help="work subfolder holding <build>/ sources "
                   "(baseline = unpatched, manual = baseline + patches), or 'src'")
    s.add_argument("--source", default="1.3")
    s.add_argument("--target", default="1.1")
    s.set_defaults(fn=cmd_compile)

    s = sub.add_parser("compare", help="compare recompiled classes with the originals (bytecode level)")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_verify_build)

    for name, fn, helptext in (("patch-save", cmd_patch_save, "save work/manual edits as patches/<build>/*.patch"),
                               ("patch-apply", cmd_patch_apply, "rebuild work/manual from baseline + patches")):
        s = sub.add_parser(name, help=helptext)
        s.add_argument("builds", nargs="*")
        s.set_defaults(fn=fn)

    s = sub.add_parser("package", help="build dist/<build>.jar from compiled classes + original resources")
    s.add_argument("builds", nargs="*")
    s.add_argument("--no-preverify", action="store_true")
    s.set_defaults(fn=cmd_package)

    s = sub.add_parser("smoke", help="run the emulator key script on original and rebuilt JARs and compare screenshots")
    s.add_argument("builds", nargs="*")
    s.add_argument("--desktop", action="store_true", help="drive the Swing window with xdotool instead of the headless driver")
    s.add_argument("--script", choices=["menus", "sound", "drive"], help="menu tour (keypad builds) instead of the boot-and-race script")
    s.set_defaults(fn=cmd_smoke)

    s = sub.add_parser("name", help="apply mappings/<build>/*.names, decompile the result and compile-check it")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_name)

    s = sub.add_parser("names-check", help="read-only validation of mappings/<build>/*.names")
    s.add_argument("builds", nargs="*")
    s.add_argument("--file", action="append", help="only validate this names file (basename); default all")
    s.set_defaults(fn=cmd_names_check)

    s = sub.add_parser("propagate", help="carry the reference build's names to other builds by bytecode matching")
    s.add_argument("reference", help="reference build (e.g. W810)")
    s.add_argument("--pivot", help="second reference for members that do not match the first (e.g. KU990)")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_propagate)

    s = sub.add_parser("packs", help="inspect (census) or unpack the game's pack files")
    s.add_argument("action", choices=["census", "unpack", "roundtrip", "verify"])
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_packs)

    s = sub.add_parser("sprites", help="render every sprite of a build to a contact sheet PNG (work/sprites)")
    s.add_argument("builds", nargs="*")
    s.add_argument("--pack", help="only this pack (e.g. 9)")
    s.add_argument("--palette", type=int, default=0)
    s.set_defaults(fn=cmd_sprites)

    s = sub.add_parser("texts", help="export the text pack (EN) of a build as JSON to work/texts")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_texts)

    s = sub.add_parser("unify", help="merge the named sources of several builds into src/main/java with //#if blocks")
    s.add_argument("--base", default="W810")
    s.add_argument("--group", help="merge one screen-width group (e.g. 240) with its recommended base")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_unify)

    s = sub.add_parser("preprocess", help="select one device's variant of src/main/java into work/preprocessed")
    s.add_argument("builds", nargs=1)
    s.set_defaults(fn=cmd_preprocess)

    s = sub.add_parser("locals", help="rename varN locals in reference/<key> to readable names")
    s.add_argument("keys", nargs="+")
    s.set_defaults(fn=cmd_locals)

    s = sub.add_parser("rebuild", help="regenerate all derived sources and jars from orig/ (hours; see docs/BUILDING.md)")
    s.add_argument("--stages", help="comma-separated subset of: tools, verify, uniq, reference, propagate, name, snapshot, merge, jars, selftest")
    s.add_argument("--jobs", type=int, default=4, help="builds processed in parallel in the propagate/name stages")
    s.set_defaults(fn=cmd_rebuild)

    s = sub.add_parser("lite", help="lite-tier merged source: merge | check | build")
    s.add_argument("action", choices=["merge", "check", "build"])
    s.add_argument("keys", nargs="*")
    s.add_argument("--tier", default="lite", choices=sorted(TIERS))
    s.set_defaults(fn=cmd_lite)

    s = sub.add_parser("buildall", help="build every jar from its reference source and compare with the original")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_buildall)

    s = sub.add_parser("build", help="preprocess src/main/java for a device, compile and package dist/<build>.jar")
    s.add_argument("builds", nargs="*")
    s.add_argument("--reference", help="build from reference/<key> (a named, compiling source) plus each target's profile")
    s.add_argument("--source", help="use this device's code variant with the target's config, layout and resources")
    s.set_defaults(fn=cmd_build)

    s = sub.add_parser("devices", help="extract devices/<key>.json from named DeviceConfig sources, or check them")
    s.add_argument("action", choices=["extract", "check"])
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_devices)

    s = sub.add_parser("tracks", help="parse pack 13 track entries to JSON (work/tracks)")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_tracks)

    s = sub.add_parser("selftest", help="run every check that needs no emulator or desktop (pass/fail table)")
    s.add_argument("--only", action="append", help="substring of a check name")
    s.set_defaults(fn=cmd_selftest)

    s = sub.add_parser("snapshot", help="copy the named, compiling source of reference builds to reference/<key>/")
    s.add_argument("builds", nargs="*")
    s.set_defaults(fn=cmd_snapshot)

    s = sub.add_parser("flags", help="classify varying DeviceConfig flags as asset-format or behaviour (docs/config-flag-classes.md)")
    s.set_defaults(fn=cmd_flags)

    s = sub.add_parser("groups", help="group devices into resource sets and check asset-format flags (docs/resource-groups.md)")
    s.set_defaults(fn=cmd_groups)

    args = p.parse_args(argv)
    return args.fn(args)
