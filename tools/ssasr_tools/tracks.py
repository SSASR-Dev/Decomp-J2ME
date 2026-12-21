"""Phase 6: parser for the track entries of pack 13 (format: docs/architecture/track-format.md).

Every multi-byte value is little endian; "signed" values are sign-magnitude (top bit = sign), except the per-segment
curve (two's complement byte) and the slope (5 bit two's complement).
"""
from __future__ import annotations

import json
from pathlib import Path
from typing import Dict, List

from . import packs, paths


class Reader:
    def __init__(self, d: bytes):
        self.d, self.p = d, 0

    def u8(self) -> int:
        v = self.d[self.p]
        self.p += 1
        return v

    def u16(self) -> int:
        v = self.d[self.p] | self.d[self.p + 1] << 8
        self.p += 2
        return v

    def u32(self) -> int:
        v = int.from_bytes(self.d[self.p:self.p + 4], "little")
        self.p += 4
        return v

    def s8(self) -> int:
        v = self.u8()
        return -(v & 0x7F) if v & 0x80 else v

    def s16(self) -> int:
        v = self.u16()
        return -(v & 0x7FFF) if v & 0x8000 else v

    def rgb(self) -> int:
        r, g, b = self.u8(), self.u8(), self.u8()
        return 0xFF000000 | r << 16 | g << 8 | b

    def skip(self, n: int) -> None:
        self.p += n


def parse_track(d: bytes) -> Dict:
    r = Reader(d)
    t: Dict = {}
    r.skip(144)
    t["skyColor"] = r.rgb()
    t["secondColor"] = r.rgb()
    r.rgb()
    t["colors7to10"] = [r.rgb() for _ in range(4)]
    t["fogStartDistance"] = r.u16()
    t["backgroundImageIds"] = [r.u8() for _ in range(r.u8())]
    t["unknownShorts"] = [r.u16() for _ in range(3)]
    t["roadHalfWidth"] = r.u16()
    t["shoulderWidth"] = r.u16()
    t["laneDivisions"] = r.u8() >> 4
    t["colors11to14"] = [r.rgb() for _ in range(4)]
    r.skip(4 * r.u8())
    t["weather"] = [r.u8() for _ in range(5)]     # chanceType2, clearThreshold, chanceType3, paramMin, paramMax
    t["overlayImageId"] = r.u8()
    scenery = []
    for _ in range(r.u16()):
        pairs = [r.u16() for _ in range(2 * r.u8())]
        elems = []
        for _ in range(r.u8()):
            typ = r.u8()
            if typ == 0:
                e = {"type": 0, "rgb": [r.u8(), r.u8(), r.u8()]}
            else:
                n = {1: 7, 2: 10, 3: 7, 6: 11}.get(typ)
                if n is None:
                    raise ValueError("unknown scenery element type %d at %d" % (typ, r.p))
                e = {"type": typ, "values": [r.u16() for _ in range(n)]}
                if typ == 2:
                    e["flags"] = r.u16()
            elems.append(e)
        scenery.append({"pairs": pairs, "elements": elems})
    t["scenerySets"] = scenery
    t["surfaceStyles"] = [{"size": r.u16(), "flags": r.u8(), "colors": [r.rgb(), r.rgb()]} for _ in range(r.u16())]
    pal = []
    for _ in range(r.u8()):
        pal.append({"colors": [r.rgb(), r.rgb(), r.rgb()], "values": [r.u8(), r.u8(), r.u16(), r.u8(), r.u8(), r.u8(),
                                                                       r.u8(), r.u8()]})
    t["roadPalettes"] = pal
    r.skip(3 * r.u16())
    n = t["segmentCount"] = r.u16()
    k = t["objectSlotsPerSegment"] = r.u8()
    t["unknownS8"] = r.s8()
    t["backgroundYOffset"] = r.s16()
    t["medalTimesSeconds"] = [r.u8() for _ in range(3)]
    curve, slope, flags = [], [], []
    for _ in range(n):
        c = r.u8()
        v = r.u16()
        curve.append(c - 256 if c > 127 else c)
        s = v >> 7 & 31
        slope.append(s - 32 if s > 15 else s)
        flags.append(v & 127)
    t["segmentCurveDegrees"], t["segmentSlopeDegrees"], t["segmentRoadFlags"] = curve, slope, flags
    r.skip(11)
    t["shortGroups"] = [r.s16() for _ in range(max(0, r.s16()))]
    r.skip(4 * r.u16())
    r.skip(8 * r.u16())
    t["segmentPalette"] = [[r.u8(), r.u8()] for _ in range(n)]
    t["unknownU16"] = r.u16()
    r.skip(n)
    cnt = r.u16()
    if cnt == n:
        r.skip(n)
    r.skip(r.u16())
    t["segmentRoadsideImage"] = [[r.u8(), r.u8()] for _ in range(n)]
    t["segmentObjects"] = [[r.u16() for _ in range(k)] for _ in range(n)]
    t["segmentSurfaceStyle"] = [r.u8() for _ in range(n)]
    r.skip(n)
    cams = []
    for _ in range(r.u8()):
        cams.append([[r.s16() for _ in range(4)] for _ in range(r.u8())])
    t["introCameraPaths"] = cams
    r.skip(4 * r.u16())
    t["horizonSpriteId"] = r.s8()
    t["horizonSpriteY"] = r.u8()
    t["backgroundScrollOffset"] = r.s16()
    for name in ("branchTableA", "branchTableB"):
        cnt = r.s16()
        t[name] = [r.s16() for _ in range(max(0, (cnt + 3) // 4) * 4)]
    t["_bytesLeft"] = len(d) - r.p
    return t


def export(build: str, outdir: Path) -> Dict[str, int]:
    files = packs.jar_files(build)
    stats = {"tracks": 0, "ok": 0, "failed": 0}
    if "13" not in files:
        return stats
    if outdir.exists():
        for old in outdir.iterdir():
            old.unlink()
    outdir.mkdir(parents=True, exist_ok=True)
    for e in packs.read_pack("13", files):
        stats["tracks"] += 1
        try:
            t = parse_track(e.data)
            if t["_bytesLeft"] != 2:
                raise ValueError("%d bytes left" % t["_bytesLeft"])
            stats["ok"] += 1
            (outdir / ("%04d.json" % e.index)).write_text(json.dumps(t, indent=0), encoding="utf-8")
        except Exception as ex:  # noqa: BLE001
            stats["failed"] += 1
            (outdir / ("%04d.error.txt" % e.index)).write_text(str(ex), encoding="utf-8")
    return stats
