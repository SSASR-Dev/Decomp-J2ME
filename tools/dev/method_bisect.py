"""Method-level hybrid: class X from the renamed original, but a subset of method bodies taken from the recompiled class."""
import sys, re, shutil, subprocess, os
sys.path.insert(0, 'tools')
from pathlib import Path
from ssasr_tools import paths, package, headless, smoke, toolchain, devices, unify

key, cls, upto = sys.argv[1], sys.argv[2], int(sys.argv[3])
b = next(x for x in paths.list_builds() if key in x)
orig_dir = paths.WORK / 'named' / (b + '.classes')
new_dir = paths.WORK / 'built' / b
k = toolchain.find_krak2()
mm = paths.WORK / 'np' / 'mm'; mm.mkdir(parents=True, exist_ok=True)
subprocess.run([k, 'dis', str(orig_dir / (cls + '.class')), '-o', str(mm / 'orig.j')], capture_output=True, check=True)
subprocess.run([k, 'dis', str(new_dir / (cls + '.class')), '-o', str(mm / 'new.j')], capture_output=True, check=True)


def split(text):
    lines = text.split('\n')
    head, methods, order, cur, name, tail = [], {}, [], None, None, []
    for ln in lines:
        if ln.startswith('.method '):
            m = re.match(r"\.method (?:\w+ )*?(\S+ : \S+)", ln)
            name = m.group(1); cur = [ln]; continue
        if cur is not None:
            cur.append(ln)
            if ln.startswith('.end method'):
                methods[name] = cur; order.append(name); cur = None
            continue
        if not order and cur is None:
            head.append(ln)
        elif ln.strip():
            tail.append(ln)
    return head, methods, order, tail


oh, om, oo, otail = split((mm / 'orig.j').read_text())
nh, nm, no, _nt = split((mm / 'new.j').read_text())
common = [m for m in oo if m in nm]
print('methods:', len(oo), len(no), 'common', len(common), flush=True)
cfg = {n: v for t, n, v in devices.load(unify.device_key(b))['fields']}
size = (int(cfg['screenWidth']), int(cfg['screenHeight']))
steps = []; c = 0
for st in smoke.SCRIPTS.get(b, smoke.KEYPAD):
    steps.append(st)
    if st[0] == 'shot':
        c += 1
        if c == upto: break


def stage(jar, tag):
    d = paths.WORK / 'np' / 'stg' / tag; shutil.rmtree(d, ignore_errors=True); d.mkdir(parents=True)
    shutil.copy(jar, d / 'a.jar'); return d / 'a.jar'


def run(take, tag):
    out_lines = list(oh)
    # insert methods in original order, taking bodies from the new class for names in `take`
    text = '\n'.join(out_lines) + '\n' + '\n'.join('\n'.join(nm[m] if m in take else om[m]) for m in oo) + '\n' + '\n'.join(otail) + '\n'
    j = mm / (tag + '.j')
    j.write_text(text)
    h = paths.WORK / 'np' / 'hybrid' / ('mm_' + tag); shutil.rmtree(h, ignore_errors=True); shutil.copytree(orig_dir, h)
    r = subprocess.run([k, 'asm', str(j), '-o', str(h / (cls + '.class'))], capture_output=True, text=True)
    if r.returncode:
        raise SystemExit('asm failed: ' + r.stderr[-400:])
    package.package(b, classes=h)
    return headless.run_script(stage(paths.ROOT / 'dist' / (b + '.jar'), tag), size, steps, paths.WORK / 'np' / 'stg' / tag)[-1]


ctl = run(set(), 'ctl')
d_all = smoke._differing_pixels(ctl, run(set(common), 'all'))
print('control vs all-new-methods:', d_all, flush=True)
cand = list(common)
while len(cand) > 1 and d_all > 1000:
    half = cand[:len(cand) // 2]
    d = smoke._differing_pixels(ctl, run(set(half), 'h'))
    print(len(cand), 'first half ->', d, flush=True)
    if d > 1000:
        cand = half
    else:
        other = cand[len(cand) // 2:]
        d2 = smoke._differing_pixels(ctl, run(set(other), 'h2'))
        print(len(cand), 'second half ->', d2, flush=True)
        if d2 > 1000:
            cand = other
        else:
            print('needs a combination of methods from both halves'); break
print('culprit candidates:', cand)
