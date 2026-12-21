"""sound-sequence smoke for every keypad build"""
import sys, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, smoke
for b in paths.list_builds():
    if b in smoke.SCRIPTS and smoke.SCRIPTS[b] is not smoke.KEYPAD:
        continue
    o = subprocess.run([sys.executable, 'ssasr.py', 'smoke', '--script', 'sound', b], capture_output=True, text=True).stdout
    a = {l.split()[0]: l.split()[1] for l in o.split('\n') if l.strip().startswith('audio_')}
    print(b.split('_EN')[0][-30:].ljust(30), a or o[-150:].replace('\n', ' '), flush=True)
