"""`ssasr.py rebuild`: regenerate everything derived from the original JARs, from scratch.

Stages (each one is also available as its own command, see docs/BUILDING.md):

  tools        download and verify the pinned tools
  verify       check orig/ against orig.sha256
  uniq         unique temporary names for every class, field and method of all 47 builds
  reference    W810 and KU990: Vineflower, mechanical fixups, compile (the two builds whose names were curated by hand)
  propagate    carry W810's (and KU990's) names to every other build by bytecode matching; the merged tiers are then
               aligned with their base build (devices/<tier>-tier.json)
  name         apply the names, decompile again, repair what the decompiler got wrong, compile-check (47 builds)
  snapshot     copy the result to reference/<key>/ and give the locals readable names
  merge        regenerate devices/<key>.json (device profiles) and the merged sources: src/main/java (22 high-tier builds),
               src/lite, src/semc, src/s40v2
  jars         build dist/<build>.jar for every JAR in orig/ from reference/<key> and compare with the originals
  selftest     the health check

After a complete run `git status` should show no change under reference/, src/ and devices/: the committed results are
what this pipeline produces.
"""
from __future__ import annotations

import json
import subprocess
import sys
import time
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from typing import Callable, Dict, List, Tuple

from . import paths, unify

STAGES = ["tools", "verify", "uniq", "reference", "propagate", "name", "snapshot", "merge", "jars", "selftest"]
REFERENCE_BUILDS = ("W810", "KU990")


def _ssasr(*args: str) -> Tuple[int, str]:
    r = subprocess.run([sys.executable, str(paths.ROOT / "ssasr.py")] + list(args), capture_output=True, text=True,
                       cwd=str(paths.ROOT))
    return r.returncode, (r.stdout + r.stderr)


def _step(label: str, *args: str, must: bool = True) -> bool:
    t0 = time.time()
    code, out = _ssasr(*args)
    print("  %-58s %s (%.0fs)" % (label, "ok" if code == 0 else "FAILED", time.time() - t0), flush=True)
    if code and must:
        print(out[-1500:])
        raise SystemExit("stage failed: ssasr.py %s" % " ".join(args))
    return code == 0


def _builds() -> Dict[str, str]:
    return {unify.device_key(b): b for b in paths.list_builds()}


def _tiers() -> List[dict]:
    return [json.loads(p.read_text(encoding="utf-8")) | {"name": p.stem[:-5]}
            for p in sorted((paths.ROOT / "devices").glob("*-tier.json"))]


def _profiled() -> List[str]:
    return [k for k in _builds() if (paths.ROOT / "devices" / (k + ".json")).exists()]


def _parallel(fn: Callable[[str], bool], items: List[str], jobs: int) -> List[str]:
    with ThreadPoolExecutor(max_workers=max(1, jobs)) as ex:
        return [i for i, ok in zip(items, ex.map(fn, items)) if not ok]


def stage_tools(jobs: int) -> None:
    _step("download and verify the pinned tools", "setup")


def stage_verify(jobs: int) -> None:
    _step("original JARs match orig.sha256", "verify")


def stage_uniq(jobs: int) -> None:
    _step("unique temporary names (every JAR in orig/)", "uniq")


def stage_reference(jobs: int) -> None:
    bs = _builds()
    refs = [bs[k] for k in REFERENCE_BUILDS]
    _step("Vineflower on W810 and KU990", "decompile", "-t", "vineflower", *refs)
    _step("fixups and error-driven repairs (baseline)", "baseline", *refs)
    _step("compile (JDK 8, -source 1.3 -target 1.1)", "compile", "--tree", "baseline", *refs)


def stage_propagate(jobs: int) -> None:
    bs = _builds()
    ref = bs["W810"]

    def one(b: str) -> bool:
        if b == ref:
            return True
        # KU990 is its own pivot: its members that W810 lacks get the stable `k` names the other builds share
        pivot = ["--pivot", bs["KU990"]]
        code, _ = _ssasr("propagate", ref, *pivot, b)
        if code:
            code, _ = _ssasr("propagate", ref, b)
        return code == 0
    bad = _parallel(one, sorted(bs.values()), jobs)
    print("  %-58s %s" % ("names propagated from W810 (pivot KU990)", "ok" if not bad else "FAILED: %s" % bad), flush=True)
    if bad:
        raise SystemExit("propagate failed")
    for tier in _tiers():
        base = tier["base"]
        members = [k for k in tier["devices"] if k != base and k in bs]
        if base not in bs:
            print("  %-58s skipped (the %s JAR is absent)" % ("tier %s alignment" % tier["name"], base), flush=True)
            continue
        bad = _parallel(lambda k: _ssasr("propagate", bs[base], bs[k])[0] == 0, members, jobs)
        print("  %-58s %s" % ("tier %s aligned with %s" % (tier["name"], base), "ok" if not bad else "FAILED: %s" % bad), flush=True)
        if bad:
            raise SystemExit("tier alignment failed")


def stage_name(jobs: int) -> None:
    bs = _builds()

    def one(b: str) -> bool:
        code, out = _ssasr("name", b)
        log = paths.WORK / "named" / b / "fixups.log"
        left = [ln for ln in log.read_text(encoding="utf-8").split("\n") if ln.startswith("compile:")][-1:] if log.exists() else []
        ok = code == 0 and left and left[0].startswith("compile: 0 errors")
        print("    %-14s %s" % (unify.device_key(b), "ok" if ok else "FAILED " + (left[0] if left else out[-120:])), flush=True)
        return bool(ok)
    # the two reference builds first: the others only need their names, but keep the order stable
    order = [bs[k] for k in REFERENCE_BUILDS] + [b for k, b in sorted(bs.items()) if k not in REFERENCE_BUILDS]
    bad = _parallel(one, order, jobs)
    if bad:
        raise SystemExit("builds that do not compile after naming: %s" % [unify.device_key(b) for b in bad])
    print("  %-58s ok" % "named, repaired and compile-checked", flush=True)


def stage_snapshot(jobs: int) -> None:
    _step("reference/<key> for all builds (with readable locals)", "snapshot")


def _merges_possible() -> bool:
    bs = _builds()
    need = set(json.loads(p.read_text(encoding="utf-8"))["base"] for p in (paths.ROOT / "devices").glob("*-tier.json"))
    return all(k in bs for k in _all_profile_keys()) and all(set(t["devices"]) <= set(bs) for t in _tiers()) and bool(need)


def _all_profile_keys() -> List[str]:
    return [p.stem for p in (paths.ROOT / "devices").glob("*.json") if not p.stem.endswith("-tier")]


def stage_merge(jobs: int) -> None:
    if not _merges_possible():
        print("  skipped: the merged sources are regenerated only when the JARs of all builds are present "
              "(a merge of a subset would overwrite the committed one)", flush=True)
        return
    bs = _builds()
    prof = [bs[k] for k in _profiled()]
    _step("device profiles devices/<key>.json (%d builds)" % len(prof), "devices", "extract", *prof)
    _step("high tier: src/main/java (%d builds)" % len(prof), "unify", "--base", "W810", *prof)
    for tier in _tiers():
        _step("tier %s: src/%s" % (tier["name"], tier["name"]), "lite", "merge", "--tier", tier["name"])


def stage_jars(jobs: int) -> None:
    _step("dist/<build>.jar for every JAR in orig/", "buildall")


def stage_selftest(jobs: int) -> None:
    _step("selftest", "selftest")


FUNCS = {"tools": stage_tools, "verify": stage_verify, "uniq": stage_uniq, "reference": stage_reference,
         "propagate": stage_propagate, "name": stage_name, "snapshot": stage_snapshot, "merge": stage_merge,
         "jars": stage_jars, "selftest": stage_selftest}


NEEDS_REFERENCE_JARS = {"uniq", "reference", "propagate", "name", "snapshot", "merge"}


def run(stages: List[str], jobs: int) -> int:
    for s in stages:
        if s not in FUNCS:
            raise SystemExit("unknown stage %r (stages: %s)" % (s, ", ".join(STAGES)))
    bs = _builds()
    missing = [k for k in REFERENCE_BUILDS if k not in bs]
    if missing:
        wanted = [s for s in stages if s in NEEDS_REFERENCE_JARS]
        if wanted and stages != STAGES:
            raise SystemExit("stages %s need the JAR(s) of %s (their names are the starting point of everything else); "
                             "without them only %s are possible" % (wanted, ", ".join(missing),
                                                                      [s for s in STAGES if s not in NEEDS_REFERENCE_JARS]))
        if wanted:
            print("note: the %s JAR(s) are absent, so the decompilation stages are skipped; building the jars you have from the "
                  "committed sources (reference/)" % ", ".join(missing))
            stages = [s for s in stages if s not in NEEDS_REFERENCE_JARS]
    t0 = time.time()
    for s in stages:
        print("[%s]" % s, flush=True)
        FUNCS[s](jobs)
    print("done in %.0f min" % ((time.time() - t0) / 60))
    return 0
