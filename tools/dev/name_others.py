"""name every build that has no device profile (mid/lite tiers) and report the remaining compile errors."""
import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify, devices
for b in paths.list_builds():
    if (devices.DEVICES / (unify.device_key(b) + '.json')).exists():
        continue
    r = subprocess.run([sys.executable, 'ssasr.py', 'name', b], capture_output=True, text=True)
    p = paths.WORK / 'named' / b / 'fixups.log'
    comp = [l for l in p.read_text().split('\n') if l.startswith('compile:')][-1:] if p.exists() else ['no log: ' + r.stdout[-120:].replace('\n', ' ')]
    print(unify.device_key(b), b, comp, flush=True)
