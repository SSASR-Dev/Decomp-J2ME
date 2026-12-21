# Status in one page (2026-12-20)

**Question:** can the 47 Gameloft J2ME builds of Sonic & SEGA All-Stars Racing be turned into readable, documented Java source that rebuilds the games?

**Answer so far: yes for every build, one source per build.**
- `reference/<device key>/` holds a named, compiling Java source for each of the 47 builds (47 directories).
- `python ssasr.py buildall` rebuilds all 47 jars from them; each has the same resources as the original and the same number of classes or more.
- The headless emulator (`python ssasr.py smoke <build>`) shows the rebuilt game matching the original through boot, menus and the first tutorial race frames for every build (timing noise aside, see `docs/PLAN.md`). Behaviour deeper in the game (full races, saves, sound) is not yet compared.
- `python ssasr.py selftest` (12 checks) guards the asset formats, names, device configs, the merged sources (high tier and the three smaller tiers regenerate every reference) and that all 47 references compile.

**Readability:** W810 (the primary reference) has every class, field and method named (31 classes, 1,781 fields, 1,024 methods); other builds inherit those names by bytecode matching, with temporary names where nothing matched. Local variables and parameters are named by `python ssasr.py locals <key>` (also applied by `snapshot`): from the initialiser (`new StringBuffer()` -> `buffer`, `getTrackBranch()` -> `trackBranch`, `this.speed` -> `speed`), the type (`Graphics g`, `Image image`) and loop nesting (`i`, `j`, `k`); about 40% of locals get such a name, the rest keep `varN` (arithmetic temporaries). The rename is source-level and compile-checked, never shadows a field or another local, and the renamed W810/KU990/V8/S8000/K1 references still match their originals in the smoke test.

**Merged sources:** 45 of the 47 builds live in merged `//#if` sources: `src/lite/` (16 lite builds, 43.7k lines instead of about 272k), `src/semc/` (K800i/W910i/K850i family, 5 builds, 55.8k lines) and `src/s40v2/` (S40v2 and N6101, 13.5k lines), each committed with `ssasr.py lite merge|check|build --tier <lite|semc|s40v2>` proving it regenerates every reference; only KG800 and W300I stand alone, and the 22 high-tier builds into `src/main/java` (committed, 17 MB; config and layout classes come from `devices/<key>.json`; `selftest` checks that it, plus the locals pass, regenerates all 22 high-tier references).

**Behaviour checks beyond the screenshots:** sound sequences (39/40 keypad builds identical, one flaky and identical on rerun), saved data (0 differing record files), a 2-minute soak run on 13 builds (no exceptions).

**Not done:** merging the remaining 31 builds, per-device ProGuard configs, pixel-level comparison of full races (not possible: real-time), a modern port (a separate project).

**How the references are produced:** `uniq` (unique temporary names) -> Vineflower -> `propagate` names from W810/KU990 -> mechanical repairs and per-device hand edits (`patches/edits`) -> compile -> snapshot. The repairs are in `tools/ssasr_tools/autofix.py` and `fixups.py`; the bugs they prevent (value-truncating boolean wraps, `byte` loop counters, a lost RGB draw path, field-name collisions) are described in `docs/PLAN.md`. Debug scripts are in `tools/dev/`.

**Size:** the rebuilt jars (no ProGuard) are 1-7% larger than the originals (class bytes +0% KG800 to +7% S8000; e.g. K1 283 -> 288 KB, W810 598 -> 629 KB, K800i 600 KB build 683 -> 700 KB), because the originals were shrunk and renamed by ProGuard. Per-device ProGuard configs would close the gap; they are not needed to run the games in the emulator and have not been tried on real handsets' memory limits.
