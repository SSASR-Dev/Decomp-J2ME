# Where the project stands and how to resume

## State (2026-12-14)
- Tooling: `python ssasr.py --help`. Needs Python 3.9+, JDK 17, JDK 8, `krak2` (Krakatau 2) for the bytecode patch tool, and
  ImageMagick + Java for the headless smoke tests. Original JARs go in `orig/` (not in git; hashes in `orig.sha256`).
- W810 (keypad) and KU990 (touch): decompiled, recompiled, rebuilt from the unified tree, and matching the original in the
  headless emulator through the tutorial race (`ssasr.py smoke`).
- **W810 is fully named**: 31 classes, 1,781 fields, 1,024 methods (`mappings/<W810>/*.names`, about 3,200 lines);
  `reference/W810` and `reference/KU990` are the committed, named, compiling sources. Only locals and parameters are `varN`.
- Assets: packs (lossless repack), sprites, text, tracks, events, audio decoded; formats in `docs/architecture/*.md`.
- Device data: `devices/<key>.json` (DeviceConfig values + layout constants) for 22 high-tier builds; the unified tree
  (`src/main/java`, generated, gitignored) merges them losslessly. Findings and experiments: `docs/PLAN.md`.

## Suggested next steps, in order
1. Build the 22 devices' jars from the references in CI (`ssasr.py build --reference <key> <build>` + `smoke`), per-device ProGuard configs, a job running `selftest`.
2. Verify more screens per device: the smoke covers boot, menus and the tutorial race; extend the scripts (touch devices stop at the sound prompt for SGHI900/GTM8800), compare gameplay, saves, sound.
3. Cross-device policy: references of one resource class can serve several devices with a profile (KURARA on P100); find which devices share code to cut the 22 sources (see PLAN coverage and `docs/matching-coverage.md`).
4. (done 2026-12-19: the mid/lite builds all compile, see PLAN.) Next for them: per-device config files like the high tier, and deeper smoke scripts (K750 reaches Select Track, K800i family timing noise).
5. Freeze names: commit `src/main/java` or per-class references, split `SoundManager`, replace `varN` locals by real names, tidy the `;` statements left by dead-code removal and `(x != 0)` leftovers.
6. Open: why KS360's code cannot run with C702's resources (see PLAN).

## Quick health check
`python ssasr.py selftest` (about 15 s) must show 9 PASS before and after any change to names, mappings or the merge. Run `python ssasr.py smoke W810 KU990` (about 5 min, headless) for the behaviour check.

## Gotchas
- Never write unified-tree output into `work/compiled/` (it holds the recompiled originals that naming needs); `build` uses `work/built/`.
- Subagents consume quota fast; run one at a time and ask them to write their names file early.
- Headless screenshots have wrong colours (libretro mode) but are comparable.
