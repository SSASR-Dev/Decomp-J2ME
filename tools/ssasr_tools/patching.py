"""Manual fixes to the generated baseline, stored as small unified diffs.

work/baseline/<build>  generated (decompile + mechanical fixups)
work/manual/<build>    baseline + hand edits  (what gets compiled)
patches/<build>/*.patch  the hand edits, committed

Only the changed hunks are committed, never whole decompiled files.
Pure Python so it works the same on Linux and Windows.
"""
from __future__ import annotations

import difflib
import re
import shutil
from pathlib import Path
from typing import List

from . import paths

PATCHES = paths.ROOT / "patches"


def _read(p: Path) -> List[str]:
    return p.read_text(encoding="utf-8").split("\n")


def save(build: str) -> int:
    base = paths.WORK / "baseline" / build
    man = paths.WORK / "manual" / build
    out = PATCHES / build
    if out.exists():
        shutil.rmtree(out)
    n = 0
    for f in sorted(man.rglob("*.java")):
        rel = f.relative_to(man).as_posix()
        b = base / rel
        old = _read(b) if b.exists() else []
        new = _read(f)
        if old == new:
            continue
        diff = list(difflib.unified_diff(old, new, "a/" + rel, "b/" + rel, n=3, lineterm=""))
        out.mkdir(parents=True, exist_ok=True)
        (out / (rel.replace("/", "__") + ".patch")).write_text("\n".join(diff) + "\n", encoding="utf-8",
                                                               newline="\n")
        n += 1
    return n


_HUNK = re.compile(r"^@@ -(\d+)(?:,(\d+))? \+(\d+)(?:,(\d+))? @@")


def _apply_file(lines: List[str], patch: List[str]) -> List[str]:
    i = 2  # skip ---/+++ headers
    offset = 0
    while i < len(patch):
        m = _HUNK.match(patch[i])
        if not m:
            i += 1
            continue
        start = int(m.group(1)) - 1
        i += 1
        old, new = [], []
        while i < len(patch) and not patch[i].startswith("@@"):
            tag, text = patch[i][:1], patch[i][1:]
            if tag in (" ", "-"):
                old.append(text)
            if tag in (" ", "+"):
                new.append(text)
            i += 1
        while old and old[-1] == "" and new and new[-1] == "" and len(old) > 1 and i >= len(patch) - 1:
            break
        pos = None
        for delta in sorted(range(-400, 401), key=abs):
            p = start + offset + delta
            if p >= 0 and lines[p:p + len(old)] == old:
                pos = p
                break
        if pos is None:
            raise RuntimeError("hunk does not apply near line %d" % (start + 1))
        lines[pos:pos + len(old)] = new
        offset += len(new) - len(old)
    return lines


def apply(build: str) -> int:
    """Rebuild work/manual/<build> from baseline + patches."""
    base = paths.WORK / "baseline" / build
    man = paths.WORK / "manual" / build
    if not base.exists():
        raise RuntimeError("run `ssasr.py baseline %s` first" % build)
    if man.exists():
        shutil.rmtree(man)
    shutil.copytree(base, man)
    n = 0
    pdir = PATCHES / build
    if pdir.exists():
        for pf in sorted(pdir.glob("*.patch")):
            patch = pf.read_text(encoding="utf-8").split("\n")
            rel = patch[0][6:].strip()
            target = man / rel
            target.write_text("\n".join(_apply_file(_read(target), patch)), encoding="utf-8",
                              newline="\n")
            n += 1
    return n
