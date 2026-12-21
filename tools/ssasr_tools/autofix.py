"""Error-driven repair of decompiler type-inference mistakes.

The loop is: compile with javac, read each error, apply the repair registered
for that kind of error, repeat until nothing changes. Only well understood
patterns are handled; everything else is left for manual patches.

Every change is returned as a log line, so the result is auditable.
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import Callable, Dict, List, Optional, Tuple

from . import compile as comp

PRIM = {"I": "int", "B": "byte", "S": "short", "C": "char", "Z": "boolean", "J": "long",
        "F": "float", "D": "double"}
_HDR = re.compile(r"^(.+?\.java):(\d+): error: (.*)$")


class Err:
    def __init__(self, path: Path, line: int, msg: str, src: str, symbol: str, location: str = ""):
        self.path, self.line, self.msg, self.src, self.symbol = path, line, msg, src, symbol
        self.location = location
        self.col = -1
        self.extra = ""


def parse_errors(log: str) -> List[Err]:
    lines = log.splitlines()
    out = []
    for i, ln in enumerate(lines):
        m = _HDR.match(ln)
        if not m:
            continue
        sym = loc = ""
        for k in range(i + 1, min(i + 7, len(lines))):
            if _HDR.match(lines[k]):
                break
            if lines[k].strip().startswith("symbol:"):
                sym = lines[k].split(":", 1)[1].strip()
            elif lines[k].strip().startswith("location:"):
                loc = lines[k].split(":", 1)[1].strip()
        err = Err(Path(m.group(1)), int(m.group(2)), m.group(3),
                  lines[i + 1] if i + 1 < len(lines) else "", sym, loc)
        if i + 2 < len(lines) and "^" in lines[i + 2]:
            err.col = lines[i + 2].index("^")
        err.extra = " ".join(x.strip() for x in lines[i + 3:i + 6] if "type:" in x)
        out.append(err)
    return out


class Tree:
    """Lazy in-memory view of a source tree with in-place line edits."""

    def __init__(self, root: Path):
        self.root = root
        self.files: Dict[Path, List[str]] = {}
        self.dirty = set()

    def lines(self, p: Path) -> List[str]:
        if p not in self.files:
            self.files[p] = p.read_text(encoding="utf-8").split("\n")
        return self.files[p]

    def set(self, p: Path, idx: int, text: str) -> None:
        ls = self.lines(p)
        if ls[idx] != text:
            ls[idx] = text
            self.dirty.add(p)

    def save(self) -> None:
        for p in self.dirty:
            p.write_text("\n".join(self.files[p]), encoding="utf-8", newline="\n")
        self.dirty.clear()

    def all_java(self) -> List[Path]:
        return sorted(self.root.rglob("*.java"))


def _method_end(ls: List[str], start: int) -> int:
    for i in range(start, len(ls)):
        if ls[i] == "    }":
            return i
    return len(ls) - 1


def _find_decl(ls: List[str], upto: int, pattern: str) -> Optional[int]:
    """Nearest line at or above `upto` matching the pattern, searching up to the start of the enclosing member."""
    rx = re.compile(pattern)
    for i in range(upto, max(-1, upto - 8000), -1):
        if rx.search(ls[i]):
            return i
        if i < upto and re.match(r"^    [^\s}/*@]", ls[i]):
            break
    return None


# --- repairs: each returns a log string when it changed something -----------

def fix_unknown_letter_type(t: Tree, e: Err) -> Optional[str]:
    """`I var2 = null;` : Vineflower could not name an array type and printed the
    element's descriptor letter. The type is `<elem>[]`; the casts `(Object[])var2`
    it then wrote around every use are wrong and removed."""
    m = re.match(r"class ([IBSCZJFD])$", e.symbol)
    if not m:
        return None
    ls = t.lines(e.path)
    idx = e.line - 1
    dm = re.match(r"^(\s*)%s (var\d+)( =.*)$" % m.group(1), ls[idx])
    if not dm:
        return None
    var = dm.group(2)
    t.set(e.path, idx, "%s%s[] %s%s" % (dm.group(1), PRIM[m.group(1)], var, dm.group(3)))
    for i in range(idx + 1, _method_end(ls, idx) + 1):
        if "(Object[])%s" % var in ls[i]:
            t.set(e.path, i, ls[i].replace("((Object[])%s)" % var, var).replace("(Object[])%s" % var, var))
    return "%s:%d: `%s %s` -> `%s[] %s`" % (e.path.name, e.line, m.group(1), var, PRIM[m.group(1)], var)


def fix_lossy_to_char(t: Tree, e: Err) -> Optional[str]:
    """A `char` local that is also used for ints (e.g. `x = b & 255`): make it `int`."""
    if "possible lossy conversion from int to char" not in e.msg:
        return None
    ls = t.lines(e.path)
    m = re.match(r"^\s*(var\d+)\s*[-+*/&|^]?=", ls[e.line - 1])
    if not m:
        return None
    var = m.group(1)
    d = _find_decl(ls, e.line - 1, r"\bchar %s\b" % var)
    if d is None:
        return None
    t.set(e.path, d, re.sub(r"\bchar %s\b" % var, "int %s" % var, ls[d], count=1))
    return "%s:%d: `char %s` -> `int %s`" % (e.path.name, d + 1, var, var)


def fix_rethrow_throwable(t: Tree, e: Err) -> Optional[str]:
    """`catch (Throwable v) { throw v; }` left by an inconsistent finally block: only Errors can reach it."""
    if "unreported exception Throwable" not in e.msg:
        return None
    ls = t.lines(e.path)
    m = re.match(r"^(\s*)throw (var\d+);$", ls[e.line - 1])
    if not m:
        return None
    t.set(e.path, e.line - 1, "%sthrow (Error)%s;" % (m.group(1), m.group(2)))
    return "%s:%d: rethrow of Throwable cast to Error" % (e.path.name, e.line)


def fix_unreported_exception(t: Tree, e: Err) -> Optional[str]:
    """The Exceptions attribute is stripped in some builds: declare `throws Exception` on the enclosing method (callers cascade)."""
    if "unreported exception" not in e.msg:
        return None
    ls = t.lines(e.path)
    i = e.line - 1
    while i > 0 and not re.match(r"^    [^\s}/*@]", ls[i]):
        i -= 1
    j = i
    while j < len(ls) and not re.search(r"\{(?: \w+(?:\[\])* \w+(?: = [^;]*)?;)*\s*$", ls[j]):
        j += 1
    head = " ".join(ls[i:j + 1])
    if "throws" in head or re.search(r"\b(run|paint|keyPressed|keyReleased|pointerPressed|pointerReleased|pointerDragged|commandAction|startApp|pauseApp|destroyApp|showNotify|hideNotify|sizeChanged)\(", head) or "static {" in head:
        return None
    t.set(e.path, j, re.sub(r"\)(\s*)\{", r") throws Exception {", ls[j], count=1) if ")" in ls[j] else ls[j])
    return "%s:%d: `throws Exception` added" % (e.path.name, j + 1)


def _member_bounds(ls: List[str], i: int):
    """(header start, body-opening line, last line) of the member containing line i."""
    hs = i
    while hs > 0 and not re.match(r"^    [^\s}/*@]", ls[hs]):
        hs -= 1
    bs = hs
    while bs < len(ls) - 1 and not re.search(r"\{(?: \w+(?:\[\])* \w+(?: = [^;]*)?;)*\s*$", ls[bs]):
        bs += 1
    end = bs
    while end < len(ls) - 1 and ls[end] != "    }":
        end += 1
    return hs, bs, end


def fix_undeclared_local(t: Tree, e: Err) -> Optional[str]:
    """`varN = <varM | cmp | true | false>;` with no declaration of varN (scope lost by the decompiler): declare it at member start."""
    m = re.search(r"variable (var\d+)", e.symbol or "")
    if "cannot find symbol" not in e.msg or not m:
        return None
    var = m.group(1)
    ls = t.lines(e.path)
    hs, bs, end = _member_bounds(ls, e.line - 1)
    if any(re.search(r"(?<![\w.])(?:int|boolean|byte|short|char|long|[A-Z]\w*)(?:\[\])* %s\b" % var, ls[k]) for k in range(hs, end + 1)):
        return None
    uses = [k for k in range(bs, end + 1) if re.search(r"\b%s\b" % var, ls[k])]
    if len(uses) == 1 and uses[0] == e.line - 1:
        dm = re.search(r"([(,] ?)%s = ([^,;()]+(?:\([^()]*\))?[^,;()]*)(?=[,)])" % var, ls[e.line - 1])
        if dm:                                          # `f(varN = expr, ...)` with varN never read: a dead store
            t.set(e.path, e.line - 1, ls[e.line - 1][:dm.start()] + dm.group(1) + dm.group(2) + ls[e.line - 1][dm.end():])
            return "%s:%d: dead store to undeclared `%s` removed" % (e.path.name, e.line, var)
    typ = None
    for k in range(bs, end + 1):
        em = re.search(r"\(%s = (var\d+)\[" % var, ls[k])
        if em:
            for q in range(hs, end + 1):
                dm = re.search(r"\b(\w+)\[\] %s\b" % em.group(1), ls[q])
                if dm:
                    typ, init = dm.group(1), "null"
                    break
            if typ:
                break
        lm = re.match(r"^\s*%s = (-?\d+);$" % var, ls[k])
        if lm and typ is None:
            typ, init = "int", "0"
            break
        fm = re.search(r"for \(%s = (-?\d+);" % var, ls[k])
        if fm:
            typ, init = "int", "0"
            break
        am = re.match(r"^\s*%s = (.*);$" % var, ls[k])
        if not am:
            continue
        rhs = am.group(1)
        if re.fullmatch(r"true|false", rhs) or re.search(r"(?:<|>|==|!=|<=|>=)", rhs) and "?" not in rhs:
            typ, init = "boolean", "false"
        elif re.fullmatch(r"[A-Za-z_]\w*", rhs) and not rhs.startswith("var"):       # a field of this class
            for q, ln in enumerate(ls):
                fm2 = re.match(r"^    (?:(?:public|private|protected|static|final|volatile) )*(\w+(?:\[\])*) %s\b" % rhs, ln)
                if fm2:
                    typ = fm2.group(1)
                    init = "null" if typ.endswith("]") or typ[0].isupper() else ("false" if typ == "boolean" else "0")
                    break
        elif re.fullmatch(r"var\d+", rhs):
            dm = None
            for q in range(hs, end + 1):
                dm = re.search(r"(?:^|[(,{;]\s*|\s)((?:int|boolean|byte|short|char|long)(?:\[\])*) %s\b" % rhs, ls[q])
                if dm:
                    break
            if dm:
                typ = dm.group(1)
                init = "null" if typ.endswith("]") else ("false" if typ == "boolean" else "0")
        if typ:
            break
    if not typ and any(re.search(r"if \(!?%s\)|[(!]%s &&|&& !?%s\b|\|\| !?%s\b" % (var, var, var, var), ls[k]) for k in range(bs, end + 1)):
        typ, init = "boolean", "false"                   # only ever used as a condition
    if not typ:
        return None
    t.set(e.path, bs, ls[bs] + " %s %s = %s;" % (typ, var, init))
    return "%s:%d: undeclared local `%s %s` declared at member start" % (e.path.name, bs + 1, typ, var)


def fix_split_register_use(t: Tree, e: Err) -> Optional[str]:
    """A split register (`boolean varNb` + `byte varN`) is still used as a condition: use the boolean half."""
    if not re.search(r"(?:byte|short|int) cannot be converted to boolean|might not have been initialized", e.msg) or e.col < 0:
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    m = re.match(r"(var\d+)\b", line[e.col:])
    if not m:
        return None
    var = m.group(1)
    hs, bs, end = _member_bounds(ls, e.line - 1)
    if not any(re.search(r"\bboolean %sb\b" % var, ls[k]) for k in range(hs, end + 1)):
        return None
    wm = re.match(r"%s != 0\)" % var, line[e.col:])
    if wm and line[e.col - 1:e.col] == "(":
        t.set(e.path, e.line - 1, line[:e.col - 1] + var + "b" + line[e.col + wm.end():])
        return "%s:%d: `(%s != 0)` on a split register -> `%sb`" % (e.path.name, e.line, var, var)
    t.set(e.path, e.line - 1, line[:e.col] + var + "b" + line[e.col + len(var):])
    return "%s:%d: condition use of split register `%s` -> `%sb`" % (e.path.name, e.line, var, var)


def fix_object_array_int_store(t: Tree, e: Err) -> Optional[str]:
    """`((Object[])((Object[])v)[i])[k] = intValue;` : the inner array is an int[]."""
    if "int cannot be converted to Object" not in e.msg:
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    new = re.sub(r"^(\s*)\(\(Object\[\]\)(\(\(Object\[\]\)\w+\)\[[^\]]+\])\)\[", r"\1((int[])\2)[", line)
    if new == line:
        return None
    t.set(e.path, e.line - 1, new)
    return "%s:%d: int[] row store" % (e.path.name, e.line)


def fix_boolean_to_register(t: Tree, e: Err) -> Optional[str]:
    """`varN = booleanCall(` over several lines, or `byte varN = <boolean>;` reused later as a byte (register reuse)."""
    if "boolean cannot be converted to" not in e.msg:
        return None
    ls = t.lines(e.path)
    i = e.line - 1
    line = ls[i]
    bm = re.match(r"^(\s*)byte (var\d+) = (.*);$", line)
    if bm and "boolean cannot be converted to byte" in e.msg:
        var = bm.group(2)
        hs, bs, end = _member_bounds(ls, i)
        use = next((k for k in range(i + 1, end + 1) if re.search(r"\bif \(%s\)" % var, ls[k])), None)
        if use is None:
            return None
        ls_use = ls[use].replace("if (%s)" % var, "if (%sb)" % var, 1)
        t.set(e.path, use, ls_use)
        t.set(e.path, i, "%sboolean %sb = %s;\n%sbyte %s;" % (bm.group(1), var, bm.group(3), bm.group(1), var))
        return "%s:%d: register reused as boolean then byte: split `%s`" % (e.path.name, e.line, var)
    am = re.match(r"^(\s*)(var\d+) = (.*)$", line)
    if am and "boolean cannot be converted to int" in e.msg and not line.rstrip().endswith(";") and re.fullmatch(r"[\w.]+\(?", line[len(am.group(1)) + len(am.group(2)) + 3:e.col + 1] or "-"):
        depth, k = 0, i
        while k < len(ls):
            seg = ls[k][len(am.group(1)) + len(am.group(2)) + 3:] if k == i else ls[k]
            depth += seg.count("(") - seg.count(")")
            if depth <= 0 and ls[k].rstrip().endswith(";"):
                break
            k += 1
        else:
            return None
        t.set(e.path, i, "%s%s = (%s" % (am.group(1), am.group(2), am.group(3)))
        t.set(e.path, k, ls[k].rstrip()[:-1] + ") ? 1 : 0;")
        return "%s:%d: multi-line boolean result stored in an int register" % (e.path.name, e.line)
    return None


def fix_object_to_array_cast(t: Tree, e: Err) -> Optional[str]:
    return None


def fix_null_array_typed(t: Tree, e: Err) -> Optional[str]:
    """`((Object[])null)[i]` is a dead access to a field ProGuard replaced with null: give it the element type the context needs."""
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    nm = re.search(r"\(\(Object\[\]\)(null|var\d+)\)\[", line)
    if not nm or line[:nm.start()].endswith("(Object[])"):
        return None                                   # a row of a 2-D array: fix_object_array_int_store handles it
    m = re.search(r"Object cannot be converted to (int|short|byte|char|boolean|long)|(int|short|byte|char|boolean|long) cannot be converted to Object", e.msg)
    typ = (m.group(1) or m.group(2)) if m else None
    if not typ and "bad operand type" in e.msg:
        typ = "int"
    if not typ:
        return None
    t.set(e.path, e.line - 1, line[:nm.start()] + "((%s[])%s)[" % (typ, nm.group(1)) + line[nm.end():])
    return "%s:%d: dead null array access typed `%s[]`" % (e.path.name, e.line, typ)


def fix_dead_array_literal(t: Tree, e: Err) -> Optional[str]:
    """`varN = new X[]{...};` into a register that is never read: leftovers of constant tables whose real owner is a field."""
    if not re.match(r"incompatible types: \w+\[\] cannot be converted to \w+\[\]", e.msg):
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    m = re.match(r"^(\s*)(?:\w+\[\] )?(var\d+) = new \w+\[\]\{.*\};$", line)
    if not m:
        return None
    var = m.group(2)
    hs, bs, end = _member_bounds(ls, e.line - 1)
    if hs == bs and not ls[hs].strip().startswith("static {"):
        pass
    for k in range(hs, end + 1):
        for rm in re.finditer(r"\b%s\b" % var, ls[k]):
            rest = ls[k][rm.end():]
            before = ls[k][:rm.start()]
            if re.match(r"\s*=[^=]", rest) and not before.strip().endswith((".", "(", ",")):
                continue                                   # an assignment to the register
            return None                                    # a real read
    decl = re.match(r"^(\s*)(\w+\[\]) (var\d+) = ", line)
    t.set(e.path, e.line - 1, "%s%s %s = null;" % (decl.group(1), decl.group(2), var) if decl else m.group(1) + ";")
    return "%s:%d: dead constant-table store to `%s` dropped" % (e.path.name, e.line, var)


_RETYPED: set = set()


def fix_array_register_type(t: Tree, e: Err) -> Optional[str]:
    """`T[] varN = new X[]{...}` / `varN = new X[]` where varN was typed from its first use: the register holds X[]."""
    m = re.match(r"incompatible types: (\w+)\[\] cannot be converted to (\w+)\[\]", e.msg)
    if not m or m.group(1) == m.group(2):
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    am = re.match(r"^\s*(?:\w+\[\] )?(var\d+) = ", line)
    if not am:
        return None
    var = am.group(1)
    d = _find_decl(ls, e.line - 1, r"\b%s\[\] %s\b" % (m.group(2), var))
    if d is None:
        return None
    key = (e.path, d, var)
    if key in _RETYPED:                      # holds more than one array type: it is simply an Object
        t.set(e.path, d, re.sub(r"\b\w+\[\] %s\b" % var, "Object %s" % var, ls[d], count=1))
        return "%s:%d: register `%s` holds several array types: Object" % (e.path.name, d + 1, var)
    _RETYPED.add(key)
    t.set(e.path, d, re.sub(r"\b%s\[\] %s\b" % (m.group(2), var), "%s[] %s" % (m.group(1), var), ls[d], count=1))
    return "%s:%d: register `%s` holds %s[]" % (e.path.name, d + 1, var, m.group(1))


def fix_object_local_to_int(t: Tree, e: Err) -> Optional[str]:
    """`Object varN = null; ... varN = intExpr;` (register typed from its null initialiser, then used as an int)."""
    if "int cannot be converted to Object" not in e.msg:
        return None
    ls = t.lines(e.path)
    am = re.match(r"^\s*(var\d+) = ", ls[e.line - 1])
    if not am:
        return None
    d = _find_decl(ls, e.line - 1, r"\bObject %s = null;" % am.group(1))
    if d is None:
        return None
    t.set(e.path, d, ls[d].replace("Object %s = null;" % am.group(1), "int %s = 0;" % am.group(1), 1))
    return "%s:%d: `Object %s = null` -> `int`" % (e.path.name, d + 1, am.group(1))


def fix_null_int_init(t: Tree, e: Err) -> Optional[str]:
    if "<null> cannot be converted to int" not in e.msg:
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    if re.match(r"^\s*int var\d+ = null;$", line):
        t.set(e.path, e.line - 1, line.replace("= null;", "= 0;"))
        return "%s:%d: `int = null` -> 0" % (e.path.name, e.line)
    return None


def fix_override_throws(t: Tree, e: Err) -> Optional[str]:
    """`final void f() throws Exception` in a subclass: the base declaration lost its throws clause too."""
    m = re.match(r"(\w+)\(\) in \w+ cannot override \1\(\) in (\w+)", e.msg)
    if not m:
        return None
    base = e.path.parent / (m.group(2) + ".java")
    if not base.exists():
        return None
    ls = t.lines(base)
    for i, ln in enumerate(ls):
        if re.search(r"\b%s\(\)(?! throws)\s*(\{|;)\s*$" % m.group(1), ln) and not ln.strip().startswith(("return", "if", "this", "super")):
            t.set(base, i, re.sub(r"\b%s\(\)(\s*)(\{|;)\s*$" % m.group(1), r"%s() throws Exception\2" % m.group(1), ln, count=1))
            return "%s:%d: `throws Exception` added to the base method %s" % (base.name, i + 1, m.group(1))
    return None


def fix_dead_statement(t: Tree, e: Err) -> Optional[str]:
    """Statements that only exist because ProGuard left dead stores / calls on a null constant: they cannot run, drop them."""
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    dead = (
        ("<null> cannot be converted" in e.msg and re.match(r"^\s*var\d+ = null;$", line))
        or ("boolean cannot be converted to" in e.msg and re.match(r"^\s*var\d+ = (?:true|false);$", line)
            and re.search(r"cannot be converted to (?:String|Object|[A-Z]\w*)$", e.msg))
        or ("<null> cannot be dereferenced" in e.msg and re.match(r"^\s*null\.\w+\(.*\);$", line))
    )
    if not dead:
        return None
    t.set(e.path, e.line - 1, re.match(r"^\s*", line).group(0) + ";")
    return "%s:%d: dead statement dropped: %s" % (e.path.name, e.line, line.strip()[:50])


def fix_null_array_index(t: Tree, e: Err) -> Optional[str]:
    """`((Object[])null)[i]`: ProGuard removed an always-null char[] parameter; the branch is dead, any char will do."""
    if "neither is a subtype" not in e.msg and "cannot find symbol" not in e.msg:
        return None
    line = t.lines(e.path)[e.line - 1]
    new = re.sub(r"\(\(Object\[\]\)null\)\[\w+\]", "(char) 0", line)
    if new == line:
        return None
    t.set(e.path, e.line - 1, new)
    return "%s:%d: dead `((Object[])null)[i]` -> `(char) 0`" % (e.path.name, e.line)


def fix_lossy_local(t: Tree, e: Err) -> Optional[str]:
    """`short var8; var8 = intExpr;`: the register simply holds an int (no narrowing existed in the bytecode): retype it."""
    m = re.search(r"possible lossy conversion from (?:int|short|long) to (short|byte|char)", e.msg)
    if not m:
        return None
    ls = t.lines(e.path)
    am = re.match(r"^\s*(?:(?:short|byte|char) )?(var\d+)\s*[-+*/&|^]?=", ls[e.line - 1])
    if not am:
        for cand in re.finditer(r"\((var\d+) = ", ls[e.line - 1]):         # assignment inside an expression
            if _find_decl(ls, e.line - 1, r"\b%s %s\b" % (m.group(1), cand.group(1))) is not None:
                am = cand
                break
    if not am:
        return None
    typ, var = m.group(1), am.group(1)
    if re.match(r"^\s*%s %s\b" % (typ, var), ls[e.line - 1]):
        t.set(e.path, e.line - 1, re.sub(r"\b%s %s\b" % (typ, var), "int " + var, ls[e.line - 1], count=1))
        return "%s:%d: `%s %s` -> `int`" % (e.path.name, e.line, typ, var)
    d = _find_decl(ls, e.line - 1, r"\b%s %s\b" % (typ, var))
    if d is None or "(" in ls[d] and ls[d].rstrip().endswith("{") and not ls[d].strip().startswith(typ):
        return None
    t.set(e.path, d, re.sub(r"\b%s %s\b" % (typ, var), "int " + var, ls[d], count=1))
    return "%s:%d: `%s %s` -> `int`" % (e.path.name, d + 1, typ, var)


def fix_lossy_cast(t: Tree, e: Err) -> Optional[str]:
    """An int register stored into a byte/short/char field, array element or argument: the bytecode narrowed implicitly
    (`i2s` is not in the source), Java needs the cast."""
    m = re.search(r"possible lossy conversion from (?:int|short|long) to (short|byte|char)", e.msg)
    if not m or e.col < 0:
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    if line != e.src or line.count("(") != line.count(")"):
        return None
    a, b = _extent(line, e.col)
    expr = line[a:b]
    if not expr or re.match(r"\((?:short|byte|char)\)", expr) or re.search(r"[{};]", expr) or line[b:].lstrip().startswith("?"):
        return None
    t.set(e.path, e.line - 1, line[:a] + "(%s)(%s)" % (m.group(1), expr) + line[b:])
    return "%s:%d: cast to %s" % (e.path.name, e.line, m.group(1))


def fix_unbox(t: Tree, e: Err) -> Optional[str]:
    """`int x = (Integer)expr;` needs an explicit unboxing call in Java 1.3."""
    if "Integer cannot be converted to int" not in e.msg:
        return None
    ls = t.lines(e.path)
    m = re.match(r"^(.*?=\s*)\(Integer\)(.*);(\s*)$", ls[e.line - 1])
    if not m:
        return None
    t.set(e.path, e.line - 1, "%s((Integer)%s).intValue();%s" % (m.group(1), m.group(2), m.group(3)))
    return "%s:%d: unbox Integer" % (e.path.name, e.line)


def fix_object_array_local(t: Tree, e: Err) -> Optional[str]:
    """`Object[] v` that receives byte[]/short[]/int[]: it holds any object, so type it Object."""
    m = re.search(r"(?:byte|short|int|char|boolean|long)\[\] cannot be converted to Object\[\]", e.msg)
    if not m:
        return None
    ls = t.lines(e.path)
    am = re.match(r"^\s*(var\d+)\s*=", ls[e.line - 1])
    if not am:
        return None
    d = _find_decl(ls, e.line - 1, r"\bObject\[\] %s\b" % am.group(1))
    if d is None:
        return None
    t.set(e.path, d, re.sub(r"\bObject\[\] %s\b" % am.group(1), "Object %s" % am.group(1), ls[d], count=1))
    return "%s:%d: `Object[] %s` -> `Object %s`" % (e.path.name, d + 1, am.group(1), am.group(1))


def fix_object_cast_read(t: Tree, e: Err) -> Optional[str]:
    """`var3 = (int)((Object[])v)[i];` with `Object v`: v is really a T[]."""
    if "Object cannot be converted to int" not in e.msg:
        return None
    ls = t.lines(e.path)
    m = re.search(r"\((int|short|byte|char)\)\(\(Object\[\]\)(var\d+)\)\[", ls[e.line - 1])
    if not m:
        return None
    typ, var = m.groups()
    d = _find_decl(ls, e.line - 1, r"\bObject %s\b" % var)
    if d is None:
        return None
    t.set(e.path, d, re.sub(r"\bObject %s\b" % var, "%s[] %s" % (typ, var), ls[d], count=1))
    line = ls[e.line - 1].replace("(%s)((Object[])%s)[" % (typ, var), "%s[" % var)
    t.set(e.path, e.line - 1, line)
    return "%s:%d: `Object %s` -> `%s[] %s`" % (e.path.name, d + 1, var, typ, var)


def fix_array_dimension_local(t: Tree, e: Err) -> Optional[str]:
    """`int[] v; v = new int[n][4];` : the local really is `int[][]` (the decompiler
    merged two types of the same register). Retype the declaration to the assigned type."""
    m = re.search(r"((?:byte|short|int|char|boolean|long)(?:\[\])+) cannot be converted to "
                  r"((?:byte|short|int|char|boolean|long)(?:\[\])+)$", e.msg)
    if not m:
        return None
    src, dst = m.groups()
    if src.split("[")[0] != dst.split("[")[0] or src.count("[") <= dst.count("["):
        return None
    ls = t.lines(e.path)
    am = re.match(r"^\s*(var\d+)\s*=\s*new ", ls[e.line - 1])
    if not am:
        return None
    var = am.group(1)
    d = _find_decl(ls, e.line - 1, r"\b%s %s\b" % (re.escape(dst), var))
    if d is None:
        return None
    t.set(e.path, d, re.sub(r"\b%s %s\b" % (re.escape(dst), var), "%s %s" % (src, var), ls[d], count=1))
    return "%s:%d: `%s %s` -> `%s %s`" % (e.path.name, d + 1, dst, var, src, var)


def fix_object_local_from_fields(t: Tree, e: Err) -> Optional[str]:
    """`Object v = null; v = fieldA; ... v.length`: type the local like the array fields it is assigned."""
    m = re.match(r"variable (var\d+) of type Object$", e.location)
    if not m or "cannot find symbol" not in e.msg:
        return None
    var = m.group(1)
    ls = t.lines(e.path)
    d = _find_decl(ls, e.line - 1, r"\bObject %s\b" % var)
    if d is None:
        return None
    types = set()
    for i in range(d, _method_end(ls, d) + 1):
        am = re.match(r"^\s*%s = ([A-Za-z_]\w*);" % var, ls[i])
        if not am:
            continue
        field = am.group(1)
        rx = re.compile(r"\b((?:byte|short|int|char|boolean|long)(?:\[\])+) %s\b\s*[=;]" % re.escape(field))
        found = None
        for p in t.all_java():
            for ln in t.lines(p):
                mm = rx.search(ln)
                if mm:
                    found = mm.group(1)
                    break
            if found:
                break
        types.add(found)
    if len(types) != 1 or None in types:
        return None
    typ = types.pop()
    t.set(e.path, d, re.sub(r"\bObject %s\b" % var, "%s %s" % (typ, var), ls[d], count=1))
    return "%s:%d: `Object %s` -> `%s %s`" % (e.path.name, d + 1, var, typ, var)


def fix_final_field(t: Tree, e: Err) -> Optional[str]:
    """A field declared `final` is assigned outside its initialiser: drop `final`."""
    m = re.match(r"cannot assign a value to final variable (\w+)$", e.msg)
    if not m or m.group(1) == "this":
        return None
    name = m.group(1)
    rx = re.compile(r"^(\s*(?:public |private |protected )?static )final (.*\b%s\b\s*[=;])" % re.escape(name))
    for p in t.all_java():
        ls = t.lines(p)
        for i, ln in enumerate(ls):
            mm = rx.match(ln)
            if mm:
                t.set(p, i, mm.group(1) + mm.group(2) + ln[mm.end():])
                return "%s:%d: field %s no longer final" % (p.name, i + 1, name)
    return None


# ---- boolean / int register reuse -------------------------------------------------------------------------------
_OPEN, _CLOSE = "([{", ")]}"


def _extent(line: str, col: int):
    """Smallest delimiter-bounded expression around the caret column."""
    start, depth, j = 0, 0, min(col, len(line)) - 1
    while j >= 0:
        c = line[j]
        if c in _CLOSE:
            depth += 1
        elif c in _OPEN:
            if depth == 0:
                start = j + 1
                break
            depth -= 1
        elif depth == 0:
            two = line[max(0, j - 1):j + 1]
            if c in ",;?:" or two in ("&&", "||") or (c == "=" and line[j - 1:j] not in ("=", "!", "<", ">") and line[j + 1:j + 2] != "="):
                start = j + 1
                break
        j -= 1
    rest = line[:start]
    if rest.rstrip().endswith("return"):
        pass
    depth, end = 0, len(line)
    for k in range(max(col, start), len(line)):
        c = line[k]
        if c in _OPEN:
            depth += 1
        elif c in _CLOSE:
            if depth == 0:
                end = k
                break
            depth -= 1
        elif depth == 0 and (c in ",;?:" or line[k:k + 2] in ("&&", "||")):
            end = k
            break
    while start < end and line[start] == " ":
        start += 1
    while end > start and line[end - 1] == " ":
        end -= 1
    return start, end


def _operand_left(line: str, col: int):
    """Span of the primary expression (identifier chain, calls, indexing, parenthesised group) ending before `col`."""
    j = col
    while j > 0 and line[j - 1] == " ":
        j -= 1
    end = j
    while j > 0:
        c = line[j - 1]
        if c in _CLOSE:
            depth = 0
            while j > 0:
                c = line[j - 1]
                depth += c in _CLOSE
                depth -= c in _OPEN
                j -= 1
                if depth == 0:
                    break
        elif c.isalnum() or c in "_.$":
            j -= 1
        else:
            break
    return (j, end) if j < end else None


def _operand_right(line: str, col: int):
    j = col
    while j < len(line) and line[j] == " ":
        j += 1
    start = j
    if j < len(line) and line[j] in "-!~":
        j += 1
    while j < len(line):
        c = line[j]
        if c in _OPEN:
            depth = 0
            while j < len(line):
                c = line[j]
                depth += c in _OPEN
                depth -= c in _CLOSE
                j += 1
                if depth == 0:
                    break
        elif c.isalnum() or c in "_.$":
            j += 1
        else:
            break
    return (start, j) if j > start else None


def _retype_local(t: Tree, e: Err, var: str) -> Optional[str]:
    ls = t.lines(e.path)
    d = _find_decl(ls, e.line - 1, r"\bboolean %s\b" % var)
    if d is None:
        return None
    # member header (may be wrapped over several lines) and where the body starts
    hs = d
    while hs > 0 and not re.match(r"^    [^\s}/*@]", ls[hs]):
        hs -= 1
    bs = hs
    while bs < len(ls) - 1 and not re.search(r"\{(?: \w+(?:\[\])* \w+(?: = [^;]*)?;)*\s*$", ls[bs]):
        bs += 1
    if d <= bs and not re.match(r"^\s*for \(", ls[d]) and "(" in "".join(ls[hs:bs + 1]):
        # a parameter: only safe when its incoming value is never read (first use is an assignment)
        end = bs
        while end < len(ls) - 1 and ls[end] != "    }":
            end += 1
        first = next((i for i in range(bs + 1, end + 1) if re.search(r"\b%s\b" % var, ls[i])), None)
        new_name = "param" + var[3:]
        unread = False
        t.set(e.path, d, re.sub(r"\bboolean %s\b" % var, "boolean " + new_name, ls[d], count=1))
        t.set(e.path, bs, ls[bs] + (" int %s;" % var if unread else " int %s = %s ? 1 : 0;" % (var, new_name)))
        return "%s:%d: boolean parameter `%s` kept as `%s`, int copy declared" % (e.path.name, d + 1, var, new_name)
    t.set(e.path, d, re.sub(r"\bboolean %s\b" % var, "int %s" % var, ls[d], count=1))
    return "%s:%d: local `boolean %s` -> `int %s`" % (e.path.name, d + 1, var, var)


def top_cond(line: str, a: int) -> bool:
    """True if the expression starting at `a` is only the condition of a ternary (`x ? a : b`)."""
    return bool(re.match(r"[\w.\[\]()]+ \? ", line[a:]))


_LINE_EDITS: Dict = {}


def fix_boolean_int(t: Tree, e: Err) -> Optional[str]:
    """int used as boolean / boolean used as int (a JVM register reused for both)."""
    msg = e.msg
    kinds = ("int cannot be converted to boolean", "boolean cannot be converted to int",
             "bad operand type int for unary operator '!'", "bad operand type short for unary operator '!'",
             "bad operand type byte for unary operator '!'", "bad operand types for binary operator")
    if not any(k in msg for k in kinds) or e.col < 0:
        return None
    key = (e.path, e.line)
    touched = getattr(t, "touched", None)
    if touched is None:
        touched = t.touched = set()
    if key in touched:
        return None
    ls = t.lines(e.path)
    line = ls[e.line - 1]
    # the line javac printed must be the line we edit
    if line != e.src:
        return None
    unbalanced = line.count("(") != line.count(")")   # the statement continues on another line
    if unbalanced and "bad operand type" not in msg:
        return None                                  # a wrap here would break it; operator errors use balanced operand spans
    _LINE_EDITS[key] = _LINE_EDITS.get(key, 0) + 1
    if _LINE_EDITS[key] > 4:                       # repairs are not converging on this line: leave it for a hand patch
        return None
    cm = re.search(r"\(boolean\)\s*(\w+(?:\.\w+)*)(?!\w|\()", line)
    if cm and not re.fullmatch(r"true|false", cm.group(1)) and not cm.group(1).isdigit():
        t.set(e.path, e.line - 1, line[:cm.start()] + "(%s != 0)" % cm.group(1) + line[cm.end():])
        touched.add(key)
        return "%s:%d: `(boolean)%s` -> `%s != 0`" % (e.path.name, e.line, cm.group(1), cm.group(1))
    cond = re.match(r"^(\s*(?:\} else )?(?:if|while) \()(var\d+ = .*)(\) \{)\s*$", line)
    if cond and "int cannot be converted to boolean" in msg:
        t.set(e.path, e.line - 1, "%s(%s) != 0%s" % (cond.group(1), cond.group(2), cond.group(3)))
        touched.add(key)
        return "%s:%d: assignment used as a condition -> `!= 0`" % (e.path.name, e.line)
    if re.search(r"\(boolean\)\s*-?\d", line):          # int literal cast to boolean: not valid Java, the register is an int
        t.set(e.path, e.line - 1, re.sub(r"\(boolean\)\s*(-?\d+)", r"\1", line))
        touched.add(key)
        return "%s:%d: `(boolean)<int literal>` -> literal" % (e.path.name, e.line)
    if "bad operand types for binary operator" in msg:
        tm = re.search(r"first type:\s*(\w+)\s+second type:\s*(\w+)", e.extra)
        if not tm or "boolean" not in tm.groups() or not ({"int", "short", "byte", "char", "long"} & set(tm.groups())):
            return None
        om = re.match(r"[-+*/%&|^<>=!]+", line[e.col:])
        if not om:
            return None
        op = om.group(0)
        lspan = _operand_left(line, e.col)
        rspan = _operand_right(line, e.col + len(op))
        if not lspan or not rspan:
            return None
        logical = op in ("&&", "||")
        # the operand to repair: the int one of a logical operator, the boolean one of anything else
        want = "int" if logical else "boolean"
        left_bad = tm.group(1) == want or (logical and tm.group(1) != "boolean")
        span, other = (lspan, rspan) if left_bad else (rspan, lspan)
        tok = line[span[0]:span[1]].strip()
        otok = line[other[0]:other[1]].strip()
        if not logical and op.endswith("=") and op not in ("==", "!=", "<=", ">="):
            return None                      # compound assignment: the left side is a variable, it cannot be wrapped
        if re.fullmatch(r"var\d+", tok) and not logical:
            r = _retype_local(t, e, tok)
            if r:
                touched.add(key)
                return r
        if re.fullmatch(r"-?\(*\d+\)*", tok):
            if re.fullmatch(r"var\d+", otok):
                r = _retype_local(t, e, otok)
                if r:
                    touched.add(key)
                    return r
            return None
        if logical:
            new = "(%s != 0)" % tok
        else:
            new = "(%s ? 1 : 0)" % tok
        t.set(e.path, e.line - 1, line[:span[0]] + new + line[span[1]:])
        touched.add(key)
        return "%s:%d: operand of `%s` wrapped" % (e.path.name, e.line, op)
    if "unary operator '!'" in msg and "boolean" not in msg:
        i = e.col
        if line[i:i + 1] != "!":
            return None
        m = re.match(r"!\s*(\(.*?\)|[\w.\[\]]+(?:\([^()]*\))?)", line[i:])
        if not m:
            return None
        new = "(%s == 0)" % m.group(1)
        t.set(e.path, e.line - 1, line[:i] + new + line[i + m.end():])
        touched.add(key)
        return "%s:%d: `!int` -> `== 0`" % (e.path.name, e.line)
    a, b = _extent(line, e.col)
    am0 = re.match(r"^(\s*(?:(?:int|boolean|short|byte|char|long) )?(?:var\d+|this\.\w+|\w+))\s*=\s*(?!=)", line)
    if am0 and "incompatible types" in msg and line.rstrip().endswith(";"):
        rs, re_ = am0.end(), len(line.rstrip()) - 1
        depth = 0
        for ch in line[rs:e.col]:
            depth += ch in _OPEN
            depth -= ch in _CLOSE
        top_q = 0
        d2 = 0
        for ch in line[rs:re_]:
            d2 += ch in _OPEN
            d2 -= ch in _CLOSE
            top_q += (ch == "?" and d2 == 0)
        if rs <= e.col <= re_ and depth == 0 and not top_q:
            a, b = rs, re_                                       # the whole right-hand side is the offending expression
    expr = line[a:b]
    if not expr:
        return None
    # never wrap a literal or an expression that already carries one of our wraps (that is how repairs ping-pong)
    if re.fullmatch(r"-?\(*\s*-?\d+\s*\)*", expr) or expr.count("? 1 : 0)") + expr.count("!= 0)") >= 2:
        asg = re.match(r"^\s*(var\d+)\s*=\s*[^=]", line)
        if asg:
            r = _retype_local(t, e, asg.group(1))
            if r:
                touched.add(key)
                return r
        lit = re.search(r"(var\d+)\s*(?:==|!=|<=|>=|<|>)\s*[-(]*\d|\d\s*\)*\s*(?:==|!=|<=|>=|<|>)\s*(var\d+)", line)
        for v in [g for g in (lit.groups() if lit else ()) if g]:
            r = _retype_local(t, e, v)
            if r:
                touched.add(key)
                return r
        return None
    sm = re.match(r"\s*switch \((var\d+)\)", line)
    if sm and "boolean cannot be converted to int" in msg:      # boolean register used as a switch selector
        r = _retype_local(t, e, sm.group(1))
        if r:
            touched.add(key)
        return r
    if re.match(r"(switch|if|while|for|return|case|else|do|try|catch)\b", expr) or re.search(r"[{};]", expr):
        return None                                              # not a plain expression: leave it
    if "int cannot be converted to boolean" in msg:
        for um in re.finditer(r"\((\(?)([\w.]+(?:\[[^\[\]]*\])?)(\)?) \? 1 : 0\)", line):
            if len(um.group(1)) == len(um.group(3)) and um.start() <= e.col <= um.end():
                # our own earlier `x ? 1 : 0`: x turned out to be an int register, so use it as is
                t.set(e.path, e.line - 1, line[:um.start()] + um.group(2) + line[um.end():])
                touched.add(key)
                return "%s:%d: undo `%s ? 1 : 0` (register is an int)" % (e.path.name, e.line, um.group(2))
        am = re.match(r"^\s*(var\d+)\s*=\s*[^=]", line)
        if am and a > line.index("="):
            r = _retype_local(t, e, am.group(1))
            if r:
                touched.add(key)
                return r
            if re.fullmatch(r"-?[\w.]+(?:\([^()]*\))?(?:\[[^\[\]]*\])?", expr) is None and not top_cond(line, a):
                return None               # an int value stored into a boolean register: never wrap it, that would truncate it to 0/1
        m = re.match(r"^\s*boolean (var\d+) = ", line)
        if m:
            t.set(e.path, e.line - 1, line.replace("boolean " + m.group(1), "int " + m.group(1), 1))
            touched.add(key)
            return "%s:%d: local `boolean %s` -> `int`" % (e.path.name, e.line, m.group(1))
        if expr.rstrip().endswith("!= 0)"):
            return None
        new = "((%s) != 0)" % expr
    else:
        if re.fullmatch(r"var\d+", expr):
            r = _retype_local(t, e, expr)
            if r:
                touched.add(key)
                return r
        if expr.rstrip().endswith("? 1 : 0)"):
            return None
        new = "((%s) ? 1 : 0)" % expr
    t.set(e.path, e.line - 1, line[:a] + new + line[b:])
    touched.add(key)
    return "%s:%d: %s" % (e.path.name, e.line, "int->boolean `!= 0`" if "int cannot" in msg else "boolean->int `? 1 : 0`")


REPAIRS: List[Callable[[Tree, Err], Optional[str]]] = [
    fix_rethrow_throwable, fix_unreported_exception, fix_override_throws, fix_dead_array_literal, fix_object_local_to_int, fix_array_register_type, fix_null_int_init, fix_dead_statement, fix_null_array_typed, fix_split_register_use, fix_object_array_int_store, fix_undeclared_local, fix_boolean_to_register, fix_null_array_index, fix_lossy_local, fix_lossy_cast, fix_unknown_letter_type, fix_lossy_to_char, fix_unbox, fix_object_array_local,
    fix_object_cast_read, fix_array_dimension_local, fix_object_local_from_fields, fix_final_field, fix_boolean_int,
]


def widen_narrow_locals(root: Path) -> int:
    """Vineflower types a register `byte`/`short` when its first value is a small constant. The bytecode has no such type:
    a loop such as `byte v = 25; while (v <= 1800) v += 8;` silently wraps. Make those locals `int` when the method
    increments/compound-assigns them or compares/assigns them with a value outside the type's range."""
    rng = {"byte": (-128, 127), "short": (-32768, 32767)}
    total = 0
    for f in sorted(root.rglob("*.java")):
        ls = f.read_text(encoding="utf-8").split("\n")
        changed = False
        for i, ln in enumerate(ls):
            m = re.match(r"^(\s{8,})(byte|short) (var\d+)( = .*)?;\s*$", ln)
            if not m:
                continue
            typ, var = m.group(2), m.group(3)
            end = i
            while end < len(ls) - 1 and ls[end] != "    }":
                end += 1
            body = "\n".join(ls[i + 1:end])
            lo, hi = rng[typ]
            v = re.escape(var)
            bad = re.search(r"\b%s\s*(?:[-+*/&|^]|<<|>>>?)=|\b%s(?:\+\+|--)|(?:\+\+|--)%s\b" % (v, v, v), body)
            if not bad:
                for lit in re.findall(r"\b%s\s*(?:<=|>=|==|!=|<|>|=)\s*\(?(-?\d+)\b|\b(-?\d+)\s*(?:<=|>=|==|!=|<|>)\s*%s\b" % (v, v), body):
                    k = int(lit[0] or lit[1])
                    if k < lo or k > hi:
                        bad = True
                        break
            if bad:
                ls[i] = "%s%s %s%s;" % (m.group(1), "int", var, m.group(4) or "")
                changed = True
                total += 1
        if changed:
            f.write_text("\n".join(ls), encoding="utf-8", newline="\n")
    return total


_WRAP2 = re.compile(r"(\(+)([\w.]+(?:\[[^\[\]()]*\])?)(\)+) != 0(\)+) \? 1 : 0(?=[,)])")
_WRAP = re.compile(r"(\(+)([\w.]+(?:\[[^\[\]()]*\])?)(\)+) != 0(\)+) \? 1 : 0\)")


def _strip_outer_parens(x: str) -> str:
    while x.startswith("(") and x.endswith(")"):
        depth = 0
        for i, c in enumerate(x):
            depth += c == "("
            depth -= c == ")"
            if depth == 0 and i < len(x) - 1:
                return x
        x = x[1:-1].strip()
    return x


def _simplify_line(ln: str) -> str:
    """`((X) != 0) ? 1 : 0` (optionally in its own parentheses) -> `(X)`, for any balanced expression X."""
    tail = " != 0) ? 1 : 0"
    pos = 0
    while True:
        idx = ln.find(tail, pos)
        if idx < 0:
            return ln
        close1 = idx + len(" != 0")
        depth, j = 0, close1
        while j >= 0:
            depth += ln[j] == ")"
            depth -= ln[j] == "("
            if depth == 0:
                break
            j -= 1
        if j < 0:
            pos = idx + 1
            continue
        inner = _strip_outer_parens(ln[j + 1:idx].strip())
        end = idx + len(tail)
        start = j
        if start > 0 and ln[start - 1] == "(" and ln[end:end + 1] == ")":
            start -= 1
            end += 1
        repl = inner if re.fullmatch(r"[\w.]+", inner) else "(%s)" % inner
        ln = ln[:start] + repl + ln[end:]
        pos = start + 1


def simplify_wraps(root: Path, build: str) -> int:
    """`(((x) != 0) ? 1 : 0)` is what an int register looked like while it was still believed to be boolean: put `x` back wherever
    that still compiles (javac proves the type; where x is boolean the line fails and is restored)."""
    files: Dict[Path, List[str]] = {}
    changed: Dict[Tuple[Path, int], str] = {}

    def repl(m):
        o, c1, c2 = len(m.group(1)), len(m.group(3)), len(m.group(4))
        return m.group(1)[:o - c1 - c2 - 1] + m.group(2) if o >= c1 + c2 + 1 else m.group(0)
    for f in sorted(root.rglob("*.java")):
        ls = f.read_text(encoding="utf-8").split("\n")
        files[f] = ls
        for i, ln in enumerate(ls):
            new = _simplify_line(_WRAP.sub(repl, ln))
            new = _WRAP2.sub(lambda m: m.group(2) if len(m.group(1)) == len(m.group(3)) + len(m.group(4)) else m.group(0), new)
            if new != ln:
                changed[(f, i)] = ln
                ls[i] = new
    for f, ls in files.items():
        f.write_text("\n".join(ls), encoding="utf-8", newline="\n")
    for _ in range(4):
        code, out = comp.compile_tree(root, build + ".simplify")
        if not code:
            break
        bad = {(e.path, e.line - 1) for e in parse_errors(out)} & set(changed)
        if not bad:
            break
        for f, i in bad:
            files[f][i] = changed.pop((f, i))
        for f in {f for f, _ in bad}:
            f.write_text("\n".join(files[f]), encoding="utf-8", newline="\n")
    return len(changed)


def run(root: Path, build: str, *, max_rounds: int = 40) -> Tuple[List[str], int]:
    """Repair the tree in place. Returns (log lines, remaining error count)."""
    log: List[str] = []
    remaining = -1
    _LINE_EDITS.clear()
    _RETYPED.clear()
    for rnd in range(max_rounds):
        code, out = comp.compile_tree(root, build)
        errs = parse_errors(out)
        remaining = len(errs)
        if code == 0 or not errs:
            return log, 0
        t = Tree(root)
        changed = 0
        seen = set()
        for e in errs:
            key = (e.path, e.line, e.msg)
            if key in seen:
                continue
            seen.add(key)
            for rep in REPAIRS:
                msg = rep(t, e)
                if msg:
                    log.append("autofix: " + msg)
                    changed += 1
                    break
        t.save()
        if not changed:
            break
    return log, remaining
