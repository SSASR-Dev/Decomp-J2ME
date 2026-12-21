"""Phase 6: reader/unpacker for the game's pack files (format: docs/architecture/pack-format.md).

Pack layout (little endian): u16 entryCount, u16 partCount, u16 partFirstEntry[partCount], then per part an offset
table of (entries in part + 1) u32 absolute file offsets. Part 0 is the file `<name>`, part N is `<name>.N`; parts > 0 start
directly with their offset table. Each entry starts with a type byte; a value >= 127 means the rest is an LZMA stream
(13 byte .lzma header) and the real type is byte - 127.
"""
from __future__ import annotations

import hashlib
import json
import lzma
import re
import struct
import zipfile
from dataclasses import dataclass
from pathlib import Path
from typing import Dict, List, Optional

from . import paths


@dataclass
class Entry:
    index: int
    part: int
    offset: int
    length: int           # payload length including the type byte
    type_id: int          # real type id
    compressed: bool
    data: bytes           # decoded payload (without the type byte)
    stored: bytes         # payload as stored (without the type byte)


class PackError(Exception):
    pass


def _u16(b: bytes, o: int) -> int:
    return struct.unpack_from("<H", b, o)[0]


def _u32(b: bytes, o: int) -> int:
    return struct.unpack_from("<I", b, o)[0]


def read_pack(name: str, files: Dict[str, bytes], decode: bool = True) -> List[Entry]:
    """files maps resource names (without '/') to bytes."""
    if name not in files:
        raise PackError("missing %s" % name)
    f0 = files[name]
    if len(f0) < 4:
        raise PackError("too small")
    total, parts = _u16(f0, 0), _u16(f0, 2)
    if parts == 0 or parts > 64:
        raise PackError("bad header (%d entries, %d parts)" % (total, parts))
    first = [_u16(f0, 4 + 2 * i) for i in range(parts)]
    if first[0] != 0 or any(first[i] >= first[i + 1] for i in range(parts - 1)) or (total and first[-1] >= total):
        raise PackError("bad part table %s" % first)
    out: List[Entry] = []
    for p in range(parts):
        data = f0 if p == 0 else files.get("%s.%d" % (name, p))
        if data is None:
            raise PackError("missing part %s.%d" % (name, p))
        n = (first[p + 1] if p + 1 < parts else total) - first[p]
        pos = 4 + 2 * parts if p == 0 else 0
        offs = [_u32(data, pos + 4 * i) for i in range(n + 1)]
        if any(offs[i] > offs[i + 1] for i in range(n)) or offs[-1] > len(data):
            raise PackError("bad offsets in part %d" % p)
        for i in range(n):
            a, b = offs[i], offs[i + 1]
            if b - a < 1:
                raise PackError("empty entry %d" % (first[p] + i))
            t = data[a]
            payload = data[a + 1:b]
            comp = t >= 127
            dec = payload
            if comp and decode:
                try:
                    dec = lzma.decompress(payload, format=lzma.FORMAT_ALONE)
                except lzma.LZMAError as e:
                    raise PackError("entry %d: LZMA error %s" % (first[p] + i, e))
            out.append(Entry(first[p] + i, p, a, b - a, t - 127 if comp else t, comp, dec, payload))
    return out


def jar_files(build: str) -> Dict[str, bytes]:
    out = {}
    with zipfile.ZipFile(paths.jar_path(build)) as z:
        for n in z.namelist():
            if not n.endswith(".class") and not n.endswith("/") and not n.startswith("META-INF") and n != "icon.png":
                out[n] = z.read(n)
    return out


def pack_names(files: Dict[str, bytes]) -> List[str]:
    return sorted((n for n in files if not re.search(r"\.\d+$", n)), key=lambda s: (len(s), s))


def census(build: str):
    files = jar_files(build)
    rows = []
    for name in pack_names(files):
        try:
            es = read_pack(name, files)
            types = {}
            for e in es:
                types[e.type_id] = types.get(e.type_id, 0) + 1
            rows.append((name, "ok", len(es), sum(e.compressed for e in es), sum(len(e.data) for e in es), types))
        except (PackError, struct.error, IndexError) as ex:
            rows.append((name, "not a pack: %s" % ex, 0, 0, 0, {}))
    return rows


def sniff_extension(data: bytes) -> str:
    if data[:4] == b"MThd":
        return "mid"
    if data[:4] == b"RIFF":
        return "wav"
    if data[:4] == b"\x89PNG":
        return "png"
    if data[:2] == b"\xdf\x05":
        return "spr"
    return "bin"


def unpack(build: str, outdir: Path) -> int:
    """Writes every entry as a file (extension from its content) plus manifest.json with everything repack needs."""
    files = jar_files(build)
    outdir.mkdir(parents=True, exist_ok=True)
    n = 0
    manifest = {}
    for name in pack_names(files):
        try:
            es = read_pack(name, files)
        except (PackError, struct.error, IndexError):
            continue
        d = outdir / name
        d.mkdir(parents=True, exist_ok=True)
        entries = []
        for e in es:
            fn = "%04d_t%d.%s" % (e.index, e.type_id, sniff_extension(e.data))
            (d / fn).write_bytes(e.data)
            entries.append({"index": e.index, "type": e.type_id, "compressed": e.compressed, "file": fn,
                            "stored_sha256": hashlib.sha256(e.stored).hexdigest()})
        manifest[name] = {"part_first": part_layout(name, files), "entries": entries}
        n += len(es)
    (outdir / "manifest.json").write_text(json.dumps(manifest, indent=1), encoding="utf-8")
    return n


def repack(unpacked: Path) -> Dict[str, bytes]:
    """Rebuilds the pack files from an unpacked folder. Compressed entries cannot be re-encoded (none exist in any build)."""
    manifest = json.loads((unpacked / "manifest.json").read_text(encoding="utf-8"))
    out: Dict[str, bytes] = {}
    for name, info in manifest.items():
        es = []
        for m in info["entries"]:
            if m["compressed"]:
                raise PackError("%s entry %d is compressed; re-encoding is not supported" % (name, m["index"]))
            data = (unpacked / name / m["file"]).read_bytes()
            es.append(Entry(m["index"], 0, 0, len(data) + 1, m["type"], False, data, data))
        out.update(serialize_pack(name, es, info["part_first"]))
    return out


def verify_unpack_repack(build: str, workdir: Path) -> Dict[str, int]:
    """JAR -> unpack -> repack must give back the original bytes of every pack file."""
    unpack(build, workdir)
    rebuilt = repack(workdir)
    files = jar_files(build)
    same = sum(1 for k, v in rebuilt.items() if files.get(k) == v)
    return {"files": len(rebuilt), "identical": same}


def part_layout(name: str, files: Dict[str, bytes]) -> List[int]:
    """First entry index of every part, from the pack header."""
    f0 = files[name]
    parts = _u16(f0, 2)
    return [_u16(f0, 4 + 2 * i) for i in range(parts)]


def serialize_pack(name: str, entries: List[Entry], first: List[int]) -> Dict[str, bytes]:
    """Inverse of read_pack: returns {file name: bytes}. Entries keep their stored (possibly compressed) payload."""
    total = len(entries)
    out: Dict[str, bytes] = {}
    parts = len(first)
    for p in range(parts):
        lo = first[p]
        hi = first[p + 1] if p + 1 < parts else total
        chunk = entries[lo:hi]
        head = b""
        if p == 0:
            head = struct.pack("<HH", total, parts) + b"".join(struct.pack("<H", x) for x in first)
        table_len = 4 * (len(chunk) + 1)
        pos = len(head) + table_len
        offsets = []
        body = b""
        for e in chunk:
            offsets.append(pos + len(body))
            body += bytes([e.type_id + 127 if e.compressed else e.type_id]) + e.stored
        offsets.append(pos + len(body))
        out[name if p == 0 else "%s.%d" % (name, p)] = head + b"".join(struct.pack("<I", o) for o in offsets) + body
    return out


def roundtrip(build: str) -> Dict[str, int]:
    """Rebuild every pack of a build from its parsed entries and compare with the original files byte for byte."""
    files = jar_files(build)
    stats = {"packs": 0, "identical": 0, "different": 0}
    for name in pack_names(files):
        try:
            es = read_pack(name, files, decode=False)
        except (PackError, struct.error, IndexError):
            continue
        rebuilt = serialize_pack(name, es, part_layout(name, files))
        ok = all(files.get(k) == v for k, v in rebuilt.items()) and \
            set(rebuilt) == {k for k in files if k == name or re.fullmatch(re.escape(name) + r"\.\d+", k)}
        stats["packs"] += 1
        stats["identical" if ok else "different"] += 1
    return stats
