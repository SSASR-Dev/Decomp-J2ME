# Command reference

`python ssasr.py <command> [options]`, run from the repository root. `python ssasr.py <command> --help` prints the
options. **Build arguments** are exact build names (the jar's file name without `.jar`) or case-insensitive substrings;
an exact match wins, and without any build argument a command works on all builds. A **device key** (`W810`, `K1`,
`S40V3A`) names a directory under `reference/`, `devices/<key>.json` and the `DEV_<key>` symbol in merged sources.

## Everything at once

| Command | Purpose |
|---|---|
| `rebuild [--stages a,b] [--jobs N]` | the whole pipeline from `orig/` to jars and `selftest`; stages `tools, verify, uniq, reference, propagate, name, snapshot, merge, jars, selftest`. See [BUILDING.md](BUILDING.md) |
| `selftest [--only text]` | the health check; every line must say PASS |

## Setup and inputs

| Command | Purpose |
|---|---|
| `setup [tool ...] [--repin]` | download the pinned tools into `tools/bin/` and check their SHA-256 (`tools/tools.lock.json`). `--repin` accepts the file downloaded now as the new pin |
| `hash` | write `orig.sha256` for the JARs in `orig/` (only when adding a build; JADs are not hashed) |
| `verify [--strict]` | check the JARs in `orig/` against `orig.sha256`; absent JARs are skipped unless `--strict` |
| `inventory` | write `docs/variants.md`, `docs/variants.csv`, `docs/resources.csv` |

## From JARs to named source

| Command | Purpose | Output |
|---|---|---|
| `uniq [-j N] [build]` | unique temporary names for every class, field, method | `work/uniq/<b>.jar`, `.uniq.tiny` |
| `decompile [-t vineflower\|cfr\|procyon] [-j N] [build]` | run the decompilers on the uniquely named jars | `work/decomp/<b>/<tool>` |
| `baseline [-j N] [build]` | copy the Vineflower output, apply fixups and error-driven repairs | `work/baseline/<b>`, `fixups.log` |
| `compile [--tree baseline\|manual\|src] [build]` | JDK 8 compile, `-source 1.3 -target 1.1`, against the CLDC/MIDP stubs | `work/compiled/<b>` |
| `patch-save` / `patch-apply [build]` | store/replay hand edits to a baseline tree as `patches/<b>/*.patch` (unused at present; the committed hand edits are `patches/edits/*.json`) | |
| `compare [build]` | per-method bytecode comparison of the recompiled classes with the originals (only meaningful for builds the pipeline matches exactly: W810, KU990) | |
| `propagate <reference> [--pivot <build>] <build...>` | carry the reference's names to other builds by bytecode matching | `mappings/<b>/90-propagated.names` |
| `names-check [--file f] [build]` | validate `mappings/<b>/*.names` against the bytecode, read-only | |
| `name [build]` | apply the names, decompile, repair, compile-check | `work/named/<b>/src`, `fixups.log` |
| `snapshot [build]` | copy the named, compiling source to `reference/<key>/` and run `locals` | `reference/<key>/` |
| `locals <key...>` | give `varN` locals/parameters in `reference/<key>` readable names, then compile-check | |

## Merged sources and device profiles

| Command | Purpose |
|---|---|
| `devices extract\|check [build]` | write/verify `devices/<key>.json` (`DeviceConfig` values and `*Layout` constants) from the named sources |
| `unify --base <build> <builds...> [--group <width>]` | merge named sources into `src/main/java` with `//#if` blocks (the high tier; also rewrites `docs/feature-switches.md`). `--group` merges one screen-width group into `src/groups/<width>` |
| `preprocess <build>` | select one device's variant of `src/main/java` into `work/preprocessed` |
| `lite merge\|check\|build [keys] [--tier lite\|semc\|s40v2]` | the merged tiers: `merge` regenerates `src/<tier>` from `work/named` (and proves it lossless), `check` proves the merged tree plus the locals pass reproduces `reference/<key>`, `build` compiles and packages from `src/<tier>` |
| `flags` / `groups` | classify varying `DeviceConfig` flags (`docs/config-flag-classes.md`) / group devices into resource sets (`docs/resource-groups.md`) |

## Jars

| Command | Purpose |
|---|---|
| `package [--no-preverify] [build]` | `dist/<b>.jar` + `.jad` from `work/compiled/<b>` and the original resources, preverified; the JAD is generated from the jar's manifest (an original `orig/jad/<b>.jad` is used if you provide one) |
| `build [--reference <key> \| --source <key>] [build]` | preprocess `src/main/java` for a device (or take `reference/<key>`), render `DeviceConfig`/layouts from the build's profile, compile, package. `--source` uses another device's code with the target's profile and resources (compatibility experiments) |
| `buildall [build]` | `build --reference <key>` for every JAR in `orig/`, then compare with the original (resources identical, no class missing); prints `N/N builds ok`. Needs no `work/` state |

## Running the game

| Command | Purpose |
|---|---|
| `smoke [--script menus\|sound\|drive] [--desktop] [build]` | run a key/tap script in a headless FreeJ2ME-Plus on the original and the rebuilt jar (`dist/<b>.jar`, so build first) and compare screenshots (needs ImageMagick). `menus`: Options/Help/About; `sound`: sound-event sequence and saved record stores; `drive`: two-minute soak. `--desktop` uses a real window and `xdotool` (legacy) |

## Assets

| Command | Purpose |
|---|---|
| `packs census\|unpack\|roundtrip\|verify [build]` | inspect, extract and repack the game's pack files (`work/packs`); repacking is byte-identical |
| `sprites [--pack n] [--palette n] [build]` | render every sprite to contact sheets (`work/sprites`) |
| `texts [build]` | export the string table as JSON (`work/texts`) |
| `tracks [build]` | parse the track entries (pack 13) to JSON (`work/tracks`) |

Formats are described in [architecture/](architecture/).

## Developer scripts

`tools/dev/` has bisect and refresh scripts (swap one recompiled class or method into the original bytecode, trace draw
calls, re-run a whole tier); see `tools/dev/README.md`. They need the outputs in `work/`.
