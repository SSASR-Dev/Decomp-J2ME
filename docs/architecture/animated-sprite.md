# AnimatedSprite: sprite sheet format and renderer (W810 build)

Class `Cls_m` = **AnimatedSprite** (Gameloft's "ASprite"). Names: `mappings/SonicRacing_SonyEricsson_W810_EN_IGP_EU_116/36-animated-sprite.names`.
Consumers: `SpriteFrameCache` (`Cls_x`, `Cls_c`) and the screens in `RacingGame` (`Cls_i`: `aom_a[]` = fonts, `aom_b[]` / `aom_c[]` = sprite banks).

The format below was derived from the loader (`AnimatedSprite.loadImpl`, temp name `m_a_273`) **for the W810 DeviceConfig flag values**
(the loader is full of `if (DeviceConfig.z_xx)` switches that choose among storage variants; the W810 values are listed in
[Variants not used on W810](#variants-not-used-on-w810)). It was then **verified against the real data**: a parser written from this
document consumes *exactly* every byte of all 156 sprite entries (packs `4`, `9`, `12`) and the pixel decoders reproduce
every module (990 bitmap modules, index < colour count, stream fully consumed). The reference parser is in the appendix.

## 1. Where the sprites are

A sprite is one **pack entry** (see `pack-format.md`; type byte `4`, uncompressed). `RacingGame` opens a pack and calls
`new AnimatedSprite().load(Cls_p.readPackEntry(index), 0)`. Sprite entries found in the W810 jar:

| pack | entries | contents |
|---|---|---|
| `4` | 0, 1 | the two bitmap fonts (`aom_a[0]`, `aom_a[1]`), **PNG-atlas** flavour (section 7) |
| `9` | 0..61 | sprite banks (UI, HUD, items, characters ...) |
| `12` | most of 0..91 | more sprites |

All other entries (`4/2`, `4/3`, packs `1 3 6 7 13 14`, `8`, `10`) are other data. An entry is a sprite when its payload starts with `DF 05`.

## 2. Conventions

- All integers **little endian**. `u8/u16/u32` unsigned, `s8/s16` signed.
- "Module" = one bitmap (or coloured primitive); "frame" = ordered list of module placements ("frame modules", FM);
  "animation" = ordered list of animation frames (AF); an AF = frame id + duration + offset + flags.
- Transform flags (used for FM, AF and draw calls): bit 0 = flip X, bit 1 = flip Y, bit 2 = rotate 90 degrees (width/height swap).
  Mapped to MIDP `Sprite.TRANS_*` by `FLAGS_TO_MIDP_TRANSFORM = {0,2,1,3,5,7,4,6}`.
- Where a width depends on `flags` below, the bit is a bit of the header `featureFlags` (`i_y`, section 3).
  The loader only reads a field when its bit is set **and** the build knows the variant (`DeviceConfig.z_aa` is true on W810 =
  per-sprite feature flags are honoured).

## 3. File layout (payload of the pack entry, type byte already stripped)

```
u16  signature           always 0x05DF; skipped by the loader (never checked)
u32  featureFlags        see table below
--- module table -------------------------------------------------------------
u16  moduleCount         (read as s16; when it is 0 the loader stops here and only warns)
module[moduleCount]      variable size records, section 4
--- frame module table -------------------------------------------------------
u16  fmCount
fm[fmCount]              section 5
--- frame table --------------------------------------------------------------
[if featureFlags & 0x8000:  u16 rectCount; rects: 4*rectCount values (x,y,w,h): s16 if flags&0x400 (w,h read unsigned), else bytes (x,y signed)]
u16  frameCount
frame[frameCount]        section 5
--- animation frame table ----------------------------------------------------
u16  afCount
af[afCount]              section 6
--- animation table ----------------------------------------------------------
u16  animCount
anim[animCount]          section 6
--- palettes + pixel data  (only if featureFlags & 0x01000000 and bytes remain) -------------
palette section          section 7a
u16  pixelEncoding       "s_a": 25840, 10225, 22258, 5632, 1024, 512 (22018 is disabled on W810)
module pixel streams     section 7b       (only if moduleCount > 0)
--- PNG atlas data (only if featureFlags & 0x20000000) --------------------
PNG block                section 7c
```

If `featureFlags & 0x01000000` is set but the payload ends right after the animation table (sprites made only of shape modules, or
empty ones) nothing more is read; the loader checks `pos >= length`. Sprites with bit 24 clear have no palette section (the PNG
sprites). The two sections 7a/7b and 7c are alternatives in practice; no W810 file has both.

### featureFlags bits (those the W810 loader looks at)

| mask | meaning when **set** | seen in W810 files |
|---|---|---|
| `0x00000020` | modules carry their **source x,y inside the PNG atlas** (two `u16` after the type byte of bitmap modules) | the 2 font sprites |
| `0x00000080` | module pixel stream lengths (7b) and the PNG length (7c) are `u32` instead of `u16` | 6 files |
| `0x00000400` | wide offsets: frame-module x/y are `s16` (else `s8`); frame rects are `u16`/`s16` (else bytes) | 151 of 156 |
| `0x00001000` | frame bounding boxes are **not** stored (the W810 loader never reads them anyway and computes them: `getFrameBounds`) | all |
| `0x00008000` | the frame table has a rectangle list; each frame has an extra `s8` rect count | 9 files |
| `0x00040000` | wide offsets: animation-frame x/y are `s16` (else `s8`) | 151 of 156 |
| `0x01000000` | palette section + module pixel streams present | 151 |
| `0x20000000` | PNG atlas block present | the 2 fonts |

Bits `0x1`, `0x100`, `0x10000`, `0x4000000`, `0x8000000` appear in files but are not interpreted by the W810 loader (bit 0 and 16 are
set in every file). Other bits exist for other builds: `0x2` (module source x,y as bytes), `0x4` (module type array), `0x8` (RGB image
section), `0x10` (module sizes as shorts), `0x40` (module usage masks), `0x800` (wide frame-module count), `0x2000` (extra per-frame
bytes), `0x4000` (palette byte per frame module), `0x40000000`, `0x2000000` (precomputed PNG CRCs), `0x80000` (wide animation count),
`0x100000` (wide module id in FM), `0x200000` (wide frame id in AF). They are all gated by DeviceConfig flags that
are off on W810.

## 4. Module table

`moduleCount` records. Every record starts with a **type byte**:

| type byte | module type | colour (u32) | source x,y (2 x u16, only if flags&0x20) | size (u8 w, u8 h) | extra |
|---|---|---|---|---|---|
| `00` | 0 **bitmap** | no | yes | yes | |
| `FF` | 1 outline rectangle (`drawRect(x,y,w-1,h-1)`) | yes | no | yes | |
| `FE` | 2 filled rectangle (`fillRect`; translucent when the colour alpha is not 0x00/0xFF) | yes | no | yes | |
| `FD` | 5 layer marker / empty rectangle (nothing is drawn) | no | no | yes | |
| `FC` | 3 arc outline (`drawArc`) | yes | no | yes | 2 x u16: start angle, arc angle |
| `FB` | 4 filled arc (`fillArc`) | yes | no | yes | 2 x u16 (same) |
| `FA` | 6 triangle outline | yes | no | **no** | 4 x u16: x2, y2, x3, y3 (relative to the placement) |
| `F9` | 7 filled triangle | yes | no | **no** | 4 x u16 (same) |

Record layout in file order: `type u8`, `[colour u32]`, `[srcX u16, srcY u16]`, `[w u8, h u8]`, `[extra]`. The colour is stored as a
little-endian int `0xAARRGGBB`. Any other type byte is not valid for this loader (it would not consume it).
Counts in the W810 data: type 0 = 1178 modules, 254 = 57, 253 = 2, 249 = 2 (the others do not occur).
The module size is limited to 255 x 255 on W810 (`u8`).

Source x,y (`moduleSourceX/Y`) exist only in the PNG-atlas fonts: the module is the rectangle (srcX, srcY, w, h) of the PNG image
(drawn with `Graphics.drawRegion`). In the raw-pixel sprites a bitmap module's pixels come from its own stream (7b).

## 5. Frame modules and frames

**Frame module table** (`fmCount`), per entry in file order:

```
u8   moduleId        index into the module table (high bits unused on W810)
s16/s8 offsetX       s16 if featureFlags&0x400 else s8
s16/s8 offsetY
u8   flags           bit0 flipX, bit1 flipY, bit2 rotate (the module is drawn rotated: its w/h swap), bit4 nested frame (not on W810)
```

**Frame table** (after the optional rect list), `frameCount` entries:

```
u8   fmCount         number of frame modules of this frame
u16  firstFm         index of the first frame module in the FM table
[s8  rectCount]      only if featureFlags&0x8000: number of rectangles of this frame
```

In every W810 file the frames are contiguous (`firstFm` = running sum). A frame is drawn by drawing its frame modules in order
(painter's algorithm, index 0 first). The rectangle list (`0x8000`) is not drawn: `getFrameRect(frame, i, out, flags)` returns the i-th
rectangle (x, y, w, h) of a frame, mirrored for the flip flags (`x = -x - w`, `y = -y - h`); used by gameplay code as hit boxes.
The frame bounding box (`getFrameBounds`, `getFrameWidth/Height`) is computed after loading by a dry-run draw and cached as 4 bytes
or 4 shorts per frame (`frameBounds`).

## 6. Animation frames and animations

**Animation frame table** (`afCount`), per entry:

```
u8   frameId         frame to show (255 appears as "empty": e.g. sprite 12/21)
u8   duration        in animation ticks (relative weights; the animators map the loop time onto the sum of durations)
s16/s8 offsetX       s16 if featureFlags&0x40000 else s8
s16/s8 offsetY
u8   flags           low 4 bits are transform flags for the whole frame
```

**Animation table** (`animCount`), per entry: `u8 afCount`, `u16 firstAf` (contiguous in the data). `SpriteFrameCache.prepareAnimation`
reads them through `getAnimationFrameCount / getAnimationFrameDuration / getAnimationFrameFrameId / getAnimationFrameOffsetX/Y`
(`m_a_86 / m_a_97 / m_d_528 / m_d_523 / m_e_546`). Offsets are indexed by the *absolute* animation frame index
(`animationFirstFrame[anim] + i`).

### Composition of flip/rotate flags

`drawAnimationFrame(g, anim, i, x, y, outer)` draws frame `frameId` at `(x + ox, y + oy)` with `flags = af.flags & 15`, after applying
the outer transform:

```
ox, oy = af.offsetX, af.offsetY ; f = af.flags & 15
if outer & 1: f = FLAGS_AFTER_FLIP_X[f & 7] | (f & ~7); ox = -ox
if outer & 2: f = FLAGS_AFTER_FLIP_Y[f & 7] | (f & ~7); oy = -oy
if outer & 4: f = FLAGS_AFTER_ROTATE[f & 7] | (f & ~7); (ox, oy) = (-oy, ox)
FLAGS_AFTER_FLIP_X  = {1,0,3,2,6,7,4,5}
FLAGS_AFTER_FLIP_Y  = {2,3,0,1,5,4,7,6}
FLAGS_AFTER_ROTATE  = {4,5,6,7,3,2,1,0}
```

`drawFrameModule` does the same for each frame module (`w,h` = module size, swapped when the module's own bit 2 is set):
flipX: `fmFlags` through the table and `x = -x - w`; flipY: `y = -y - h`; rotate: `(x, y) = (-y - h, x)`.
The module is finally drawn at (frameX + x, frameY + y) with `fmFlags & 15` (`FLAGS_TO_MIDP_TRANSFORM[f & 7]`).

## 7. Palettes and pixel data (bit 24)

### 7a. Palette section

```
u16  paletteFormat   colour format id (below)
u8   paletteCount    i_z (<= 16, DeviceConfig.i_z)
u8   colorCount      i_A, 0 means 256
colors[paletteCount][colorCount]   entries of the format below, palette after palette
```

W810 knows two formats (the others are compiled out by DeviceConfig; see below):

| id | name | entry | decoding |
|---|---|---|---|
| `0x8888` (34952) | ARGB8888 | u32 LE = int `0xAARRGGBB` (file bytes B, G, R, A) | used as is. If any alpha != 0xFF the sprite is flagged `hasTransparentColors`; alpha not 0/255 => `hasTranslucentColors` |
| `0x5515` (21781) | ARGB1555 | u16 LE: bit 15 opaque flag (1 = opaque), R = bits 10-14, G = bits 5-9, B = bits 0-4 | `argb = (opaque ? 0xFF000000 : 0) | (v & 0x7C00) << 9 | (v & 0x3E0) << 6 | (v & 0x1F) << 3` (5 bits shifted up, no replication). A transparent entry whose RGB is `0xF800F8` is stored as `0x00FF00FF` |

147 of the 151 sprites with palettes use `0x5515`, 4 use `0x8888`. Alpha 0 = transparent colour: `SpriteFrameCache` takes the first
palette entry with alpha 0 as the transparent index. The palette is a plain array: `getPalette(i)` returns `int[]` ARGB and
`setPalette(i, colors)` swaps it (used for team/paint colour variants, `applyPaletteEffect` for tints/fades).
All palettes of a sprite have the same colour count.

### 7b. Module pixel streams

Right after the palette section: `u16 pixelEncoding` (the value is stored in `AnimatedSprite.pixelEncoding`, temp `s_a`), then
for **each of the `moduleCount` modules in order** (shape modules have an empty stream):

```
u16 (u32 if featureFlags & 0x80)  length
u8  data[length]
```

The streams are concatenated in memory (`moduleDataBlob`, with `moduleDataOffset[i]` = running sum). Decoding a bitmap module
(`w*h` pixels, row-major, top row first, **no row padding**) yields palette indices; the palette picks the colours. The decoder is
`SpriteFrameCache.decodeModulePixels` (`m_a_237`) / `AnimatedSprite.decodeModulePixels` (`m_a_270`). Every codec stops when exactly
`w*h` pixels were produced.

| `pixelEncoding` | codec | per data byte `b` |
|---|---|---|
| `25840` (0x64F0) | **index + run** | `bits = number of bits to represent colorCount-1` (`runLengthShift`; e.g. 43 colours -> 6), `mask = (1<<bits)-1` (`runIndexMask`). `index = b & mask`, `count = (b >> bits) + 1`: emit `index` `count` times. (112 of 156 sprites) |
| `22258` (0x56F2) | **RLE with literal runs** | `b > 127`: `n = b - 128`, then `n` literal index bytes follow; else `n = b` (>0), one more byte follows and is repeated `n` times. (23 sprites) |
| `10225` (0x27F1) | **RLE, single or run** | `b > 127`: `n = b - 128`, next byte = index, repeated `n` times; else `b` itself is one pixel with index `b` (0..127). (15 sprites) |
| `5632` (0x1600) | 4 bits per pixel | two pixels per byte: high nibble first, then low nibble. (1 sprite, `9/59`) |
| `1024` (0x0400) | 2 bits per pixel | four pixels per byte, most significant pair first. Enabled on W810, not found in the data |
| `512` (0x0200) | 1 bit per pixel | eight pixels per byte, MSB first. Enabled, not found in the data |
| `22018` (0x5602) | 8 bits per pixel | one index byte per pixel. **Disabled on W810** (`DeviceConfig.z_aT` false); the code exists |

`width * height` of a module must be <= `DeviceConfig.i_B` (40000) on W810.
At load time, for each palette index the engine turns the decoded indices + palette into an `int[]` ARGB, creates an `Image`
with `Image.createRGBImage(argb, w, h, hasAlpha)` and caches it in `moduleImages[palette][module]`. `SpriteFrameCache` instead composes
whole frames itself from `moduleDataBlob` + `palettes`.

### 7c. PNG-atlas block (bit 29), used by the two fonts

```
u16 (u32 if featureFlags & 0x80)  pngLength
u8  png[pngLength]               an ordinary indexed PNG (colour type 3, 8 bit): the atlas of palette 0
u8  paletteCount                 (pack 4: 4)
u8  colorCount                   0 = 256 (pack 4/0: 6 colours, 4/1: 3)
u8  variants[(paletteCount - 1)] [colorCount*3 + 4 bytes] [colorCount + 4 bytes]
```

Each variant is the **data of the PNG `PLTE` chunk followed by its 4-byte CRC**, then the **`tRNS` chunk data followed by its CRC**
(with `colorCount` entries each). They are copied over the PNG at offsets `41` (PLTE data; `8` signature + `25` IHDR + `8`
chunk header) and `41 + (3n + 4) + 8` (tRNS data) to build an image for palette *k* (`readPngVariants`, `buildModuleImages`).
Palette 0 is the one inside the PNG itself. The glyph modules point into the atlas through their source x,y (section 4).
PNG sprites have no `pixelEncoding` and no module streams.

## 8. Fonts

A font sprite (`aom_a[0]`, `aom_a[1]`; pack 4 entries 0 and 1) is an ordinary sprite where **each glyph is a frame**:

- Frame 0 is a *metrics frame*: its frame-module **y offsets** encode the sizes. With `a, b, c` = y of FM 0, 1, 2:
  `baselineOffset = -a` (added to y when drawing), `fontHeight = -a + b`, `lineSpacing = c - b`.
  (Pack 4/0: y = -12, 0, 4 -> height 12, spacing 4.)
- `charSpacing` is 0; `spaceWidth = advance of glyph(' ')`.
- The advance (width) of a glyph is the **x offset of its first frame module** (`getCharWidth(glyph) = getFrameModuleOffsetX(glyph, 0)`); it
  is normally a transparent placeholder, the following frame modules draw the glyph pixels.
- `setCharMap(short[])` installs the char -> glyph hash table: `[bucketCount, (code, glyph) x bucketCount, then repeated (bucket, n, (code, glyph) x n)]`;
  `getGlyph(c)` looks `c % bucketCount` up and returns 1 when absent. The map itself lives in the game code/text resources, not in the sprite.
- Text escapes (`drawString`, `measureText`, `wrapText`): `\_` toggles underline (a `_` glyph under each char), `\^` toggles
  bold (glyph drawn twice 1 px apart, +1 px advance), `\<digit>` selects palette `digit`, control char `1` + `c` = set palette `c` (255 = restore),
  control char `2` + `c` = draw glyph `c` literally, `\n` = newline, space = `spaceWidth`.
- `anchor` is a MIDP anchor (HCENTER 1, VCENTER 2, RIGHT 8, BOTTOM 32).
- `measureText` leaves its result in the statics `textWidth` (`Cls_m.i_n`) and `textHeight` (`Cls_m.i_o`).
- `wrapText(text, maxWidth)` returns `short[]`: `[lineCount, (endIndex, width) x lineCount]`; `drawWrappedText` draws a subrange of lines
  with an optional character limit (typewriter effect).

## 9. Drawing paths (what the methods do)

- `drawFrame(g, frame, x, y, flags, ...)` loops over the frame's modules calling `drawFrameModule`; `drawFrameModule` resolves the module
  id/offset/flags, composes the outer flags (section 6) and calls `drawModule(g, module, x, y, flags)`.
- `drawModule`: shape modules (types 1-7) are drawn with `Graphics` primitives (`setColor(color)`, `drawRect`, `fillRect` (via the alpha
  helper when translucent), `drawArc/fillArc`, `drawLine` x3 or `fillTriangle`); bitmap modules via the cached module Image: PNG sprites
  with `drawRegion(atlas, srcX, srcY, w, h, transform, x, y)`, others with `drawRegion/drawImage` or `Graphics.drawRGB`.
- `drawMode` (static `i_w`) = 1 turns every draw into a bounding-box accumulation (used by `getFrameBounds`).
- `SpriteFrameCache` bypasses `drawModule`: it composes a whole frame into one pixel buffer from the module streams
  (`decodeModulePixels` + `palettes`) and draws that (see `30-sprites-fonts.names`).

## Variants not used on W810

The same loader supports other builds; flags (DeviceConfig names are in `20-device-config.names`):

- `z_bc` (columnar layout): the module, FM, frame, AF and animation tables are stored column after column instead of record after record
  (`readModulesColumnar` ... `readAnimationsColumnar`). W810: false (records, as documented here).
- Palette formats: `0x4444` (ARGB4444, `z_aJ`), `0x6505` (RGB565, `0xF81F` = transparent, `z_aL`), `0x3203` (RGB332, `0xC0` = transparent, `z_aM`),
  `0x8808` (RGB888, `0xFF00FF` = transparent, `z_aI`). All off on W810; an unknown format would not be consumed.
- Other pixel codec ids with their own switches (`z_aU..z_aZ`, `z_ba`, `z_bb`: ids 933, 1443, -24476, -24280, -23198, -22976, -24281, -23978):
  compiled out on W810; `-23978` is the "literal run RLE with 256 colours" codec of `supportsLiteralRunRleSpriteFormat`.
- `z_Y` (build PNG images in memory from the module streams: `buildPngImage`, CRC/Adler helpers, bit 25 precomputed CRCs),
  `z_X` (ARGB4444 arrays), `z_be/z_bf` (shorts for module source x,y / sizes), `z_aC` (packed 4/5-byte FM/AF records), `z_bz` (module usage masks),
  `z_bm` (palette per FM), `z_bn` (nested frames), `z_aB` (module remap tables), `z_bV` (BitmapFont delegate), `z_cr` (text scale).

## Appendix: reference parser (Python, verified on all W810 sprites)

```python
import struct
def parse_sprite(d):                       # d = pack entry payload without the type byte
    p = 0
    def u8():
        nonlocal p; v = d[p]; p += 1; return v
    def s8():
        v = u8(); return v - 256 if v > 127 else v
    def u16():
        nonlocal p; v = d[p] | d[p+1] << 8; p += 2; return v
    def s16():
        v = u16(); return v - 65536 if v > 32767 else v
    def u32():
        nonlocal p; v = struct.unpack_from('<I', d, p)[0]; p += 4; return v
    r = {}; r['sig'] = u16(); fl = r['flags'] = u32()
    mods = []
    for _ in range(u16()):
        t = u8(); m = {'type': t}
        assert t in (0, 255, 254, 253, 252, 251, 250, 249)
        if t in (255, 254, 252, 251, 250, 249): m['color'] = u32()
        if t == 0 and fl & 0x20: m['srcx'] = u16(); m['srcy'] = u16()
        if t in (0, 255, 254, 253, 252, 251): m['w'] = u8(); m['h'] = u8()
        if t in (252, 251): m['arc'] = (u16(), u16())
        if t in (250, 249): m['tri'] = [u16() for _ in range(4)]
        mods.append(m)
    r['modules'] = mods
    rd = s16 if fl & 0x400 else s8
    r['fms'] = [(u8(), rd(), rd(), u8()) for _ in range(u16())]            # (module, x, y, flags)
    r['rects'] = None
    if fl & 0x8000:
        n = u16(); r['rects'] = [(s16() if fl & 0x400 else u8()) for _ in range(4 * n)]
    frames = []
    for _ in range(u16()):
        n = u8(); first = u16(); nr = s8() if fl & 0x8000 else 0
        frames.append((n, first, nr))
    r['frames'] = frames
    rd2 = s16 if fl & 0x40000 else s8
    r['afs'] = [(u8(), u8(), rd2(), rd2(), u8()) for _ in range(u16())]     # (frame, duration, x, y, flags)
    r['anims'] = [(u8(), u16()) for _ in range(u16())]                      # (afCount, firstAf)
    if fl & 0x1000000 and p < len(d):
        r['palfmt'] = u16(); npal = u8(); ncol = u8() or 256
        es = {0x8888: 4, 0x5515: 2}[r['palfmt']]
        r['palettes'] = [[d[p + (k * ncol + c) * es: p + (k * ncol + c + 1) * es] for c in range(ncol)] for k in range(npal)]
        p += npal * ncol * es
        r['pixel_encoding'] = u16()
        r['streams'] = []
        for _ in mods:
            n = u32() if fl & 0x80 else u16(); r['streams'].append(d[p:p+n]); p += n
    if fl & 0x20000000:
        n = u32() if fl & 0x80 else u16(); r['png'] = d[p:p+n]; p += n
        npal = u8(); ncol = u8() or 256
        r['png_variants'] = [d[p + k * (ncol * 4 + 8): p + (k + 1) * (ncol * 4 + 8)] for k in range(npal - 1)]
        p += (npal - 1) * (ncol * 4 + 8)          # (3n+4) PLTE data+CRC, (n+4) tRNS data+CRC
    assert p == len(d)
    return r

def decode_module(encoding, ncol, blob, w, h):
    n = w * h; out = []; p = 0
    if encoding == 25840:
        bits = (ncol - 1).bit_length(); mask = (1 << bits) - 1
        while len(out) < n:
            b = blob[p]; p += 1; out += [b & mask] * ((b >> bits) + 1)
    elif encoding == 10225:
        while len(out) < n:
            b = blob[p]; p += 1
            if b > 127: out += [blob[p]] * (b - 128); p += 1
            else: out.append(b)
    elif encoding == 22258:
        while len(out) < n:
            b = blob[p]; p += 1
            if b > 127: out += list(blob[p:p + b - 128]); p += b - 128
            else: out += [blob[p]] * b; p += 1
    elif encoding == 5632:
        while len(out) < n:
            b = blob[p]; p += 1; out += [b >> 4, b & 15]
    elif encoding == 1024:
        while len(out) < n:
            b = blob[p]; p += 1; out += [b >> 6 & 3, b >> 4 & 3, b >> 2 & 3, b & 3]
    elif encoding == 512:
        while len(out) < n:
            b = blob[p]; p += 1; out += [(b >> k) & 1 for k in range(7, -1, -1)]
    return out[:n]
```

(`(ncol-1).bit_length()` equals the loader's loop that counts shifts until `colorCount-1` becomes 0.)
