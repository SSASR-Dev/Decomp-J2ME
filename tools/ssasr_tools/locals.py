"""Give the decompiler's `var0`, `var1` ... locals and parameters readable names (source-level, behaviour-neutral).

A local's scope is found from the brace structure; every candidate name is checked against all identifiers in the file so a
local can never shadow a field or another local. Names come from (in order): the initialiser (`new StringBuffer()`,
`getWidth()`, `this.speed`), the type (`Graphics g`, `Image image`) and the loop nesting (`i`, `j`, `k`). Anything else
keeps its `varN` name. Compilation after the pass is the correctness check.
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import Dict, List, Optional, Set, Tuple

KEYWORDS = set("""abstract assert boolean break byte case catch char class const continue default do double else enum extends
final finally float for goto if implements import instanceof int interface long native new package private protected public
return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null""".split())

TYPE_NAMES = {
    "Graphics": "g", "Image": "image", "String": "text", "StringBuffer": "buffer", "InputStream": "in",
    "DataInputStream": "in", "ByteArrayInputStream": "in", "OutputStream": "out", "ByteArrayOutputStream": "out",
    "DataOutputStream": "out", "Vector": "list", "Hashtable": "table", "Random": "random", "RecordStore": "store",
    "AnimatedSprite": "sprite", "RaceEntity": "racer", "Player": "player", "Font": "font", "Object": "obj",
    "Exception": "e", "Throwable": "t", "Canvas": "canvas", "Display": "display", "Command": "command",
    "Thread": "thread", "Runnable": "task", "VolumeControl": "volume",
}
ARRAY_NAMES = {"int": "ints", "byte": "bytes", "short": "shorts", "char": "chars", "boolean": "flags", "long": "longs",
               "String": "strings", "Image": "images", "AnimatedSprite": "sprites"}
LOOP_NAMES = ["i", "j", "k", "m", "n"]

_DECL = re.compile(r"(?:^|[;{}(]\s*|\n\s*)(?:final\s+)?((?:[A-Za-z_]\w*)(?:\[\])*)\s+(var\d+)\b")
_ID = re.compile(r"[A-Za-z_$][\w$]*")


def _mask(text: str) -> str:
    """Same-length copy of `text` with comments and string/char literals blanked, so brace and name scans are safe."""
    out = []
    i, n = 0, len(text)
    while i < n:
        c = text[i]
        if text.startswith("//", i):
            j = text.find("\n", i)
            j = n if j < 0 else j
            out.append(" " * (j - i)); i = j
        elif text.startswith("/*", i):
            j = text.find("*/", i + 2)
            j = n if j < 0 else j + 2
            out.append(re.sub(r"[^\n]", " ", text[i:j])); i = j
        elif c in "\"'":
            j = i + 1
            while j < n and text[j] != c:
                j += 2 if text[j] == "\\" else 1
            out.append(c + " " * (j - i - 1) + c); i = j + 1
        else:
            out.append(c); i += 1
    return "".join(out)[:n]


def _match_brace(m: str, open_pos: int) -> int:
    depth = 0
    for i in range(open_pos, len(m)):
        if m[i] == "{":
            depth += 1
        elif m[i] == "}":
            depth -= 1
            if depth == 0:
                return i
    return len(m) - 1


def _enclosing_block_end(m: str, pos: int) -> int:
    depth = 0
    for i in range(pos, len(m)):
        if m[i] == "{":
            depth += 1
        elif m[i] == "}":
            if depth == 0:
                return i
            depth -= 1
    return len(m) - 1


def _camel(s: str) -> str:
    s = re.sub(r"^(get|is|has|count|read|create|new|make|find|compute|calc|calculate)(?=[A-Z])", "", s)
    s = re.sub(r"\d+$", "", s)
    return (s[:1].lower() + s[1:]) if s else s


def _from_init(typ: str, rhs: str, fields: Set[str]) -> Optional[str]:
    rhs = rhs.strip()
    m = re.match(r"new\s+(\w+)\s*\(", rhs)
    if m and m.group(1) in TYPE_NAMES:
        return TYPE_NAMES[m.group(1)]
    if re.match(r"new\s+\w+\s*\[", rhs):
        return None
    m = re.match(r"(?:\([\w\[\]]+\))?(?:[\w.]+\.)?([a-z]\w*)\(", rhs)       # a call: take getters only
    if m and re.match(r"(get|is|has|count)[A-Z]", m.group(1)):
        n = _camel(m.group(1))
        return n or None
    m = re.fullmatch(r"(?:this\.|[A-Za-z]\w*\.)*([A-Za-z]\w*)", rhs)         # a plain field/constant read
    if m and not rhs[0].isdigit():
        n = m.group(1)
        if re.match(r"^(u|k)_[a-z]+_\w+$", n) or n in ("null", "true", "false") or n.startswith("var"):
            return None
        if n.isupper():
            return None
        return n
    return None


def rename_text(text: str) -> Tuple[str, int]:
    m = _mask(text)
    all_ids: Set[str] = {mm.group(0) for mm in _ID.finditer(m) if not m[:mm.start()].rstrip().endswith(".")}
    decls: List[Tuple[int, int, str, str, str]] = []                 # (start, end, var, type, init)
    # method headers: parameters
    for hm in re.finditer(r"\n    [^\n=;{}]*\(([^()]*)\)[^;{}\n]*\{", m):
        body_open = hm.end() - 1
        body_end = _match_brace(m, body_open)
        params = hm.group(1)
        for pm in re.finditer(r"((?:final\s+)?[A-Za-z_]\w*(?:\[\])*)\s+(var\d+)\b", params):
            decls.append((hm.start(), body_end, pm.group(2), pm.group(1).replace("final ", ""), ""))
    header_spans = [(hm.start(), hm.end()) for hm in re.finditer(r"\n    [^\n=;{}]*\(([^()]*)\)[^;{}\n]*\{", m)]
    for dm in _DECL.finditer(m):
        typ, var = dm.group(1), dm.group(2)
        if any(a <= dm.start(2) < b for a, b in header_spans):
            continue
        if typ in KEYWORDS - {"int", "boolean", "byte", "short", "char", "long", "float", "double"} or typ in ("return", "new"):
            continue
        s = dm.start(2)
        # initialiser text up to the statement end
        rest = m[dm.end():]
        init = ""
        im = re.match(r"\s*=\s*([^;]*);", rest)
        if im and "\n" not in im.group(1):
            init = text[dm.end() + im.start(1):dm.end() + im.end(1)]
        # for-init: scope is the for statement
        before = m[max(0, dm.start(1) - 6):dm.start(1)]
        if re.search(r"for\s*\(\s*$", m[max(0, dm.start(1) - 12):dm.start(1)]):
            po = m.find(")", dm.end())
            depth, k = 1, dm.start(1)
            while k < len(m) and depth:
                k += 1
                depth += m[k] == "("
                depth -= m[k] == ")"
            k += 1
            while k < len(m) and m[k] in " \n\t":
                k += 1
            end = _match_brace(m, k) if k < len(m) and m[k] == "{" else m.find(";", k)
            decls.append((s, end, var, typ, "for"))
        elif re.search(r"catch\s*\(\s*$", m[max(0, dm.start(1) - 12):dm.start(1)]):
            k = m.find("{", dm.end())
            decls.append((s, _match_brace(m, k), var, typ, ""))
        else:
            decls.append((s, _enclosing_block_end(m, dm.end()), var, typ, init))
    # decide names per method so that they stay unique inside the method
    mapping: List[Tuple[int, int, str, str]] = []
    method_spans = [(hm.start(), _match_brace(m, hm.end() - 1)) for hm in re.finditer(r"\n    [^\n=;{}]*\([^()]*\)[^;{}\n]*\{", m)]
    used_in: Dict[int, Set[str]] = {}
    loop_depth: Dict[Tuple[int, int], int] = {}
    for start, end, var, typ, init in sorted(decls):
        mi = next((i for i, (a, b) in enumerate(method_spans) if a <= start <= b), -1)
        used = used_in.setdefault(mi, set())
        cand: Optional[str] = None
        if init == "for" and typ == "int":
            depth = sum(1 for (s2, e2, v2, t2, i2) in decls if i2 == "for" and s2 < start < e2 and t2 == "int")
            cand = LOOP_NAMES[depth] if depth < len(LOOP_NAMES) else None
        if cand is None and init and init != "for":
            cand = _from_init(typ, init, set())
        if cand is None:
            base = typ.split("[")[0]
            if typ.endswith("[]") and base in ARRAY_NAMES:
                cand = ARRAY_NAMES[base]
            elif typ in TYPE_NAMES:
                cand = TYPE_NAMES[typ]
        if not cand or not re.fullmatch(r"[A-Za-z_]\w*", cand) or cand in KEYWORDS:
            continue
        name, k = cand, 1
        # all other `var` locals are renamed over a scope; never reuse a file identifier or a name used in this method
        while name in all_ids or name in used:
            k += 1
            name = "%s%d" % (cand, k)
        used.add(name)
        mapping.append((start, end, var, name))
    if not mapping:
        return text, 0
    # apply from the innermost/last to keep offsets valid
    chars = list(text)
    edits: List[Tuple[int, int, str]] = []
    for start, end, var, name in mapping:
        for im in re.finditer(r"\b%s\b" % var, m[start:end + 1]):
            edits.append((start + im.start(), start + im.end(), name))
    edits = sorted(set(edits), reverse=True)
    # an occurrence covered by two mappings (a re-declared register in a nested scope) must not be renamed twice
    seen: Set[int] = set()
    out = text
    for a, b, name in edits:
        if a in seen:
            continue
        seen.add(a)
        out = out[:a] + name + out[b:]
    return out, len(mapping)


def run(key_dirs: List[Path]) -> Dict[str, int]:
    res: Dict[str, int] = {}
    for d in key_dirs:
        total = 0
        for f in sorted(d.glob("*.java")):
            t = f.read_text(encoding="utf-8")
            new, n = rename_text(t)
            if n:
                f.write_text(new, encoding="utf-8", newline="\n")
            total += n
        res[d.name] = total
    return res
