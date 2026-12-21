"""menu-tour smoke for every keypad build (touch builds are skipped)"""
import sys, subprocess
sys.path.insert(0, 'tools')
sys.path.insert(0, 'tools')
from ssasr_tools import paths, smoke
for b in paths.list_builds():
    if b in smoke.SCRIPTS and smoke.SCRIPTS[b] is not smoke.KEYPAD:
        continue
    r = subprocess.run([sys.executable, 'ssasr.py', 'build', '--reference', __import__('ssasr_tools.unify', fromlist=['x']).device_key(b), b], capture_output=True, text=True)
    o = subprocess.run([sys.executable, 'ssasr.py', 'smoke', '--script', 'menus', b], capture_output=True, text=True).stdout
    rows = [l.split() for l in o.split('\n') if l.startswith('  ')]
    print(b.split('_EN')[0][-28:].ljust(28), ' '.join('%s=%s' % (x[0][:2], x[-3]) for x in rows) or o[-150:].replace('\n', ' '), flush=True)
