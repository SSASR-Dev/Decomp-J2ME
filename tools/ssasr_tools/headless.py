"""Headless emulator runs: tools/java/HeadlessDriver.java drives FreeJ2ME-Plus without a window or desktop input.

Cross-platform (needs only Java); screenshots are the LCD buffer, so they do not depend on window decorations or focus.
Colours in these PNGs are not faithful to the AWT frontend, but identical code gives identical pixels, which is what
the original-vs-rebuilt comparison needs.
"""
from __future__ import annotations

import os
import subprocess
from pathlib import Path
from typing import List, Tuple

from . import emu, paths, toolchain

SRC = paths.TOOLS / "java" / "HeadlessDriver.java"
OUT = paths.TOOLS_BIN / "headless"
KEYMAP = {"Return": "Return", "Up": "Up", "Down": "Down", "Left": "Left", "Right": "Right", "KP_5": "5",
          "KP_4": "4", "KP_6": "6", "KP_8": "8", "KP_2": "2", "SoftLeft": "SoftLeft", "SoftRight": "SoftRight"}


def ensure_driver() -> None:
    cls = OUT / "HeadlessDriver.class"
    if cls.exists() and cls.stat().st_mtime >= SRC.stat().st_mtime:
        return
    OUT.mkdir(parents=True, exist_ok=True)
    jdk = toolchain.find_jdk8()
    javac = jdk / "bin" / ("javac.exe" if os.name == "nt" else "javac")
    res = subprocess.run([str(javac), "-nowarn", "-cp", str(emu.emulator_jar()), "-d", str(OUT), str(SRC)],
                         capture_output=True, text=True)
    if res.returncode:
        raise SystemExit("cannot compile HeadlessDriver:\n" + res.stderr)


def to_script(steps: List[Tuple]) -> str:
    lines = []
    for st in steps:
        if st[0] == "wait":
            lines.append("wait %d" % int(st[1] * 1000))
        elif st[0] == "key":
            for _ in range(st[2] if len(st) > 2 else 1):
                lines.append("key %s" % KEYMAP[st[1]])
        elif st[0] == "hold":
            lines.append("key %s %d" % (KEYMAP[st[1]], int(st[2] * 1000)))
        elif st[0] == "tap":
            lines.append("tap %d %d" % (st[1], st[2]))
        elif st[0] == "drag":
            lines.append("drag %d %d %d %d" % st[1:5])
        elif st[0] == "shot":
            lines.append("shot %s" % st[1])
    return "\n".join(lines) + "\n"


def run_script(jar: Path, size: Tuple[int, int], steps: List[Tuple], outdir: Path, extra_cp: Path = None) -> List[Path]:
    ensure_driver()
    outdir.mkdir(parents=True, exist_ok=True)
    script = outdir / "script.txt"
    script.write_text(to_script(steps), encoding="utf-8")
    cwd = outdir / "emu"          # FreeJ2ME keeps save data and settings in its working directory
    if cwd.exists():
        import shutil
        shutil.rmtree(cwd)
    cwd.mkdir()
    cp = os.pathsep.join(([str(extra_cp)] if extra_cp else []) + [str(emu.emulator_jar()), str(OUT)])
    res = subprocess.run([toolchain.find_java(), "-Djava.awt.headless=true", "-cp", cp, "HeadlessDriver",
                          str(jar.resolve()), str(size[0]), str(size[1]), str(script.resolve()), str(outdir.resolve())],
                         cwd=str(cwd), capture_output=True, text=True, errors="replace")
    (outdir / "driver.log").write_text(res.stdout + res.stderr, encoding="utf-8")
    if res.returncode:
        raise RuntimeError("HeadlessDriver failed (%d), see %s" % (res.returncode, outdir / "driver.log"))
    return [outdir / (st[1] + ".png") for st in steps if st[0] == "shot"]
