"""Phase 7: merge the named sources of several builds into one tree with Antenna-style conditional blocks, and the
matching preprocessor.

    //#if DEV_KU990 || DEV_X1
    ...lines of those devices...
    //#else
    ...lines of every other device (the base build's version)...
    //#endif

Symbols are `DEV_<key>` for the device the build is made for (later also feature symbols such as USE_TOUCH). Files that
exist in only some builds are wrapped as a whole. The merge is lossless: `preprocess(merged, device)` returns the named
source of that device, which `verify` checks.
"""
from __future__ import annotations

import difflib
import re
from pathlib import Path
from typing import Dict, List, Optional, Set, Tuple

from . import paths


def device_key(build: str) -> str:
    """Short symbol-safe key, e.g. SonicRacing_SonyEricsson_W810_EN_IGP_EU_116 -> W810.

    Takes the first token that mixes letters and digits (a phone model); falls back to the first token after the vendor.
    The 600KB/1MB memory variants of one phone get a suffix.
    """
    parts = re.sub(r"^(SonicRacing|SonicAndSEGAAll-StarsRacing)_", "", build).split("_")
    skip = {"1MB", "600KB", "1M", "EN", "IGP", "NONIGP", "EU", "TS"}
    suffix = "_" + parts[0] if parts[0] in ("1MB", "600KB") else ""
    for p in parts:
        if p not in skip and re.search(r"\d", p) and re.search(r"[A-Za-z]", p):
            return re.sub(r"[^A-Za-z0-9]", "", p).upper() + suffix
    vendors = {"SONYERICSSON", "SONY", "SAMSUNG", "LG", "MOTOROLA", "ERICSSON"}
    for p in parts:
        if p not in skip and p.upper() not in vendors and not p.isdigit():
            return re.sub(r"[^A-Za-z0-9]", "", p).upper() + suffix
    return re.sub(r"[^A-Za-z0-9]", "", parts[0]).upper() + suffix


def _read(p: Path) -> List[str]:
    return p.read_text(encoding="utf-8").split("\n")


def _changes(base: List[str], other: List[str]) -> List[Tuple[int, int, List[str]]]:
    sm = difflib.SequenceMatcher(None, base, other, autojunk=False)
    return [(i1, i2, other[j1:j2]) for tag, i1, i2, j1, j2 in sm.get_opcodes() if tag != "equal"]


def _cond(devs: List[str]) -> str:
    return " || ".join("DEV_" + d for d in devs)


def merge_file(base: List[str], variants: Dict[str, List[str]], base_dev: str) -> List[str]:
    """variants: device -> lines (the base device is not included)."""
    changes = {d: _changes(base, v) for d, v in variants.items()}
    # regions: union of the closed intervals [i1, i2] of all changes
    spans = sorted((i1, i2) for ch in changes.values() for i1, i2, _ in ch)
    regions: List[List[int]] = []
    for a, b in spans:
        if regions and a <= regions[-1][1]:
            regions[-1][1] = max(regions[-1][1], b)
        else:
            regions.append([a, b])
    out: List[str] = []
    pos = 0
    for r1, r2 in regions:
        out += base[pos:r1]
        texts: Dict[str, List[str]] = {base_dev: base[r1:r2]}
        for d, ch in changes.items():
            seg: List[str] = []
            p = r1
            for i1, i2, new in ch:
                if i1 >= r1 and i2 <= r2 and (i1 < r2 or i1 == i2 == r2 or i1 == r1):
                    seg += base[p:i1] + new
                    p = i2
            seg += base[p:r2]
            texts[d] = seg
        groups: Dict[Tuple[str, ...], List[str]] = {}
        for d, t in texts.items():
            groups.setdefault(tuple(t), []).append(d)
        if len(groups) == 1:
            out += list(next(iter(groups)))
        else:
            base_group = next(k for k, v in groups.items() if base_dev in v)
            first = True
            for t, devs in groups.items():
                if t == base_group:
                    continue
                out.append(("//#if " if first else "//#elif ") + _cond(sorted(devs)))
                out += list(t)
                first = False
            out.append("//#else")
            out += list(base_group)
            out.append("//#endif")
        pos = r2
    out += base[pos:]
    return out


def unify(builds: List[str], base_build: str, outdir: Path, merge_config: bool = False) -> Dict[str, int]:
    """builds: all builds to merge (including base_build). Reads work/named/<build>/src."""
    srcs = {b: paths.WORK / "named" / b / "src" for b in builds}
    keys = {b: device_key(b) for b in builds}
    if len(set(keys.values())) != len(keys):
        raise SystemExit("error: device keys are not unique: %s" % keys)
    files: Dict[str, Dict[str, Path]] = {}
    for b, d in srcs.items():
        for f in sorted(d.rglob("*.java")):
            files.setdefault(f.relative_to(d).as_posix(), {})[b] = f
    if outdir.exists():
        for old in outdir.rglob("*.java"):
            old.unlink()
    stats = {"files": 0, "identical": 0, "merged": 0, "partial": 0, "conditional_blocks": 0}
    for rel, have in sorted(files.items()):
        out_path = outdir / rel
        out_path.parent.mkdir(parents=True, exist_ok=True)
        if not merge_config and (rel == "DeviceConfig.java" or rel.endswith("Layout.java")) and base_build in have:
            # not merged: one template, values come from devices/<key>.json
            out_path.write_text(have[base_build].read_text(encoding="utf-8"), encoding="utf-8", newline="\n")
            stats["files"] += 1
            stats["identical"] += 1
            continue
        devs = [keys[b] for b in have]
        if base_build in have:
            base = _read(have[base_build])
            variants = {keys[b]: _read(p) for b, p in have.items() if b != base_build and _read(p) != base}
            same_devs = [keys[b] for b, p in have.items() if b != base_build and _read(p) == base]
            merged = merge_file(base, variants, keys[base_build]) if variants else base
            missing = [keys[b] for b in builds if b not in have]
            if missing:  # the file does not exist for these devices
                present = [keys[base_build]] + same_devs + list(variants)
                merged = ["//#if " + _cond(sorted(present))] + merged + ["//#endif"]
                stats["partial"] += 1
            stats["merged" if variants else "identical"] += 1
        else:
            first = next(iter(have))
            others = {keys[b]: _read(p) for b, p in have.items() if b != first}
            merged = ["//#if " + _cond(sorted(devs))] + (merge_file(_read(have[first]), others, keys[first])
                                                         if any(o != _read(have[first]) for o in others.values())
                                                         else _read(have[first])) + ["//#endif"]
            stats["partial"] += 1
        out_path.write_text("\n".join(merged), encoding="utf-8", newline="\n")
        stats["files"] += 1
        stats["conditional_blocks"] += sum(1 for ln in merged if ln.startswith("//#if"))
    return stats


# ---------------------------------------------------------------- preprocessor
_TOKEN = re.compile(r"\s*(\|\||&&|!|\(|\)|[A-Za-z_][A-Za-z0-9_]*)")


def _eval(expr: str, symbols: Set[str]) -> bool:
    toks = _TOKEN.findall(expr)
    pos = 0

    def peek():
        return toks[pos] if pos < len(toks) else None

    def take():
        nonlocal pos
        pos += 1
        return toks[pos - 1]

    def primary():
        t = take()
        if t == "!":
            return not primary()
        if t == "(":
            v = orr()
            take()
            return v
        return t in symbols

    def andd():
        v = primary()
        while peek() == "&&":
            take()
            v = primary() and v
        return v

    def orr():
        v = andd()
        while peek() == "||":
            take()
            v = andd() or v
        return v

    return orr()


def preprocess_text(text: str, symbols: Set[str]) -> str:
    out: List[str] = []
    stack: List[Tuple[bool, bool, bool]] = []   # (parent active, branch taken, current active)
    active = True
    for line in text.split("\n"):
        s = line.strip()
        if s.startswith("//#if "):
            cond = active and _eval(s[6:], symbols)
            stack.append((active, cond, cond))
            active = cond
        elif s.startswith("//#elif "):
            parent, taken, _ = stack.pop()
            cond = parent and not taken and _eval(s[8:], symbols)
            stack.append((parent, taken or cond, cond))
            active = cond
        elif s == "//#else":
            parent, taken, _ = stack.pop()
            cond = parent and not taken
            stack.append((parent, True, cond))
            active = cond
        elif s == "//#endif":
            parent, _, _ = stack.pop()
            active = parent
        elif active:
            out.append(line)
    if stack:
        raise ValueError("unterminated //#if")
    return "\n".join(out)


def preprocess(src: Path, symbols: Set[str], dest: Path) -> int:
    n = 0
    if dest.exists():
        for old in dest.rglob("*.java"):
            old.unlink()
    for f in sorted(src.rglob("*.java")):
        text = preprocess_text(f.read_text(encoding="utf-8"), symbols)
        if text.strip():
            p = dest / f.relative_to(src)
            p.parent.mkdir(parents=True, exist_ok=True)
            p.write_text(text, encoding="utf-8", newline="\n")
            n += 1
    return n


def verify(builds: List[str], merged: Path, scratch: Path, symbols_fn=None, merge_config: bool = False) -> Dict[str, str]:
    """preprocess(merged, device) must equal the named source of each build."""
    result = {}
    for b in builds:
        dest = scratch / device_key(b)
        preprocess(merged, symbols_fn(device_key(b)) if symbols_fn else {"DEV_" + device_key(b)}, dest)
        src = paths.WORK / "named" / b / "src"
        keep = (lambda n: True) if merge_config else (lambda n: n != "DeviceConfig.java" and not n.endswith("Layout.java"))
        want = {f.relative_to(src).as_posix(): f.read_text(encoding="utf-8") for f in src.rglob("*.java") if keep(f.name)}
        got = {f.relative_to(dest).as_posix(): f.read_text(encoding="utf-8") for f in dest.rglob("*.java") if keep(f.name)}
        diff = [k for k in set(want) | set(got) if want.get(k) != got.get(k)]
        result[b] = "identical (%d files)" % len(want) if not diff else "DIFFERENT: %s" % sorted(diff)[:5]
    return result
