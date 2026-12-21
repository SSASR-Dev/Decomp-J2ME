"""Phase 6: parser and renderer for the game's sprite files (format: docs/architecture/animated-sprite.md).

Covers what the W810 loader reads: module table, frame modules, frames, animation tables, palettes and the per-module pixel
streams. PNG-atlas modules (the two fonts) are parsed but not rendered. Flip/rotate flags are applied approximately
(rotate = 90 degrees clockwise, then mirrors); good enough for inspecting assets.
"""
from __future__ import annotations

import struct
import zlib
from pathlib import Path
from typing import Dict, List, Optional, Tuple

SIGNATURE = 0x05DF  # first u16 of every sprite entry on W810 (bytes DF 05)


def parse_sprite(d: bytes) -> dict:
    p = 0

    def u8():
        nonlocal p
        v = d[p]
        p += 1
        return v

    def s8():
        v = u8()
        return v - 256 if v > 127 else v

    def u16():
        nonlocal p
        v = d[p] | d[p + 1] << 8
        p += 2
        return v

    def s16():
        v = u16()
        return v - 65536 if v > 32767 else v

    def u32():
        nonlocal p
        v = struct.unpack_from("<I", d, p)[0]
        p += 4
        return v

    r: dict = {}
    r["sig"] = u16()
    fl = r["flags"] = u32()
    mods = []
    for _ in range(u16()):
        t = u8()
        m = {"type": t}
        if t not in (0, 255, 254, 253, 252, 251, 250, 249):
            raise ValueError("unknown module type %d" % t)
        if t in (255, 254, 252, 251, 250, 249):
            m["color"] = u32()
        if t == 0 and fl & 0x20:
            m["srcx"], m["srcy"] = u16(), u16()
        if t in (0, 255, 254, 253, 252, 251):
            m["w"], m["h"] = u8(), u8()
        if t in (252, 251):
            m["arc"] = (u16(), u16())
        if t in (250, 249):
            m["tri"] = [u16() for _ in range(4)]
        mods.append(m)
    r["modules"] = mods
    rd = s16 if fl & 0x400 else s8
    r["fms"] = [(u8(), rd(), rd(), u8()) for _ in range(u16())]
    r["rects"] = None
    if fl & 0x8000:
        n = u16()
        r["rects"] = [(s16() if fl & 0x400 else u8()) for _ in range(4 * n)]
    frames = []
    for _ in range(u16()):
        n = u8()
        first = u16()
        nr = s8() if fl & 0x8000 else 0
        frames.append((n, first, nr))
    r["frames"] = frames
    rd2 = s16 if fl & 0x40000 else s8
    r["afs"] = [(u8(), u8(), rd2(), rd2(), u8()) for _ in range(u16())]
    r["anims"] = [(u8(), u16()) for _ in range(u16())]
    r["palettes"] = []
    r["streams"] = []
    if fl & 0x1000000 and p < len(d):
        r["palfmt"] = u16()
        npal = u8()
        ncol = u8() or 256
        es = {0x8888: 4, 0x5515: 2}[r["palfmt"]]
        r["palettes"] = [[d[p + (k * ncol + c) * es: p + (k * ncol + c + 1) * es] for c in range(ncol)]
                         for k in range(npal)]
        p += npal * ncol * es
        r["pixel_encoding"] = u16()
        for _ in mods:
            n = u32() if fl & 0x80 else u16()
            r["streams"].append(d[p:p + n])
            p += n
    if fl & 0x20000000:
        n = u32() if fl & 0x80 else u16()
        r["png"] = d[p:p + n]
        p += n
        npal = u8()
        ncol = u8() or 256
        r["png_variants"] = [d[p + k * (ncol * 4 + 8): p + (k + 1) * (ncol * 4 + 8)] for k in range(npal - 1)]
        p += (npal - 1) * (ncol * 4 + 8)
    if p != len(d):
        raise ValueError("%d unread bytes" % (len(d) - p))
    return r


def decode_module(encoding: int, ncol: int, blob: bytes, w: int, h: int) -> List[int]:
    n = w * h
    out: List[int] = []
    p = 0
    if encoding == 25840:
        bits = (ncol - 1).bit_length()
        mask = (1 << bits) - 1
        while len(out) < n:
            b = blob[p]
            p += 1
            out += [b & mask] * ((b >> bits) + 1)
    elif encoding == 10225:
        while len(out) < n:
            b = blob[p]
            p += 1
            if b > 127:
                out += [blob[p]] * (b - 128)
                p += 1
            else:
                out.append(b)
    elif encoding == 22258:
        while len(out) < n:
            b = blob[p]
            p += 1
            if b > 127:
                out += list(blob[p:p + b - 128])
                p += b - 128
            else:
                out += [blob[p]] * b
                p += 1
    elif encoding == 5632:
        while len(out) < n:
            b = blob[p]
            p += 1
            out += [b >> 4, b & 15]
    elif encoding == 1024:
        while len(out) < n:
            b = blob[p]
            p += 1
            out += [b >> 6 & 3, b >> 4 & 3, b >> 2 & 3, b & 3]
    elif encoding == 512:
        while len(out) < n:
            b = blob[p]
            p += 1
            out += [(b >> k) & 1 for k in range(7, -1, -1)]
    else:
        raise ValueError("unsupported pixel encoding %d" % encoding)
    return out[:n]


def palette_rgba(spr: dict, index: int) -> List[Tuple[int, int, int, int]]:
    out = []
    for e in spr["palettes"][index]:
        if spr["palfmt"] == 0x8888:
            b, g, r, a = e[0], e[1], e[2], e[3]
        else:
            v = e[0] | e[1] << 8
            a = 255 if v & 0x8000 else 0
            r, g, b = (v >> 10 & 31) * 255 // 31, (v >> 5 & 31) * 255 // 31, (v & 31) * 255 // 31
        out.append((r, g, b, a))
    return out


def module_bitmap(spr: dict, mi: int, pal: int) -> Optional[Tuple[int, int, List[Tuple[int, int, int, int]]]]:
    m = spr["modules"][mi]
    if m["type"] != 0 or not spr["streams"] or "w" not in m:
        return None
    w, h = m["w"], m["h"]
    pr = palette_rgba(spr, pal)
    idx = decode_module(spr["pixel_encoding"], len(pr), spr["streams"][mi], w, h)
    return w, h, [pr[i] if i < len(pr) else (0, 0, 0, 0) for i in idx]


def _transform(w, h, px, flags):
    rows = [px[y * w:(y + 1) * w] for y in range(h)]
    if flags & 4:                                   # rotate 90 degrees clockwise
        rows = [[rows[h - 1 - y][x] for y in range(h)] for x in range(w)]
        w, h = h, w
    if flags & 1:
        rows = [r[::-1] for r in rows]
    if flags & 2:
        rows = rows[::-1]
    return w, h, [c for r in rows for c in r]


def render_frame(spr: dict, frame: int, pal: int = 0):
    """Returns (width, height, rgba pixels) of one frame, or None if it has no drawable module."""
    n, first, _ = spr["frames"][frame]
    placed = []
    for fm in spr["fms"][first:first + n]:
        mid, x, y, fl = fm
        if mid >= len(spr["modules"]):
            continue
        bm = module_bitmap(spr, mid, pal)
        if bm is None:
            continue
        w, h, px = _transform(*bm, fl)
        placed.append((x, y, w, h, px))
    if not placed:
        return None
    x0 = min(p[0] for p in placed)
    y0 = min(p[1] for p in placed)
    x1 = max(p[0] + p[2] for p in placed)
    y1 = max(p[1] + p[3] for p in placed)
    W, H = x1 - x0, y1 - y0
    canvas = [(0, 0, 0, 0)] * (W * H)
    for x, y, w, h, px in placed:
        for j in range(h):
            for i in range(w):
                c = px[j * w + i]
                if c[3]:
                    canvas[(y - y0 + j) * W + (x - x0 + i)] = c
    return W, H, canvas


def write_png(path: Path, w: int, h: int, rgba) -> None:
    raw = b"".join(b"\x00" + b"".join(bytes(rgba[y * w + x]) for x in range(w)) for y in range(h))

    def chunk(t: bytes, data: bytes) -> bytes:
        c = struct.pack(">I", len(data)) + t + data
        return c + struct.pack(">I", zlib.crc32(t + data) & 0xFFFFFFFF)
    png = b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0)) + \
        chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b"")
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(png)


def contact_sheet(frames, columns: int = 12, pad: int = 2, bg=(60, 60, 60, 255)):
    """frames: list of (w, h, rgba) -> (W, H, rgba) grid on a grey background."""
    if not frames:
        return None
    cw = max(f[0] for f in frames) + pad
    ch = max(f[1] for f in frames) + pad
    cols = min(columns, len(frames))
    rows = (len(frames) + cols - 1) // cols
    W, H = cols * cw, rows * ch
    img = [bg] * (W * H)
    for k, (w, h, px) in enumerate(frames):
        ox, oy = (k % cols) * cw + pad // 2, (k // cols) * ch + pad // 2
        for j in range(h):
            for i in range(w):
                c = px[j * w + i]
                if c[3]:
                    img[(oy + j) * W + ox + i] = c
    return W, H, img


def find_sprites(build: str) -> List[Tuple[str, int, bytes]]:
    """(pack, entry index, payload) of every entry that looks like a sprite."""
    from . import packs
    files = packs.jar_files(build)
    out = []
    for name in packs.pack_names(files):
        try:
            es = packs.read_pack(name, files)
        except Exception:  # noqa: BLE001
            continue
        for e in es:
            if len(e.data) > 8 and _u16(e.data) == SIGNATURE:
                out.append((name, e.index, e.data))
    return out


def _u16(b: bytes) -> int:
    return b[0] | b[1] << 8


def export(build: str, outdir: Path, pack: Optional[str] = None, palette: int = 0) -> Dict[str, int]:
    stats = {"sprites": 0, "parsed": 0, "frames": 0, "sheets": 0, "failed": 0}
    for name, idx, data in find_sprites(build):
        if pack and name != pack:
            continue
        stats["sprites"] += 1
        try:
            spr = parse_sprite(data)
        except Exception:  # noqa: BLE001
            stats["failed"] += 1
            continue
        stats["parsed"] += 1
        frames = []
        for f in range(len(spr["frames"])):
            try:
                r = render_frame(spr, f, min(palette, max(0, len(spr["palettes"]) - 1)) if spr["palettes"] else 0)
            except Exception:  # noqa: BLE001
                r = None
            if r:
                frames.append(r)
        stats["frames"] += len(frames)
        sheet = contact_sheet(frames)
        if sheet:
            write_png(outdir / name / ("%04d.png" % idx), *sheet)
            stats["sheets"] += 1
    return stats
