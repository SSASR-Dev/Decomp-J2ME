"""Phase 3: mechanical repairs of decompiler output so it compiles again.

Each fixup is a small, documented text transformation for a *known* decompiler
or obfuscator artefact. Every application is logged to
work/baseline/<build>/fixups.log so nothing is changed silently.
"""
from __future__ import annotations

import re
import shutil
from pathlib import Path
from typing import Callable, Dict, List, Tuple

from . import paths

Log = List[str]


def _match_brace(text: str, open_idx: int) -> int:
    """Index of the `}` matching the `{` at open_idx (ignores strings and chars)."""
    depth = 0
    i = open_idx
    while i < len(text):
        c = text[i]
        if c in "\"'":
            q = c
            i += 1
            while text[i] != q:
                i += 2 if text[i] == "\\" else 1
        elif c == "{":
            depth += 1
        elif c == "}":
            depth -= 1
            if depth == 0:
                return i
        i += 1
    raise ValueError("unbalanced braces")


def _split_statements(body: str) -> List[str]:
    out, depth, cur = [], 0, []
    for c in body:
        if c in "{(":
            depth += 1
        elif c in "})":
            depth -= 1
        if c == ";" and depth == 0:
            out.append("".join(cur).strip())
            cur = []
        else:
            cur.append(c)
    if "".join(cur).strip():
        out.append("".join(cur).strip())
    return out


_DEAD_STORE = re.compile(r"^(?:[\w.]+(?:\[\])*\s+)?var\d+\s*=", re.S)


def drop_dead_interface_clinit(name: str, text: str, log: Log) -> str:
    """Interfaces cannot have `static {}` blocks in Java source.

    ProGuard removes unused interface constants but leaves the code that
    computed them: array literals stored into throw-away locals. Those blocks
    do nothing, so we delete them (only when every statement is such a dead
    store; anything else is left for manual work and reported).
    """
    if not re.match(r"^\s*(?:public\s+)?interface\s", text):
        return text
    m = re.search(r"^( {4})static \{\n", text, re.M)
    if not m:
        return text
    open_idx = text.index("{", m.start())
    close_idx = _match_brace(text, open_idx)
    body = text[open_idx + 1:close_idx]
    stmts = _split_statements(body)
    if not all(_DEAD_STORE.match(s) for s in stmts):
        log.append("%s: interface static block NOT removed (has live statements)" % name)
        return text
    calls = sorted(set(re.findall(r"\b(?:Cls|Ifc)_\w+\.m_\w+", body)))
    log.append("%s: removed dead interface static block (%d statements)%s" % (
        name, len(stmts), "; it called " + ", ".join(calls) + " (assumed pure)" if calls else ""))
    end = close_idx + 1
    if text[end:end + 1] == "\n":
        end += 1
    start = m.start()
    if text[start - 1:start] == "\n" and text[start - 2:start - 1] == "\n":
        start -= 1  # also drop the blank line before the block
    return text[:start] + text[end:]


_BARE_IDENT = re.compile(r"^[ \t]*[A-Za-z_]\w*;[ \t]*\n", re.M)


def drop_bare_identifier_statements(name: str, text: str, log: Log) -> str:
    """`var0;` is Vineflower's rendering of a value that was loaded and popped
    (here the result of a no-op `.intValue()` null-check idiom). It has no
    effect and is not valid Java, so remove it."""
    def repl(m):
        stmt = m.group(0).strip()
        if stmt[:-1] in ("break", "continue", "return"):
            return m.group(0)
        log.append("%s: removed no-op statement `%s`" % (name, stmt))
        return ""
    return _BARE_IDENT.sub(repl, text)


_UNINIT_FIELD = re.compile(r"^(\s+)(int|short|byte|long|boolean|char) (\w+);\s*$")


def split_chained_interface_constants(name: str, text: str, log: Log) -> str:
    """Interface constants computed from each other come out of the decompiler as
    `int c; int b; int d = (b = (c = 5 + 1) + 2) + 3;`, which is not valid Java.
    Split them into one initialiser per constant (innermost assignment first):
    `int c = 5 + 1; int b = c + 2; int d = b + 3;`."""
    if not re.match(r"^\s*(?:public\s+)?interface\s", text):
        return text
    # the decompiler wraps long constants over several lines: join each wrapped statement into one line first
    joined: List[str] = []
    buf = ""
    for ln in text.split("\n"):
        if buf:
            buf += " " + ln.strip()
        elif re.match(r"^\s+(?:int|short|byte|long|boolean|char) \w+ = .*[^;{}]\s*$", ln):
            buf = ln.rstrip()
        else:
            joined.append(ln)
            continue
        if buf.rstrip().endswith(";"):
            joined.append(re.sub(r"\s+\)", ")", re.sub(r"\(\s+", "(", buf)))
            buf = ""
    if buf:
        joined.append(buf)
    lines = joined
    decl = {}
    for i, ln in enumerate(lines):
        m = _UNINIT_FIELD.match(ln)
        if m:
            decl[m.group(3)] = i
    if not decl:
        return text
    changed = 0
    for _ in range(200):
        progress = False
        for i, ln in enumerate(lines):
            if _UNINIT_FIELD.match(ln) or "=" not in ln:
                continue
            for m in re.finditer(r"\((\w+) = ", ln):
                var = m.group(1)
                if var not in decl or _UNINIT_FIELD.match(lines[decl[var]]) is None:
                    continue
                depth, j = 1, m.end()
                while j < len(ln) and depth:
                    depth += {"(": 1, ")": -1}.get(ln[j], 0)
                    j += 1
                expr = ln[m.end():j - 1]
                if re.search(r"\((\w+) = ", expr) and any(
                        v in decl and _UNINIT_FIELD.match(lines[decl[v]]) for v in re.findall(r"\((\w+) = ", expr)):
                    continue  # an inner chained assignment must be split first
                d = decl[var]
                dm = _UNINIT_FIELD.match(lines[d])
                lines[d] = "%s%s %s = %s;" % (dm.group(1), dm.group(2), var, expr)
                lines[i] = ln[:m.start()] + var + ln[j:]
                changed += 1
                progress = True
                break
            if progress:
                break
        if not progress:
            break
    if changed:
        log.append("%s: split %d chained interface constant assignments" % (name, changed))
    return "\n".join(lines)


_VAR = re.compile(r"\bvar(\d+)\b")


_LITERALS = re.compile(r'"(?:[^"\\]|\\.)*"|\'(?:[^\'\\]|\\.)*\'')


def _member_end(lines: List[str], start: int) -> int:
    """Index of the last line of the class member that starts at `start` (bracket balance, literals ignored)."""
    depth = 0
    for k in range(start, len(lines)):
        t = _LITERALS.sub("", lines[k])
        depth += t.count("(") + t.count("{") - t.count(")") - t.count("}")
        if depth <= 0 and (t.rstrip().endswith(";") or t.rstrip().endswith("}")):
            return k
    return len(lines) - 1


def canonicalize_local_names(name: str, text: str, log: Log) -> str:
    """Decompiled locals are named after their JVM slot (var17), which differs between builds even for identical code.
    Renumber them per class member in order of first appearance (var0, var1, ...) so equal code gives equal text."""
    lines = text.split("\n")
    out: List[str] = []
    i = 0
    while i < len(lines):
        ln = lines[i]
        if re.match(r"^    [^\s}/*@]", ln):
            j = _member_end(lines, i)
            region = lines[i:j + 1]
            mapping: Dict[str, str] = {}
            for r in region:
                for m in _VAR.finditer(r):
                    mapping.setdefault(m.group(1), str(len(mapping)))
            out += [_VAR.sub(lambda m: "var" + mapping[m.group(1)], r) for r in region]
            i = j + 1
        else:
            out.append(ln)
            i += 1
    return "\n".join(out)


_THIS_SELF_EXPR = re.compile(r"\(this = this\)")
_THIS_SELF = re.compile(r"^[ \t]*this = this;[ \t]*\n", re.M)


def drop_this_self_assignment(name: str, text: str, log: Log) -> str:
    """`this = this;` is the decompiler's rendering of a register-0 copy: no effect, and not valid Java."""
    def repl(m):
        log.append("%s: removed `this = this;`" % name)
        return ""
    return _THIS_SELF_EXPR.sub("this", _THIS_SELF.sub(repl, text))


_RGB_PATH = re.compile(
    r"(?P<i>[ \t]+)if \(!(?P<j>GameEngine\.\w+) \|\| \((?P<m>GameEngine\.\w+) & 3552\) == 0\) \{\n"
    r"[ \t]+return;\n[ \t]+\}\n\n"
    r"[ \t]+if \(\((?P<px>var\d+) = GameEngine\.(?P<e>\w+)\((?P<a>[^\n]*)\)\) != null\) \{\n"
    r"(?P<body>(?:[ \t]+[^\n]*\n)*?)"
    r"[ \t]+(?:byte|int) (?P<z>var\d+) = 0;\n"
    r"(?P<body2>(?:[ \t]+[^\n]*\n)*?)"
    r"[ \t]+GameEngine\.(?P<d>\w+)\((?P<da>[^\n]*?), (?P=z)\);\n"
    r"[ \t]+return;\n[ \t]+\}\n\n[ \t]+return;\n")


def fix_rgb_draw_path(name: str, text: str, log: Log) -> str:
    """Vineflower turns `if (effects) {px = effect(px); ...} draw(px); return;` into `if (!effects) return; ...`: the
    plain RGB draw path vanishes (visible as missing alpha-fade banners). Restore the original structure."""
    def repl(m):
        flags = m.group("a").split(", ")[6]
        i = m.group("i")
        body = m.group("body") + m.group("body2")
        body = "".join(i + "    " + ln.strip() + "\n" for ln in body.split("\n") if ln.strip())
        log.append("%s: restored the RGB frame draw path" % name)
        return (
            "%sif (%s && (%s & 3552) != 0) {\n%s    if ((%s = GameEngine.%s(%s)) == null) {\n%s        return;\n%s    }\n\n%s%s    %s = 0;\n%s}\n\n"
            "%sGameEngine.%s(%s, %s);\n%sreturn;\n"
            % (i, m.group("j"), m.group("m"), i, m.group("px"), m.group("e"), m.group("a"), i, i, body, i, flags, i,
               i, m.group("d"), m.group("da"), flags, i))
    return _RGB_PATH.sub(repl, text)


FIXUPS: List[Callable[[str, str, Log], str]] = [
    fix_rgb_draw_path,
    drop_this_self_assignment,
    drop_dead_interface_clinit,
    split_chained_interface_constants,
    drop_bare_identifier_statements,
    canonicalize_local_names,
]


def build_baseline(build: str, autofix_errors: bool = True) -> Tuple[Path, Log]:
    """Copy the Vineflower output to work/baseline/<build> and apply all fixups."""
    src = paths.DECOMP / build / "vineflower"
    if not src.exists():
        raise RuntimeError("no vineflower output for %s (run decompile first)" % build)
    dst = paths.WORK / "baseline" / build
    if dst.exists():
        shutil.rmtree(dst)
    shutil.copytree(src, dst)
    log: Log = []
    for f in sorted(dst.rglob("*.java")):
        text = f.read_text(encoding="utf-8")
        orig = text
        for fx in FIXUPS:
            text = fx(f.name, text, log)
        if text != orig:
            f.write_text(text, encoding="utf-8", newline="\n")
    if autofix_errors:
        from . import autofix
        more, remaining = autofix.run(dst, build)
        log += more
        log.append("compile: %d errors remaining after fixups" % remaining)
    (dst / "fixups.log").write_text("\n".join(log) + "\n", encoding="utf-8")
    return dst, log
