"""Phase 3: compare recompiled classes with the original (uniquely named) ones.

Both sides are disassembled with `javap -c -p -constants`, then each method is
reduced to a list of normalised instructions: constant pool indexes and
branch offsets are dropped, but opcodes and symbolic operands are kept.

Two levels of agreement are reported for every method:
  exact  identical instruction sequence
  shape  identical after ignoring local-variable slot numbers and the
         ldc/ldc_w choice (ProGuard renumbers locals; javac does it differently)
Everything else is a real difference that needs a look.
"""
from __future__ import annotations

import os
import re
import subprocess
import zipfile
from collections import defaultdict
from pathlib import Path
from typing import Dict, List, Tuple

from . import paths, toolchain

Methods = Dict[str, List[str]]


def _javap(classpath: Path, names: List[str]) -> str:
    java = Path(toolchain.find_java())
    javap = java.with_name("javap.exe" if os.name == "nt" else "javap")
    res = subprocess.run([str(javap), "-c", "-p", "-constants", "-cp", str(classpath)] + names,
                         capture_output=True, text=True, errors="replace")
    return res.stdout


_INSTR = re.compile(r"^\s+\d+:\s+(\w+)\s*(.*)$")
_BRANCH = re.compile(r"^(if\w+|goto\w*|jsr\w*|ifnull|ifnonnull)\b")


def _norm_operand(op: str, rest: str) -> str:
    if "//" in rest:
        return op + " " + rest.split("//", 1)[1].strip()
    if _BRANCH.match(op):
        return op
    return (op + " " + rest.strip()).strip()


_LOCAL_OP = re.compile(r"^([ilfda](?:load|store)|ret)(?:_\d)?(?: \d+)?$")
_IINC = re.compile(r"^iinc \d+, ?(-?\d+)$")


def shape(instr: str) -> str:
    m = _LOCAL_OP.match(instr)
    if m:
        return m.group(1)
    m = _IINC.match(instr)
    if m:
        return "iinc " + m.group(1)
    if instr.startswith("ldc_w "):
        return "ldc " + instr[6:]
    if instr.startswith("ldc2_w "):
        return "ldc " + instr[7:]
    return instr


def disassemble(classpath: Path, names: List[str]) -> Dict[str, Methods]:
    out: Dict[str, Methods] = {}
    text = _javap(classpath, names)
    cls = None
    meth = None
    for line in text.splitlines():
        if line and not line[0].isspace() and not line.startswith("}") and "{" in line:
            mm = re.search(r"(?:class|interface) ([\w$.]+)", line)
            if mm:
                cls = mm.group(1)
                out[cls] = {}
                meth = None
                continue
        if cls is None:
            continue
        if line.startswith("  ") and not line.startswith("   ") and line.rstrip().endswith(";"):
            meth = line.strip()[:-1]
            out[cls][meth] = []
            continue
        mi = _INSTR.match(line)
        if mi and meth is not None:
            out[cls][meth].append(_norm_operand(mi.group(1), mi.group(2)))
    return out


def _unjar(jar: Path, dest: Path) -> List[str]:
    dest.mkdir(parents=True, exist_ok=True)
    names = []
    with zipfile.ZipFile(jar) as z:
        for n in z.namelist():
            if n.endswith(".class"):
                (dest / n).write_bytes(z.read(n))
                names.append(n[:-6])
    return sorted(names)


def compare(build: str) -> Tuple[str, Dict[str, int]]:
    work = paths.WORK / "verify" / build
    orig_dir = work / "orig"
    names = _unjar(paths.UNIQ / (build + ".jar"), orig_dir)
    new_dir = paths.WORK / "compiled" / build
    a = disassemble(orig_dir, names)
    b = disassemble(new_dir, names)
    stats: Dict[str, int] = defaultdict(int)
    lines: List[str] = []
    per_class: List[Tuple[str, int, int, int]] = []
    for cname in sorted(a):
        ma, mb = a[cname], b.get(cname)
        if mb is None:
            lines.append("MISSING CLASS %s" % cname)
            stats["missing_class"] += 1
            continue
        exact = like = 0
        for sig, code in ma.items():
            stats["methods"] += 1
            if sig not in mb:
                stats["missing_method"] += 1
                lines.append("MISSING METHOD %s.%s" % (cname, sig))
            elif mb[sig] == code:
                exact += 1
                stats["exact"] += 1
            elif [shape(x) for x in mb[sig]] == [shape(x) for x in code]:
                like += 1
                stats["shape"] += 1
            else:
                stats["different"] += 1
                lines.append("DIFF %s.%s (%d vs %d instr)" % (cname, sig, len(code), len(mb[sig])))
        for sig in mb:
            if sig not in ma:
                stats["extra_method"] += 1
        per_class.append((cname, exact, like, len(ma)))
    s = defaultdict(int, stats)
    head = ["# Verify %s" % build, "",
            "methods=%d exact=%d shape-only=%d different=%d missing=%d extra=%d" % (
                s["methods"], s["exact"], s["shape"], s["different"], s["missing_method"],
                s["extra_method"]), ""]
    head += ["%-14s exact %4d  shape %4d  of %4d" % c for c in per_class]
    report = "\n".join(head + [""] + lines) + "\n"
    (work / "report.txt").write_text(report, encoding="utf-8")
    return report, s
