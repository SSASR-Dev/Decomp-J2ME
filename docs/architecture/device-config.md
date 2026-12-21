# DeviceConfig (`Cls_e`) build flags

`Cls_e` holds ~210 static fields that Gameloft's build tool sets per device (screen size, key codes, sound behaviour, sprite data formats, driver workarounds). The W810 build has the values below. 43 fields differ across the 19 device builds analysed; those are the ones that should become `//#if` build switches. Fields marked *maybe* are named from partial evidence.

Not yet named (all constant across builds, mostly sprite-format/codec signatures and device hacks): z_h..z_cr leftovers such as the `z_aH`..`z_aY` sprite codec signature switches, `z_bc`..`z_bw`, `z_ca`..`z_cr`.

| temp name | new name | W810 value | meaning | varies across builds |
|---|---|---|---|---|
| `i_a` | `screenWidth` | `176` | LCD width in pixels (176 on W810) | yes |
| `i_b` | `screenHeight` | `220` | LCD height in pixels (220 on W810) | yes |
| `i_h` | `keySoftLeft` | `-6` | -6, standard MIDP soft key 1 code | yes |
| `i_i` | `keySoftRight` | `-7` | -7, standard MIDP soft key 2 code | yes |
| `i_d` | `targetFramesPerSecond` | `15` | 15 on W810 (12..25, one build 200); frame period is 1000 / this (GameEngine, audio task) | yes |
| `z_k` | `sleepBetweenFrames` | `true` | true: Thread.sleep the remainder of the frame; false: busy-wait with Thread.yield | yes |
| `z_m` | `useCallSerially` | `false` | true: drive the game loop with Display.callSerially instead of an own Thread | yes |
| `z_n` | `callServiceRepaints` | `true` | call serviceRepaints() after repaint() in the loop | yes |
| `z_o` | `detectPauseByPaintGap` | `true` | treat a long gap between paint calls as an interrupted/paused game (calls pause then resume) | yes |
| `i_f` | `pauseGapThresholdMs` | `3000` | 3000 on W810 (one build 4000): paint gap in ms that triggers the pause detection | yes |
| `z_a` | `useExplicitGc` | `true` | call System.gc() after releasing resources (sound players, sprite loads, resource streams) | yes |
| `z_am` | `forceAlphaInRgbImages` | `true` | always pass processAlpha=true to Image.createRGBImage | yes |
| `z_p` | `clipRgbDrawToScreenManually` | `false` | drawRGB is clipped against the screen bounds by hand (custom drawRGB routine) | yes |
| `z_az` | `clipRgbDrawToScreenManuallyAlt` | `true` | second switch that enables the same manual drawRGB clipping path as z_p | yes |
| `z_ay` | `clipRgbDrawToGraphicsClip` | `true` | manual drawRGB clipping also takes the Graphics clip rectangle into account | yes |
| `z_q` | `compensateRgbDrawTranslate` | `false` | drawRGB ignores Graphics.translate on this device: translate back by hand | yes |
| `z_t` | `compactRgbArrayBeforeDraw` | `false` | drawRGB offset bug workaround: move the pixels to the array start, offset 0 | yes |
| `i_g` | `translucentFillTileSize` | `64` | 64 on W810 (16 on others): side of the solid-colour tile used to fill translucent rectangles | yes |
| `z_u` | `useImageForTranslucentFillTile` | `false` | tile is an Image (true) rather than an int[] drawn with drawRGB (false) | yes |
| `z_v` | `mapSoftKeysInStandardOrder` | `true` | true: i_h -> softkey 18, i_i -> softkey 19; false: the two are swapped | yes |
| `i_u` | `maxSoundChannels` | `2` | 2 on W810 (1 on most builds, 3 on one): number of simultaneous Player slots | yes |
| `z_G` | `useSoundCommandThread` | `true` | sound commands are queued and executed on a separate thread | yes |
| `z_I` | `preloadSoundPlayers` | `true` | a Player is created per loaded effect at load time and reused | yes |
| `z_J` | `realizePlayersOnLoad` | `false` | realize() the preloaded Player right after creating it | yes |
| `z_K` | `prefetchPlayersOnLoad` | `false` | prefetch() the preloaded Player at load (otherwise at play time, with deallocate on stop) | yes |
| `z_L` | `rewindPlayerBeforeStart` | `true` | setMediaTime(0) before start() | yes |
| `z_N` | `releasePlayerWhenStopped` | `false` | close/release the Player slot as soon as it is stopped | yes |
| `z_P` | `setVolumeViaVolumeControl` | `true` | apply volume through the Player's VolumeControl | yes |
| `z_T` | `hasLzmaCompressedResources` | `false` | resource entries with flag >= 127 are LZMA compressed (13-byte header, lc/lp/pb props) | yes |
| `z_C` | `cacheDecodedStrings` | `true` | keep decoded String objects in memory (otherwise decoded on every lookup) | yes |
| `z_D` | `useBuiltInUtf8Decoder` | `true` | decode UTF-8 string data with an own decoder instead of new String(bytes, "UTF-8") | yes |
| `i_B` | `spriteScratchBufferSize` | `40000` | 40000 on W810 (67200/80000/80100 on others): pixels in the shared decode buffer (int[]/short[]/byte[]) | yes |
| `i_C` | `spriteSecondaryScratchBufferSize` | `10000` | 10000 on W810 (15000 on some): size of the second scratch buffer, 0 = same as i_B | yes |
| `z_aw` | `hasPerSpriteRgbMode` | `true` | sprite header bit 0 of i_C selects RGB-array storage for that sprite | yes |
| `z_aq` | `hasPaletteVariantImages` | `true` | sprite files contain palette-swapped PNG variants (PNG palette bytes patched at offset 41) | yes |
| `z_aB` | `hasModuleRemapTables` | `false` | per-palette module remap tables (aas_i), current table index i_ac | yes |
| `z_ag` | `hasPrecomputedFrameBounds` | `true` | frame bounding boxes (x, y, w, h) are precomputed into a table instead of being calculated | yes |
| `z_af` | `maybeUseParallelFrameModuleArrays` | `true` | frame-module entries stored in parallel arrays (module id, offsets, flags) rather than packed records | yes |
| `z_be` | `useShortModuleHotspots` | `true` | per-module hotspot offsets (as_c/as_d) stored as shorts instead of bytes | yes |
| `z_bf` | `useShortModuleDimensions` | `false` | per-module size arrays stored as shorts instead of bytes | yes |
| `z_bb` | `supportsLiteralRunRleSpriteFormat` | `false` | sprite pixel codec with signature -23978 (RLE of literal runs and repeat runs, 256 colours) | yes |
| `z_bL` | `skipSpriteLoadGc` | `false` | true: do not call System.gc() before/after loading and unloading sprites | yes |
| `z_bZ` | `useWholeFrameImageCache` | `false` | draw whole frames from a cached Image/RGB array when available | yes |
| `z_ax` | `maybeUseRgbFrameDrawPath` | `true` | takes the RGB-array frame draw path (with optional transform) even without the engine transform flag | yes |
| `z_aF` | `maybeUseLazyFrameImageCache` | `true` | per-palette frame Images created lazily on first use (when i_l >= 0) | yes |
| `i_j` | `keyFire` | `-5` | -5, fire / d-pad centre | no |
| `i_k` | `keyUp` | `-1` | -1 | no |
| `i_l` | `keyDown` | `-2` | -2 | no |
| `i_m` | `keyLeft` | `-3` | -3 | no |
| `i_n` | `keyRight` | `-4` | -4 | no |
| `i_e` | `pausedSleepMs` | `1` | ms slept per loop iteration while the game is paused (1) | no |
| `i_c` | `lowMemoryGcThresholdBytes` | `0` | if > 0 and free memory is below this after a frame, System.gc() is called (0 = off) | no |
| `z_b` | `trackElapsedFrameTime` | `true` | measure per-frame elapsed milliseconds and use it to count down timers | no |
| `z_c` | `skipNotifyDestroyedOnExit` | `false` | false: notifyDestroyed() is called when the game loop ends | no |
| `z_d` | `repaintOnResume` | `true` | repaint() when the canvas is shown again after a pause | no |
| `z_l` | `allowFrameDelayOverride` | `false` | honour a per-game custom frame delay (yield or sleep) in the loop | no |
| `z_r` | `skipFullScreenMode` | `false` | false: setFullScreenMode(true) is called when the canvas is shown | no |
| `z_h` | `hasOffscreenBuffer` | `false` | render to an off-screen Image and blit it in paint() | no |
| `z_i` | `useCustomOffscreenBlit` | `false` | blit the off-screen buffer through the custom sprite routine instead of drawImage | no |
| `z_j` | `squareOffscreenBuffer` | `false` | make the off-screen Image square (max of width/height) | no |
| `z_s` | `clipRectAfterSetClip` | `false` | also call clipRect after setClip (some devices ignore setClip alone) | no |
| `z_g` | `clipDrawRegionManually` | `true` | clip image-region draws against the screen by hand | no |
| `z_f` | `maybeSortLineEndpointsByY` | `false` | swaps line endpoints when y1 > y2 before drawing (unverified purpose) | no |
| `z_e` | `maybeFillAlphaRectViaImage` | `false` | draws filled rectangles through a temporary Image (unverified purpose) | no |
| `z_ak` | `emulateDrawRegionViaCreateImage` | `false` | use Image.createImage(sub-image) + drawImage instead of Graphics.drawRegion | no |
| `z_an` | `drawRgbViaImage` | `false` | draw RGB arrays by createRGBImage + drawImage instead of Graphics.drawRGB | no |
| `z_bE` | `maybeSupportsScaledRendering` | `false` | coordinates are scaled (Cls_m.z_a) in the clip/fill helpers | no |
| `z_A` | `flashBacklightForVibration` | `false` | the vibration helper calls flashBacklight instead of vibrate | no |
| `z_y` | `releasePreviousKeyOnNewPress` | `false` | synthesise keyReleased for the previously held key when another is pressed | no |
| `z_x` | `negateNegativeKeyCodes` | `false` | key code lookup uses the absolute value of negative codes | no |
| `z_z` | `hasExtraKeys` | `false` | map two extra device keys (i_o, i_p) to internal keys 22 and 23 | no |
| `i_o` | `keyExtra1` | `0` | extra key code mapped to internal key 22 (0 on W810, unused) | no |
| `i_p` | `keyExtra2` | `0` | extra key code mapped to internal key 23 (0 on W810, unused) | no |
| `i_q` | `fixedPointShift` | `12` | 12: fixed-point fraction bits (1.0 == 4096), used everywhere in the physics/projection code | no |
| `i_r` | `angleShift` | `11` | 11: full circle == 1 << 11 angle units (angle * 360 >> 11 converts to degrees) | no |
| `z_F` | `hasSound` | `true` | MMAPI sound enabled at all | no |
| `i_y` | `soundThreadRate` | `25` | 25: poll rate (Hz) of the sound command thread (period 1000 / this) | no |
| `z_H` | `synchronizeSoundQueue` | `false` | the sound command queue is accessed through synchronized methods | no |
| `z_M` | `trackPlayerStartTime` | `false` | remember System.currentTimeMillis() when a Player starts | no |
| `z_E` | `useChunkedStringTable` | `false` | string table split into chunks of 1 << i_t strings (up to i_s chunks) | no |
| `i_s` | `maxStringTableChunks` | `32` | 32: number of string table chunks | no |
| `i_t` | `stringChunkShift` | `10` | 10: log2 of strings per chunk (1024) | no |
| `i_v` | `readSkipBufferSize` | `256` | 256: buffer used to skip bytes in the resource stream when skip() is not usable (0 = use skip) | no |
| `i_w` | `recordChunkSize` | `-1` | -1 on W810: if > 0 RMS records are read/written in chunks of this size | no |
| `z_V` | `openRecordStoreWithVendor` | `false` | open RMS with (name, vendor, suite) authentication strings | no |
| `z_ab` | `useArgbIntPixelBuffer` | `true` | sprite decoding targets an int[] ARGB buffer | no |
| `z_X` | `useShortPixelBuffer` | `false` | sprite decoding targets a short[] ARGB4444 buffer (when z_ab is false) | no |
| `z_aa` | `usePerSpriteFeatureFlags` | `true` | each sprite header carries a feature bit mask (field i_y) that selects which data sections exist | no |
| `z_av` | `alwaysUseRgbSprites` | `false` | sprite frames kept as int[] RGB arrays instead of Images for every sprite | no |
| `i_F` | `maxModuleRemapTables` | `16` | 16: number of module remap tables | no |
| `z_aC` | `maybeUsePackedFrameModuleRecords` | `false` | frame-module entries stored as 5-byte packed records | no |
| `z_bB` | `supportsBackslashEscapeInText` | `true` | text renderer treats '\' as an escape character | no |
