# Track data format (W810 build)

Source: `RacingGame.loadTrackData` (temporary name `Cls_i.m_al_367`) and `readScenerySets` (`m_bJ_459`), which parse **pack `13`**
(`GameEngine.openPack("/13")`, `openPackEntry(trackIndex)`). Every parsed byte was checked by walking the six entries of the W810
pack `13` (entries `0000`..`0005`, type byte 4, stored raw): the parser lands exactly on the end of each entry (2 bytes before
it, see the end of this file) with plausible values (130/130/120/120/100/130 segments, medal times 54/58/62 s, ...).

Companion tables (same game, other packs, only summarised here):

| pack | entry | loader | content |
|---|---|---|---|
| `6` | 0 | `loadGameTables` (`m_ap_374`) | driver (vehicle) table (groups of records, 10 shorts each), track table (`trackTable`, 8 shorts per track slot), group lists |
| `13` | track index | `loadTrackData` (`m_al_367`) | **the track geometry and colours** (this document) |
| `14` | `trackTable[slot*8+1]` | `loadEventTables` (`m_ar_378`) | the events (race/time attack/mission variants) of a track and their thresholds, per-track names |
| `10` | image id | `loadImageFromPack` (`m_a_89`) | PNG backgrounds (ids from the track entry, `backgroundImageIds`) |
| `9` | sprite id | `loadMenuSprite` | AnimatedSprites of the sky, horizon, HUD ... (`i_dR`, `i_dY`, `aom_b`) |

Track index = `raceTrackIndex[currentRaceIndex]` (`ab_d`), the track slot in the track table is `raceTrackSlot` (`ab_c`). The six cup
tracks are `CUP_TRACKS` = `{0,1,2},{1,2,3},{2,3,4},{3,4,5}` (4 cups of 3 races).

## Primitive types

All multi byte values are **little endian** (`GameEngine.readShortLE/readIntLE`).

| name | size | decoder |
|---|---|---|
| `u8`  | 1 | `readByte() & 0xFF` |
| `u16` | 2 | `readShortLE` |
| `u32` | 4 | `readIntLE` |
| `rgb` | 3 | R, G, B bytes -> `0xFF000000 | R<<16 | G<<8 | B` (`readRgbColor`, `m_k_622`) |
| `s8`  | 1 | **sign-magnitude** (`readSignedByte`, `m_l_631`): bit 7 = sign, 7 bit magnitude (not two's complement!) |
| `s16` | 2 | sign-magnitude, bit 15 = sign (`readSignedShort`, `m_m_638`) |
| `s32` | 4 | sign-magnitude, bit 31 = sign (`readSignedInt`, `m_n_645`) |

Two exceptions: the per segment curve is read with a plain `readByte` and converted to a two's complement byte (`if > 127: -256`), and
the slope field below is a 5 bit two's complement value.

Units: 1 road segment = 1024 progress units = 10 m. Lateral position: `roadHalfWidth = 2048` = road edge. Angles: 2048 units per circle
(`value * 2048 / 360` for values given in degrees). See `racer.md`.

## Entry layout, in file order

Let `N` = `segmentCount` (read in the middle of the entry) and `K` = `objectSlotsPerSegment`.

| # | type | field | meaning |
|---|---|---|---|
| 1 | 144 bytes | (skipped, `GameEngine.skip(144)`) | 36 records of 4 bytes `(u16, u8, 0)`; not read by the game (looks like an editor profile). |
| 2 | rgb | `trackColors[5]` | **sky colour** (track 0: 0x58D0F8). Used to clear the sky (`setColor(ai_at[5])`). |
| 3 | rgb | `trackColors[6]` | second colour (track 0: 0x425665) |
| 4 | rgb | (skipped) | |
| 5 | rgb x4 | `trackColors[7]`, `[8]`, `[9]`, `[10]` | `[7]` -> `i_dB`, `[9]` -> `i_dC` (ground/horizon colours); `[8]` and `[10]` are always 0xFF0000 (markers) |
| 6 | u16 | `fogStartDistance` (`i_dD`) | camera depth where the distance fade starts (5000, 100 or 4000). The renderer fades towards depth 17408 (`(depth - dD) << 8 / (17408 - dD)`). |
| 7 | u8 `n` + `n` x u8 | `backgroundImageIds` (`as_n`) | image entries in pack 10: parallax background layers (e.g. `[9, 12]`). |
| 8 | u16 x3 | `trackColors[2..4]` | 150, 0..100, 30000 (meaning unknown; always the same shape) |
| 9 | u16 | `roadHalfWidth` (`i_dE`) | 2048 |
| 10 | u16 | `shoulderWidth` (`i_dF`) | 150 or 100: extra margin beyond a blocked edge |
| 11 | u8 | `laneDivisions` (`b_c`) = high nibble | 6: the road is divided in 6 lanes. `laneWidth = roadHalfWidth * 2 / laneDivisions` (`i_dH` = 682) |
| 12 | rgb x4 | (first skipped) `fogColor`? (`i_dG`), `trackColors[11]`, `[12]` | `[12]` = 0xFF0000; `i_dG` is 0x363636 / 0x4B4B4B-ish grey |
| 13 | u8 `n` + `n` x 4 bytes | (skipped, `i_ek`) | always 0 |
| 14 | u8 x5 | `weatherChanceType2`, `weatherClearThreshold`, `weatherChanceType3`, `weatherParamMin`, `weatherParamMax` | weather roll: random 0..99 `r`; `r < a` -> weather 2, `r < a + c` -> 3, `r < b` -> 0, else 1. Examples: track 0 `[2, 98, 0, 30, 40]`, track 3 `[90, 99, 0, 15, 25]` (rain/snow at 90 %). The values 3 and 5 force weather 0, track 0 forces weather 1. |
| 15 | u8 | `trackColors[13]` | image id (pack 10) of the overlay image `loadOverlayImage` (`m_bE_454`), value 3 in all tracks |
| 16 | **scenery sets**, see below | `readScenerySets` | |
| 17 | u16 `dN` | `surfaceStyleCount` | |
|    | `dN` x { u16 `surfaceStyleSizes`, u8 `surfaceStyleFlags`, rgb `surfaceStyleColors[0]`, rgb `surfaceStyleColors[1]` } | surface (stripe) styles | 9 bytes each; the two colours alternate along the road (`segment & 1`). Flags bit 0/1 = left/right edge. Used when `segmentSurfaceStyle` has the pattern `01xxxxxx`. |
| 18 | u8 `dO` | `roadPaletteCount` | always 24 |
|    | `dO` x { rgb, rgb, rgb, u8, u8, u16, u8, u8, u8, u8, u8 } | `roadPalettes[13 ints each]` | 18 bytes each; three colours then 8 numbers (index 3 and 4 of each record stay 0). Selected per segment through `segmentPaletteA/B`; accessor `getRoadPaletteValue(side, segment, index)`. |
| 19 | u16 `dQ` + `dQ` x { u8, u16 } | (`ab_o`, `as_p`) | 0 in the shipped tracks |
| 20 | u16 | `segmentCount` `N` (`i_dI`) | 130, 130, 120, 120, 100, 130 (x 10 m = lap length) |
| 21 | u8 | `objectSlotsPerSegment` `K` (`i_dK`) | 20 |
| 22 | s8 | `i_dY` (overwritten right after) | |
| 23 | s16 | `maybeBackgroundYOffset` (`i_ee`) | |
| 24 | u8 x3 | `medalTimesMs[0..2]` (`ai_bd`) | gold/silver/bronze in seconds (54, 58, 62), converted to fixed seconds `x1000 -> milliToFixed` |
| 25 | N x { u8 curve, u16 packed } | `segmentCurve`, `segmentSlope`, `segmentRoadFlags` | see per segment record below |
| 26 | 5 x u16 + u8 | (skipped) | |
| 27 | s16 `n` + `n` x s16 | `maybeTrackShortGroups` (`as_i`) | groups of 6 signed shorts (18/30/42 values in the six tracks) |
| 28 | u16 `n` + `n` x u32 | `ai_aw` | 0 in the shipped tracks |
| 29 | u16 `n` + `n` x (u32, u32) | `ai_ax` | 0 in the shipped tracks |
| 30 | N x { u8, u8 } | `segmentPaletteA`, `segmentPaletteB` | indexes into `roadPalettes` (24 entries) |
| 31 | u16 | `i_dP` | 80 in track 0, else 0 |
| 32 | N x u8 | `maybeSegmentByteN` (`ab_n`) | read but never used |
| 33 | u16 `n`; if `n == N`: N x u8 | `maybeSegmentFlagsU` (`ab_u`) | optional per segment byte |
| 34 | u16 `n` + `n` x u8 | (skipped) | |
| 35 | N x { u8, u8 } | `segmentRoadsideImage` (`ab_t`) | `[0]` image index (into the background pixel arrays `aai_j`), `[1]` kind (5, 6 = special: not drawn / not lane object) |
| 36 | N x K x u16 | `segmentObjects` (`as_q`) | roadside object slots: index `segment * K + slot`; value 0 = empty; high nibble `0x1000` marks sprite objects with the bits `0x300` set when visible |
| 37 | N x u8 | `segmentSurfaceStyle` (`ab_r`) | bits 6-7 = 1 -> use surface style `value & 15` |
| 38 | N x u8 | `maybeSegmentByteS` (`ab_s`) | |
| 39 | u8 `n` + `n` x { u8 `m`, `m` x 4 x s16 } | `introCameraPaths` (`aas_e`) | fly-by camera before the race: per keyframe (segment, height, yaw in degrees, speed) |
| 40 | u16 `n` + `n` x { u16, u8, u8 } | `maybeTrackTriples` (`as_r`), only if `z_A` is set, otherwise skipped (`4 * n` bytes) | |
| 41 | s8 | `horizonSpriteId` (`i_dR`) | sprite (pack 9) of the horizon: 15..21 |
| 42 | u8 | `horizonSpriteY` (`i_dS`) | |
| 43 | s16 | `backgroundScrollOffset` (`i_dT`) | 180..215 |
| 44 | s16 `n` + `ceil(n/4)` x 4 x s16 | `maybeBranchTableA` (`ai_ay`) | `n` is in shorts; records of 4 shorts (branch segment A/B, target A/B). 0 in the shipped tracks |
| 45 | s16 `n` + `ceil(n/4)` x 4 x s16 | `maybeBranchTableB` (`ai_az`) | same; 0 in the shipped tracks |

(The six entries end 2 bytes after the last field read here; nothing in the game reads them.)

### Per segment record (item 25)

```
u8   curve        two's complement degrees of heading change over this segment (-5 = turn left 5 deg per 10 m)
u16  packed       bits 0..6  : segmentRoadFlags (low 7 bits)
                  bits 7..11 : slope, 5 bit two's complement, in degrees (pitch of the segment)
```

- `segmentCurve[i] = curve * 2048 / 360` (angle units).
- `segmentSlope[i] = slope * 2048 / 360 * FIXED_ONE` (fixed point angle used for the camera pitch and for the entity gravity code).
- `segmentRoadFlags` bits: **0** left lane blocked (the left edge moves in by one `laneWidth`), **1** right lane blocked, **2-3** left wall/shoulder
  (the left limit moves out by `shoulderWidth`), **4-5** right wall/shoulder. A normal road piece has the value 20 (both shoulders). The
  limits are computed by `getLeftRoadEdge` (`m_u_681`) and `getRightRoadEdge` (`m_v_685`).
- The lateral extent of segment `i` is `[getLeftRoadEdge(i), getRightRoadEdge(i)]`, centred on 0, normally `[-2048, 2048]`.

### Scenery sets (item 16, `readScenerySets` = `m_bJ_459`)

```
u16 setCount                       (16..25 per track)
repeat setCount:
  u8  n ; 2*n x u16                -> n pairs of shorts (`aas_g`)   (verified: with n x u16 the parse fails)
  u8  elementCount
  repeat elementCount:
    u8 type
      0 : u8 r, u8 g, u8 b                      colour element (also sets the current colour group `(r<<16)|(g<<8)|b`)
      1 : 7 x u16                               (9 shorts in memory, [1] unused)
      2 : 10 x u16, then u16 flags              flags bit 4096 -> `markSpriteForRaceEx(group & 0xFF, false, true)`
      3 : 7 x u16
      6 : u16 x7 (order: [8],[2..7]), u16 [9], u16 [1], u16 [10], u16 [11]   total 11 x u16; marks sprite `[8] & 255`
```

Elements of type 1/2/3/6 describe animated scenery sprites (sprite id, position along the road, ...). Meaning of the individual
fields is not decoded yet (TODO).

## Pack 14 (events), verified

`loadEventTables` (`m_ar_378`) reads, for every track slot whose `trackTable[slot*8+1]` is not -1, the pack 14 entry with that index
(W810: entries 0..5, all parse exactly to the end of the file):

```
u8  n                                   (1 in the shipped data)
n x { u16 nameTextId, u16, u16, u8, u32, s8, s8, u8, u8, u8 }    aai_k..aai_t, 16 bytes; aai_k = text id of the track name (51 = SEASIDE HILL ...)
u8  variantCount                         7 for track slot 0, 6 for the others (event types 0..5 and 6 only in slot 0)
repeat variantCount:                     eventParams = aaai_d[track][variant][0..16]
  u8  eventType                          0 normal race, 1 time attack, 2 collect contest, 3 drift contest, 4 stop and go,
                                         5 last but not least, 6 tutorial (the code also knows 7..12, not used by this data)
  s32 gold, s32 silver, s32 bronze       thresholds: collect = rings (10..30), drift = points (2000/1500/1000)
  u8  nameIndex                          index into aai_k[track]
  u8  laps                               3 normal race / last but not least, 5 or 1 time attack, 1 otherwise -> lapCount
  s16 zoneStart, s16 zoneLength          -1 = whole lap (drift contest of track 0: 0..129)
  s8 x4, u16, s8 x2, u8 x2               fields [8]..[16], unused or event specific
  u8  n ; n x { u16, u8, u16 }           eventLapBonus (aaai_e)
  u8  n ; n x { u8, u16, u8, u16, u16 }  eventCollectibles (aaai_f, a runtime int is added)
  u8  n ; n x { u8, u16, u16, u16 }      skipped
  u8  n ; n x u32                        eventExtraInts (aaai_g, 29..56 values like 0xFF01F003: object/marker references)
  s16 n ; n x s16                        eventShortLists (aaas_b[trackSpriteId][variant], `m_g_582`)
```

`aaab_b[eventType]` collects all `(track, variant)` pairs found with that event type; the menus use it to build their lists. The
default best values `timeAttackBestTimes / stopAndGoBestScores / lastButNotLeastBestScores` come from the gold/silver/bronze
thresholds and are persisted in the RMS stores `Sonic_Racing_Time_Attack` and `Sonic_Racing_Mode_Record`.
