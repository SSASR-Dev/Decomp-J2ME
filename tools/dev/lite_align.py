"""Align the lite-tier builds' names with K1 (propagate K1 -> build, name) and report compile state."""
import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify
KEYS = sys.argv[2:] or ['K750', 'S60V2', 'V3', 'U8360', 'U880', 'L6', 'SGHE250', 'SGHJ700', 'U8330', 'S40V3', 'S40V2AN5200', 'S40V3AN5000D', 'D900', 'V3X', 'U600']
BASE = sys.argv[1] if len(sys.argv) > 1 else 'K1'
bs = {unify.device_key(b): b for b in paths.list_builds()}
for k in KEYS:
    b = bs[k]
    subprocess.run([sys.executable, 'ssasr.py', 'propagate', BASE, b], capture_output=True)
    r = subprocess.run([sys.executable, 'ssasr.py', 'name', b], capture_output=True, text=True)
    p = paths.WORK / 'named' / b / 'fixups.log'
    print(k, [l for l in p.read_text().split('\n') if l.startswith('compile:')][-1:] if p.exists() else r.stdout[-200:], flush=True)
