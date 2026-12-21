import sys,subprocess; sys.path.insert(0,'tools')
from ssasr_tools import paths, unify
for b in paths.list_builds():
    k=unify.device_key(b)
    if k in sys.argv[1:]:
        subprocess.run([sys.executable,'ssasr.py','name',b],capture_output=True)
        log=(paths.WORK/'named'/b/'fixups.log').read_text()
        print(k,[l for l in log.split('\n') if l.startswith('compile:')][-1:],flush=True)
