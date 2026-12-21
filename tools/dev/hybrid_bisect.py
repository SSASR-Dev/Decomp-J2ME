"""Hybrid jars: original bytecode (renamed) with some classes replaced by the recompiled source; compare the main menu."""
import sys, shutil, subprocess
sys.path.insert(0, 'tools')
from pathlib import Path
from ssasr_tools import paths, package, headless, smoke

key = sys.argv[1]
b = next(x for x in paths.list_builds() if key in x)
orig_cls = paths.WORK / 'named' / (b + '.classes')
new_cls = paths.WORK / 'built' / b
import os
_sc = smoke.SCRIPTS.get(b, smoke.KEYPAD)
if _sc and os.environ.get("UPTO"):
    n = int(os.environ["UPTO"]); k = 0; STEPS = []
    for st in _sc:
        STEPS.append(st)
        if st[0] == "shot":
            k += 1
            if k == n: break
else:
    STEPS = [("wait", 14), ("key", "Return"), ("wait", 8), ("key", "Return"), ("wait", 3), ("shot", "03_main_menu")]
from ssasr_tools import devices, unify
_cfg = {n: v for t, n, v in devices.load(unify.device_key(b))['fields']}
size = smoke.SIZES.get(b) or (int(_cfg['screenWidth']), int(_cfg['screenHeight']))


def run(tag, replace):
    h = paths.WORK / 'np' / 'hybrid' / tag
    shutil.rmtree(h, ignore_errors=True)
    shutil.copytree(orig_cls, h)
    for r in replace:
        for f in new_cls.glob(r + '*.class'):
            if f.stem == r or f.stem.startswith(r + '$'):
                shutil.copy(f, h / f.name)
    package.package(b, classes=h)
    jar = paths.ROOT / 'dist' / (b + '.jar')
    out = paths.WORK / 'np' / 'hyb_out' / tag
    shots = headless.run_script(jar, size, STEPS, out)
    return shots[-1]


ref = run('none', [])
names = sorted(p.stem for p in orig_cls.glob('*.class') if '$' not in p.stem) if len(sys.argv) < 3 else sys.argv[2:]
print('control (all original): ', end='')
ctl = paths.WORK / 'np' / 'hyb_out' / 'ref.png'
shutil.copy(ref, ctl)
import os
allnames = sorted(p.stem for p in orig_cls.glob('*.class') if '$' not in p.stem)
if os.environ.get("INVERSE"):
    print('all replaced:', smoke._differing_pixels(ctl, run('c_all', allnames)), flush=True)
for n in names:
    s = run('c_' + n, [x for x in allnames if x != n] if os.environ.get("INVERSE") else [n])
    print(n, smoke._differing_pixels(ctl, s), flush=True)
