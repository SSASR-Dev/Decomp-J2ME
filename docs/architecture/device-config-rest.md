# DeviceConfig: remaining flags (sprite codecs, layout switches, effects)

Continuation of `device-config.md`: the `Cls_e` (DeviceConfig) fields that were left unnamed. All are constant across the analysed builds unless noted. W810 value is the one in this build.
Names file: `mappings/.../55-device-config-rest.names`. 'Feature bit n' refers to the sprite header `featureFlags` (`animated-sprite.md` section 3), honoured because `usePerSpriteFeatureFlags` is true on W810.

| temp name | new name | W810 value | meaning |
|---|---|---|---|
| | **input / math / resources (GameEngine)** | | |
| `z_w` | `trackKeyHoldFrames` | `true` | per-key byte counters (24 keys): >0 frames held, 1 = just pressed, <0 just released; false: bit masks (pressed/released/held masks) |
| `z_B` | `useAtanLookupTable` | `true` | atan2 through a 4097-entry table filled lazily (otherwise a binary search per call) |
| `z_S` | `cacheResourcesInMemory` | `false` | openResource reads the pack index "/999" (name -> id, size) and keeps every opened resource in a byte[] cache |
| `z_U` | `readResourcesFromRecordStore` | `false` | resources not starting with "/" are read from RMS pack data (openRmsAsStream) instead of the jar |
| `z_ao` | `normalizeMagentaOnGetRgb` | `false` | GameEngine.getRgb: pixels whose RGB is 0xFF00FF are rewritten to exactly 0xFF00FF (colour key workaround) |
| `z_ap` | `normalizeColorKeyOnCreateImage` | `false` | createImage(byte[]): re-render through a magenta background and RGB array so transparent pixels become exact 0xFF00FF |
| `z_bR` | `hasDrawSuppressDebugKey` | `false` | debug: pressing internal key 6 toggles AnimatedSprite.isDrawSuppressed (module drawing on/off) |
| | **sound (SoundManager / pause)** | | |
| `z_O` | `stopSoundsOnPause` | `true` | stop all sound channels when the game is paused (also in the pause menu state) |
| `z_Q` | `createPlayersFromUrl` | `false` | sounds can be created from a URL (soundUrls[]) with Manager.createPlayer(url) before falling back to the byte data |
| `z_W` | `advanceOneAnimationFramePerUpdate` | `false` | animation timer (SoundManager.update): advance at most one frame per update instead of a while loop |
| `z_cc` | `drawFinishedAnimation` | `false` | animation player keeps drawing after the animation finished (last frame) |
| `z_cd` | `zeroDurationFrameHolds` | `true` | a frame with duration 0 is held (no advance, loop would never end) |
| | **screen capture / pixel effects (GameEngine image effects 0..11)** | | |
| `z_cf` | `hasImageEffects` | `true` | master switch of the screen-capture effects (effects 0..6 and 9 need an off-screen effect frame) |
| `z_cg` | `hasScreenEffect0` | `false` | image effect 0 enabled (parameter [0][4] reset to 250) |
| `z_ch` | `hasScreenEffect1` | `false` | image effect 1 enabled (parameter [1][3] reset to 250, [1][4] = skip the redraw this frame) |
| `z_ci` | `hasScreenEffect2` | `false` | image effect 2 enabled (only part of the capture-effect master check) |
| `z_cj` | `hasScreenEffect3` | `false` | image effect 3 enabled (only part of the capture-effect master check) |
| `z_ck` | `hasScreenEffect4` | `false` | image effect 4 enabled (only part of the capture-effect master check) |
| `z_cl` | `hasScreenEffect9` | `false` | image effect 9 enabled (15 parameters reset to e.g. 172, 104, 2 ...) |
| `z_cm` | `hasBlendEffect5` | `false` | effect 5 (mask 32): blendWithBackground |
| `z_cn` | `hasBlendEffect6` | `false` | effect 6 (mask 64): blendWithBackground |
| `z_co` | `hasGrayscaleEffect` | `false` | effect 7: applyGrayscale on drawn RGB arrays; shape colours go through grayscaleFromRed |
| `z_cp` | `hasHighlightBandEffect` | `false` | effect 8: horizontal highlight band over the RGB data (applyHighlightBand) |
| `z_cq` | `hasConstantAlphaEffect` | `false` | effect 10: constant alpha for sprites and animation players (applyConstantAlpha) |
| `z_cr` | `hasScaleAlphaEffect` | `false` | effect 11: scale + alpha of drawn sprites (applyScaleAndAlpha); also scales BitmapFont/AnimatedSprite text through fontScale |
| `z_ca` | `hasSoftwareFrameBuffer` | `false` | drawing goes to an own int[] frame buffer (AnimatedSprite.softwareFrameBuffer) with software clip, lines, rects, images and RGB blits |
| | **sprite file layout (AnimatedSprite loader)** | | |
| `z_bc` | `useColumnarTables` | `false` | module/FM/frame/AF/animation tables stored column by column (read*Columnar) |
| `z_au` | `hasPaletteSprites` | `true` | sprite feature bit 24: palettes + module pixel streams (readPalettesAndPixelData) |
| `z_at` | `hasRgbImageSprites` | `false` | sprite feature bit 3: pre-decoded RGB image data (readRgbImages) |
| `z_bF` | `hasShapeModules` | `true` | module types other than bitmap (rect, fill rect, arcs, triangles): moduleType[] and shape colours |
| `z_bG` | `useIndexedShapeColors` | `false` | shape module colour is a palette index byte (setColor(index)) instead of an RGB int |
| `z_bH` | `useFullSizeOutlineRect` | `false` | false: outline rect modules are drawn with width-1 / height-1 |
| `z_bd` | `useByteModuleSourceXY` | `false` | module source x/y stored as bytes (when the sprite feature bit 1 is set) |
| `z_bg` | `hasModuleIdHighBitsInFlags` | `false` | frame module flag bits 6-7 are bits 8-9 of the module id |
| `z_bh` | `useShortModuleIdsPerSprite` | `false` | frame module ids are shorts when the sprite feature bit 20 is set |
| `z_bi` | `useShortModuleIds` | `false` | frame module ids are always shorts (overrides the per-sprite switch) |
| `z_bj` | `useShortFrameModuleCountPerSprite` | `false` | frame module counts are shorts when the sprite feature bit 11 is set |
| `z_bk` | `useShortFrameModuleCount` | `false` | frame module counts are always shorts |
| `z_bl` | `useShortFrameModuleOffsets` | `true` | frame module x/y offsets are shorts instead of bytes |
| `z_bm` | `hasPerFrameModulePalette` | `false` | frame modules carry a palette index (sprite feature bit 14) |
| `z_bn` | `hasNestedFrames` | `false` | frame module flag 16 means the module id is another frame (drawn recursively) |
| `z_bo` | `computeFrameFirstModuleIndices` | `false` | frame first-module index is the running sum of the counts (not stored) |
| `z_bp` | `useShortAnimationFrameOffsets` | `true` | animation frame x/y offsets are shorts instead of bytes |
| `z_bq` | `computeAnimationFirstFrameIndices` | `false` | animation first-frame index is the running sum of the frame counts (not stored) |
| `z_br` | `hasFrameIdHighBitsInFlags` | `false` | animation frame flag bits 6-7 are bits 8-9 of the frame id |
| `z_bs` | `useShortAnimationFrameIdsPerSprite` | `false` | animation frame ids are shorts when the sprite feature bit 21 is set |
| `z_bt` | `useShortAnimationFrameIds` | `false` | animation frame ids are always shorts |
| `z_bu` | `useShortAnimationFrameCountPerSprite` | `false` | animation frame counts are shorts when the sprite feature bit 19 is set |
| `z_bv` | `useShortAnimationFrameCount` | `false` | animation frame counts are always shorts |
| `z_bI` | `hasFrameRects` | `true` | sprite feature bit 15: per frame collision/rect table (frameFirstRect) |
| `z_bJ` | `alwaysPrecomputeFrameBounds` | `true` | frame bounds table is built at load time even without the sprite feature bit 12 |
| `z_bK` | `hasFrameExtraBytes` | `false` | sprite feature bit 13: extra bytes per frame (frameExtraBytes) |
| `z_aE` | `useShortModuleDataOffsets` | `false` | offsets of the module pixel streams are shorts (moduleDataOffsetShort) instead of ints |
| `z_ce` | `storeModuleDataPerModule` | `false` | each module's pixel data (or PNG bytes) is its own byte[] (moduleDataPerModule) instead of one blob + offsets |
| `z_aD` | `keepBaseImagePerPalette` | `false` | the PNG atlas Image passed to load is kept as baseImages[0] and used for module drawing per palette |
| | **palette formats (the flag enables the format id)** | | |
| `z_aH` | `supportsPaletteArgb8888` | `true` | palette format 0x8888 (id -30584): 4 bytes per colour, ARGB |
| `z_aI` | `supportsPaletteRgb888` | `false` | palette format 0x8808 (id -30712): 3 bytes per colour, 0xFF00FF = transparent |
| `z_aJ` | `supportsPaletteArgb4444` | `false` | palette format 0x4444 (id 17476): u16 ARGB4444 |
| `z_aK` | `supportsPaletteArgb1555` | `true` | palette format 0x5515 (id 21781): u16, bit 15 = opaque, 5 bit R/G/B |
| `z_aL` | `supportsPaletteRgb565` | `false` | palette format 0x6505 (id 25861): u16 RGB565, 0xF81F = transparent |
| `z_aM` | `supportsPaletteRgb332` | `false` | palette format 0x3203 (id 12803): 1 byte RGB332, 0xC0 = transparent |
| | **module pixel codecs (pixelEncoding id)** | | |
| `z_aN` | `supportsPixelCodec1Bpp` | `true` | pixelEncoding 512: 1 bit per pixel |
| `z_aO` | `supportsPixelCodec2Bpp` | `true` | pixelEncoding 1024: 2 bits per pixel |
| `z_aP` | `supportsPixelCodec4Bpp` | `true` | pixelEncoding 5632: 4 bits per pixel |
| `z_aQ` | `supportsPixelCodecIndexRun` | `true` | pixelEncoding 25840: index + run length in one byte (runIndexMask/runLengthShift) |
| `z_aR` | `supportsPixelCodecRleSingleOrRun` | `true` | pixelEncoding 10225: byte > 127 = run (count, index), else single pixel |
| `z_aS` | `supportsPixelCodecRleLiteralRuns` | `true` | pixelEncoding 22258: literal runs and repeat runs |
| `z_aT` | `supportsPixelCodec8Bpp` | `false` | pixelEncoding 22018: one index byte per pixel |
| `z_aU` | `supportsPixelCodec5BitIndex3BitAlpha` | `false` | pixelEncoding 933: byte = 3 bit alpha + 5 bit palette index |
| `z_aV` | `supportsPixelCodec3BitIndex5BitAlpha` | `false` | pixelEncoding 1443: byte = 5 bit alpha + 3 bit palette index |
| `z_aW` | `maybeSupportsPixelCodec6BitPacked` | `false` | pixelEncoding -24476: indices packed 6 bits each (unconfirmed, sets translucent colours) |
| `z_aX` | `maybeSupportsPixelCodec7BitPacked` | `false` | pixelEncoding -24280: indices packed 7 bits each (unconfirmed, sets translucent colours) |
| `z_aY` | `supportsPixelCodecIndexAndAlphaBytes` | `false` | pixelEncoding -23198: two bytes per pixel, alpha byte then palette index |
| `z_aZ` | `supportsPixelCodecIndexRunWithAlphaPlane` | `false` | pixelEncoding -22976: index+run stream (as 25840) followed by an RLE alpha plane (254 = run escape) |
| `z_ba` | `supportsPixelCodecRleSingleOrRunWithAlphaPlane` | `false` | pixelEncoding -24281: 10225-style RLE stream followed by an RLE alpha plane (254 = run escape) |
| `z_ai` | `padModuleSizeToEven` | `false` | module decode: odd widths/heights are rounded up to even and the transparent colour index is searched in palette 0 |
| | **PNG building / recolour / image variants** | | |
| `z_Y` | `buildPngFromModuleStreams` | `false` | build PNG images in memory from the module pixel streams (buildPngImage, CRC table) |
| `z_Z` | `usePrecomputedPngChecksums` | `false` | built PNGs reuse stored CRC/Adler checksums per module (sprite feature bit 25) |
| `i_D` | `pngBuildBufferSize` | `256` | 256 bytes: scratch buffer for building PNG chunks (only allocated with buildPngFromModuleStreams) |
| `i_z` | `maxPaletteCount` | `16` | 16: maximum number of palettes per sprite (palettes[], baseImages[]) |
| `z_ac` | `disableModuleImageVariants` | `false` | true would disable the pre-flipped module image variants |
| `z_ad` | `usePrerenderedRotationVariants` | `false` | module image variants include the rotate-90 transform (bit 4 of the flags) |
| `z_ae` | `usePrerenderedFlipVariants` | `true` | module images are pre-rendered per flip combination (moduleImageVariants[palette][module][flags]); frame offsets are mirrored by hand |
| `i_A` | `moduleVariantCount` | `3` | 3: variants stored per module for the flip combinations |
| `z_by` | `recordModuleVariantUsage` | `false` | in draw mode 3 the used transform variants are recorded into moduleUsageMask |
| `z_bz` | `useModuleUsageMasks` | `false` | only build the module variants that were recorded in moduleUsageMask |
| `z_bY` | `supportsRecolorOnLoad` | `false` | palette recolour state (recolorLoadState) applied while the module images are built |
| `z_bU` | `rebuildModulesLazilyOnPaletteChange` | `false` | a module image is rebuilt on first draw after the palette generation changed |
| `i_G` | `enabledPaletteEffectMask` | `16` | 16: bit n enables palette effect n in applyPaletteEffect (1 red tint, 2 blue tint, 3 green tint, 4 grayscale, 5 darker); W810 = grayscale only |
| | **sprite drawing** | | |
| `z_ah` | `allocateTransformBuffersPerCall` | `false` | scaling and transforms allocate a fresh int[] instead of reusing the shared decode buffer |
| `z_aj` | `clipAtlasModulesManually` | `false` | atlas module draws are clipped against the Graphics clip by hand |
| `z_ar` | `skipModuleSetClip` | `false` | do not set/restore the Graphics clip around module draws |
| `z_as` | `usePreFlippedAtlasImages` | `false` | atlas module images exist per midp transform (0..2): the source rect is mirrored by hand |
| `z_aA` | `disableModuleClipCulling` | `false` | true would disable skipping modules entirely outside the clip rectangle |
| `z_aG` | `cacheLastDecodedModule` | `false` | the last decoded module (palette, module) is kept in the shared buffer and reused when drawn again |
| `z_bw` | `supportsDrawCommandRecording` | `false` | shouldDrawImage supports draw mode 0 (always draw) and mode 2 (record x/y/size of images into recorded* arrays) |
| `z_bx` | `trackBoundsInBoundsMode` | `true` | draw mode 1 accumulates the bounding box of the drawn modules |
| `z_bM` | `drawRgbModulesViaCreateRgbImage` | `false` | RGB module draws use createRGBImage + drawImage instead of drawRGB |
| `z_cb` | `maybeSupportsLayerMaskModules` | `false` | sprite render flag 2: type 5 modules select which following frame modules are drawn (mask i_S) |
| `z_bP` | `trackImageMemoryStats` | `false` | counts created module images and their pixels (i_M, i_N) |
| `z_bO` | `printDebugMessages` | `false` | System.out warnings (sprite without modules, missing char map, palette errors ...) |
| `z_bN` | `debugPaletteFormat` | `false` | read in empty debug branches while reading RGB image palettes |
| | **text / fonts** | | |
| `z_bS` | `useFrameBasedFont` | `true` | font glyphs are frames of the sprite (getGlyph via the char map); false: module based glyphs |
| `z_bT` | `supportsTextStyleMarkup` | `false` | wrapped text lines carry a 3rd value: palette and bold/underline state (\_ underline, \^ bold, \0-9 palette) |
| `z_bC` | `ignoreBoldUnderlineToggles` | `false` | \^ and \_ markup does not toggle bold/underline |
| `z_bD` | `ignoreBackslashEscapes` | `false` | a '\' escape in text is skipped without interpreting the next char |
| `z_bA` | `useFrameBoundsForCharWidth` | `false` | glyph width = width of the glyph frame bounds |
| `z_bV` | `useBitmapFontDelegate` | `false` | AnimatedSprite fonts may delegate drawing/measuring to a BitmapFont (useBitmapFontDelegate) |
| `z_bX` | `useFastWrapWithBitmapFont` | `false` | wrapText has an own loop when the BitmapFont delegate is used |
| `z_bW` | `useGlyphCache` | `false` | BitmapFont draws glyphs through a glyph image cache (glyphCacheSize) |
| `i_H` | `wrapLinesBufferSize` | `100` | 100: size of the short[] returned by wrapText (line break/width/state triples) |
| `z_al` | `sleepAfterTextDraw` | `false` | drawWrappedText sleeps sleepAfterTextDrawMs at the end (device repaint workaround) |
| `i_E` | `sleepAfterTextDrawMs` | `1` | 1: sleep in ms used with sleepAfterTextDraw |
| | **unused** | | |
| `z_R` | `unusedFlagR` | `false` | never read |
| `i_x` | `unusedIntX` | `4` | 4, never read |
| `z_bQ` | `unusedFlagBQ` | `false` | never read |
