# SSASR J2ME: decompile, reverse and unify plan

Goal: turn 47 obfuscated Gameloft J2ME builds of *Sonic & SEGA All-Stars Racing* ("Sonic Racing", main class `GloftSORA`, 2010) into **one readable, documented source tree** that can also rebuild each device build.

## Decisions

| # | Topic | Decision |
|---|---|---|
| 1 | End goal | **A** readable and documented reference source (primary). **B** a single tree that can rebuild each device build (secondary, best effort). **C** a modern port is a separate project later. |
| 2 | Naming | Descriptive modern Java names plus helpful comments. |
| 3 | Per-device code | `//#if` / `//#else` / `//#endif` comment switches (Antenna style). Plain values go in a generated `Config.java`. |
| 4 | Build driver | Python 3 (3.9 or newer, standard library only where possible). It must run on Linux and Windows: use `pathlib`, no shell scripts, download tools on demand. |
| 5 | Lite tier | Folded into the main tree. The device profile configures it (`TIER_LITE`). |
| 6 | Assets and JARs | **Not in git.** The repo is meant to be open sourced, so users supply their own JARs in `orig/`. `orig/`, `work/`, `build/`, `tools/bin/` and extracted assets are all gitignored. The repo ships only code, mappings, notes, recipes (hash and offsets, not data) and scripts. |

## Facts established from `orig/`

- 47 JARs, 46 JADs (no JAD for `s60v2`), builds dated 30 Jan to 19 May 2010, versions 1.0.0 to 1.3.9, English only.
- All class files are Java 1.1 format (major version 45). They were produced with javac 1.4.2, 1.5.0 or 1.6.0 and obfuscated with ProGuard, so class, field and method names are single letters and differ between builds.
- Three code tiers:
  - **Lite** (3 builds, 5-6 classes): KG800, s40v2, s40v2a-N6101.
  - **Mid** (17 builds, 8 classes, 193-217 KB of code).
  - **High** (27 builds, 24-32 classes, 357-520 KB of code, including the touch-screen `TS` builds).
- W810 (about 703 methods, 32 classes) and KU990 (about 1132 methods, 29 classes) keep the most structure of the high-tier builds. They are the reference builds. Re-check this against `docs/variants.md` once class-level matching exists.
- Data files are Gameloft packs (`0`-`14`, `999`, `EN`, `dataIGP`, and split parts such as `9.1` to `9.10`). There are 1258 files but only 521 distinct ones.

## Repository layout

```
orig/                 user-supplied JARs and JADs (gitignored, read-only)
ssasr.py              Python entry point (thin; calls tools/ssasr_tools)
tools/ssasr_tools/    our Python package (cross-platform)
tools/tools.lock.json pinned external tool versions and SHA-256
tools/bin/            downloaded tools (gitignored)
work/                 disposable outputs (gitignored)
  extracted/<build>/  raw unzip
  uniq/<build>.jar    every class/field/method given a unique name
  decomp/<build>/     decompiler outputs
  named/<build>/      decompiled again after applying real names
mappings/             canonical.tiny, builds/<build>.tiny (committed)
src/main/java/        merged source with //#if switches
res/                  pack recipes and format notes (no asset data)
devices/<build>.yml   per-device switches, screen, packs, manifest, ProGuard config
docs/                 PLAN.md, variants, formats, architecture, naming rules
```

## Phases

0. **Setup and preservation.** Hash `orig/`, make it read-only, `git init`. Add `ssasr.py setup` to download pinned tools: Vineflower, CFR, Procyon, Krakatau, Enigma, tiny-remapper, ProGuard. Later phases add Matcher, Recaf, a JDK 8 or ECJ, the MIDP/CLDC library stubs and FreeJ2ME-Plus.
1. **Inventory.** `ssasr.py inventory` writes `docs/variants.csv` and `docs/variants.md`: manifest and JAD fields, JAD size check, version, build date, class, method and field counts, phone-specific libraries used, touch support, resolution, data files with hashes, code tier and nearest neighbour.
2. **Unique names and raw decompile.** Give every class, field and method in every build a unique temporary name (needed because ProGuard reuses names that are invalid in Java source). Decompile with Vineflower, CFR and Procyon, and disassemble with Krakatau. Record the methods that fail in each tool.
3. **Reference builds compile again.** Start with W810, then KU990, X1 and C702. Build a test harness:
   - Compare the compiled bytecode with the original after normalising both.
   - Optionally run a frame-hash replay in a headless emulator.
4. **Reverse engineering and naming** (the main manual effort). Names live in Enigma mappings, not in edited code. Order: app class and game loop, pack loader, text strings, sound, save data (stores `Sonic_Racing`, `Sonic_Racing_Mode_Record`, `Sonic_Racing_Time_Attack`), sprites, fixed-point maths, the fake-3D road renderer, racers/AI/items, menu state machine, time attack, in-game promotion, debug cheats. Rebuild the empty constant interfaces as named constants.
5. **Carry names across all 47 builds** with Matcher along the nearest-neighbour chain. Record where ProGuard inlined methods or merged classes. Report match coverage per build.
6. **Data formats and asset pipeline** (parallel with 3-5). Decode the pack format and the formats inside it. Write `gpack` to unpack and repack byte-identically. Dedupe by hash. Per-build recipes record what each build's packs contain.
7. **Merge into one tree.** Classify every difference as identical, value-only, feature on/off or version difference. Start from W810+KU990, then fold in the other high-tier builds, then mid, then lite.
8. **Build system and device profiles.** Per device: apply switches, compile, run ProGuard, pack, write JAR and JAD. The build runs on Linux and Windows. CI checks that all 47 builds compile, packs are byte-identical, bytecode is close to the original, and the game reaches its menu in an emulator.
9. **Docs and release.** File formats, architecture, variant table, naming rules, how to build, known differences from the originals.

## Risks

| Risk | Handling |
|---|---|
| Huge classes (170-200 KB) make decompilers fail on some methods | Use several decompilers plus Krakatau, and fix methods by hand |
| ProGuard inlining and merging in mid and lite tiers | Match behaviour and normalised bytecode, and record inlining relations |
| Reused ProGuard names are not valid Java | Unique names first (Phase 2) |
| CLDC 1.0 has no floating point | Add a check that forbids `float`/`double` in the merged source |
| Modern JDKs can't emit class files this old | JDK 8 or ECJ plus ProGuard `-microedition`; confirm in Phase 3 |
| Emulator vs real phone differences | Test in FreeJ2ME, keep quirks behind switches |
| Copyright (Gameloft/SEGA) | Never commit original JARs or assets; document this in the README |

## Workflow (decided during Phase 3)

```
orig JAR --uniq--> work/uniq (unique temp names, InnerClasses stripped)
         --decompile (Vineflower)--> work/decomp
         --baseline (mechanical fixups, tools/ssasr_tools/fixups.py)--> work/baseline
         --patch-apply (hand edits, patches/<build>/*.patch)--> work/manual
         --compile (JDK 8, -source 1.3 -target 1.1, CLDC/MIDP stub jars)--> work/compiled
         --compare (per-method bytecode check)  and  --package (ProGuard -microedition)--> dist/*.jar
```

- Vineflower is the base decompiler. CFR and Procyon are kept for cross-checking hard methods.
- Recurring problems are fixed by automatic, logged fixups. One-off problems become small patch files (only the changed hunks are committed, never whole decompiled files).
- **Stabilise, then rename.** Once a build compiles, its *recompiled* classes become the canonical input for naming: apply Enigma mappings to them, decompile again, and the output keeps compiling. After naming is done the curated tree under `src/` is the source of truth. Mappings are then only used to carry names to the other builds (Phase 5).
- `src/` is a derived work of the original game code. Keep the repository private or get legal advice before publishing it. The tooling, mappings, patches and docs are the parts that make sense to open source on their own.

## Findings from Phase 3 (W810)

- ProGuard left `InnerClasses` attributes with names that don't follow `Outer$Inner`. Decompilers then nest or lose classes (`<unrepresentable>`). Fix: strip them in `uniq`.
- Interfaces contain dead `static {}` blocks (ProGuard removed unused constants but kept the code that built them). Java can't express that, so a fixup removes them and logs it.
- Vineflower writes bare `var0;` statements for popped values. A fixup removes them.
- After those fixups, W810 had 13 type-inference errors: `Integer` to `int` unboxing, locals reused for several array types, a `char` that should be `int`, and a `final` field assigned outside its initialiser. They are patched by hand.
- Result: W810 compiles with JDK 8 and produces version-45 class files. About 77% of methods have byte-identical code, a further 46 match ignoring local-variable numbering, and the rest differ in control-flow layout.
- The rebuilt JAR (preverified with ProGuard `-microedition`) boots in FreeJ2ME-Plus to the same first screen as the original.

## Strategy change: reference builds only (decided after the all-builds compile run)

Running the pipeline on all 47 builds showed that only the least-optimised builds decompile cleanly:

| Group | Result of baseline + autofix |
|---|---|
| W810 (keypad), KU990 (touch) | compile with **0 errors**, no hand patches |
| other high-tier builds | 4-9 errors hiding about 380 deeper `int`/`boolean` type errors in the huge game classes |
| mid and lite tiers | 88-136 errors (`int`/`boolean` merged, `this` reassigned, ...) |

ProGuard's optimisation merges `boolean` and `int` registers, so recovering exact types in the other builds would mean a lot of per-method work that adds nothing: the merged tree is built from the **reference builds**, and the other builds only need to be *compared* with them. Therefore:

- Phase 3 is complete once W810 and KU990 compile and run (done for compile; emulator checks pending).
- Phases 5 and 7 compare the other builds at bytecode level (names, method fingerprints) and by diffing the decompiler text. They don't need to recompile them. Their differences are expressed as `//#if` switches or `Config` values on top of the reference tree, and the generated device builds are then checked against the originals.
- The error-driven autofixer is kept, since it is cheap and may help individual methods later.

## Emulator testing

FreeJ2ME-Plus (AWT frontend) runs the rebuilt JARs. `tools/ssasr_tools/emu.py` drives it with `xdotool` and ImageMagick `import` (window screenshots), and `ssasr.py smoke <build>` replays the same key script on the original and the rebuilt JAR and compares screenshots.

What works on KDE/Wayland (XWayland window): `xdotool windowactivate --sync <win>` followed by a normal `xdotool keydown/keyup <key>` (XTEST). `XSendEvent` (`--window`) and click-to-focus do **not** work. FreeJ2ME restarts itself once to change the text encoding, so the window must be found by name after launch. Keypad digits need `KP_<n>` (`KP_5` = "5 to continue"); arrows and Return work as is.

Result for W810: the original and the rebuilt JAR show identical screens through sound prompt, title, main menu, play menu and the tutorial race (animated menus differ by a few hundred pixels, random tutorial hint texts differ). A headless, cross-platform driver (Java harness calling `MobilePlatform.load/runJar/keyPressed` and reading the LCD buffer) is still planned so CI does not need a desktop; `ydotool` is available as a fallback input method if `xdotool` stops working.

## Device configuration (found while naming)

Every build with ProGuard "level" high enough to keep it contains a class with about 208 static fields and no logic (W810: `Cls_e`, renamed `DeviceConfig`). It is Gameloft's per-device build configuration: screen size, soft key codes, and ~200 feature flags. Across the 19 builds that keep it with an identical layout, **only 45 of the 208 fields differ**; the table is in `docs/device-config-matrix.csv`. This is the starting list of `//#if` switches and `Config` constants for Phase 7. Builds that lost the class (the K800i/W910i/K850i family, mid and lite tiers) had these values inlined by ProGuard and must be recovered from the code instead.

## Phase 4/5 findings (naming and cross-build matching)

- **Names** live in `mappings/<build>/*.names` (`C/F/M` lines keyed by temporary names). `ssasr.py name <build>` applies them with tiny-remapper, decompiles again and compile-checks. `ssasr.py names-check` validates without building. About 430 lines are written for W810: `DeviceConfig`, sprite caches and animators, engine (`GameEngine`: lifecycle, frame loop, key maps, fixed-point helpers, pack reader, **LZMA decoder**), sound classes, bitmap font.
- **Fixed point:** 12 fractional bits (`GameEngine.FIXED_ONE` = 4096); angles use 2048 units per circle; `FIXED_PI` = 1686629713 / 2^29.
- **Packs** are little-endian offset tables with optional LZMA entries: see `docs/architecture/pack-format.md`.
- **ProGuard merged unrelated classes**: `SoundManager` (static multi-channel sound code) shares a class with a sprite-animation instance. Split them when the source tree is frozen.
- **Device config:** see above; `docs/architecture/device-config.md` documents the fields, `docs/device-config-matrix.csv` the values.
- **Matching** (`ssasr.py propagate <ref> <build>`, `tools/ssasr_tools/match.py`): bytecode fingerprints (library calls, constants, strings; own classes anonymised) give anchor methods, class pairs and then fields (aligned code plus declaration order). Against W810, KU990 matches 22/32 classes, 747/1024 methods and 1008/1781 fields; C702 matches 19/32, 256/1024 and 685/1781 (heavy inlining). All real code classes match; constant interfaces are matched through shared field uses. Propagated names come out as `mappings/<build>/90-propagated.names` (generated; do not edit). KU990 named source compiles, and most of its classes differ from W810's only in small details, which is the raw material for Phase 7.

## Finding: mid and lite tiers are the same source, specialised by configuration

Propagating W810's names works for the high tier (12-13 of 16 classes, about half of the fields) but not for the mid tier (K750, U600, ...: 1 class, 0 fields). Measured on K750: 355 methods against W810's 1086, only 8 identical method signatures, and only 17 of 641 larger W810 methods have any similar counterpart. The reason is that these builds had their device configuration folded in as constants (no `DeviceConfig` class is left), ProGuard then removed dead branches and inlined heavily. So bytecode matching cannot carry names across that gap, and those builds are not separate code bases.

Consequence for Phase 7: the unified tree is the single source; every device build is `unified source + that device's DeviceConfig values + ProGuard`. For the 19 high-tier builds that still contain `DeviceConfig`, the exact values are known (`docs/device-config-matrix.csv`). For the others the values must be inferred (screen size from the manifest, key codes and feature flags from the closest device family) and then verified by building and comparing behaviour in the emulator. The smoke test and the per-build comparison tools already exist for that.

## Phase 6 status (assets)

- `ssasr.py packs census|unpack` reads all high-tier packs (373 files OK, nothing LZMA-compressed in practice).
- `ssasr.py sprites <build>` parses every sprite entry (W810: 156 of 156 parse, 680 frames rendered) and writes contact sheets; format in `docs/architecture/animated-sprite.md`. Verified visually (title splash, roadside objects).
- `ssasr.py tracks <build>` parses pack 13 (track geometry, colours, scenery, per-segment curve/slope/flags, intro cameras) into `work/tracks/<build>/NNNN.json`: all 170 tracks of all builds that have pack 13 parse and end exactly 2 bytes before the end of the entry, so the format is identical across game versions. Format and a correction (scenery `n` counts pairs) in `docs/architecture/track-format.md`; the game flow and state machine are in `docs/architecture/game-flow.md`.
- Still to do: decoders for the other pack contents (text `EN`, track and level data, the sound pack index), a repack tool with a byte-identical round trip, and an importer for the mid/lite tier file layout.

## Phase 7/8 status: unified tree, first end-to-end result

- `ssasr.py unify --base W810 W810 KU990` merges the named sources into `src/main/java` with Antenna-style `//#if DEV_<key>` blocks (an N-way merge relative to the base build; files that exist for some builds only are wrapped whole). `ssasr.py preprocess` / `build` select one device's variant, compile it with JDK 8 and package `dist/<build>.jar`.
- The merge is lossless: preprocessing the merged tree reproduces each build's named source exactly (checked for W810 and KU990), and both variants compile.
- Decompiled locals are renumbered per method (`var0`, `var1`, ...) in order of first appearance so equal code gives equal text; this removed most merge noise.
- **End-to-end:** the W810 JAR built from the unified tree plays like the original through the sound prompt, title, menus and the tutorial race (headless emulator comparison; remaining pixel differences are animation timing and random hints).
- `src/main/java` is *generated* for now and not committed: naming of `RacingGame` is still in progress, and each rename would regenerate (and invalidate any hand edits to) the tree. Commit it when the names are frozen.
- Conditions are per device (`DEV_KU990`). They should later become feature switches (`USE_TOUCH`, screen size from `DeviceConfig`), derived from `docs/device-config-matrix.csv`.
- **Headless emulator:** `tools/java/HeadlessDriver.java` drives FreeJ2ME-Plus without a window (MIDP key codes in, LCD buffer out); `ssasr.py smoke` uses it by default (`--desktop` selects the xdotool path). Screenshot colours are not faithful (libretro mode), but identical code gives identical pixels. The desktop path proved fragile (window resizing, focus) and also takes over the user's screen.
- Pack tooling: JAR -> unpack -> repack is byte-identical for all 573 pack files in the 47 builds (`ssasr.py packs verify`). Audio entries come out as `.mid` (type 1) and `.wav` (type 0).

## Device profiles (settings as data)

`devices/<key>.json` holds the `DeviceConfig` values of one device (field list in declaration order). `ssasr.py devices extract <build>` writes it from the build's named source; `ssasr.py devices check <build>` verifies that the class generated from template + profile has exactly the build's own values (true for W810 and KU990). `unify` no longer merges `DeviceConfig.java`: the base build's class is the template, and `ssasr.py build` renders it per device (fields only some devices have are appended for those devices). W810 vs KU990: 25 of 208 settings differ (sound channel count and player preloading, RGB clipping workarounds, screen height, pause detection ...).

Next: extract profiles for the other 25 high-tier builds (needs `ssasr.py propagate` + `name` for each), and turn the per-device `//#if DEV_x` conditions in the code into feature switches by recognising which device sets they cover; the profile values give the switches (`maxSoundChannels`, `useTouchScreen`-style flags, screen size) their meaning.

## Unified tree with 22 devices and feature switches

- `ssasr.py unify --base W810 <builds>` now merges all 22 high-tier builds that have a `devices/<key>.json` (48 s). It is lossless: preprocessing reproduces every device's named source exactly, and W810 and KU990 still compile and package from the merged tree.
- `features.py` rewrites a condition `DEV_a || DEV_b ...` to a feature switch when the device set equals the set of devices sharing one `DeviceConfig` value (`CFG_<field>` for booleans, `CFG_<field>_<value>` otherwise; `!` for the complement). Each device defines its symbols from its own profile. The switch table is `docs/feature-switches.md`.
- **Finding:** of 14,240 conditions only 1,228 (26 of 495 distinct device sets) are explained by a configuration value. Most differences between the high-tier builds are **not** configuration: they are code differences between game versions (1.0.x to 1.3.x), plus decompiler variation, which is why many sets are ad hoc. Collapsing those needs real review per block (or taking the newest version as the base and treating older ones as history). The configuration-driven part (screen size, sound channels, RGB clipping workarounds, player preloading ...) is already data.
- Suggested policy for Phase 7: use the newest build of each family as the base, drop older-version-only blocks unless a device needs them, and keep `//#if` only for genuine device behaviour.

## Verification status of the two reference builds

Headless emulator comparison of the original JAR against the JAR built from the unified tree (`ssasr.py build` then `ssasr.py smoke`):

| build | input | covered | result |
|---|---|---|---|
| W810 (keypad, 176x220) | keys | sound prompt, title, menus, tutorial prompt, tutorial race (countdown, steering) | same screens; differences are timing and random hints (a few hundred to a few thousand pixels of 38,720) |
| KU990 (touch, 400x240) | keys + taps | same path with the touch UI (virtual pad, Skip and pause buttons) | same screens; differences are timing (about 200-1700 pixels of 96,000) |

The headless driver supports `key`, `tap`, `drag`, `wait`, `shot`. It does not yet compare audio, and screenshot colours are not faithful (libretro mode), only comparable.

## What the conditions in the unified tree really are (measured 2026-12-13)

In the 22-device merge, 12,698 device-set conditions: 8,740 (69%) are single-device, only 10 version rules explain 23%, and 28 of 522 distinct sets match a configuration value. A second naming reference (`propagate --pivot KU990`, shared `k_` names for members that don't match W810) cut single-device conditions only from 8,967 to 8,740, so naming noise is not the main cause. The regions are long `//#elif` chains, not small if/else blocks: the same code region has a slightly different variant in almost every build, i.e. real per-build code differences between the game versions (1.0.0 ... 1.2.8) and ProGuard optimisation, plus decompiler variation. Consequence: automatic feature switches can only cover the configuration-driven part. For the rest the unified tree needs a base-version policy (newest build of each family as the base; other versions kept as patches or dropped), and verification by behaviour (headless smoke tests) rather than by text identity.

### Base build choice (measured)

Merging the same 22 builds with the newest high-tier build (S8000, version 1.2.8) as the base gives 2,537 conditional blocks and 15,577 conditions (387 distinct device sets); with W810 (1.1.6) as the base it gives 2,362 blocks and 14,045 conditions (522 distinct sets). Both are lossless. The base version is therefore not what drives the amount of variation; W810 stays the base (it is the reference build whose names are curated). Reducing the variation needs build-by-build review of what the differences do (bug fixes, device workarounds, content), not a different base.

### What differs between two builds of the same version (W810 vs C702, both 1.1.6)

Classifying every differing hunk of their named sources (`work/named`, locals normalised): 1,721 hunks / 26,381 lines (about 90% of the differing lines) involve members that exist only in one build's naming, which is ProGuard inlining and merging (the same logic in a different shape); 405 hunks are small changes (access modifiers, ...); 207 are added/removed lines; **only 19 hunks differ by numeric constants alone** (per-device layout constants such as `TEXT_AREA_HEIGHT = screenHeight - 80` vs `- 110`); 13 are reordering.

Conclusion for Phase 7: a textual merge cannot unify builds that were optimised differently, and most of the apparent variation is representation, not behaviour. The real per-device content is (a) the `DeviceConfig` values (already data), (b) per-device **layout constants** (the `*Layout` interfaces: numbers that depend on the screen), and (c) a small number of genuine code hunks. So: extend the device profiles to cover the layout constants (same data-driven approach as `DeviceConfig`), keep one curated reference source, and verify other devices by behaviour (headless smoke tests) instead of by text identity. The `//#if` merge stays useful for the least-optimised builds (W810 and KU990 round-trip exactly) and as a way to find the genuine hunks.

### Layout constants as device data (done)

`devices/<key>.json` now also holds the constants of the `*Layout` interfaces (`"layout": {"AboutLayout": [["int", "TEXT_AREA_HEIGHT", "DeviceConfig.screenHeight - 80"], ...]}`). `unify` no longer merges those files; the base build's interface is the template and `ssasr.py build` renders it per device (constants only some devices have are appended). Across the 22 devices there are 168 layout constants in 12 interfaces, and **only 14 differ between devices** (10 in `RaceHudLayout`; others: `AboutLayout.TEXT_AREA_HEIGHT` = `screenHeight - 80 / 110 / 160`, one each in `RaceResultsLayout`, `SaveRecordLayout`, `ScreenLayout`). The rest are screen-proportional formulas shared by every device. The self-test checks that the rendered layout classes contain every constant of each device's own class.

### Test of 'reference source + device profile' (negative result, 2026-12-13)

`ssasr.py build C702 --source W810` compiles the W810 code variant with C702's `DeviceConfig`, layout constants and original resources (same game version 1.1.6, screen 240x320 instead of 176x220). In the headless emulator the build crashes at startup: `NullPointerException in AnimatedSprite.setCharMap` called from `RacingGame.loadEssentialUiResources` (font loading), so every screenshot is black. Cause: C702's resources are organised differently. Pack 4 (fonts/UI) has 6 entries of 14 KB/11 KB/7 KB on C702 against 4 entries of 4.7 KB/3.6 KB/0.9 KB on W810, pack 9 entries are larger (higher resolution art), so the code that picks pack entries and char maps by index differs per device. Hence a device is **not only** reference source + config + layout: the resource-index tables and the code that depends on them are device-specific too.

Consequences and next steps: (1) these hunks are exactly the 'genuine' differences to find: diff W810 vs C702 around `loadEssentialUiResources` and the sprite/font loading tables; (2) they likely sit behind the screen-size classes (176x220, 240x320, 320x240, 400x240, 640x360, 800x480), so the family of devices with the same resolution and asset set should share code; (3) build for a device from the code variant of a device with the same resolution (e.g. C702 from KE970/KS360, all 240x320) as the next experiment.

### Test of 'same resolution, different device code' (positive result, 2026-12-13)

Bytecode-level swap: KE970's original classes (v1.1.8, 240x320) plus C702's resources and manifest (v1.1.6, 240x320), run headless against the original C702. It starts, plays through the sound prompt, title, main menu, tutorial prompt and the race, and looks the same. Remaining differences (5k-48k of 76,800 pixels per frame, mostly in menus): (1) the later version's main menu has an extra **"PLAY MORE GAMES! (NEW)"** entry (a 1.1.8 feature, IGP-related) and the title has no "PRESS 5" prompt; (2) the new build draws a flat strip at the bottom of the screen (KE970's own height/layout settings differ slightly from C702's). With W810's code the same swap crashed (see above), so the code of a device is compatible with the resources of devices of the **same resolution**, even across game versions.

Consequences: (1) the code base splits into resolution groups (176x220, 240x320, 320x240, 400x240, 640x360, 800x480), within a group devices differ by configuration and small version features, which fits `//#if` feature switches (`VERSION >= 1.1.8`, `IGP_MORE_GAMES`) and per-device data; (2) the resource-index tables are tied to resolution, not to the phone; (3) the unified tree should therefore be built per resolution group, with the newest version as base inside each group.

### Follow-ups to the same-resolution test (2026-12-14)

- **Bottom strip explained:** KE970 and KS360 have `screenHeight = 304`, C702 has 320 (the strip is the 16 missing pixels). Besides that, C702 vs KE970 differ in 10 more config values: frame rate 15 vs 20 (`targetFramesPerSecond`), `sleepBetweenFrames`, `callServiceRepaints`, sound thread and preloading, three RGB drawing workarounds.
- **KS360 code + C702 resources fails** (stops at the loading screen, `NullPointerException` in the sprite code while loading the race), unlike KE970. The config difference explains it: C702 has `hasModuleRemapTables = true`, `maybeUseParallelFrameModuleArrays = true`, `maybeUseLazyFrameImageCache = false`; KS360 has the opposite. KE970 matches C702 on these flags.
- **Conclusion:** DeviceConfig flags fall into two kinds. **Asset-format flags** (sprite/module table layout, codecs, short module fields ...) are a property of the *resource set* a device ships and must match the data; **device-behaviour flags** (frame rate, sleeping, call-serially, sound thread, RGB clipping workarounds, screen height) are a property of the phone. The profile should keep the two groups separate: the asset-format flags travel with the resources, the behaviour flags with the device. That gives the build rule `device = code (per resolution group, newest version) + behaviour flags (device) + asset-format flags (resource set)`.
- Next: classify the 208 flags into the two groups using the 22 profiles and the resource-set hashes (devices that ship byte-identical resources must agree on the asset-format flags).

### Resource groups and flag classes (2026-12-14)

- `ssasr.py flags` (docs/config-flag-classes.md) and `ssasr.py groups` (docs/resource-groups.md) classify the 40 varying boolean config flags: **1 verified asset-format flag** (`useShortModuleDimensions`: exactly the devices whose sprites use feature flags `0x1051511`), **6 likely asset-format flags** by name (`hasModuleRemapTables`, `maybeUseParallelFrameModuleArrays`, `hasPaletteVariantImages`, `supportsLiteralRunRleSpriteFormat`, `useShortModuleHotspots`, `skipSpriteLoadGc`) and **33 behaviour flags**. Flags on which two experimentally interchangeable devices differ (C702 and KE970 differ on `hasPerSpriteRgbMode`, `forceAlphaInRgbImages`, the RGB clipping workarounds, `useSoundCommandThread`, `preloadSoundPlayers` ...) are behaviour by proof. Of the sprite flags that differ between C702 and the failing KS360, `hasModuleRemapTables` and `maybeUseParallelFrameModuleArrays` are the suspects for the KS360 crash.
- Grouping by screen width: 240 (7 devices), 400 (6), 176 (3), 320 (2), 640 (2), 800 (2). Inside a width group the asset-format flags agree except for the few listed above, which is why resource sets (not phones) define the compatible code.
- **Experiment done (negative):** `tools/patchswap.py KS360 C702 aB=1 af=1` rewrites KS360's config class in the bytecode (Krakatau: disassemble, change the `iconst` before the `putstatic`, reassemble) and builds a JAR with KS360's code, the patched config and C702's resources. Results against the original C702 (headless): `hasModuleRemapTables` (`aB`) alone, `maybeUseParallelFrameModuleArrays` (`af`) alone, and both together **leave the failure unchanged** (`NullPointerException ... "this.w" is null` in the sprite code while loading the race); also setting `maybeUseLazyFrameImageCache` (`aF`) to false changes the failure to another null pointer and breaks the title screen too. So these flags are not what makes KS360 incompatible with C702's resources; the cause is somewhere else (other config differences, or code that differs between KS360 and KE970, which both are v1.1.8 and 240x320 but only KE970 works). Not resolved.
- Last step of the experiment: patching **all 10 boolean config differences** between KS360 and C702 to C702's values (`tools/patchswap.py KS360 C702 k=0 n=0 p=1 u=0 C=0 D=0 af=1 am=1 aB=1 aF=0`) gives the second failure only (`"j.a" is null` in `g.n`), the same as the three-flag patch, so the change comes from `maybeUseLazyFrameImageCache` (`aF`) and no combination of the boolean flags makes KS360's code accept C702's resources. Remaining untested: the integer settings (`screenHeight`, `targetFramesPerSecond`) and code differences between KS360 and KE970. Parked: it is not needed for the reference builds, and the useful result is already known (code of KE970 is compatible with the resources of C702; KS360 is not).
- (superseded) Open experiment: set `hasModuleRemapTables` / `maybeUseParallelFrameModuleArrays` in KS360's `DeviceConfig` class (static initialiser values) to C702's values and re-run the C702 swap: if KS360's code then runs, those flags are the asset-format ones.

## DECISION: one curated reference source per resolution group (2026-12-14)

Evidence: (1) the compile-error counts of the named sources, by screen width (syntax-level counts for the non-reference builds, which hide about 400 type errors each, see the correction below): 176 wide: W810 0, Z140V and ZV10 (see below); 400: KU990 0, five others about 400; 240: V8 356, KS360 376, s40v3a 391, s40v5 396/403, KE970/C702 399; 320: s40v6 412, F480 421; 640: P100 415, KURARA 417; 800: S8000 420, X1 423. (2) Merging per group does not reduce the variation: the 3-device 176 group gives 2,715 conditional blocks against 2,339 for the 22-device merge, because the differences are ProGuard-level code shape. (3) Devices of one resolution/resource set are interchangeable (KE970 code with C702 data), others are not.

Policy: the project keeps **one curated reference source per resolution group** (176: W810, 400: KU990; the 240, 320, 640 and 800 groups get theirs once a member compiles), rebuilds each device as `reference of its group + device profile (config, layout) + its own resources`, and verifies it **by behaviour** (headless smoke) rather than by text merging. Textual `//#if` merging stays as a tool for the least-optimised builds (W810, KU990 round-trip exactly) and to locate genuine hunks. The base of a group is the member that compiles or has the fewest errors, then the newest version (`ssasr.py unify --group <width>` merges a group with its recommended base; output in the gitignored `src/groups/<width>`).

**Correction:** after fixing the interface fix-up for wrapped chained constants (Z140V/ZV10 had two syntax errors from `int CAROUSEL_SLOT_X2;`), Z140V and ZV10 show 394/398 type errors like all other non-reference builds. So none of the groups other than W810 and KU990 has a compiling member yet; getting one per group means fixing the roughly 400 `int`/`boolean` decompiler type errors of one build per group (extend the error-driven autofix, or fix by hand with patches), starting with the 240 group (7 devices).

### Attempt to get a compiling 240-group reference (V8), 2026-12-14

V8's named source has 356 errors (RacingGame 175, RaceEntity 92, GameEngine 23, one unmatched class 19, ...): 104 `int cannot be converted to boolean`, 76 `boolean cannot be converted to int`, 35 `bad operand types for '+'`, 13 `lossy int to short`, 13 `'!=' operand types`, 12 `'!' on int`. They are register-reuse artefacts: one JVM local is a boolean in one live range and an int in another (for example `var0 = -cameraLateral;` where `var0` was typed boolean, or `unloadMenuSprite(var0)` where it was typed int). Vineflower's `--boolean-as-int` option (tested true and false on V8) changes nothing (358 vs 360 errors).

Plan for a systematic fix (not done): (a) extend `autofix.py` with expression-level repairs driven by the error caret column: wrap an int used as a condition with `!= 0`, wrap a boolean used as an int with `(expr ? 1 : 0)`, and iterate; or (b) per-method substitution: for every method that fails in Vineflower take the CFR/Procyon version of that method if it compiles in context; or (c) split reused locals at the source level. Option (a) needs the end of the offending expression, which javac does not report, so it needs a small expression parser over the source line.

### 240 group: C702 reference compiles (2026-12-15)

The expression-level autofix (boolean/int register reuse: wrap `!= 0` / `? 1 : 0`, retype mixed locals, boolean parameters kept with an int copy, `(boolean)1` casts, `throws Exception` where the Exceptions attribute is stripped, dead `((Object[])null)[i]`, later `simplify_wraps` which restores `x` where javac proves it is an int) plus 9 hand edits (`patches/edits/C702.json`) bring the C702 named source from about 400 errors to 0. `reference/C702` is committed; rebuilt, it matches the original C702 in the headless smoke (frames 1-4 identical; later frames differ by timing only). Every other non-reference build ended at 50-68 errors after the autofix, so the same recipe (edits file per build) applies.

**Smoke harness lesson:** the emulator reads a JAD next to the jar; the packaged `dist/*.jad` carries IGP properties the original (no JAD) lacks, which made the rebuilt game show an extra "PLAY MORE GAMES!" item. `smoke` now stages both runs with the same JAD (the original's, if any).

**Reference + profile of other 240 devices** (`ssasr.py build --reference C702 <device>`):
- KE970, KS360 (v1.1.8): run and look right; frames differ because their game version (1.1.8) differs from C702's (1.1.6) and the tutorial flow differs.
- V8 (v1.1.6), S40V3A, S40V5600KB, S40V51MB: blank screen, `ArrayIndexOutOfBounds` in sprite loading (`AnimatedSprite` parser): their resources need the code variant they were built with. As found before, compatibility is not by resolution alone: ProGuard folded device-specific asset-format constants into the code, so a profile cannot restore them.
Conclusion: the unit for a reference is **(resolution, resource/format class)**, not resolution alone. Each class needs its own compiling source (cheap now: `name <build>` + an edits file); devices inside a class then differ only by profile.

### V8 reference, semantic traps found by the hybrid bisect (2026-12-15)

`reference/V8` (v1.1.6, 240 wide, S40-independent) compiles with 2 edits (`patches/edits/V8.json`) and now matches the original V8 through the tutorial race. Getting there exposed bugs that compile fine but change behaviour; all are now handled in `autofix.py`:
- **Value-truncating wraps**: an int stored into a register typed boolean was wrapped as `(x != 0) ? 1 : 0` (value becomes 0/1). Now the register is retyped instead (parameters keep a `paramN` boolean plus an `int varN` copy), earlier wraps are undone, and `simplify_wraps` restores `x` everywhere javac accepts it.
- **`byte varN = 25; while (varN <= 1800) varN += 8;`**: Vineflower types small-constant registers byte/short; `widen_narrow_locals` makes them int when they are incremented, compound-assigned or compared with an out-of-range literal (+ casts where they are stored into short/byte/char destinations). Also applied to W810/KU990 (about 15 lines each); both still match the originals.
- **Hybrid-jar bisect** (`work/np/hybrid_bisect.py`): original bytecode renamed + one recompiled class at a time finds the class that breaks behaviour. It pointed at `GameEngine` (V8) in minutes.
Not yet verified: S40V3A (own resources) does not run on V8's code; the three s40 builds need their own reference (s40v5 builds hit `illegal forward reference` in the generated layout constants).

### Reference coverage after 2026-12-19 (all 22 profiled builds)

Every profiled build now has a named, compiling source in `reference/<key>` (23 directories incl. a lite S40V3A N5000d build) and its own headless smoke result (`ssasr.py smoke`; both runs get the same JAD; frames 1-4 are identical for every device, later frames differ only by timing noise, tutorial messages advance with time so even original-vs-original differs by ~3,600 px at 640x360):
W810, KU990, C702, V8, P100, S8000, X1, F480, S40V6C300, S40V3A, S40V51MB, S40V5600KB, KS360, KE970, Z140V, ZV10, KM900, GS290, KP500, SGHI900, GTM8800, KURARA.
`ssasr.py selftest` checks that all reference sources compile (then 12 checks in total). `python work/np/groupcheck.py <ref> <keys>` style runs (ref + profile of other devices) showed that a reference only runs devices of its own resource/format class (V8's code does not run S40 or X1 resources; C702's code runs KE970/KS360 with flow differences), so the policy is one reference per build, devices differing in profile only when they share code and resources (KURARA runs on P100's).

Pipeline additions that made this possible (all in `autofix.py`, `fixups.py`, `naming.py`):
expression-level boolean/int repairs without value truncation, split registers (`varN`/`varNb`), boolean parameters kept with an int copy, `widen_narrow_locals`, lossy casts, `simplify_wraps` for any expression, dead null-array typing and dead statement removal, undeclared locals, `throws Exception`, structural `fix_rgb_draw_path`, hand edits in `patches/edits/<key>.json` and `_common.json`.

Debugging methods that found real bugs (all through hybrid jars of the renamed original bytecode):
- class bisect (`hybrid_bisect.py`), method bisect with Krakatau (`method_bisect.py`) and draw-call/trace diff with an instrumented `Graphics` (`trace_diff.py`, `T.java`); these live in `work/np/` (not committed).
- Bugs found: boolean wraps that truncated ints; `byte v = 25` loop counters; `(byte[])` bogus cast; and Vineflower turning `if (effects) {...} draw(); return;` into `if (!effects) return;` which dropped the RGB frame draw path (missing alpha-fade banners). Caution for new builds: a decompiled method can look identical in two builds and still be wrong; only behaviour tests show it.

### All 47 builds (2026-12-19)

`reference/` now holds a named, compiling source for **all 47 builds** (22 with a device profile, 25 mid/lite builds without one); `selftest` compiles all 47. Each one, rebuilt from its reference, matches its original in the headless smoke (boot, menus, tutorial; the K800i/W910i/K850i family differs by a few thousand pixels of title/menu animation timing; K750 reaches Select Track instead of the tutorial with the generic keypad script, identical to the original).
Mid/lite specifics:
- builds without a profile get **globally unique field names** in the uniq step (`uniq._lite_tier`): ProGuard reuses `ai_b` in a class and its superclass, and Vineflower then prints `AnimatedSprite.ai_b` as `ai_b`, silently changing the program (W300I crashed at start-up because of it). The profiled builds keep the old temporary names (their name files refer to them).
- extra repairs for the older generation (S40v2, KG800): dead constant-table stores, array registers, `Object` registers used as int, `catch (Throwable) { throw v; }`, base-method `throws`, boolean-only undeclared locals.
- the smoke harness measures the screen size for builds without a profile (`smoke.guess_size`: manifest `SEMC-Screen-Size`, else the drawn area snapped to a standard handset size).
Caveat: sizes for some lite builds are heuristic, and the smoke only covers boot, menus and the first race frames.

### How far apart are the 47 references? (2026-12-20)

Normalised text distance (names and local numbers masked, 0 = identical, `difflib` ratio) of each reference to its nearest anchor: lite/mid 8-class builds cluster around **K1** (K750 0.03, S60V2 0.03, V3 0.04, U8360 0.05, U880 0.07, L6/SGHE250/SGHJ700/U8330/S40V3/N5000d 0.09-0.12, D900/V3X/U600 0.11-0.16; the S40v2/KG800/W300i builds are 0.6-0.9 away: an older code generation); high-tier builds cluster around **P100** (KURARA 0.02, F480 0.14, KM900/GTM8800 0.19, GS290/KP500/SGHI900 0.21), **V8** (S40V3A 0.06, S40V5600KB 0.14, S40V51MB 0.16, KS360 0.18) and **C702** (KE970 0.09). K800i/W910i/K850i (0.4-0.5) are their own family.
A `unify` merge of 16 lite builds is lossless (src/groups/lite, 8 files) but 87% of its 78k lines sit in conditional blocks, because the build-specific temporary names differ. Propagating K1's names to K750, V3 and U8360 first (`propagate K1 <build>` then `name`) cut the conditional share of a 4-build merge to 41% (24.7k lines). So a compact lite-tier source needs name alignment across the builds before merging; that is the way to turn 25 lite references into one source with `//#if`, if it is wanted (it was not needed for rebuilding: every build already has its own compiling reference and `buildall` produces all 47 jars).

### Menu tour (2026-12-20)

`ssasr.py smoke --script menus <build>` (main menu, Options, Help, About, with the soft-right key as Back) was run for the 40 keypad builds (the 7 touch builds are covered by the boot/race script only; `tools/dev/menus_all.py` runs all, results `work/np/menus_all.txt`, not committed). 30 builds are pixel-identical in all 8 frames. The rest differ only in animated or scrolling content, with no exception in any driver log: the K800i/W910i/K850i family 1,000-1,900 px in most frames (animated background), S40V2/N6101 130-200 px, S40V6C300 and C702 about-page animation, the second Help page (scrolling text) on W810/Z140V/ZV10/S40V3A/S40v5-600kB (6-12k px, W810 gave 0 in an earlier run so it is timing), S8000 26k px (rotated UI, animated main menu). The tour is a regression check, not proof of equivalence.

### Deeper behaviour checks (2026-12-21)

- **Sound** (`smoke --script sound`): the emulator's `PlatformPlayer` is instrumented (`tools/dev/audiolog.py`); each run logs every player created (content type + stream size), started, stopped and closed. For the 40 keypad builds the original and rebuilt games produce the same events with the same sample sizes (39 identical on the first pass; U880 differed once because the keys arrived before the sound prompt and matched on two reruns).
- **Save data**: after every run the emulator's record stores are compared (`rms_files_differing`; `.rms` metadata without date/modified stamps, plus the `.N` record files): 0 differing files wherever checked (W810, K1, U880 and the 13 soak builds).
- **Soak** (`smoke --script drive`, one build per code family: W810, C702, V8, KE970, Z140V, S40V3A, S40V5600KB, K1, K800I_600KB, K750, S40V2, KG800, W300I): sound on, tutorial, two more minutes of fixed driving input: no exception in any original or rebuilt log, the picture keeps changing (S40V2/KG800 are static in both the original and the rebuild: the script does not progress there). Audio event counts differ in the long race (W810 56/67, Z140V 63/87, C702 47/38) because races are real-time; the 20-event start sequences are equal.
- Not achievable: pixel-level comparison of a full race to the finish (real-time AI/physics, tutorial messages advance with time).

### Lite tier merged into one source (2026-12-21)

`src/lite/` (committed, 8 files, 43.7k lines) merges 16 mid/lite builds (K1 base; list in `devices/lite-tier.json`) with `//#if DEV_<key>` blocks; 16 separate sources of about 17k lines each (about 272k lines) become 43.7k lines, 70% of them inside conditional blocks. Remaining differences are mostly device constants folded in by ProGuard (screen height 205/220, tile sizes, key codes) which are not DeviceConfig fields in this tier. Workflow: `python tools/dev/lite_align.py` (propagate K1's names to each build and `name` it; required because member names must agree across builds), `python ssasr.py lite merge` (lossless merge from work/named, verified), `python ssasr.py lite check` (the merged tree plus the locals pass reproduces every `reference/<key>` byte for byte; also a selftest check), `python ssasr.py lite build <key>` (compile and package straight from `src/lite`; L6 and K750 built this way match their originals in the smoke test).
Needed for the alignment: `propagate` now demotes clashing field names and methods that differ only by return type, and no longer gives two methods the same demoted name. Further tiers (2026-12-21, same workflow with `lite_align.py <base> <keys>`, config in `devices/<tier>-tier.json`): `src/semc` (K800I_1MB base, 5 builds, 31 files, 55.8k lines; these builds have Layout classes, so tier merges also merge config/layout files: `unify(merge_config=True)`), `src/s40v2` (S40V2 base + N6101, 13.5k lines). KG800 and W300I are single builds. The high tier is `src/main/java`.

## Status log

- 2026-12-11: plan saved. Starting Phases 0-2.
- 2026-12-11: Phases 0-2 done: tooling, inventory, unique naming, three-decompiler output.
- 2026-12-11: Phase 3 started: W810 reference build compiles, packages and boots. Next: all other builds through baseline and compile, then the emulator smoke test automation, then Phase 4.
- 2026-12-11: Emulator smoke tests work (xdotool windowactivate + XTEST); W810 original vs rebuilt identical through the menus and the tutorial race, KU990 identical through the menus. Phase 4 started (names for engine, config, sprites, sound); Phase 5 prototype matches names across builds. Naming agents are run one at a time (quota).
- 2026-12-11: W810 and KU990 compile automatically (fixups + error-driven autofix, no hand patches); 76-77% of methods byte-identical to the originals. Strategy narrowed to the two reference builds (see above). Emulator driver written; needs xdotool input permission (re-login). Next: smoke-test both reference JARs, then Phase 4 naming.
- 2026-12-11: AnimatedSprite named (about 380 entries) and its binary format documented and verified against all W810 sprites; sprite renderer written. W810 names total about 1230 lines and compile. Next: RacingGame naming (4 parts), text/track decoders.
- 2026-12-12: Unified-tree mechanism (merge, preprocess, build) works for W810+KU990; W810 built from it matches the original in the headless emulator. Lossless pack repack for all builds. Headless emulator driver replaces the fragile desktop automation.
- 2026-12-12: DeviceConfig is generated per device from devices/<key>.json (W810, KU990 verified); both devices build from the unified tree.
- 2026-12-12: 22-device unified tree (lossless) with 1,228 conditions rewritten to feature switches; most remaining conditions are version differences, not configuration. Device keys made unique; propagate fixed for the K800i family.
- 2026-12-12: RacingGame core flow named (W810 now 1757 name lines, compile ok); track parser works on all 170 tracks; KU990 gets 654/907 fields and 496/668 methods by propagation.
- 2026-12-12: Headless driver gained tap/drag; KU990 (touch) matches the original through the tutorial race, like W810.
- 2026-12-13: GameEngine helpers and RacingGame menus/HUD/results/unlock system named (W810 about 2300 name lines, compile ok); handoff note in docs/NEXT_STEPS.md.
- 2026-12-13: Second naming reference (pivot) added to propagate; conditions analysis shows per-build code differences dominate the merge (see above).
- 2026-12-13: Layout constants are per-device data (14 of 168 vary); unified tree has 2340 blocks; selftest 9/9.
- 2026-12-14: Policy decided: one reference source per resolution group, behaviour verification; per-group merge tool added; chained-constant fix-up handles wrapped statements.
- 2026-12-15: Expression-level autofix, edits mechanism, simplify_wraps; reference/C702 compiles and matches. V8/S40 do not run on C702's code (format class differs).
- 2026-12-15: reference/V8 compiles and matches; byte/short widening, lossy casts, multi-line boolean fixes; W810/KU990 re-snapshotted (selftest 9/9).
- 2026-12-15: P100, S8000 references added; KURARA runs on P100's; wrap simplification handles any expression.
- 2026-12-19: all 22 profiled builds compile and smoke-match with their own reference; selftest checks every reference compiles.
- 2026-12-19: all 47 builds have a compiling named reference that matches the original in the smoke test.
- 2026-12-20: `locals` pass (readable names for ~40% of locals/parameters) applied to all 47 references and to `snapshot`.
- 2026-12-21: sound/save/soak checks; lite tier merged into src/lite (16 builds, lossless, reproduces references).
- 2026-12-21: src/main/java (high tier, 22 devices) committed; selftest check proves it regenerates the 22 references (config/layout from profiles). The merged trees are now the maintained form for 38 builds; the reference dirs are derived and could be dropped.
- 2026-12-21: semc and s40v2 tiers merged; 23 merged-tier references reproduced by selftest; repair: an array register holding several array types becomes Object.
