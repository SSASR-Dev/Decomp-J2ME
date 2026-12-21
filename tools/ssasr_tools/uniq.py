"""Phase 2a: give every obfuscated class/field/method in a build a unique name.

ProGuard reuses names aggressively (several fields called `a`, methods that
differ only by return type, ...). That is legal bytecode but impossible to
express as Java source, so decompilers produce broken output. We generate a
tiny-v1 mapping and apply it with tiny-remapper. The names are *temporary*;
real names come later from Enigma mappings.

Naming scheme (deterministic, so builds can be diffed):
  class      Cls_<orig>   (Ifc_<orig> for interfaces; uppercase letters are
                           escaped as _x so names never differ only by case)
  field      <type tag>_<orig>        e.g. i_a, ai_b, str_c, oe_d
  method     m_<orig>_<k>             k = index of (orig, descriptor) in the build
Only names that look obfuscated are renamed (1-2 letters, optionally followed
by `_`). Library overrides such as run/paint/keyPressed, <init>, <clinit> and
the entry class GloftSORA are left alone.
"""
from __future__ import annotations

import re
import zipfile
from pathlib import Path
from typing import Dict, List, Tuple

from . import classfile, paths, toolchain

KEEP_CLASSES = {"GloftSORA"}
_OBF = re.compile(r"^[A-Za-z]{1,2}_?$")
_PRIM = {"Z": "z", "B": "b", "C": "c", "S": "s", "I": "i", "J": "j", "F": "f", "D": "d"}


def _escape(name: str) -> str:
    return "".join("_" + ch.lower() if ch.isupper() else ch for ch in name)


def _type_tag(desc: str, classes: Dict[str, str]) -> str:
    dims = len(desc) - len(desc.lstrip("["))
    elem = desc[dims:]
    if elem in _PRIM:
        t = _PRIM[elem]
    else:
        cname = elem[1:-1]
        if cname in classes:
            t = "o" + _escape(cname)
        elif cname == "java/lang/String":
            t = "str"
        else:
            simple = cname.rsplit("/", 1)[-1]
            t = simple[0].lower() + simple[1:]
    return "a" * dims + t


def build_mapping(classes: Dict[str, classfile.ClassInfo], global_fields: bool = False) -> Tuple[str, Dict[str, int]]:
    cmap: Dict[str, str] = {}
    for name, ci in sorted(classes.items()):
        if name in KEEP_CLASSES or not _OBF.match(name):
            continue
        cmap[name] = ("Ifc_" if ci.is_interface else "Cls_") + _escape(name)

    # one k per (name, desc) across the build keeps overrides/implementations consistent
    method_keys = sorted({(m.name, m.desc)
                          for ci in classes.values() for m in ci.methods
                          if _OBF.match(m.name)})
    mnew = {key: "m_%s_%d" % (key[0], i + 1) for i, key in enumerate(method_keys)}

    # builds without curated names: a field name must not repeat in another class (Vineflower prints `ai_b` for
    # `OtherClass.ai_b` when a superclass has an `ai_b` too, which silently changes the program)
    seen_in: Dict[str, str] = {}
    lines: List[str] = ["v1\tofficial\tnamed"]
    for old, new in cmap.items():
        lines.append("CLASS\t%s\t%s" % (old, new))
    for cname, ci in sorted(classes.items()):
        used = set()
        for f in sorted(ci.fields, key=lambda f: (f.name, f.desc)):
            if not _OBF.match(f.name):
                used.add(f.name)
        for f in sorted(ci.fields, key=lambda f: (f.name, f.desc)):
            if not _OBF.match(f.name):
                continue
            base = "%s_%s" % (_type_tag(f.desc, cmap), f.name.rstrip("_"))
            new, n = base, 1
            while new in used:
                n += 1
                new = "%s%d" % (base, n)
            if global_fields:
                tag, k = cmap.get(cname, cname).split("_")[-1], 0
                cand = new
                while seen_in.get(cand, cname) != cname or (cand != new and cand in used):
                    k += 1
                    cand = "%s_%s%s" % (new, tag, "" if k == 1 else k)
                new = cand
                seen_in.setdefault(new, cname)
            used.add(new)
            lines.append("FIELD\t%s\t%s\t%s\t%s" % (cname, f.desc, f.name, new))
        for m in ci.methods:
            if _OBF.match(m.name):
                lines.append("METHOD\t%s\t%s\t%s\t%s" % (cname, m.desc, m.name, mnew[(m.name, m.desc)]))
    stats = {"classes": len(cmap), "methods": len(method_keys),
             "fields": sum(1 for ln in lines if ln.startswith("FIELD"))}
    return "\n".join(lines) + "\n", stats


def _lite_tier(build: str) -> bool:
    """Builds without a device profile (mid/lite tiers) get globally unique field names; the profiled builds keep the
    original temporary names because their propagated/curated name files refer to them."""
    from . import devices, unify
    return not (devices.DEVICES / (unify.device_key(build) + ".json")).exists()


def run_build(build: str) -> Dict[str, int]:
    classes: Dict[str, classfile.ClassInfo] = {}
    with zipfile.ZipFile(paths.jar_path(build)) as z:
        for n in z.namelist():
            if n.endswith(".class"):
                ci = classfile.parse(z.read(n))
                classes[ci.name] = ci
    text, stats = build_mapping(classes, global_fields=_lite_tier(build))
    paths.UNIQ.mkdir(parents=True, exist_ok=True)
    mp = paths.UNIQ / (build + ".uniq.tiny")
    mp.write_text(text, encoding="utf-8")
    out = paths.UNIQ / (build + ".jar")
    if out.exists():
        out.unlink()
    res = toolchain.run_jar("tiny-remapper", [paths.jar_path(build), out, mp, "official", "named"])
    if res.returncode != 0 or not out.exists():
        raise RuntimeError("tiny-remapper failed for %s:\n%s" % (build, (res.stderr or res.stdout)[-2000:]))
    _strip_inner_classes(out)
    return stats


def _strip_inner_classes(jar: Path) -> None:
    """Drop InnerClasses/EnclosingMethod attributes (see classfile.strip_class_attributes)."""
    tmp = jar.with_suffix(".tmp")
    with zipfile.ZipFile(jar) as zin, zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as zout:
        for info in zin.infolist():
            data = zin.read(info.filename)
            if info.filename.endswith(".class"):
                data = classfile.strip_class_attributes(data)
            zout.writestr(info, data)
    tmp.replace(jar)
