"""Emulator smoke test: run the same key script on the original and the rebuilt JAR
and compare the screenshots taken at each milestone."""
from __future__ import annotations

import subprocess
from pathlib import Path
from typing import Dict, List, Tuple

from . import emu, paths

# Screen sizes handed to the emulator (the games adapt to them).
SIZES: Dict[str, Tuple[int, int]] = {
    "SonicRacing_SonyEricsson_W810_EN_IGP_EU_116": (176, 220),
    "SonicRacing_1M_LG_KU990_EN_IGP_EU_TS_117": (400, 240),
    "SonicRacing_SonyEricsson_C702_EN_IGP_EU_116_C905": (240, 320),
    "SonicRacing_SonyEricsson_P100_EN_IGP_EU_TS_100_SATIO": (640, 360),
    "SonicRacing_Samsung_GT_S8000_EN_IGP_EU_TS_128": (800, 480),
    "SonicRacing_Sony_Ericsson_X1_EN_IGP_EU_TS_122": (800, 480),
    "SonicRacing_Samsung_SGH_F480_EN_IGP_EU_TS_116": (320, 240),
    "SonicAndSEGAAll-StarsRacing_s40v6-C3-00": (320, 240),
    "SonicRacing_SonyEricsson_Kurara_EN_IGP_EU_TS_101_Vivaz": (640, 360),
}

# Keypad profile. Milestone names double as screenshot names.
KEYPAD: List[Tuple] = [
    # every run starts with empty save data, so the first Play asks "Play the tutorial?"
    ("wait", 14), ("shot", "01_sound_prompt"),
    ("key", "Return"), ("wait", 8), ("shot", "02_title"),
    ("key", "Return"), ("wait", 3), ("shot", "03_main_menu"),
    ("key", "Return"), ("wait", 3), ("shot", "04_tutorial_prompt"),
    ("key", "Down"), ("key", "Return"), ("wait", 12), ("shot", "05_tutorial_loaded"),
    ("key", "KP_5"), ("wait", 8), ("shot", "06_race_welcome"),
    ("key", "KP_5"), ("wait", 3), ("shot", "07_race_first_hint"),
    ("hold", "Up", 4.0), ("shot", "08_race_accelerating"),
    ("hold", "Left", 2.0), ("shot", "09_race_steering"),
    ("hold", "Up", 5.0), ("shot", "10_race_later"),
]


# Menu tour for keypad builds: static screens (Options, Help, About) compare far more reliably than a running race.
MENUS: List[Tuple] = [
    ("wait", 14), ("key", "Return"), ("wait", 8), ("key", "Return"), ("wait", 3), ("shot", "01_main_menu"),
    ("key", "Down"), ("key", "Return"), ("wait", 3), ("shot", "02_options"),
    ("key", "Down"), ("wait", 1), ("shot", "03_options_item2"),
    ("key", "SoftRight"), ("wait", 3), ("shot", "04_back_to_main"),
    ("key", "Down"), ("key", "Return"), ("wait", 3), ("shot", "05_help_1"),
    ("key", "Down"), ("wait", 1), ("shot", "06_help_2"),
    ("key", "SoftRight"), ("wait", 3), ("key", "Down"), ("key", "Return"), ("wait", 3), ("shot", "07_about"),
    ("key", "SoftRight"), ("wait", 3), ("shot", "08_back_again"),
]

# Same as the boot-and-race script but with sound switched on (Down + Return at the "Do you want sound?" prompt); the
# emulator's audio player is instrumented, so the sequence of sounds can be compared (`smoke --script sound`).
SOUND: List[Tuple] = [
    ("wait", 14), ("shot", "01_sound_prompt"),
    ("key", "Down"), ("key", "Return"), ("wait", 8), ("shot", "02_title"),
    ("key", "Return"), ("wait", 3), ("shot", "03_main_menu"),
    ("key", "Return"), ("wait", 3), ("shot", "04_tutorial_prompt"),
    ("key", "Down"), ("key", "Return"), ("wait", 12), ("shot", "05_tutorial_loaded"),
    ("key", "KP_5"), ("wait", 8), ("shot", "06_race_welcome"),
    ("key", "KP_5"), ("wait", 3), ("shot", "07_race_first_hint"),
    ("hold", "Up", 6.0), ("shot", "08_race_accelerating"),
    ("hold", "Left", 3.0), ("hold", "Up", 6.0), ("shot", "09_race_later"),
]


def rms_differences(a: Path, b: Path) -> int:
    """Number of record-store files that differ between two emulator working directories (`.rms` metadata compared
    without its date/time stamps; the game's own records are the `.N` files)."""
    import json
    def load(root: Path):
        res = {}
        for f in sorted((root / "rms").rglob("*")) if (root / "rms").exists() else []:
            if not f.is_file():
                continue
            data = f.read_bytes()
            if f.suffix == ".rms":
                try:
                    j = json.loads(data.decode("utf-8"))
                    data = json.dumps({k: v for k, v in j.items() if not any(w in k.lower() for w in ("date", "time", "modified"))}, sort_keys=True).encode()
                except ValueError:
                    pass
            res[f.relative_to(root).as_posix()] = data
        return res
    ra, rb = load(a), load(b)
    return sum(1 for k in set(ra) | set(rb) if ra.get(k) != rb.get(k))


# Soak test: sound on, tutorial race, then two minutes of fixed driving input. The comparison is "no exception in the log and
# the picture keeps changing", not pixel equality (the race is real-time).
DRIVE: List[Tuple] = SOUND[:-3] + [("hold", "Up", 8.0), ("shot", "08_drive_a")] + [
    st for i in range(6) for st in (("hold", "Left", 2.0), ("hold", "Up", 6.0), ("hold", "Right", 2.0), ("hold", "Up", 6.0),
                                    ("shot", "09_drive_%d" % i))]


def exceptions_in(log: Path) -> int:
    return sum(1 for ln in log.read_text(errors="replace").split("\n") if "Exception" in ln or ln.startswith("Caused by"))


def audio_events(log: Path) -> List[str]:
    """AUDIO_* events (event, content type, size) from a driver.log, in order."""
    ls = [ln.strip() for ln in log.read_text(errors="replace").split("\n")]
    out, i = [], 0
    while i < len(ls):
        if ls[i] == "AUDIO_NEW" and i + 2 < len(ls):
            out.append("NEW %s %s" % (ls[i + 1], ls[i + 2])); i += 3
        elif ls[i] in ("AUDIO_START", "AUDIO_STOP", "AUDIO_CLOSE") and i + 1 < len(ls):
            out.append("%s %s" % (ls[i][6:], ls[i + 1])); i += 2
        else:
            i += 1
    return out


# Touch build (KU990, 400x240): menus are driven with taps (button centres in screen pixels).
TOUCH: List[Tuple] = [
    ("wait", 14), ("shot", "01_sound_prompt"),
    ("key", "Return"), ("wait", 8), ("shot", "02_title"),
    ("key", "Return"), ("wait", 3), ("shot", "03_main_menu"),
    ("tap", 110, 72), ("wait", 3), ("shot", "04_tutorial_prompt"),
    ("tap", 200, 172), ("wait", 12), ("shot", "05_tutorial_loaded"),
    ("key", "KP_5"), ("wait", 8), ("shot", "06_race_welcome"),
    ("key", "KP_5"), ("wait", 3), ("shot", "07_race_first_hint"),
    ("hold", "Up", 4.0), ("shot", "08_race_accelerating"),
    ("hold", "Left", 2.0), ("shot", "09_race_steering"),
    ("hold", "Up", 5.0), ("shot", "10_race_later"),
]
# Touch build with a splash screen and a tap-to-start title (P100, 640x360).
TOUCH_640: List[Tuple] = [
    ("wait", 14), ("shot", "01_splash"),
    ("key", "Return"), ("wait", 8), ("shot", "02_sound_prompt"),
    ("tap", 293, 150), ("wait", 8), ("shot", "03_title"),
    ("tap", 320, 180), ("wait", 4), ("shot", "04_main_menu"),
    ("tap", 320, 100), ("wait", 3), ("shot", "05_tutorial_prompt"),
    ("tap", 318, 217), ("wait", 12), ("shot", "06_tutorial_loaded"),
    ("key", "KP_5"), ("wait", 8), ("shot", "07_race_welcome"),
    ("key", "KP_5"), ("wait", 3), ("shot", "08_race_first_hint"),
    ("hold", "Up", 4.0), ("shot", "09_race_accelerating"),
    ("hold", "Left", 2.0), ("shot", "10_race_steering"),
]
def touch_script(w: int, h: int) -> List[Tuple]:
    """Tap-only boot flow (sound prompt, tap-to-start title, Play, tutorial) for touch devices, in screen proportions."""
    return [
        ("wait", 14), ("shot", "01_sound_prompt"),
        ("tap", w // 2, int(h * 0.56)), ("wait", 8), ("shot", "02_title"),
        ("tap", w // 2, h // 2), ("wait", 5), ("shot", "03_main_menu"),
        ("tap", int(w * 0.29), int(h * 0.38)), ("wait", 3), ("shot", "04_tutorial_prompt"),
        ("tap", w // 2, int(h * 0.71)), ("wait", 12), ("shot", "05_tutorial_loaded"),
        ("key", "KP_5"), ("wait", 8), ("shot", "06_race_welcome"),
        ("key", "KP_5"), ("wait", 3), ("shot", "07_race_first_hint"),
        ("hold", "Up", 4.0), ("shot", "08_race_accelerating"),
        ("hold", "Left", 2.0), ("shot", "09_race_steering"),
        ("hold", "Up", 5.0), ("shot", "10_race_later"),
    ]


SCRIPTS: Dict[str, List[Tuple]] = {
    "SonicRacing_1M_LG_KU990_EN_IGP_EU_TS_117": TOUCH,
    "SonicRacing_LG_GS290_EN_IGP_EU_TS_118": TOUCH,
    "SonicRacing_LG_KM900_EN_IGP_EU_TS_117_GT505": TOUCH,
    "SonicRacing_LG_KP500_EN_IGP_EU_TS_116": TOUCH,
    "SonicRacing_SAMSUNG_GTM8800_GTS5230_GTM7600_GTS8300_EN_IGP_EU_TS_103": touch_script(400, 240),
    "SonicRacing_SAMSUNG_SGHI900_EN_IGP_EU_TS_101": touch_script(400, 188),
    "SonicRacing_SonyEricsson_P100_EN_IGP_EU_TS_100_SATIO": TOUCH_640,
    "SonicRacing_SonyEricsson_Kurara_EN_IGP_EU_TS_101_Vivaz": TOUCH_640,
}


def guess_size(build: str) -> Tuple[int, int]:
    """Builds without a device profile: run the original in a large window and measure the area the game draws into
    (the emulator fills the rest with one flat colour). Cached in work/smoke/sizes.json."""
    import json
    cache = paths.WORK / "smoke" / "sizes.json"
    data = json.loads(cache.read_text()) if cache.exists() else {}
    if build in data:
        return tuple(data[build])
    import re, zipfile
    with zipfile.ZipFile(paths.jar_path(build)) as z:
        mf = z.read("META-INF/MANIFEST.MF").decode("latin-1")
    m = re.search(r"SEMC-Screen-Size:\s*(\d+),(\d+)", mf)
    if m:
        data[build] = [int(m.group(1)), int(m.group(2))]
        cache.parent.mkdir(parents=True, exist_ok=True)
        cache.write_text(json.dumps(data), encoding="utf-8")
        return tuple(data[build])
    from . import headless
    out = paths.WORK / "smoke" / "probe" / build
    shot = headless.run_script(paths.jar_path(build), (480, 480), [("wait", 14), ("shot", "p")], out)[0]
    r = subprocess.run(["convert", str(shot), "-format", "%[pixel:p{479,479}]", "info:"], capture_output=True, text=True)
    bg = r.stdout.strip()
    t = subprocess.run(["convert", str(shot), "-fuzz", "1%", "-fill", "black", "-opaque", bg, "-trim", "-format", "%w %h %X %Y", "info:"],
                       capture_output=True, text=True).stdout.split()
    w, h = int(t[0]) + max(0, int(t[2].lstrip("+"))), int(t[1]) + max(0, int(t[3].lstrip("+")))
    std = [(320, 240), (240, 400), (240, 320), (240, 296), (208, 208), (176, 220), (176, 208), (176, 204), (176, 176),
           (132, 176), (128, 160), (128, 128)]
    w, h = next(((a, b) for a, b in sorted(std, key=lambda x: -x[0] * x[1]) if a <= w and b <= h), (w, h))
    data[build] = [w, h]
    cache.parent.mkdir(parents=True, exist_ok=True)
    cache.write_text(json.dumps(data), encoding="utf-8")
    return w, h


def _differing_pixels(a: Path, b: Path) -> int:
    r = subprocess.run(["compare", "-metric", "AE", "-fuzz", "8%", str(a), str(b), "null:"],
                       capture_output=True, text=True)
    txt = (r.stderr or "").strip().split()
    try:
        return int(float(txt[0]))
    except (ValueError, IndexError):
        return -1


def _audio_cp() -> Path:
    import importlib.util
    spec = importlib.util.spec_from_file_location("audiolog", str(paths.ROOT / "tools" / "dev" / "audiolog.py"))
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod.build()


def run(build: str, size: Tuple[int, int] = None, desktop: bool = False, script: str = None) -> Dict[str, int]:
    if not size and build not in SIZES:
        from . import devices, unify
        key = unify.device_key(build)
        if (devices.DEVICES / (key + ".json")).exists():
            cfg = {n: v for t, n, v in devices.load(key)["fields"]}
            try:
                SIZES[build] = (int(cfg["screenWidth"]), int(cfg["screenHeight"]))
            except (KeyError, ValueError):
                pass
    if not size and build not in SIZES:
        from . import devices as _d, unify as _u
        if not (_d.DEVICES / (_u.device_key(build) + ".json")).exists():
            SIZES[build] = guess_size(build)
    size = size or SIZES.get(build) or (240, 320)
    jars = {"orig": paths.jar_path(build), "new": paths.ROOT / "dist" / (build + ".jar")}
    if not jars["new"].exists():
        raise SystemExit("error: %s missing; run compile + package first" % jars["new"].name)
    out = paths.WORK / "smoke" / (build if not script else build + "_" + script)
    shots = {}
    if desktop:
        runner = emu.run_script
    else:
        from . import headless
        runner = headless.run_script
    # the emulator also reads a JAD next to the jar, so both runs are staged alone, without any JAD: the original JADs are
    # optional and the packaged dist/*.jad carries properties (IGP) that change what the game shows
    import shutil
    for tag, jar in jars.items():
        stage = out / (tag + "_app")
        shutil.rmtree(stage, ignore_errors=True)
        stage.mkdir(parents=True)
        shutil.copy(jar, stage / jar.name)
        shots[tag] = runner(stage / jar.name, size, MENUS if script == "menus" else SOUND if script == "sound" else DRIVE if script == "drive" else SCRIPTS.get(build, KEYPAD),
                       out / (tag if not script else tag + "_" + script), **({"extra_cp": _audio_cp()} if script in ("sound", "drive") else {}))
    result: Dict[str, int] = {}
    rows = []
    sfx = "" if not script else "_" + script
    result["rms_files_differing"] = rms_differences(out / ("orig" + sfx) / "emu", out / ("new" + sfx) / "emu")
    if script == "drive":
        for t in ("orig", "new"):
            result["exceptions_" + t] = exceptions_in(out / (t + "_drive") / "driver.log")
        frames = sorted((out / "new_drive").glob("09_drive_*.png"))
        result["frames_changing_new"] = sum(1 for a, b2 in zip(frames, frames[1:]) if _differing_pixels(a, b2) > 200)
        result["frames_total_new"] = len(frames) - 1
    if script in ("sound", "drive"):
        import collections
        ev = {t: audio_events(out / (t + sfx) / "driver.log") for t in ("orig", "new")}
        co, cn = collections.Counter(ev["orig"]), collections.Counter(ev["new"])
        result["audio_events_orig"] = len(ev["orig"])
        result["audio_events_new"] = len(ev["new"])
        result["audio_kinds_only_in_one"] = sum(1 for k in set(co) | set(cn) if min(co[k], cn[k]) == 0)
        result["audio_first_20_equal"] = int(ev["orig"][:20] == ev["new"][:20])
        (out / "audio_orig.txt").write_text("\n".join(ev["orig"]), encoding="utf-8")
        (out / "audio_new.txt").write_text("\n".join(ev["new"]), encoding="utf-8")
    for a, b in zip(shots["orig"], shots["new"]):
        n = _differing_pixels(a, b)
        result[a.stem] = n
        rows.append(["convert", str(a), str(b), "+append", str(out / ("cmp_" + a.stem + ".png"))])
        subprocess.run(rows[-1], check=False)
    lines = ["# Smoke test %s (%dx%d)" % (build, size[0], size[1]), ""]
    lines += ["%-24s %s: %s" % (k, "value" if k.startswith(("audio_", "rms_")) else "differing pixels", v) for k, v in result.items()]
    (out / "report.txt").write_text("\n".join(lines) + "\n", encoding="utf-8")
    return result
