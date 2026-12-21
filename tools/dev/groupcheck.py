import sys, subprocess, json
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify, devices
ref = sys.argv[1]; keys = sys.argv[2:]
for b in paths.list_builds():
    k = unify.device_key(b)
    if k not in keys: continue
    r = subprocess.run([sys.executable, 'ssasr.py', 'build', '--reference', ref, b], capture_output=True, text=True)
    if r.returncode:
        print(k, 'BUILD FAILED', r.stdout[-300:].replace('\n', ' | '), flush=True); continue
    r = subprocess.run([sys.executable, 'ssasr.py', 'smoke', b], capture_output=True, text=True)
    rows = [l.split() for l in r.stdout.split('\n') if l.startswith('  ')]
    print(k, ' '.join('%s=%s' % (x[0][:2], x[-3]) for x in rows) or r.stdout[-200:], flush=True)
