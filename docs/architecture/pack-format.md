# Pack file format (W810 build, from GameEngine)

Verified by reading `GameEngine.openPack / readPartOffsets / openPackEntry / readPackEntry / decompressLzmaEntry`
(temporary names `Cls_p.m_a_189 / m_d_521 / m_A_2 / m_a_93 / m_a_178`). The files `0`..`14`, `EN`, `dataIGP` and the split parts
`9.1`, `9.2` ... in the JAR are packs of this kind. All integers are **little endian**.

```
u16  entryCount            total number of entries in the pack
u16  partCount             number of files the pack is split into (>= 1)
u16  partFirstEntry[partCount]   index of the first entry stored in each part
-- the offset table of the part follows (for part 0 it directly follows the header above):
u32  offset[entriesInPart + 1]   offset of every entry inside this part file, plus the end offset
... entry payloads ...
```

- Part 0 is the file named `<name>`; part N is the file named `<name>.N` (so `9`, `9.1`, `9.2` ...). Parts exist only to keep every
  file under the per-file size limit of some phones. Entry indexes are global across parts.
- An entry's payload starts with one **type byte**. If the byte is `>= 127` the rest is an **LZMA stream** and the real type is
  `byte - 127`; otherwise the rest is raw data. The length passed to the decoder is the whole payload length minus the type byte.
- The LZMA stream has the usual 13-byte `.lzma` header: 1 byte `lc/lp/pb` properties, 4 bytes dictionary size, 8 bytes uncompressed
  size, then the range-coded data (decoder: `GameEngine.lzmaDecode*`).
- The file `/999` is a separate index used when the whole JAR content is cached in memory: `u32 count`, then per resource
  `u32 nameLength`, the name bytes, and `u32 size` (read with `readIntLE`).
- The `EN` pack holds the text; its encoding is UTF-8 (`GameEngine.textEncoding`).

TODO(verify): the meaning of the type ids and the contents of each pack; how entry indexes map to sprite sheets (`AnimatedSprite`
loader), track data and sounds. That is the job of the pack tool in Phase 6.

## Census over all 47 builds (`python ssasr.py packs census`)

- 373 pack files in the high-tier builds parse and decode without errors, so the layout above is correct (offsets are strictly
  ordered, the last offset never exceeds the file size, every part file exists).
- **No entry in any build is actually LZMA-compressed.** The decoder in `GameEngine` and the `hasLzmaCompressedResources` flag
  exist, but every shipped pack stores raw data. A pack tool can ignore compression, but should still honour it.
- Entry type ids seen: `4` (about 6100 entries, general data), `0` (271), `1` (212), `3` (42). In the W810 pack `8` the entries of
  type 0 (15) and 1 (8) are the sounds (type picks the MIME type: MIDI / WAV), so ids 0 and 1 are audio (verified by extracting them: type 0 = WAV, type 1 = MIDI).
- Empty packs exist (entry count 0, e.g. `2` and `5` in W810): header `00 00 | 01 00 | 00 00 | <u32 offset>`.
- Files that are **not** packs: `0` (text list of sound MIME types), `999` (resource index), `dataIGP` (in-game promotion data),
  `icon.png`.
- The mid and lite builds do not use this layout for their resources: they ship many small single-resource files (`21`, `41`,
  `510`, ...). They need their own importer.
