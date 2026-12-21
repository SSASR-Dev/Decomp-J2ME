"""Download and locate the pinned external tools (cross-platform)."""
from __future__ import annotations

import hashlib
import json
import os
import shutil
import subprocess
import sys
import urllib.request
import zipfile
from pathlib import Path
from typing import Dict, List, Optional

from . import paths


def _load_lock() -> Dict:
    return json.loads(paths.TOOLS_LOCK.read_text(encoding="utf-8"))


def _save_lock(lock: Dict) -> None:
    paths.TOOLS_LOCK.write_text(json.dumps(lock, indent=2) + "\n", encoding="utf-8")


def sha256_file(path: Path) -> str:
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def find_java() -> str:
    """Return the path of a `java` executable (JAVA_HOME first, then PATH)."""
    home = os.environ.get("JAVA_HOME")
    exe = "java.exe" if os.name == "nt" else "java"
    if home:
        cand = Path(home) / "bin" / exe
        if cand.exists():
            return str(cand)
    found = shutil.which("java")
    if not found:
        raise SystemExit("error: Java (11+) not found. Install a JDK or set JAVA_HOME.")
    return found


def _jdk8_candidates() -> List[Path]:
    cands: List[Path] = []
    for var in ("SSASR_JDK8", "JAVA8_HOME", "JDK8_HOME"):
        if os.environ.get(var):
            cands.append(Path(os.environ[var]))
    for base in (Path("/usr/lib/jvm"), Path("/Library/Java/JavaVirtualMachines"),
                 Path("C:/Program Files/Java"), Path("C:/Program Files/Eclipse Adoptium"),
                 Path("C:/Program Files/Zulu"), Path("C:/Program Files/Amazon Corretto")):
        if base.is_dir():
            for d in sorted(base.iterdir()):
                n = d.name.lower()
                if "8" in n and ("jdk" in n or "java" in n or "openjdk" in n or "corretto" in n):
                    cands.append(d)
                    cands.append(d / "Contents" / "Home")
    return cands


def find_jdk8() -> Path:
    """Home of a JDK 8 (needs javac). It is the newest JDK that can emit
    Java 1.1 class files, which CLDC phones require."""
    exe = "javac.exe" if os.name == "nt" else "javac"
    for home in _jdk8_candidates():
        if (home / "bin" / exe).exists():
            return home
    raise SystemExit("error: JDK 8 not found. Install one or set SSASR_JDK8 to its home directory.")


def find_krak2() -> str:
    for cand in (os.environ.get("KRAK2"), shutil.which("krak2"),
                 str(Path.home() / ".cargo" / "bin" / "krak2"),
                 str(Path.home() / ".local" / "bin" / "krak2")):
        if cand and Path(cand).exists():
            return cand
    raise SystemExit("error: krak2 not found (cargo install krak2, or set KRAK2).")


def java_version() -> str:
    out = subprocess.run([find_java(), "-version"], capture_output=True, text=True)
    return (out.stderr or out.stdout).splitlines()[0]


def setup(names: Optional[List[str]] = None, repin: bool = False) -> None:
    lock = _load_lock()
    paths.TOOLS_BIN.mkdir(parents=True, exist_ok=True)
    changed = False
    for name, spec in lock["tools"].items():
        if names and name not in names:
            continue
        dest = paths.TOOLS_BIN / spec["file"]
        if not dest.exists():
            print("downloading %s %s ..." % (name, spec["version"]))
            tmp = dest.with_suffix(dest.suffix + ".part")
            req = urllib.request.Request(spec["url"], headers={"User-Agent": "ssasr-tools"})
            with urllib.request.urlopen(req) as r, open(tmp, "wb") as f:
                shutil.copyfileobj(r, f)
            tmp.replace(dest)
        digest = sha256_file(dest)
        if not spec["sha256"]:
            spec["sha256"] = digest
            changed = True
            print("  recorded sha256 for %s" % name)
        elif spec["sha256"] != digest:
            if repin and name in (names or []):
                spec["sha256"] = digest
                changed = True
                print("  re-pinned %s to %s" % (name, digest))
            elif spec.get("optional"):
                dest.unlink()
                print("WARNING %s: the download no longer matches the pinned hash (upstream replaced the file). It is only\n"
                      "  needed for `smoke`/`rebuild --stages` that run the emulator. Skipped; to use whatever is published\n"
                      "  now run `python ssasr.py setup freej2me --repin` (the headless driver may need adjusting)." % name)
                continue
            else:
                raise SystemExit("error: sha256 mismatch for %s (expected %s, got %s)"
                                 % (name, spec["sha256"], digest))
        if spec.get("unzip"):
            target = paths.TOOLS_BIN / name
            if not target.exists():
                with zipfile.ZipFile(dest) as z:
                    z.extractall(target)
        print("ok  %-15s %s" % (name, spec["version"]))
    if changed:
        _save_lock(lock)
    print("java:", java_version())


def tool_jar(name: str) -> Path:
    spec = _load_lock()["tools"][name]
    p = paths.TOOLS_BIN / spec["file"]
    if not p.exists():
        raise SystemExit("error: tool %s missing, run: python ssasr.py setup" % name)
    return p


def run_jar(name: str, args: List[str], **kw) -> subprocess.CompletedProcess:
    cmd = [find_java(), "-Xmx2g", "-jar", str(tool_jar(name))] + [str(a) for a in args]
    return subprocess.run(cmd, capture_output=True, text=True, errors="replace", **kw)
