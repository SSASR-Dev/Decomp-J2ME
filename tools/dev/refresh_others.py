"""snapshot, build from the reference and smoke-test every build without a device profile"""
import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify, devices
builds = [b for b in paths.list_builds() if not (devices.DEVICES / (unify.device_key(b) + '.json')).exists()]
def run(*c): return subprocess.run([sys.executable, 'ssasr.py'] + list(c), capture_output=True, text=True).returncode == 0
if '--rename' in sys.argv:       # after `uniq`: propagate names from W810/KU990, then name
    for b in builds:
        ok = (run('propagate', 'W810', '--pivot', 'KU990', b) and run('name', b)) or (run('propagate', 'W810', b) and run('name', b))
        p = paths.WORK / 'named' / b / 'fixups.log'
        print('NAME', unify.device_key(b), [l for l in p.read_text().split('\n') if l.startswith('compile:')][-1:] if p.exists() else 'no log', flush=True)
for b in builds:
    p = paths.WORK / 'named' / b / 'fixups.log'
    if not p.exists() or '0 errors remaining' not in p.read_text():
        print('SKIP', unify.device_key(b), flush=True); continue
    subprocess.run([sys.executable, 'ssasr.py', 'snapshot', b], capture_output=True)
    k = unify.device_key(b)
    r = subprocess.run([sys.executable, 'ssasr.py', 'build', '--reference', k, b], capture_output=True, text=True)
    if r.returncode:
        print('BUILD FAILED', k, r.stdout[-200:].replace('\n', ' | '), flush=True); continue
    o = subprocess.run([sys.executable, 'ssasr.py', 'smoke', b], capture_output=True, text=True).stdout
    rows = [l.split() for l in o.split('\n') if l.startswith('  ')]
    print('SMOKE', k, ' '.join('%s=%s' % (x[0][:2], x[-3]) for x in rows) or o[-200:].replace('\n', ' '), flush=True)
