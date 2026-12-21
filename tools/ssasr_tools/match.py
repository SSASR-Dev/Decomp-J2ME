"""Phase 5: match classes, methods and fields of another build to the reference build.

Both builds are the *uniquely named* jars from `ssasr.py uniq`, so the names are only temporary labels. Matching is
done on bytecode, never on names:

1. Every method becomes a token sequence: opcode plus symbolic operand, with references to classes of the build itself
   replaced by `@` (names differ between builds). Library references, constants and strings are kept.
2. Methods whose sequence is unique in both builds and equal are *anchors*. Their owners vote for class pairs.
3. Class pairs make the signatures sharper (`@` becomes `@<pair id>`); the signature step is repeated.
4. Methods that are left over are matched by sequence similarity inside matched class pairs.
5. Fields are matched by walking the aligned instructions of matched methods.

The result is a correspondence reference-temp-name -> other-temp-name, used to carry the .names files to the other build.
"""
from __future__ import annotations

import difflib
import re
from collections import Counter, defaultdict
from pathlib import Path
from typing import Dict, List, Optional, Set, Tuple

from . import classfile, paths, verify

_REF = re.compile(r"^(Method|InterfaceMethod|Field|class) (.+)$")
_MEMBER = re.compile(r"^([^.:]+)\.([^:]+):(.+)$")


class Meth:
    __slots__ = ("cls", "name", "desc", "raw", "toks")

    def __init__(self, cls: str, sig: str, raw: List[str]):
        self.cls = cls
        self.raw = raw
        self.toks: List[str] = []
        # sig is the javap text "[mods] type name(args)": take name and descriptor from the instructions-less header
        self.name = sig
        self.desc = ""


class Build:
    def __init__(self, build: str):
        self.build = build
        self.info: Dict[str, classfile.ClassInfo] = {}
        self.methods: Dict[Tuple[str, str, str], Meth] = {}   # (class, name, desc) -> Meth
        self._load()

    def _load(self):
        import zipfile
        work = paths.WORK / "match" / self.build
        work.mkdir(parents=True, exist_ok=True)
        with zipfile.ZipFile(paths.UNIQ / (self.build + ".jar")) as z:
            names = []
            for n in z.namelist():
                if n.endswith(".class"):
                    data = z.read(n)
                    ci = classfile.parse(data)
                    self.info[ci.name] = ci
                    (work / n).write_bytes(data)
                    names.append(n[:-6])
        dis = verify.disassemble(work, sorted(names))
        for cname, meths in dis.items():
            ci = self.info[cname]
            lookup = {}
            for m in ci.methods:
                lookup.setdefault(m.name, []).append(m)
            for sig, instrs in meths.items():
                name, desc = self._resolve(sig, ci)
                if name is None:
                    continue
                self.methods[(cname, name, desc)] = Meth(cname, name, instrs)
                self.methods[(cname, name, desc)].desc = desc

    @staticmethod
    def _resolve(sig: str, ci: classfile.ClassInfo):
        """javap header -> (name, descriptor) via the class file methods."""
        if sig.startswith("static {}"):
            return "<clinit>", "()V"
        m = re.search(r"([\w$<>]+)\(([^)]*)\)", sig)
        if not m:
            return None, None
        name = m.group(1)
        if name == ci.name.replace("/", "."):
            name = "<init>"
        params = [p.strip() for p in m.group(2).split(",") if p.strip()]
        cands = [x for x in ci.methods if x.name == name]
        if len(cands) == 1:
            return name, cands[0].desc
        # overloads: compare parameter count and rough types
        for x in cands:
            if len(_parse_desc(x.desc)[0]) == len(params):
                if _types_match(_parse_desc(x.desc)[0], params):
                    return name, x.desc
        return (name, cands[0].desc) if cands else (None, None)


def _parse_desc(desc: str):
    params, i = [], 1
    while desc[i] != ")":
        j = i
        while desc[j] == "[":
            j += 1
        if desc[j] == "L":
            j = desc.index(";", j)
        params.append(desc[i:j + 1])
        i = j + 1
    return params, desc[i + 1:]


_PRIM = {"I": "int", "Z": "boolean", "B": "byte", "S": "short", "C": "char", "J": "long", "F": "float", "D": "double"}


def _pretty(t: str) -> str:
    dims = len(t) - len(t.lstrip("["))
    e = t[dims:]
    base = _PRIM.get(e) or e[1:-1].replace("/", ".")
    return base + "[]" * dims


def _types_match(descs: List[str], javap: List[str]) -> bool:
    return [_pretty(d) for d in descs] == [p.replace("...", "[]") for p in javap]


def _anon_desc(desc: str, own: Set[str], pair: Dict[str, int]) -> str:
    def rep(m):
        n = m.group(1)
        if n in own:
            return "L@%s;" % pair.get(n, "")
        return m.group(0)
    return re.sub(r"L([^;]+);", rep, desc)


def tokenize(b: Build, pair: Dict[str, int]) -> None:
    own = set(b.info)
    for m in b.methods.values():
        toks = []
        for ins in m.raw:
            mm = re.match(r"^(\S+)(?: (.*))?$", ins)
            op, rest = mm.group(1), mm.group(2) or ""
            r = _REF.match(rest)
            if r:
                kind, body = r.groups()
                if kind == "class":
                    owner = body.split("[")[0]
                    toks.append("%s class %s" % (op, "@%s" % pair.get(owner, "") if owner in own else body))
                else:
                    mem = _MEMBER.match(body)
                    if mem:
                        owner, name, desc = mem.groups()
                        if owner in own:
                            toks.append("%s %s @%s:%s" % (op, kind, pair.get(owner, ""), _anon_desc(desc, own, pair)))
                        else:
                            toks.append("%s %s %s.%s:%s" % (op, kind, owner, name, _anon_desc(desc, own, pair)))
                    else:
                        toks.append(ins)
            else:
                toks.append(verify.shape(ins))
        m.toks = toks


def _sig(m: Meth) -> Tuple[str, ...]:
    return tuple(m.toks)


def match(ref: Build, other: Build, min_len: int = 8, verbose: bool = False):
    cls_pair: Dict[str, str] = {}           # ref class -> other class
    rev: Dict[str, str] = {}
    meth_pair: Dict[Tuple[str, str, str], Tuple[str, str, str]] = {}
    pair_id: Dict[str, int] = {}
    pair_id_o: Dict[str, int] = {}

    def retokenize():
        tokenize(ref, pair_id)
        tokenize(other, pair_id_o)

    retokenize()
    for rnd in range(6):
        sig_ref = defaultdict(list)
        sig_oth = defaultdict(list)
        for k, m in ref.methods.items():
            if k not in meth_pair and len(m.toks) >= min_len:
                sig_ref[_sig(m)].append(k)
        taken = set(meth_pair.values())
        for k, m in other.methods.items():
            if k not in taken and len(m.toks) >= min_len:
                sig_oth[_sig(m)].append(k)
        votes: Dict[Tuple[str, str], int] = Counter()
        found = []
        for s, ks in sig_ref.items():
            if len(ks) == 1 and len(sig_oth.get(s, [])) == 1:
                a, b = ks[0], sig_oth[s][0]
                found.append((a, b))
                votes[(a[0], b[0])] += 1
        # class pairs: strongest vote that dominates both sides
        by_ref = defaultdict(list)
        by_oth = defaultdict(list)
        for (ca, cb), v in votes.items():
            by_ref[ca].append((v, cb))
            by_oth[cb].append((v, ca))
        new_pairs = 0
        for ca, lst in by_ref.items():
            lst.sort(reverse=True)
            v, cb = lst[0]
            second = lst[1][0] if len(lst) > 1 else 0
            back = sorted(by_oth[cb], reverse=True)
            if ca in cls_pair or cb in rev:
                continue
            if v >= 1 and v > 2 * second and back[0][1] == ca and (len(back) < 2 or v > 2 * back[1][0]):
                cls_pair[ca] = cb
                rev[cb] = ca
                pair_id[ca] = pair_id_o[cb] = len(pair_id) + 1
                new_pairs += 1
        added = 0
        for a, b in found:
            # unique equal signatures are accepted even when the owners are not a one-to-one class pair
            # (ProGuard merged classes in the mid and lite tiers)
            if a not in meth_pair and b not in set(meth_pair.values()):
                meth_pair[a] = b
                added += 1
        if verbose:
            print("round %d: +%d class pairs, +%d methods (total %d/%d classes, %d methods)" % (
                rnd, new_pairs, added, len(cls_pair), len(ref.info), len(meth_pair)))
        retokenize()
        if not new_pairs and not added:
            break

    # leftover methods inside matched class pairs: equal signature (names ignored), then similarity
    for ca, cb in cls_pair.items():
        ra = {k: m for k, m in ref.methods.items() if k[0] == ca and k not in meth_pair}
        ob = {k: m for k, m in other.methods.items() if k[0] == cb and k not in set(meth_pair.values())}
        # same name+descriptor shape: <clinit>/<init> and library overrides have real names
        for ka in list(ra):
            if ka[1] in ("<clinit>",) or not re.match(r"^m_", ka[1]):
                kb = (cb, ka[1], ka[2])
                if kb in ob and (ka[1] == "<clinit>" or _anon_desc(ka[2], set(ref.info), pair_id) ==
                                 _anon_desc(kb[2], set(other.info), pair_id_o)):
                    meth_pair[ka] = kb
                    del ra[ka]
                    del ob[kb]
        scored = []
        for ka, ma in ra.items():
            for kb, mb in ob.items():
                if len(ma.toks) < 3 or abs(len(ma.toks) - len(mb.toks)) > max(6, len(ma.toks) // 3):
                    continue
                if _anon_desc(ka[2], set(ref.info), pair_id) != _anon_desc(kb[2], set(other.info), pair_id_o):
                    continue
                r = difflib.SequenceMatcher(None, ma.toks, mb.toks, autojunk=False).ratio()
                if r >= 0.75:
                    scored.append((r, ka, kb))
        scored.sort(reverse=True)
        used_a, used_b = set(), set()
        for r, ka, kb in scored:
            if ka in used_a or kb in used_b:
                continue
            nxt = [s for s in scored if (s[1] == ka or s[2] == kb) and s[1:] != (ka, kb)]
            if nxt and nxt[0][0] > r - 0.03:
                continue  # ambiguous
            meth_pair[ka] = kb
            used_a.add(ka)
            used_b.add(kb)

    # fields: walk aligned instructions of matched methods
    fvotes: Dict[Tuple[Tuple[str, str], Tuple[str, str]], int] = Counter()
    for ka, kb in meth_pair.items():
        ma, mb = ref.methods[ka], other.methods[kb]
        sm = difflib.SequenceMatcher(None, ma.toks, mb.toks, autojunk=False)
        for tag, i1, i2, j1, j2 in sm.get_opcodes():
            if tag != "equal":
                continue
            for i, j in zip(range(i1, i2), range(j1, j2)):
                ra, rb = ma.raw[i], mb.raw[j]
                if re.match(r"^(get|put)(field|static) Field ", ra):
                    fa = _MEMBER.match(ra.split("Field ", 1)[1])
                    fb = _MEMBER.match(rb.split("Field ", 1)[1])
                    if fa and fb and fa.group(1) in ref.info and fb.group(1) in other.info:
                        fvotes[((fa.group(1), fa.group(2)), (fb.group(1), fb.group(2)))] += 1
    field_pair: Dict[Tuple[str, str], Tuple[str, str]] = {}
    byf = defaultdict(list)
    for (fa, fb), v in fvotes.items():
        byf[fa].append((v, fb))
    for fa, lst in byf.items():
        lst.sort(reverse=True)
        if len(lst) == 1 or lst[0][0] > 2 * lst[1][0]:
            field_pair[fa] = lst[0][1]

    # classes without code (constant interfaces): pair them through the fields their users share
    cvotes: Dict[Tuple[str, str], int] = Counter()
    for (ca, _), (cb, _) in field_pair.items():
        if ca not in cls_pair and cb not in rev:
            cvotes[(ca, cb)] += 1
    byc = defaultdict(list)
    for (ca, cb), v in cvotes.items():
        byc[ca].append((v, cb))
    for ca, lst in byc.items():
        lst.sort(reverse=True)
        if len(lst) == 1 or lst[0][0] > 2 * lst[1][0]:
            cb = lst[0][1]
            if cb not in rev and ca not in cls_pair:
                cls_pair[ca] = cb
                rev[cb] = ca
    # classes that kept their real name (GloftSORA), and the configuration class
    for ca in ref.info:
        if ca not in cls_pair and ca in other.info and not re.match(r"^(Cls|Ifc)_", ca) and ca not in rev:
            cls_pair[ca] = ca
            rev[ca] = ca
    cfg_a = _config_class(ref)
    cfg_b = _config_class(other)
    if cfg_a and cfg_b and cfg_a not in cls_pair and cfg_b not in rev:
        cls_pair[cfg_a] = cfg_b
        rev[cfg_b] = cfg_a
    # matched classes: pair their static initialisers and constructors by name
    for ca, cb in cls_pair.items():
        for k in [k for k in ref.methods if k[0] == ca and k not in meth_pair and k[1] in ("<clinit>",)]:
            kb = (cb, k[1], k[2])
            if kb in other.methods:
                meth_pair[k] = kb
    # fields of the configuration class: same type sequence -> by position; otherwise by usage votes only
    if cfg_a in cls_pair and cls_pair[cfg_a] == cfg_b:
        fa = [f for f in ref.info[cfg_a].fields]
        fb = [f for f in other.info[cfg_b].fields]
        sm = difflib.SequenceMatcher(None, [f.desc for f in fa], [f.desc for f in fb], autojunk=False)
        for tag, i1, i2, j1, j2 in sm.get_opcodes():
            if tag == "equal":
                for i, j in zip(range(i1, i2), range(j1, j2)):
                    field_pair.setdefault((cfg_a, fa[i].name), (cfg_b, fb[j].name))
    _fill_field_gaps(ref, other, cls_pair, field_pair)
    return cls_pair, meth_pair, field_pair


def _fill_field_gaps(ref, other, cls_pair, field_pair) -> None:
    """Fields keep their declaration order. Between two matched fields, if both builds have the same number
    of fields with identical types in the gap, they correspond one to one."""
    for ca, cb in cls_pair.items():
        fa = ref.info[ca].fields
        fb = other.info[cb].fields
        ia = {f.name: i for i, f in enumerate(fa)}
        ib = {f.name: i for i, f in enumerate(fb)}
        anchors = [(-1, -1)]
        for (c, n), (c2, n2) in sorted(((k, v) for k, v in field_pair.items() if k[0] == ca and v[0] == cb),
                                       key=lambda kv: ia[kv[0][1]]):
            if n in ia and n2 in ib:
                anchors.append((ia[n], ib[n2]))
        anchors.append((len(fa), len(fb)))
        last = anchors[0]
        for cur in anchors[1:]:
            if cur[0] <= last[0] or cur[1] <= last[1]:
                continue  # order violated: ignore this anchor
            ga, gb = cur[0] - last[0] - 1, cur[1] - last[1] - 1
            if ga == gb and ga > 0:
                if all(fa[last[0] + 1 + k].desc == fb[last[1] + 1 + k].desc for k in range(ga)):
                    for k in range(ga):
                        field_pair.setdefault((ca, fa[last[0] + 1 + k].name), (cb, fb[last[1] + 1 + k].name))
            last = cur


def _config_class(b: "Build") -> Optional[str]:
    best = None
    for n, c in b.info.items():
        if len(c.fields) >= 150 and len(c.methods) <= 3:
            if best is None or len(c.fields) > len(b.info[best].fields):
                best = n
    return best


def report(ref: Build, other: Build, cls_pair, meth_pair, field_pair) -> str:
    rm = [k for k, m in ref.methods.items() if re.match(r"^m_", k[1])]
    om = [k for k, m in other.methods.items() if re.match(r"^m_", k[1])]
    rf = sum(len(c.fields) for c in ref.info.values())
    mm = sum(1 for k in meth_pair if re.match(r"^m_", k[1]))
    lines = ["reference %s vs %s" % (ref.build, other.build),
             "classes : %d / %d matched (other build has %d)" % (len(cls_pair), len(ref.info), len(other.info)),
             "methods : %d / %d matched (other build has %d)" % (mm, len(rm), len(om)),
             "fields  : %d / %d matched" % (len(field_pair), rf)]
    return "\n".join(lines)


def run(ref_build: str, other_build: str, verbose: bool = True):
    ref = Build(ref_build)
    other = Build(other_build)
    cp, mp, fp = match(ref, other, verbose=verbose)
    print(report(ref, other, cp, mp, fp))
    return ref, other, cp, mp, fp


_BUILD_CACHE: Dict[str, "Build"] = {}


def _cached_build(name: str) -> "Build":
    if name not in _BUILD_CACHE:
        _BUILD_CACHE[name] = Build(name)
    return _BUILD_CACHE[name]


def propagate(ref_build: str, other_build: str, unify: bool = True, pivot_build: Optional[str] = None) -> str:
    """Write mappings/<other>/90-propagated.names from the reference's names and bytecode matching.

    Human names of the reference are carried over. With `unify`, every other matched member that has no human name yet
    gets the reference's temporary name, and unmatched members get a `u`/`U` prefix, so that the named sources of the
    two builds line up and can be diffed.
    """
    from . import naming
    ref = _cached_build(ref_build)
    other = Build(other_build)
    cp, mp, fp = match(ref, other)
    # second reference: members without a counterpart in the reference get a name shared by every build that matches the
    # pivot (e.g. the touch builds' common code), instead of a per-build `u` name
    pcp, pmp, pfp = {}, {}, {}
    pivot_prefix = "u"
    if pivot_build and pivot_build != ref_build:
        pivot = _cached_build(pivot_build)
        if pivot_build == other_build:
            pcp = {c: c for c in other.info}
            pfp = {(c, f.name): (c, f.name) for c in other.info for f in other.info[c].fields}
            pmp = {(c, m.name, m.desc): (c, m.name, m.desc) for c in other.info for m in other.info[c].methods}
        else:
            pcp, pmp, pfp = match(pivot, other)
        pivot_prefix = "k"
    inv_pc = {b: a for a, b in pcp.items()}
    inv_pf = {b: a for a, b in pfp.items()}
    inv_pm = {(b[0], b[1]): a for a, b in pmp.items()}
    classes, fields, methods = naming.parse_names(ref_build)
    out = ["# GENERATED by `ssasr.py propagate` from %s. Do not edit; fix the reference names instead." % ref_build]
    n_c = n_f = n_m = 0
    mapped_c: Dict[str, str] = {}
    for c, new in sorted(classes.items()):
        if c in cp:
            mapped_c[cp[c]] = new
            out.append("C %s %s" % (cp[c], new))
            n_c += 1
    if unify:
        for ca, cb in sorted(cp.items()):
            if ca not in classes and cb not in mapped_c and cb != "GloftSORA":
                mapped_c[cb] = ca
                out.append("C %s %s" % (cb, ca))
        for cb in sorted(other.info):
            if cb not in mapped_c and cb != "GloftSORA" and re.match(r"^(Cls|Ifc)_", cb):
                pc = inv_pc.get(cb)
                out.append("C %s %s" % (cb, ("K" + pc) if pc else "U" + cb))
    assigned_f: Dict[str, Set[str]] = defaultdict(set)
    mapped_f: Set[Tuple[str, str]] = set()
    for (c, f), new in sorted(fields.items()):
        tgt = fp.get((c, f))
        if tgt and tgt not in mapped_f and new not in assigned_f[tgt[0]]:
            mapped_f.add(tgt)
            assigned_f[tgt[0]].add(new)
            out.append("F %s %s %s" % (tgt[0], tgt[1], new))
            n_f += 1
    taken_m: Set[Tuple[str, str]] = set()
    assigned_m: Dict[str, Set[str]] = defaultdict(set)
    for (c, mname), new in sorted(methods.items()):
        for (kc, kn, kd), (oc, on, od) in mp.items():
            if kc == c and kn == mname and (oc, on) not in taken_m and new not in assigned_m[oc]:
                taken_m.add((oc, on))
                assigned_m[oc].add(new)
                out.append("M %s %s %s" % (oc, on, new))
                n_m += 1
    if unify:
        for (ca, fa), (cb, fb) in sorted(fp.items()):
            if (ca, fa) not in fields and (cb, fb) not in mapped_f and fa not in assigned_f[cb]:
                mapped_f.add((cb, fb))
                assigned_f[cb].add(fa)
                out.append("F %s %s %s" % (cb, fb, fa))
        for cb, ci in sorted(other.info.items()):
            for f in ci.fields:
                if (cb, f.name) not in mapped_f and re.match(r"^[A-Za-z]{1,3}_?\w*$", f.name) and f.name != "length":
                    pf = inv_pf.get((cb, f.name))
                    out.append("F %s %s %s" % (cb, f.name, "k_" + pf[1] if pf else "u_" + f.name))
        for (ca, na, da), (cb, nb, db) in sorted(mp.items()):
            if re.match(r"^m_", na) and (ca, na) not in methods and (cb, nb) not in taken_m and na not in assigned_m[cb]:
                taken_m.add((cb, nb))
                assigned_m[cb].add(na)
                out.append("M %s %s %s" % (cb, nb, na))
        # an override must carry the name of the method it overrides: reuse the new name of a related class
        decided: Dict[Tuple[str, str], Dict[str, str]] = defaultdict(dict)
        for line in out:
            if line.startswith("M "):
                _, oc, on, new = line.split()
                for m in other.info[oc].methods:
                    if m.name == on:
                        decided[(on, m.desc)][oc] = new

        def related(c1: str, c2: str) -> bool:
            def chain(c):
                seen = []
                stack = [c]
                while stack:
                    x = stack.pop()
                    if x in other.info and x not in seen:
                        seen.append(x)
                        stack.append(other.info[x].super_name)
                        stack.extend(other.info[x].interfaces)
                return seen
            return c2 in chain(c1) or c1 in chain(c2)

        for cb, ci in sorted(other.info.items()):
            for m in ci.methods:
                if m.name.startswith("m_") and (cb, m.name) not in taken_m:
                    taken_m.add((cb, m.name))
                    peers = [n for oc, n in decided.get((m.name, m.desc), {}).items() if related(cb, oc)]
                    pm = inv_pm.get((cb, m.name))
                    new = peers[0] if peers else (("k" + pm[1]) if pm else "u" + m.name)
                    decided[(m.name, m.desc)][cb] = new
                    out.append("M %s %s %s" % (cb, m.name, new))
    # two methods that are visible in one another's class chain (the same class, or a class and its superclasses) must not
    # get the same new name with the same parameter list unless they are one method (an override: same temporary name):
    # demote the later one
    def chain_of(c: str) -> List[str]:
        res, stack = [], [c]
        while stack:
            x = stack.pop()
            if x in other.info and x not in res:
                res.append(x)
                stack.append(other.info[x].super_name)
        return res
    chains = {c: chain_of(c) for c in other.info}
    seen: Dict[Tuple[str, str, str], str] = {}
    fixed: List[str] = []
    for line in out:
        if line.startswith("M "):
            _, oc, on, new = line.split()
            descs = [m.desc.split(")")[0] for m in other.info[oc].methods if m.name == on]   # parameters only: Java cannot overload on the return type
            related_classes = set()
            for c in other.info:
                if oc in chains[c] or c in chains[oc]:
                    related_classes.add(c)
            clash = any(seen.get((c, new, dd), on) != on for c in related_classes for dd in descs)
            if clash:
                cand = "u%s" % on
                while any((c, cand, dd) in seen for c in related_classes for dd in descs):
                    cand += "_d"
                line = "M %s %s %s" % (oc, on, cand)
                new = cand
            for dd in descs:
                seen[(oc, new, dd)] = on
        fixed.append(line)
    out = fixed
    # two fields of one class must not end up with the same name (a name carried over from the reference can equal the
    # temporary name another, unmatched field keeps): demote the later one
    taken_names: Dict[str, Set[str]] = defaultdict(set)
    renamed_fields: Dict[Tuple[str, str], str] = {}
    for line in out:
        if line.startswith("F "):
            _, oc, on, new = line.split()
            taken_names[oc].add(new)
    ci_fields = {c: {f.name for f in ci.fields} for c, ci in other.info.items()}
    seen_new: Dict[str, Set[str]] = defaultdict(set)
    fixed = []
    for line in out:
        if line.startswith("F "):
            _, oc, on, new = line.split()
            if new in seen_new[oc]:
                k = 1
                cand = "u" + new
                while cand in seen_new[oc] or cand in taken_names[oc] or cand in ci_fields.get(oc, set()):
                    k += 1
                    cand = "u%d%s" % (k, new)
                line = "F %s %s %s" % (oc, on, cand)
                new = cand
            seen_new[oc].add(new)
        fixed.append(line)
    out = fixed
    d = naming.names_dir(other_build)
    d.mkdir(parents=True, exist_ok=True)
    (d / "90-propagated.names").write_text("\n".join(out) + "\n", encoding="utf-8")
    return "%s: classes %d/%d, fields %d/%d, methods %d/%d named by propagation" % (
        other_build, n_c, len(classes), n_f, len(fields), n_m, len(methods))
