"""Drive FreeJ2ME-Plus (AWT frontend) for smoke tests: keys in, window screenshots out.

Linux/X11 only for now (uses xdotool and ImageMagick `import`). On Wayland the
emulator runs under XWayland, which is fine. A headless, cross-platform driver
is a TODO.
"""
from __future__ import annotations

import shutil
import subprocess
import time
from pathlib import Path
from typing import List, Optional, Tuple

from . import paths, toolchain


def _need(cmd: str) -> str:
    p = shutil.which(cmd)
    if not p:
        raise SystemExit("error: %s not found (needed for emulator smoke tests)" % cmd)
    return p


def emulator_jar() -> Path:
    hits = list((paths.TOOLS_BIN / "freej2me").rglob("freej2me_plus.jar"))
    if not hits:
        raise SystemExit("error: FreeJ2ME-Plus missing, run: python ssasr.py setup freej2me")
    return hits[0]


class Emu:
    def __init__(self, jar: Path, width: int, height: int, outdir: Path):
        self.jar, self.w, self.h, self.out = jar, width, height, outdir
        self.proc: Optional[subprocess.Popen] = None
        self.wid: Optional[str] = None
        outdir.mkdir(parents=True, exist_ok=True)
        self.shots: List[Path] = []

    def start(self, timeout: float = 40.0) -> None:
        def windows():
            res = subprocess.run([_need("xdotool"), "search", "--onlyvisible", "--name", "FreeJ2ME"],
                                 capture_output=True, text=True)
            return set(res.stdout.split())

        before = windows()
        log = open(self.out / "emulator.log", "w")
        # FreeJ2ME writes rms/, config/ and freej2me_system/ into its working directory. A fresh
        # directory per run keeps the repository clean and every test starts with empty save data.
        cwd = self.out / "emu"
        if cwd.exists():
            shutil.rmtree(cwd)
        cwd.mkdir(parents=True)
        self.proc = subprocess.Popen(
            [toolchain.find_java(), "-jar", str(emulator_jar()), str(self.jar.resolve()), str(self.w), str(self.h)],
            stdout=log, stderr=subprocess.STDOUT, cwd=str(cwd))
        end = time.time() + timeout
        while time.time() < end:
            new = windows() - before
            if new:
                self.wid = sorted(new)[-1]
                time.sleep(1.0)
                return
            time.sleep(0.5)  # note: FreeJ2ME may re-exec itself, so don't stop when proc exits
        raise RuntimeError("emulator window did not appear (see %s)" % (self.out / "emulator.log"))

    def _x(self, *args: str) -> None:
        subprocess.run([_need("xdotool")] + list(args), check=False)

    def key(self, name: str, hold: float = 0.12, settle: float = 0.6) -> None:
        # Under KDE/Wayland only a real activation + XTEST key reaches the XWayland window
        # (XSendEvent and click-to-focus were tried and do not work).
        self._x("windowactivate", "--sync", self.wid)
        self._x("keydown", name)
        time.sleep(hold)
        self._x("keyup", name)
        time.sleep(settle)

    def hold(self, name: str, seconds: float) -> None:
        self._x("windowactivate", "--sync", self.wid)
        self._x("keydown", name)
        time.sleep(seconds)
        self._x("keyup", name)
        time.sleep(0.3)

    def click(self, x: int = 60, y: int = 120) -> None:
        """Click inside the window; under Wayland this is what gives it input focus."""
        self._x("mousemove", "--window", self.wid, str(x), str(y), "click", "1")
        time.sleep(0.5)

    def wait(self, seconds: float) -> None:
        time.sleep(seconds)

    def shot(self, name: str) -> Path:
        dest = self.out / (name + ".png")
        subprocess.run([_need("import"), "-window", self.wid, str(dest)], check=True)
        self.shots.append(dest)
        return dest

    def stop(self) -> None:
        if self.wid:
            res = subprocess.run([_need("xdotool"), "getwindowpid", self.wid], capture_output=True, text=True)
            if res.stdout.strip().isdigit():
                subprocess.run(["kill", res.stdout.strip()], check=False)
        if self.proc and self.proc.poll() is None:
            self.proc.terminate()
            try:
                self.proc.wait(5)
            except subprocess.TimeoutExpired:
                self.proc.kill()


def run_script(jar: Path, size: Tuple[int, int], steps: List[Tuple], outdir: Path) -> List[Path]:
    """steps: ("wait", s) | ("key", name[, count]) | ("shot", name)."""
    emu = Emu(jar, size[0], size[1], outdir)
    emu.start()
    try:
        for st in steps:
            if st[0] == "wait":
                emu.wait(st[1])
            elif st[0] == "key":
                for _ in range(st[2] if len(st) > 2 else 1):
                    emu.key(st[1])
            elif st[0] == "hold":
                emu.hold(st[1], st[2])
            elif st[0] == "click":
                emu.click(*st[1:])
            elif st[0] == "shot":
                emu.shot(st[1])
    finally:
        emu.stop()
    return emu.shots
