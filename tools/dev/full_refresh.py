import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify, devices
builds = [b for b in paths.list_builds() if (devices.DEVICES / (unify.device_key(b) + '.json')).exists()]
for b in builds:
    subprocess.run([sys.executable, 'ssasr.py', 'name', b], capture_output=True)
    log = (paths.WORK / 'named' / b / 'fixups.log').read_text()
    comp = [l for l in log.split('\n') if l.startswith('compile:')][-1:]
    rgb = log.count('restored the RGB')
    print('NAME', unify.device_key(b), comp, 'rgbfix', rgb, flush=True)
r = subprocess.run([sys.executable, 'ssasr.py', 'snapshot'] + builds, capture_output=True, text=True)
print(r.stdout[-300:], flush=True)
for b in builds:
    k = unify.device_key(b)
    if k in ('W810', 'KU990'):
        continue
    subprocess.run([sys.executable, 'ssasr.py', 'build', '--reference', k, b], capture_output=True)
    o = subprocess.run([sys.executable, 'ssasr.py', 'smoke', b], capture_output=True, text=True).stdout
    rows = [l.split() for l in o.split('\n') if l.startswith('  ')]
    print('SMOKE', k, ' '.join('%s=%s' % (x[0][:2], x[-3]) for x in rows), flush=True)
