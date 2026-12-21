"""Phase 3/8: assemble a runnable, preverified MIDlet JAR from compiled classes.

Resources and the manifest are taken from the original JAR for now. Later
phases replace them with the rebuilt packs and a generated manifest.
"""
from __future__ import annotations

import subprocess
import zipfile
from pathlib import Path

from . import compile as comp
from . import paths, toolchain


def _proguard_jar() -> Path:
    base = paths.TOOLS_BIN / "proguard"
    hits = list(base.rglob("proguard.jar"))
    if not hits:
        raise SystemExit("error: proguard.jar not found, run: python ssasr.py setup proguard")
    return hits[0]


def write_jad(build: str, jar: Path) -> Path:
    """dist/<build>.jad: the original JAD with the real JAR size; the download URL of the original site is dropped.
    Builds that never had a JAD (s60v2) get one generated from the manifest."""
    src = paths.jad_path(build)
    if src.exists():
        lines = [ln for ln in src.read_text(encoding="utf-8", errors="replace").replace("\r\n", "\n").split("\n") if ln.strip()]
    else:
        with zipfile.ZipFile(paths.jar_path(build)) as z:
            lines = [ln for ln in z.read("META-INF/MANIFEST.MF").decode("utf-8", "replace").replace("\r\n", "\n").split("\n")
                     if ln.strip() and not ln.startswith(("Manifest-Version", "Created-By"))]
    lines = [ln for ln in lines if not ln.startswith(("MIDlet-Jar-URL", "MIDlet-Jar-Size"))]
    lines.append("MIDlet-Jar-URL: %s" % jar.name)
    lines.append("MIDlet-Jar-Size: %d" % jar.stat().st_size)
    out = jar.with_suffix(".jad")
    out.write_text("\r\n".join(lines) + "\r\n", encoding="utf-8", newline="")
    return out


def package(build: str, *, preverify: bool = True, classes: Path = None) -> Path:
    classes = classes or paths.WORK / "compiled" / build
    if not classes.exists():
        raise SystemExit("error: compile %s first" % build)
    dist = paths.ROOT / "dist"
    dist.mkdir(exist_ok=True)
    raw = paths.WORK / "package" / (build + ".raw.jar")
    raw.parent.mkdir(parents=True, exist_ok=True)

    with zipfile.ZipFile(paths.jar_path(build)) as zin, \
            zipfile.ZipFile(raw, "w", zipfile.ZIP_DEFLATED) as zout:
        for info in zin.infolist():
            if info.is_dir() or info.filename.endswith(".class"):
                continue
            zout.writestr(info.filename, zin.read(info.filename))
        for f in sorted(classes.rglob("*.class")):
            zout.write(f, f.relative_to(classes).as_posix())

    out = dist / (build + ".jar")
    if not preverify:
        raw.replace(out)
        write_jad(build, out)
        return out

    cfg = paths.WORK / "package" / (build + ".pro")
    libs = comp.bootclasspath().split(":" if ":" in comp.bootclasspath() and ";" not in comp.bootclasspath() else ";")
    lines = ["-injars %s" % raw, "-outjars %s" % out]
    lines += ["-libraryjars %s" % lib for lib in libs]
    lines += ["-microedition", "-dontshrink", "-dontoptimize", "-dontobfuscate", "-dontwarn",
              "-keepattributes *",
              "-keep public class * extends javax.microedition.midlet.MIDlet", "-ignorewarnings"]
    cfg.write_text("\n".join(lines) + "\n", encoding="utf-8")
    if out.exists():
        out.unlink()
    res = subprocess.run([toolchain.find_java(), "-jar", str(_proguard_jar()), "@" + str(cfg)],
                         capture_output=True, text=True, errors="replace")
    if res.returncode != 0 or not out.exists():
        raise SystemExit("ProGuard failed:\n%s" % (res.stdout + res.stderr)[-3000:])
    write_jad(build, out)
    return out
