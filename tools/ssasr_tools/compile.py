"""Phase 3: compile Java source against the CLDC/MIDP stub APIs with JDK 8."""
from __future__ import annotations

import os
import re
import shutil
import subprocess
from collections import Counter
from pathlib import Path
from typing import Dict, List, Tuple

from . import paths, toolchain

STUB_LIBS = ["cldcapi11", "midpapi20", "mmapi", "nokiaui"]


def bootclasspath(cldc: str = "cldcapi11") -> str:
    libs = [cldc if x.startswith("cldcapi") else x for x in STUB_LIBS]
    return os.pathsep.join(str(toolchain.tool_jar(x)) for x in libs)


def javac(sources: List[Path], out: Path, *, cldc: str = "cldcapi11",
          source: str = "1.3", target: str = "1.1", max_errors: int = 100000) -> Tuple[int, str]:
    jdk = toolchain.find_jdk8()
    exe = jdk / "bin" / ("javac.exe" if os.name == "nt" else "javac")
    if out.exists():
        shutil.rmtree(out)  # javac never removes stale classes
    out.mkdir(parents=True, exist_ok=True)
    argfile = out.parent / (out.name + ".sources")
    argfile.write_text("\n".join('"%s"' % p.as_posix() for p in sources), encoding="utf-8")
    cmd = [str(exe), "-nowarn", "-g:none", "-Xmaxerrs", str(max_errors), "-encoding", "UTF-8",
           "-source", source, "-target", target, "-bootclasspath", bootclasspath(cldc),
           "-d", str(out), "@" + str(argfile)]
    res = subprocess.run(cmd, capture_output=True, text=True, errors="replace")
    return res.returncode, (res.stderr or "") + (res.stdout or "")


_ERR = re.compile(r"^(.*?\.java):(\d+): error: (.*)$", re.M)


def summarise(log: str, top: int = 12) -> str:
    errs = _ERR.findall(log)
    kinds = Counter(re.sub(r"\d+", "N", re.sub(r"\b(?:Cls|Ifc)_\w+|\b\w+_\w+\b", "X", m)) for _, _, m in errs)
    files = Counter(Path(f).name for f, _, _ in errs)
    lines = ["%d errors in %d files" % (len(errs), len(files)), "-- by kind"]
    lines += ["%5d  %s" % (n, k) for k, n in kinds.most_common(top)]
    lines += ["-- by file"]
    lines += ["%5d  %s" % (n, k) for k, n in files.most_common(top)]
    return "\n".join(lines)


def compile_tree(tree: Path, build: str, **kw) -> Tuple[int, str]:
    sources = sorted(tree.rglob("*.java"))
    out = paths.WORK / "compiled" / build
    return javac(sources, out, **kw)
