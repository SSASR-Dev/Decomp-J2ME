# SSASR J2ME Decomp

Decompilation of the Gameloft/SEGA J2ME game *Sonic & SEGA All-Stars Racing* (2010). The 47 known device builds are
decompiled, named, repaired until they compile, merged where they are similar, and rebuilt into installable jars that
behave like the originals in an emulator.

## Legal

This repository contains **no game code or assets from the original JARs**. You must supply your own copies of the
original JARs (not the JADs, which are not needed); their SHA-256 hashes are in `orig.sha256`. `orig/`, `work/`, `dist/` and `tools/bin/` are ignored
by git on purpose: please keep it that way. The files under `reference/` and `src/` are *derived* the original game
code (they are decompiled and renamed) and have the same copyright status as it.
## Quick start: build everything from scratch

Requirements (details and alternatives in [docs/BUILDING.md](docs/BUILDING.md)):

* Python 3.9+ (no third-party packages), Java 17+ and a **JDK 8** (for `javac -source 1.3 -target 1.1`)
* internet access once (`setup` downloads about 90 MB of pinned tools into `tools/bin/`)
* optional: ImageMagick and FreeJ2ME-Plus, only for the emulator comparison

```
git clone <this repository> ssasr && cd ssasr
mkdir orig               # copy your original .jar files into orig/ (no JADs needed; not all 47 are required)
python ssasr.py verify   # the JARs you have must match orig.sha256; absent ones are skipped
python ssasr.py rebuild  # setup, uniq, propagate, name, snapshot, merge, jars, selftest (a few hours)
git status               # clean under reference/, src/, devices/: you reproduced the committed results
```

Afterwards `dist/` holds a jar and a jad for every JAR you supplied. Install one on a handset or in a J2ME emulator (keep the `.jad` next to it), or
compare it with the original in the headless emulator: `python ssasr.py smoke W810`.

With only some JARs, `python ssasr.py buildall` builds those games from the committed sources (see
[docs/BUILDING.md](docs/BUILDING.md#2-get-the-original-files-you-must-supply-them) for what each set of JARs allows; the full
pipeline needs at least the W810 and KU990 JARs). Not every stage is needed for every purpose: `python ssasr.py rebuild --stages name,snapshot` after editing a names file,
`python ssasr.py buildall K1` to build one jar, `python ssasr.py selftest` as the health check.

## Where things are

| Path | Purpose |
|---|---|
| `ssasr.py`, `tools/ssasr_tools/` | the command line tool and its modules (plain Python 3.9+, Linux and Windows) |
| `tools/tools.lock.json`, `tools/java/`, `tools/dev/` | pinned external tools; the headless emulator driver; developer bisect/refresh scripts |
| `orig/`, `orig.sha256` | your original JARs (not in git) and their hashes |
| `mappings/` | name mappings. `mappings/<W810 build>/*.names` is the hand-curated part; `90-propagated.names` files are generated |
| `patches/edits/` | the few hand edits the automatic repairs cannot do |
| `devices/` | per-device `DeviceConfig`/layout values (`<key>.json`) and the merged-tier definitions (`<tier>-tier.json`) |
| `reference/` | the named, compiling source of every build (derived, committed) |
| `src/` | the merged `//#if` sources (derived, committed) |
| `work/`, `dist/` | disposable outputs and the built jars (not in git) |
| `docs/` | documentation, see below |

| | |
|---|---|
| **Readable source** | `reference/<device key>/`: a named, compiling Java source for each of the 47 builds (`RacingGame`, `GameEngine`, `RaceEntity`, `AnimatedSprite`, ...; about 40 % of locals named) |
| **Merged sources** | `src/main/java` (22 high-tier builds, per-device values in `devices/<key>.json`), `src/lite` (16), `src/semc` (5), `src/s40v2` (2): one `//#if` source per family, proven to regenerate every reference |
| **Rebuilt games** | `python ssasr.py buildall` writes `dist/<build>.jar` + `.jad` for all 47 builds: recompiled classes (`-target 1.1`, preverified) plus the original resources, byte for byte |
| **Verified** | `selftest` (12 checks) and an emulator comparison against the original jars (boot, menus, tutorial race, sound sequence, save data, soak run); see [docs/STATUS.md](docs/STATUS.md) for what is and is not covered |
| **Format documentation** | packs, sprites, text, tracks, engine, game flow, race logic, racer physics, UI: `docs/architecture/` |

## Documentation

* [docs/BUILDING.md](docs/BUILDING.md): compile everything from scratch, step by step, with troubleshooting
* [docs/PIPELINE.md](docs/PIPELINE.md): how the pipeline works and how to add names, repairs or builds
* [docs/COMMANDS.md](docs/COMMANDS.md): every `ssasr.py` command
* [docs/STATUS.md](docs/STATUS.md): one-page status; [docs/PLAN.md](docs/PLAN.md): roadmap, decisions and findings;
  [docs/NEXT_STEPS.md](docs/NEXT_STEPS.md): how to continue
* [docs/README.md](docs/README.md): the full index, including the game and file-format documentation

## Contributing

Names go into `mappings/<W810 build>/NN-*.names` (rules in [docs/naming-rules.md](docs/naming-rules.md)); fixes to
decompiler artefacts go into `tools/ssasr_tools/autofix.py` or `fixups.py` (or, for one build, `patches/edits/<key>.json`).
After a change run the affected stages and `python ssasr.py selftest`; the committed `reference/` and `src/` must stay
reproducible from the pipeline.
