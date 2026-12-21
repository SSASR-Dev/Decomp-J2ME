"""Per-device configuration as data.

Every build has a `DeviceConfig` class of static settings (screen size, key codes, ~200 feature flags). Instead of
scattering `//#if DEV_x` blocks through that class, each device gets a profile `devices/<key>.json` with the values of
its fields, and `DeviceConfig.java` is generated at build time from one template (the base build's class) plus the
profile. Fields that exist only on some devices are appended for those devices.

Profile: {"build": ..., "key": ..., "fields": [["int", "screenWidth", "176"], ...]} in declaration order.
"""
from __future__ import annotations

import json
import re
from pathlib import Path
from typing import Dict, List, Tuple

from . import paths, unify

DEVICES = paths.ROOT / "devices"
CONFIG_FILE = "DeviceConfig.java"
_FIELD = re.compile(r"^(\s*public static )(int|boolean|short|byte|long) (\w+) = (.+);\s*$")


LAYOUT_SUFFIX = "Layout.java"
_CONST = re.compile(r"^(\s+)(int|boolean|short|byte|long) (\w+) = (.+);\s*$")


def is_layout_file(name: str) -> bool:
    return name.endswith(LAYOUT_SUFFIX)


def parse_layout(text: str) -> List[Tuple[str, str, str]]:
    return [(m.group(2), m.group(3), m.group(4)) for m in (_CONST.match(ln) for ln in text.split("\n")) if m]


def render_layout(template: str, entries: List[List[str]]) -> str:
    """Template layout interface with this device's constant expressions; constants only this device has are appended."""
    values = {name: (typ, expr) for typ, name, expr in entries}
    seen = set()
    out: List[str] = []
    last = -1
    for ln in template.split("\n"):
        m = _CONST.match(ln)
        if m:
            last = len(out)
            if m.group(3) in values:
                seen.add(m.group(3))
                ln = "%s%s %s = %s;" % (m.group(1), m.group(2), m.group(3), values[m.group(3)][1])
        out.append(ln)
    extra = ["    %s %s = %s;" % (typ, name, expr) for typ, name, expr in entries if name not in seen]
    if extra and last >= 0:
        out[last + 1:last + 1] = extra
    return "\n".join(out)


def parse_config(text: str) -> List[Tuple[str, str, str]]:
    out = []
    for ln in text.split("\n"):
        m = _FIELD.match(ln)
        if m:
            out.append((m.group(2), m.group(3), m.group(4)))
    return out


def extract(build: str) -> Path:
    """Write devices/<key>.json from the build's named DeviceConfig source."""
    src = paths.WORK / "named" / build / "src" / CONFIG_FILE
    fields = parse_config(src.read_text(encoding="utf-8"))
    key = unify.device_key(build)
    DEVICES.mkdir(exist_ok=True)
    layout = {}
    for f in sorted((paths.WORK / "named" / build / "src").glob("*" + LAYOUT_SUFFIX)):
        layout[f.stem] = [list(e) for e in parse_layout(f.read_text(encoding="utf-8"))]
    p = DEVICES / (key + ".json")
    p.write_text(json.dumps({"build": build, "key": key, "fields": [list(f) for f in fields], "layout": layout},
                            indent=0) + "\n", encoding="utf-8")
    return p


def load(key: str) -> Dict:
    return json.loads((DEVICES / (key + ".json")).read_text(encoding="utf-8"))


def render(template: str, profile: Dict) -> str:
    """Template DeviceConfig with the profile's values; extra fields of the profile are appended."""
    values = {name: (typ, val) for typ, name, val in profile["fields"]}
    seen = set()
    out: List[str] = []
    last_field = -1
    for ln in template.split("\n"):
        m = _FIELD.match(ln)
        if m and m.group(3) in values:
            seen.add(m.group(3))
            ln = "%s%s %s = %s;" % (m.group(1), m.group(2), m.group(3), values[m.group(3)][1])
        if m:
            last_field = len(out)
        out.append(ln)
    extra = ["    public static %s %s = %s;" % (typ, name, val)
             for typ, name, val in profile["fields"] if name not in seen]
    if extra:
        out[last_field + 1:last_field + 1] = extra
    return "\n".join(out)


def check(build: str) -> bool:
    """Every field of the build's own named DeviceConfig must be present in the generated class with the same value
    (the template may carry extra fields of other devices, which is harmless)."""
    key = unify.device_key(build)
    template = (paths.ROOT / "src" / "main" / "java" / CONFIG_FILE).read_text(encoding="utf-8")
    got = dict((n, (t, v)) for t, n, v in parse_config(render(template, load(key))))
    want = dict((n, (t, v)) for t, n, v in parse_config(
        (paths.WORK / "named" / build / "src" / CONFIG_FILE).read_text(encoding="utf-8")))
    if not all(got.get(n) == v for n, v in want.items()):
        return False
    prof = load(key)
    src = paths.WORK / "named" / build / "src"
    for f in sorted(src.glob("*" + LAYOUT_SUFFIX)):
        tpl = paths.ROOT / "src" / "main" / "java" / f.name
        if not tpl.exists():
            continue                      # interface only this build has: stays a conditional file
        got_l = {n: (t, v) for t, n, v in parse_layout(render_layout(tpl.read_text(encoding="utf-8"),
                                                                     prof.get("layout", {}).get(f.stem, [])))}
        want_l = {n: (t, v) for t, n, v in parse_layout(f.read_text(encoding="utf-8"))}
        if not all(got_l.get(n) == v for n, v in want_l.items()):
            return False
    return True
