"""Phase 1: automated inventory of every build in orig/."""
from __future__ import annotations

import csv
import hashlib
import re
import struct
import zipfile
from dataclasses import dataclass, field
from typing import Dict, List, Optional, Set, Tuple

from . import classfile, paths

TIER_LITE, TIER_MID, TIER_HIGH = "lite", "mid", "high"


@dataclass
class Build:
    name: str
    jar_size: int = 0
    jad_present: bool = False
    jad_jar_size: Optional[int] = None
    manifest: Dict[str, str] = field(default_factory=dict)
    jad: Dict[str, str] = field(default_factory=dict)
    build_date: str = ""
    classes: Dict[str, classfile.ClassInfo] = field(default_factory=dict)
    resources: Dict[str, Tuple[int, str]] = field(default_factory=dict)  # name -> (size, sha1)
    max_png: Tuple[int, int] = (0, 0)
    icon: Tuple[int, int] = (0, 0)
    strings: Set[str] = field(default_factory=set)
    libs: Set[str] = field(default_factory=set)
    touch: bool = False
    tier: str = ""
    family: str = ""
    nearest: str = ""
    nearest_sim: float = 0.0

    # -- derived numbers -------------------------------------------------
    @property
    def n_classes(self) -> int:
        return len(self.classes)

    @property
    def n_methods(self) -> int:
        return sum(len(c.methods) for c in self.classes.values())

    @property
    def n_fields(self) -> int:
        return sum(len(c.fields) for c in self.classes.values())

    @property
    def code_bytes(self) -> int:
        return sum(c.size for c in self.classes.values())

    @property
    def biggest_class(self) -> int:
        return max((c.size for c in self.classes.values()), default=0)

    @property
    def version(self) -> str:
        return self.manifest.get("MIDlet-Version", "")


def parse_manifest(text: str) -> Dict[str, str]:
    """Parse MANIFEST.MF / JAD text (handles continuation lines)."""
    out: Dict[str, str] = {}
    key = None
    for raw in text.replace("\r\n", "\n").replace("\r", "\n").split("\n"):
        if raw.startswith(" ") and key:
            out[key] += raw[1:]
        elif ":" in raw:
            key, _, val = raw.partition(":")
            key = key.strip()
            out[key] = val.strip()
        else:
            key = None
    return out


def _png_sizes(data: bytes):
    i = 0
    while True:
        i = data.find(b"IHDR", i)
        if i < 0:
            return
        if i >= 4 and data[i - 4:i] == b"\x00\x00\x00\x0d":
            w, h = struct.unpack(">II", data[i + 4:i + 12])
            if 0 < w < 5000 and 0 < h < 5000:
                yield w, h
        i += 4


def family_of(name: str) -> str:
    n = name.lower()
    if n.startswith("sonicandsegaall-starsracing_s40") or "_s60" in n:
        return "Nokia"
    for key, fam in (("sonyericsson", "SonyEricsson"), ("sony_ericsson", "SonyEricsson"),
                     ("_lg_", "LG"), ("_1m_lg", "LG"), ("motorola", "Motorola"),
                     ("samsung", "Samsung")):
        if key in n:
            return fam
    return "?"


def load_build(name: str) -> Build:
    b = Build(name=name)
    jp = paths.jar_path(name)
    b.jar_size = jp.stat().st_size
    jad = paths.jad_path(name)
    if jad.exists():
        b.jad_present = True
        b.jad = parse_manifest(jad.read_text(encoding="utf-8", errors="replace"))
        try:
            b.jad_jar_size = int(b.jad.get("MIDlet-Jar-Size", ""))
        except ValueError:
            b.jad_jar_size = None
    with zipfile.ZipFile(jp) as z:
        for info in z.infolist():
            if info.is_dir():
                continue
            data = z.read(info.filename)
            if info.filename == "META-INF/MANIFEST.MF":
                b.manifest = parse_manifest(data.decode("utf-8", errors="replace"))
            elif info.filename.endswith(".class"):
                ci = classfile.parse(data)
                b.classes[ci.name] = ci
                b.strings |= ci.strings
                if ci.name == "GloftSORA":
                    d = info.date_time
                    b.build_date = "%04d-%02d-%02d" % d[:3]
            else:
                b.resources[info.filename] = (len(data), hashlib.sha1(data).hexdigest())
                for w, h in _png_sizes(data):
                    if info.filename == "icon.png":
                        b.icon = (w, h)
                    elif w * h > b.max_png[0] * b.max_png[1]:
                        b.max_png = (w, h)
    for ci in b.classes.values():
        for ref in ci.class_refs:
            if ref.startswith("com/") or ref.startswith("javax/microedition/"):
                b.libs.add("/".join(ref.split("/")[:3]) if ref.startswith("javax") else
                           "/".join(ref.split("/")[:3]))
    b.touch = any(m.name == "pointerPressed" for c in b.classes.values() for m in c.methods)
    b.family = family_of(name)
    n = b.n_classes
    b.tier = TIER_LITE if n <= 6 else TIER_MID if n <= 12 else TIER_HIGH
    return b


def load_all() -> Dict[str, Build]:
    builds = {n: load_build(n) for n in paths.list_builds()}
    names = list(builds)
    for a in names:
        best = (0.0, "")
        for c in names:
            if a == c:
                continue
            u = len(builds[a].strings | builds[c].strings) or 1
            j = len(builds[a].strings & builds[c].strings) / u
            if j > best[0]:
                best = (j, c)
        builds[a].nearest_sim, builds[a].nearest = best
    return builds


def screen_hint(b: Build) -> str:
    s = b.manifest.get("SEMC-Screen-Size")
    return s.replace(",", "x") if s else ""


COLUMNS = ["build", "family", "tier", "version", "build_date", "jar_bytes", "jad", "jad_size_ok",
           "cldc", "created_by", "semc_screen", "classes", "methods", "fields", "class_bytes",
           "biggest_class", "touch", "libs", "max_png", "icon", "resources",
           "unique_res_hashes", "nearest", "nearest_similarity"]


def row(b: Build) -> List:
    ok = "" if not b.jad_present else ("yes" if b.jad_jar_size == b.jar_size else "no")
    return [b.name, b.family, b.tier, b.version, b.build_date, b.jar_size,
            "yes" if b.jad_present else "no", ok,
            b.manifest.get("MicroEdition-Configuration", ""), b.manifest.get("Created-By", ""),
            screen_hint(b), b.n_classes, b.n_methods, b.n_fields, b.code_bytes, b.biggest_class,
            "yes" if b.touch else "no", " ".join(sorted(b.libs)),
            "%dx%d" % b.max_png, "%dx%d" % b.icon, len(b.resources),
            len({h for _, h in b.resources.values()}), b.nearest, "%.2f" % b.nearest_sim]


def write_reports(builds: Dict[str, Build]) -> None:
    paths.DOCS.mkdir(parents=True, exist_ok=True)
    rows = [row(builds[n]) for n in sorted(builds, key=lambda n: (builds[n].tier, builds[n].family, n))]
    with open(paths.DOCS / "variants.csv", "w", newline="", encoding="utf-8") as f:
        w = csv.writer(f)
        w.writerow(COLUMNS)
        w.writerows(rows)

    short = ["build", "family", "tier", "version", "jar_bytes", "classes", "methods", "touch",
             "semc_screen", "max_png", "cldc"]
    idx = [COLUMNS.index(c) for c in short]
    lines = ["# Build variants", "",
             "Generated by `python ssasr.py inventory`. Do not edit by hand.", "",
             "Tier is derived from the class count (lite <= 6, mid <= 12, high > 12).",
             "`max_png` is the largest image found in the data files and is only a hint of the target resolution.",
             "", "| " + " | ".join(short) + " |", "|" + "---|" * len(short)]
    for r in rows:
        lines.append("| " + " | ".join(str(r[i]) for i in idx) + " |")
    by_tier: Dict[str, int] = {}
    for b in builds.values():
        by_tier[b.tier] = by_tier.get(b.tier, 0) + 1
    lines += ["", "## Summary", "", "Builds: %d" % len(builds),
              "JADs present: %d" % sum(b.jad_present for b in builds.values()),
              "Tiers: " + ", ".join("%s=%d" % kv for kv in sorted(by_tier.items())),
              "Touch builds: %d" % sum(b.touch for b in builds.values())]
    bad = [b.name for b in builds.values() if b.jad_present and b.jad_jar_size != b.jar_size]
    if bad:
        lines += ["", "JAD `MIDlet-Jar-Size` differs from the real JAR size for:", ""]
        lines += ["- " + n for n in bad]
    (paths.DOCS / "variants.md").write_text("\n".join(lines) + "\n", encoding="utf-8")

    # resource hash table: which builds share which files (no asset data stored)
    with open(paths.DOCS / "resources.csv", "w", newline="", encoding="utf-8") as f:
        w = csv.writer(f)
        w.writerow(["build", "file", "bytes", "sha1"])
        for n in sorted(builds):
            for fn, (sz, sh) in sorted(builds[n].resources.items()):
                w.writerow([n, fn, sz, sh])


def run() -> None:
    builds = load_all()
    write_reports(builds)
    print("%d builds -> docs/variants.csv, docs/variants.md, docs/resources.csv" % len(builds))
    for t in (TIER_LITE, TIER_MID, TIER_HIGH):
        print("  %-5s %d" % (t, sum(1 for b in builds.values() if b.tier == t)))
