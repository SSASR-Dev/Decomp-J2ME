import sys; sys.path.insert(0,'tools')
from ssasr_tools import paths, autofix, compile as comp
b=next(x for x in paths.list_builds() if sys.argv[1] in x)
src=paths.WORK/'named'/b/'src'
code,log=comp.javac(sorted(src.rglob('*.java')), paths.WORK/'np'/'errcls'/'e')
for e in autofix.parse_errors(log): print(f"{e.path.name[:12]}:{e.line} c{e.col} {e.msg[:60]} | {e.src.strip()[:120]}")
