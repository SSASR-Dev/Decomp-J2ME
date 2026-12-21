"""Phase 4: apply human-chosen names to a build.

Names live in plain text files, one or more per build, under
mappings/<build-key>/*.names (committed). Line format (fields separated by
whitespace, optional ` | comment` at the end, `#` starts a comment line):

    C <tempClass> <NewClassName>                 | what the class is
    F <tempClass> <tempField> <newFieldName>     | what the field holds
    M <tempClass> <tempMethod> <newMethodName>   | what the method does

Temp names are the ones produced by `ssasr.py uniq` (Cls_i, i_a, m_g_575 ...).
Methods are keyed by owner + temp name; the descriptor is looked up, so every
overload keeps its own entry. A method named in a superclass is renamed in
its overrides automatically.

Pipeline (`ssasr.py name <build>`):
    work/compiled/<build> --tiny-remapper--> work/named/<build>.jar
      --Vineflower--> work/named/<build>/src  --fixups--> compile check
"""
from __future__ import annotations

import keyword
import re
import shutil
import zipfile
from pathlib import Path
from typing import Dict, List, Optional, Tuple

from . import classfile, compile as comp, fixups, paths, toolchain

MAPPINGS = paths.ROOT / "mappings"
_IDENT = re.compile(r"^[A-Za-z_][A-Za-z0-9_]*$")
JAVA_RESERVED = set(keyword.kwlist) | {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
    "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
    "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
    "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
    "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
    "volatile", "while", "true", "false", "null"}


def names_dir(build: str) -> Path:
    return MAPPINGS / build


def parse_names(build: str, only: Optional[List[str]] = None) -> Tuple[Dict[str, str], Dict[Tuple[str, str], str], Dict[Tuple[str, str], str]]:
    classes: Dict[str, str] = {}
    fields: Dict[Tuple[str, str], str] = {}
    methods: Dict[Tuple[str, str], str] = {}
    d = names_dir(build)
    if not d.exists():
        raise SystemExit("error: no names in %s" % d)
    for f in sorted(d.glob("*.names")):
        if only and f.name not in only:
            continue
        for no, raw in enumerate(f.read_text(encoding="utf-8").splitlines(), 1):
            line = raw.split("|", 1)[0].strip()
            if not line or line.startswith("#"):
                continue
            parts = line.split()
            where = "%s:%d" % (f.name, no)
            kind = parts[0]
            if kind == "C" and len(parts) == 3:
                classes[parts[1]] = parts[2]
            elif kind == "F" and len(parts) == 4:
                fields[(parts[1], parts[2])] = parts[3]
            elif kind == "M" and len(parts) == 4:
                methods[(parts[1], parts[2])] = parts[3]
            else:
                raise SystemExit("error: bad line %s: %s" % (where, raw))
            if not _IDENT.match(parts[-1]) or parts[-1] in JAVA_RESERVED:
                raise SystemExit("error: invalid Java name at %s: %s" % (where, parts[-1]))
    return classes, fields, methods


def build_tiny(build: str, class_dir: Path, only: Optional[List[str]] = None) -> Tuple[str, List[str]]:
    classes, fields, methods = parse_names(build, only)
    infos: Dict[str, classfile.ClassInfo] = {}
    for f in class_dir.rglob("*.class"):
        ci = classfile.parse(f.read_bytes())
        infos[ci.name] = ci
    problems: List[str] = []
    lines = ["v1\tofficial\tnamed"]
    final_class = {c: classes.get(c, c) for c in infos}
    if len(set(final_class.values())) != len(final_class):
        dup = [n for n in set(final_class.values()) if list(final_class.values()).count(n) > 1]
        problems.append("duplicate class names: %s" % ", ".join(sorted(dup)))
    for c, n in classes.items():
        if c not in infos:
            problems.append("unknown class %s" % c)
        else:
            lines.append("CLASS\t%s\t%s" % (c, n))
    used_f: Dict[str, set] = {c: set() for c in infos}
    for (c, fn), new in fields.items():
        ci = infos.get(c)
        if not ci:
            problems.append("field %s.%s: unknown class" % (c, fn))
            continue
        hit = [f for f in ci.fields if f.name == fn]
        if not hit:
            problems.append("unknown field %s.%s" % (c, fn))
            continue
        lines.append("FIELD\t%s\t%s\t%s\t%s" % (c, hit[0].desc, fn, new))
        used_f[c].add(new)
    for (c, mn), new in methods.items():
        ci = infos.get(c)
        if not ci:
            problems.append("method %s.%s: unknown class" % (c, mn))
            continue
        hit = [m for m in ci.methods if m.name == mn]
        if not hit:
            problems.append("unknown method %s.%s" % (c, mn))
            continue
        for m in hit:
            lines.append("METHOD\t%s\t%s\t%s\t%s" % (c, m.desc, mn, new))
    # a renamed field must not collide with another field of the same class
    for c, ci in infos.items():
        names = [fields.get((c, f.name), f.name) for f in ci.fields]
        for n in set(names):
            if names.count(n) > 1:
                problems.append("class %s: duplicate field name %s" % (c, n))
    return "\n".join(lines) + "\n", problems


def _zip_dir(src: Path, jar: Path) -> None:
    jar.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(jar, "w", zipfile.ZIP_DEFLATED) as z:
        for f in sorted(src.rglob("*.class")):
            z.write(f, f.relative_to(src).as_posix())


def class_dir(build: str) -> Tuple[Path, bool]:
    """Classes to rename: our recompiled ones if the build compiles, else the renamed original bytecode."""
    compiled = paths.WORK / "compiled" / build
    if compiled.exists() and any(compiled.rglob("*.class")):
        return compiled, True
    d = paths.WORK / "named" / (build + ".orig")
    if d.exists():
        shutil.rmtree(d)
    d.mkdir(parents=True)
    with zipfile.ZipFile(paths.UNIQ / (build + ".jar")) as z:
        for n in z.namelist():
            if n.endswith(".class"):
                (d / n).write_bytes(z.read(n))
    return d, False


def apply_edits(build: str, src: Path) -> List[str]:
    """Hand edits that fix decompiler artefacts the mechanical repairs cannot: patches/edits/<device key>.json,
    a list of {"file", "old", "new"} exact replacements applied to the named source."""
    import json
    from . import unify
    log: List[str] = []
    for name, silent in ((unify.device_key(build), False), ("_common", True)):
        f = paths.ROOT / "patches" / "edits" / (name + ".json")
        if not f.exists():
            continue
        for ed in json.loads(f.read_text(encoding="utf-8")):
            p = src / ed["file"]
            if not p.exists():
                continue
            text = p.read_text(encoding="utf-8")
            n = text.count(ed["old"])
            if n == 0:
                if not silent:
                    log.append("edit not applied (text not found): %s: %s" % (ed["file"], ed["old"][:60]))
                continue
            p.write_text(text.replace(ed["old"], ed["new"]), encoding="utf-8", newline="\n")
            log.append("edit applied x%d: %s: %s" % (n, ed["file"], ed.get("why", ed["old"][:50])))
    return log


def apply(build: str) -> Tuple[Path, List[str]]:
    compiled, is_compiled = class_dir(build)
    text, problems = build_tiny(build, compiled)
    if problems:
        raise SystemExit("names have problems:\n  " + "\n  ".join(problems[:40]))
    base = paths.WORK / "named"
    base.mkdir(parents=True, exist_ok=True)
    mp = base / (build + ".tiny")
    mp.write_text(text, encoding="utf-8")
    src_jar = base / (build + ".in.jar")
    out_jar = base / (build + ".jar")
    _zip_dir(compiled, src_jar)
    if out_jar.exists():
        out_jar.unlink()
    res = toolchain.run_jar("tiny-remapper", [src_jar, out_jar, mp, "official", "named"])
    if res.returncode != 0 or not out_jar.exists():
        raise SystemExit("tiny-remapper failed:\n" + (res.stderr or res.stdout)[-2000:])
    cls_dir = base / (build + ".classes")
    if cls_dir.exists():
        shutil.rmtree(cls_dir)
    cls_dir.mkdir()
    with zipfile.ZipFile(out_jar) as z:
        z.extractall(cls_dir)
    src = base / build / "src"
    if src.exists():
        shutil.rmtree(src)
    src.mkdir(parents=True)
    res = toolchain.run_jar("vineflower", ["-dgs=1", "-mpm=120", "-ind=    ", cls_dir, src])
    log: List[str] = []
    for f in sorted(src.rglob("*.java")):
        text0 = f.read_text(encoding="utf-8")
        t = text0
        for fx in fixups.FIXUPS:
            t = fx(f.name, t, log)
        if t != text0:
            f.write_text(t, encoding="utf-8", newline="\n")
    from . import autofix
    log.append("widened %d byte/short locals to int" % autofix.widen_narrow_locals(src))
    more, remaining = autofix.run(src, build + ".named")
    log += more
    edits = apply_edits(build, src)
    log += edits
    if any(x.startswith("edit applied") for x in edits):
        more, remaining = autofix.run(src, build + ".named")
        log += more
    code, out = compile_named(build, src)
    if not code:
        log.append("simplified %d wrapped int registers" % autofix.simplify_wraps(src, build + ".named"))
        code, out = compile_named(build, src)
    remaining = len(autofix.parse_errors(out)) if code else 0
    log.append("compile: %d errors remaining after autofix and edits" % remaining)
    (src.parent / "fixups.log").write_text("\n".join(log) + "\n", encoding="utf-8")
    return src, log


def compile_named(build: str, src: Path):
    return comp.javac(sorted(src.rglob("*.java")), paths.WORK / "named" / build / "classes")


def check(build: str, only: Optional[List[str]] = None) -> List[str]:
    """Read-only validation of the names files against the compiled classes (or renamed original bytecode)."""
    compiled, _ = class_dir(build)
    _, problems = build_tiny(build, compiled, only)
    return problems
