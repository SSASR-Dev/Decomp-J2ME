"""`ssasr.py selftest`: every check that needs neither an emulator nor a desktop, as one pass/fail table.

The original JARs are not in the repository, so this is the local equivalent of CI. Emulator comparisons are separate
(`ssasr.py smoke`).
"""
from __future__ import annotations

import time
import traceback
from typing import Callable, List, Tuple

from . import paths

Check = Tuple[str, Callable[[], str]]


class Skip(Exception):
    """A check whose inputs are not available (a JAR you do not have, a stage that has not run): not a failure."""


def _have(*key_parts: str) -> bool:
    bs = paths.list_builds()
    return all(any(k in b for b in bs) for k in key_parts)


def _need_named(builds) -> None:
    missing = [b for b in builds if not (paths.WORK / "named" / b / "src").exists()]
    if missing:
        raise Skip("needs `rebuild --stages name` for %d build(s) first" % len(missing))


def _orig_hashes() -> str:
    from . import cli
    ok, bad, absent = cli.verify_originals()
    if bad:
        raise AssertionError("%d original JAR(s) changed: %s" % (len(bad), ", ".join(bad[:3])))
    if not ok:
        raise Skip("no original JAR in orig/")
    return "%d JARs match orig.sha256%s" % (len(ok), " (%d absent, skipped)" % len(absent) if absent else "")


def _packs_lossless() -> str:
    from . import packs
    if not paths.list_builds():
        raise Skip("no original JAR in orig/")
    total = same = 0
    for b in paths.list_builds():
        r = packs.verify_unpack_repack(b, paths.WORK / "selftest" / "packs" / b)
        total += r["files"]
        same += r["identical"]
    if total != same:
        raise AssertionError("%d of %d pack files differ after repack" % (total - same, total))
    return "%d pack files repack byte-identically" % total


def _tracks() -> str:
    from . import tracks
    if not paths.list_builds():
        raise Skip("no original JAR in orig/")
    tot = ok = 0
    for b in paths.list_builds():
        r = tracks.export(b, paths.WORK / "selftest" / "tracks" / b)
        tot += r["tracks"]
        ok += r["ok"]
    if tot != ok:
        raise AssertionError("%d of %d tracks fail to parse" % (tot - ok, tot))
    return "%d tracks parse to the exact end" % tot


def _sprites() -> str:
    from . import sprites
    if not _have("W810_EN"):
        raise Skip("needs the W810 JAR")
    s = sprites.export(paths.list_builds()[0] if False else _w810(), paths.WORK / "selftest" / "sprites")
    if s["failed"] or s["parsed"] != s["sprites"]:
        raise AssertionError(str(s))
    return "%d sprites parse, %d frames render (W810)" % (s["parsed"], s["frames"])


def _texts() -> str:
    from . import texts
    if not _have("W810_EN"):
        raise Skip("needs the W810 JAR")
    r = texts.export(_w810(), paths.WORK / "selftest" / "texts")
    if r.get("undecodable"):
        raise AssertionError(str(r))
    return "%d strings decode (W810)" % r["strings"]


def _w810() -> str:
    return next(b for b in paths.list_builds() if "W810_EN" in b)


def _names() -> str:
    from . import naming
    if not _have("W810_EN"):
        raise Skip("needs the W810 JAR")
    if not (paths.UNIQ / (_w810() + ".jar")).exists():
        raise Skip("needs `rebuild --stages uniq` first")
    b = _w810()
    problems = naming.check(b)
    if problems:
        raise AssertionError("%d problems, e.g. %s" % (len(problems), problems[0]))
    c, f, m = naming.parse_names(b)
    return "%d class, %d field, %d method names are consistent" % (len(c), len(f), len(m))


def _devices() -> str:
    from . import devices, unify
    _need_named([b for b in paths.list_builds() if (devices.DEVICES / (unify.device_key(b) + ".json")).exists()])
    bad = []
    n = 0
    for b in paths.list_builds():
        key = unify.device_key(b)
        if (devices.DEVICES / (key + ".json")).exists() and (paths.WORK / "named" / b / "src").exists():
            n += 1
            if not devices.check(b):
                bad.append(key)
    if bad:
        raise AssertionError("generated DeviceConfig differs for %s" % bad)
    return "generated DeviceConfig equals the build's own for %d devices" % n


def _unified_roundtrip() -> str:
    from . import devices, features, unify
    src = paths.ROOT / "src" / "main" / "java"
    if not src.exists():
        raise AssertionError("src/main/java missing: run `ssasr.py unify` first")
    builds = [b for b in paths.list_builds() if (devices.DEVICES / (unify.device_key(b) + ".json")).exists()]
    if len(builds) < len([p for p in (paths.ROOT / "devices").glob("*.json") if not p.stem.endswith("-tier")]):
        raise Skip("needs the JARs of all 22 high-tier builds")
    _need_named(builds)
    res = unify.verify(builds, src, paths.WORK / "selftest" / "pre", features.symbols_for)
    bad = {b: r for b, r in res.items() if not r.startswith("identical")}
    if bad:
        raise AssertionError("%d builds differ after preprocessing" % len(bad))
    return "preprocessing reproduces the source of %d devices" % len(res)


def _build_reference() -> str:
    from . import compile as comp, devices, features, package, unify
    if not (_have("W810_EN") and _have("KU990")):
        raise Skip("needs the W810 and KU990 JARs")
    out = []
    for key_part in ("W810_EN", "KU990"):
        b = next(x for x in paths.list_builds() if key_part in x)
        key = unify.device_key(b)
        dest = paths.WORK / "preprocessed" / key
        unify.preprocess(paths.ROOT / "src" / "main" / "java", features.symbols_for(key), dest)
        tpl = (paths.ROOT / "src" / "main" / "java" / devices.CONFIG_FILE).read_text(encoding="utf-8")
        prof = devices.load(key)
        (dest / devices.CONFIG_FILE).write_text(devices.render(tpl, prof), encoding="utf-8", newline="\n")
        for lf in (paths.ROOT / "src" / "main" / "java").glob("*" + devices.LAYOUT_SUFFIX):
            (dest / lf.name).write_text(devices.render_layout(lf.read_text(encoding="utf-8"),
                                                              prof.get("layout", {}).get(lf.stem, [])),
                                        encoding="utf-8", newline="\n")
        built = paths.WORK / "built" / b
        code, log = comp.javac(sorted(dest.rglob("*.java")), built)
        if code:
            raise AssertionError("%s does not compile:\n%s" % (key, comp.summarise(log)))
        jar = package.package(b, classes=built)
        jad = jar.with_suffix(".jad").read_text(encoding="utf-8")
        if "MIDlet-Jar-Size: %d" % jar.stat().st_size not in jad:
            raise AssertionError("JAD size does not match %s" % jar.name)
        out.append("%s %d KB" % (key, jar.stat().st_size // 1024))
    return "build + preverify + JAD ok: " + ", ".join(out)


def _references_compile() -> str:
    from . import compile as comp
    dirs = sorted(d for d in (paths.ROOT / "reference").iterdir() if d.is_dir())
    bad = []
    for d in dirs:
        code, _ = comp.javac(sorted(d.rglob("*.java")), paths.WORK / "selftest" / "ref" / d.name)
        if code:
            bad.append(d.name)
    if bad:
        raise RuntimeError("do not compile: " + ", ".join(bad))
    return "%d reference sources compile" % len(dirs)


def _lite_tier() -> str:
    from . import cli
    bad, n = [], 0
    for tier in sorted(cli.TIERS):
        cfg = cli._lite_cfg(tier)
        n += len(cfg["devices"])
        bad += _tier_bad(tier, cfg, cli)
    if bad:
        raise RuntimeError("merged tree does not reproduce: " + ", ".join(bad))
    return "src/<tier> reproduces the %d merged-tier references" % n


def _tier_bad(tier, cfg, cli) -> List[str]:
    bad = []
    for k in cfg["devices"]:
        dest = paths.WORK / "selftest" / tier / k
        cli._lite_source(k, dest, tier)
        ref = paths.ROOT / "reference" / k
        same = (sorted(p.name for p in dest.glob("*.java")) == sorted(p.name for p in ref.glob("*.java"))
                and all((dest / p.name).read_text(encoding="utf-8") == p.read_text(encoding="utf-8") for p in ref.glob("*.java")))
        if not same:
            bad.append(k)
    return bad


def _high_tier() -> str:
    import shutil
    from . import unify, features, locals as loc
    keys = sorted(p.stem for p in (paths.ROOT / "devices").glob("*.json") if not p.stem.endswith("-tier"))
    bad = []
    skip = lambda n: n == "DeviceConfig.java" or n.endswith("Layout.java")      # generated from devices/<key>.json
    for k in keys:
        dest = paths.WORK / "selftest" / "high" / k
        if dest.exists():
            shutil.rmtree(dest)
        unify.preprocess(paths.ROOT / "src" / "main" / "java", features.symbols_for(k), dest)
        loc.run([dest])
        ref = paths.ROOT / "reference" / k
        want = {p.name: p.read_text(encoding="utf-8") for p in ref.glob("*.java") if not skip(p.name)}
        got = {p.name: p.read_text(encoding="utf-8") for p in dest.glob("*.java") if not skip(p.name)}
        if want != got:
            bad.append(k)
    if bad:
        raise RuntimeError("merged tree does not reproduce: " + ", ".join(bad))
    return "src/main/java reproduces the %d high-tier references (config/layout from devices/*.json)" % len(keys)


CHECKS: List[Check] = [
    ("original files unchanged", _orig_hashes),
    ("packs: unpack/repack lossless", _packs_lossless),
    ("tracks: all parse", _tracks),
    ("sprites: all parse", _sprites),
    ("texts: decode", _texts),
    ("names: consistent with bytecode", _names),
    ("devices: generated config equals originals", _devices),
    ("unified tree: lossless", _unified_roundtrip),
    ("reference builds: build from unified tree", _build_reference),
    ("reference sources compile", _references_compile),
    ("merged tiers: sources reproduce references", _lite_tier),
    ("high tier: merged source reproduces references", _high_tier),
]


def run(only: List[str] = None) -> int:
    failed = 0
    for name, fn in CHECKS:
        if only and not any(o in name for o in only):
            continue
        t0 = time.time()
        try:
            msg = fn()
            status = "PASS"
        except Skip as e:
            status, msg = "SKIP", str(e)
        except Exception as e:  # noqa: BLE001
            status = "FAIL"
            failed += 1
            msg = "%s: %s" % (type(e).__name__, str(e).strip().splitlines()[0] if str(e).strip() else "")
            if "-v" in __import__("sys").argv:
                traceback.print_exc()
        print("%-4s %-45s %s  (%.0fs)" % (status, name, msg, time.time() - t0), flush=True)
    print("\n%s" % ("all checks passed (SKIP = inputs not available here)" if not failed else "%d check(s) failed" % failed))
    return 1 if failed else 0
