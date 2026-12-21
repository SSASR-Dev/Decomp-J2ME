"""soak test (smoke --script drive) for one build per code family"""
import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, unify
KEYS = sys.argv[1:] or ['W810', 'C702', 'V8', 'KE970', 'Z140V', 'S40V3A', 'S40V5600KB', 'K1', 'K800I_600KB', 'K750', 'S40V2', 'KG800', 'W300I']
for b in paths.list_builds():
    if unify.device_key(b) in KEYS:
        o = subprocess.run([sys.executable, 'ssasr.py', 'smoke', '--script', 'drive', b], capture_output=True, text=True).stdout
        a = {l.split()[0]: l.split()[1] for l in o.split('\n') if l.strip().startswith(('exceptions_', 'frames_', 'rms_', 'audio_'))}
        print(unify.device_key(b).ljust(14), a or o[-150:].replace('\n', ' '), flush=True)
