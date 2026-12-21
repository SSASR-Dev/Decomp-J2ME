"""Phase 6: string tables (the `EN` text pack).

Every entry of the text pack is a string table: u32 count, then `count` u32 end offsets (exclusive, relative to the start of
the string data that follows the offset table), then the UTF-8 strings concatenated. Strings are not NUL terminated.
`|` is a line break in the game's text routines.
"""
from __future__ import annotations

import json
import struct
from pathlib import Path
from typing import Dict, List

from . import packs, paths


def parse_string_table(d: bytes) -> List[str]:
    n = struct.unpack_from("<I", d, 0)[0]
    if n == 0:
        return []
    if n > 100000 or 4 + 4 * n > len(d):
        raise ValueError("not a string table")
    ends = list(struct.unpack_from("<%dI" % n, d, 4))
    base = 4 + 4 * n
    out, prev = [], 0
    for e in ends:
        if e < prev or base + e > len(d):
            raise ValueError("bad offsets")
        out.append(d[base + prev:base + e].decode("utf-8"))
        prev = e
    if base + prev != len(d):
        raise ValueError("trailing data")
    return out


def export(build: str, outdir: Path, pack: str = "EN") -> Dict[str, int]:
    files = packs.jar_files(build)
    if pack not in files:
        return {"entries": 0, "strings": 0}
    entries = {}
    total = 0
    for e in packs.read_pack(pack, files):
        try:
            entries[e.index] = parse_string_table(e.data)
            total += len(entries[e.index])
        except (ValueError, UnicodeDecodeError, struct.error):
            entries[e.index] = None
    outdir.mkdir(parents=True, exist_ok=True)
    (outdir / (pack + ".json")).write_text(json.dumps(entries, indent=1, ensure_ascii=False), encoding="utf-8")
    return {"entries": len(entries), "strings": total,
            "undecodable": sum(1 for v in entries.values() if v is None)}
