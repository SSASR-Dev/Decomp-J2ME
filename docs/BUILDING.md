# Building from scratch

This page takes you from a fresh `git clone` and your own copies of the original game files to

1. readable, compiling Java source for all 47 builds (`reference/`, the merged `src/` trees),
2. installable, CLDC-compatible `dist/<build>.jar` + `.jad` files for all 47 builds,
3. a green `python ssasr.py selftest`.

Everything the project produces is **derived** from the original JARs plus the hand-written parts that are committed
(`mappings/`, `patches/edits/`, `devices/`). Running the pipeline therefore must give back exactly what is in git:
after a complete run, `git status` shows nothing changed under `reference/`, `src/` and `devices/`. That is the
acceptance test for this document (see [Check the result](#check-the-result)).

## 1. What you need

| Requirement | Used for | Notes |
|---|---|---|
| Linux, macOS or Windows | everything | developed on Linux; the tooling is plain Python + Java |
| Python 3.9 or newer | the `ssasr.py` tooling | no third-party Python packages |
| Java 17 or newer (`java` on `PATH` or `JAVA_HOME`) | Vineflower decompiler, tiny-remapper, ProGuard | tested with Java 25 |
| **JDK 8** (`javac` 1.8) | compiling with `-source 1.3 -target 1.1` (class files CLDC phones accept) | newer JDKs cannot emit that target. Found automatically under `/usr/lib/jvm`, `C:\Program Files\Java`, ...; otherwise set `SSASR_JDK8` to its home directory |
| Internet access, once | `python ssasr.py setup` downloads the pinned tools (about 90 MB) into `tools/bin/` | hashes are pinned in `tools/tools.lock.json` |
| ImageMagick (`convert`, `compare`) | only the emulator smoke tests | optional |
| FreeJ2ME-Plus | only the emulator smoke tests | optional, downloaded by `setup`; see [Troubleshooting](#troubleshooting) |
| Krakatau 2 (`krak2`) | only the developer bisect scripts in `tools/dev/` | optional (`cargo install krak2` or set `KRAK2`) |

Disk: about 2 GB for `work/` after a complete run; memory: 8 GB is comfortable with `--jobs 4`.

Check your setup:

```
python3 --version
java -version
ls /usr/lib/jvm | grep 8          # or: echo %SSASR_JDK8%
```

## 2. Get the original files (you must supply them)

The repository contains **no** game code or assets. You need your own copies of the Gameloft JARs of *Sonic & SEGA All-Stars
Racing* for J2ME (up to 47 of them), copied into `orig/` with their original file names:

```
orig/
  SonicRacing_SonyEricsson_W810_EN_IGP_EU_116.jar
  SonicRacing_1M_LG_KU990_EN_IGP_EU_TS_117.jar
  SonicRacing_Motorola_K1_EN_IGP_EU_122.jar
  ...
```

* **JADs are not needed.** No command requires one and none is hashed. The `dist/<build>.jad` files that are written
  next to the rebuilt jars are generated from the jar's manifest (if you do put an original JAD in `orig/jad/<name>.jad`
  it is used instead, so that its extra properties, such as the IGP settings, survive).
* **You do not need all 47 JARs.** Every command works on the JARs that are present and skips the rest. What a given set
  of JARs lets you do:

| You have | You can |
|---|---|
| any JARs | `python ssasr.py buildall` builds jar + jad for each of them from the committed sources in `reference/` (the jar keeps the original's resources, so the original is needed; the code comes from this repository). `setup` is needed for ProGuard (the preverifier) and JDK 8 for `javac`; no decompiler runs |
| any JARs | the asset tools (`packs`, `sprites`, `texts`, `tracks`) and the emulator comparison (`smoke`) for those builds |
| the **W810 and KU990** JARs (plus any others) | `python ssasr.py rebuild`: regenerate names, `reference/` and the jars from scratch for the builds you have. These two are the starting point of everything else (their names are the hand-curated ones) |
| all 47 JARs | the above plus the regeneration of the merged sources (`merge` stage) and every `selftest` check; a complete clean run reproduces the committed repository exactly |

`orig.sha256` lists the SHA-256 of the 47 JARs the project was developed against (`docs/variants.md` lists the builds). Check
what you have:

```
python ssasr.py verify            # JARs that are present must match; absent ones are skipped
python ssasr.py verify --strict   # also fail if a listed JAR is absent
```

A JAR that is present but does not match is a different build or a repack of the game: the names, repairs and merged
sources were made for the exact bytes listed, so results with other files are not supported. `orig/`, `work/`, `dist/` and
`tools/bin/` are in `.gitignore`; never commit them.

## 3. One command

```
git clone <this repository> ssasr && cd ssasr
# put your JARs in orig/ as described above (W810 and KU990 are needed for the full pipeline)
python ssasr.py rebuild --jobs 4
```

`rebuild` runs the stages below in order and stops at the first failure. With fewer JARs it adapts: without the W810 and
KU990 JARs it skips the decompilation stages (`uniq` to `merge`) and only builds the jars you have from the committed
sources; with those two but not all JARs it processes the JARs you have and skips `merge`, because a merge of a subset would
overwrite the committed merged sources. Expect a few hours the first time (most of
it is the `name` stage, one decompile + repair loop per build); see [Timings](#timings). Run a subset with
`--stages`, for example `python ssasr.py rebuild --stages name,snapshot` after you changed a names file.

| Stage | What it does | Main result |
|---|---|---|
| `tools` | `ssasr.py setup`: download and hash-check Vineflower, tiny-remapper, ProGuard, the CLDC/MIDP stub jars (+ FreeJ2ME-Plus, optional) | `tools/bin/` |
| `verify` | `ssasr.py verify`: original files match `orig.sha256` | |
| `uniq` | give every obfuscated class, field and method a unique temporary name (`Cls_g`, `m_a_17`, `i_b`...) | `work/uniq/` |
| `reference` | W810 and KU990 only: Vineflower, mechanical fixups, compile. These two builds carry the hand-curated names | `work/baseline/`, `work/compiled/` |
| `propagate` | carry W810's (pivot KU990's) names to every other build by bytecode matching, then align the members of each merged tier with their base build | `mappings/<build>/90-propagated.names` |
| `name` | apply the names with tiny-remapper, decompile again, repair what the decompiler got wrong, compile-check. All 47 builds must end with 0 errors | `work/named/<build>/src` |
| `snapshot` | copy each named source to `reference/<key>/` and give the locals readable names | `reference/` |
| `merge` | regenerate the merged sources | `src/main/java`, `src/lite`, `src/semc`, `src/s40v2` |
| `jars` | `ssasr.py buildall`: build and preverify a jar for every build from its reference and compare it with the original | `dist/` |
| `selftest` | the health check (asset formats, names, device configs, merged sources, every reference compiles) | |

## 4. Step by step (what `rebuild` does)

Everything in `rebuild` is also an ordinary command, so you can run, inspect and repeat single steps. Build arguments are
exact build names or case-insensitive substrings (`W810`, `K1`, `s40v3a`); without arguments a command works on all builds.

```
python ssasr.py setup                       # tools
python ssasr.py verify
python ssasr.py uniq                        # work/uniq/<build>.jar + .uniq.tiny

# the two curated builds
python ssasr.py decompile -t vineflower W810 KU990
python ssasr.py baseline W810 KU990         # fixups + error-driven repairs -> work/baseline/<build>
python ssasr.py compile --tree baseline W810 KU990   # -> work/compiled/<build>

# names for everything else
for each build B except W810:   python ssasr.py propagate W810 --pivot KU990 B     # KU990 itself without --pivot
for each tier (devices/<tier>-tier.json), each member M except the base:
                                python ssasr.py propagate <base> M

python ssasr.py name                        # all builds, or one: python ssasr.py name K1
python ssasr.py snapshot                    # reference/<key>/ (+ locals pass)

python ssasr.py unify --base W810 <the 22 builds that have devices/<key>.json>    # src/main/java
python ssasr.py lite merge --tier lite      # and --tier semc, --tier s40v2

python ssasr.py buildall
python ssasr.py selftest
```

`name` prints, per build, how many files it wrote and whether the named source compiles. A build is only done when its
`work/named/<build>/fixups.log` ends with `compile: 0 errors remaining after autofix and edits`.

### What is committed and what is derived

| Path | Kind |
|---|---|
| `mappings/<W810>/*.names` | **hand work**: the curated names (about 3,200 lines) |
| `mappings/*/90-propagated.names` | derived (git-ignored), made by `propagate` |
| `patches/edits/<key>.json`, `_common.json` | **hand work**: the few source edits the automatic repairs cannot do |
| `devices/<key>.json` | per-device `DeviceConfig` and layout values (extracted from the named sources, then committed) |
| `devices/<tier>-tier.json` | which builds form each merged tier and which one is the base |
| `reference/`, `src/` | derived, but committed (so the result can be read without running anything) |
| `work/`, `dist/`, `tools/bin/`, `orig/` | local, git-ignored |

## 5. Check the result

```
python ssasr.py selftest      # 12 checks, all must PASS
git status --short            # no changes under reference/, src/, devices/
```

If `git status` shows differences under `reference/` or `src/`, something in your environment produced different output
(different original files, a different tool version, an interrupted run). Re-run the failing stage; see
[Troubleshooting](#troubleshooting).

## 6. The jars

`ssasr.py buildall` (stage `jars`) writes `dist/<build>.jar` and `dist/<build>.jad` for all 47 builds. A jar contains the
recompiled classes (`javac -source 1.3 -target 1.1`, preverified with ProGuard in `-microedition` mode, no shrinking or
obfuscation) and the **original resources, byte for byte**. The JAD carries the real jar size. The jars are 1-7 % larger
than the originals because the originals were shrunk and renamed by ProGuard.

Build only some devices, or from the other forms of the source:

```
python ssasr.py buildall W810 K1
python ssasr.py build --reference V8 V8                 # one build from reference/V8 plus its device profile
python ssasr.py build W810                             # high tier: from the merged src/main/java + devices/W810.json
python ssasr.py lite build K750 --tier lite            # from the merged src/lite
```

Install `dist/<build>.jar` on a handset or in any J2ME emulator, with the `.jad` next to it where the device or emulator
wants one. The game runs from the jar alone; the optional in-game promotion (IGP) feature reads its server properties from
an original JAD, which is why a JAD generated from the manifest does not enable it.

To compare against the original in the project's headless emulator:

```
python ssasr.py smoke W810                              # boot, menus, tutorial race, original vs rebuilt, pixel diffs
python ssasr.py smoke --script menus|sound|drive W810   # menu tour, sound + save data, two-minute soak
```

`smoke` needs ImageMagick and FreeJ2ME-Plus and takes a few minutes per build; see `docs/PLAN.md` for how to read the
numbers (the game is real-time, so the later frames differ by animation timing).

## Timings

Measured on a 12-core Linux machine with `--jobs 4` (a complete clean run from an empty clone):

TIMINGS_PLACEHOLDER

## Troubleshooting

| Symptom | Cause and fix |
|---|---|
| `error: JDK 8 not found` | install a JDK 8 and put it in a standard location, or `export SSASR_JDK8=/path/to/jdk8` (Windows: `set SSASR_JDK8=C:\Program Files\Java\jdk1.8.0_xxx`) |
| `error: Java (11+) not found` | install Java 17+ or set `JAVA_HOME` |
| `verify` prints `CHANGED ...` | a JAR is not the exact file the project was built for; see [section 2](#2-get-the-original-files-you-must-supply-them) |
| `verify`/`selftest` say `absent` or `SKIP` | JARs you do not have are skipped, not errors; use `verify --strict` if you want a complete set |
| `setup`: `sha256 mismatch for X` | a download was corrupted or upstream replaced it: delete the file in `tools/bin/` and retry. If it keeps failing, the pinned version is gone; open an issue |
| `setup`: `WARNING freej2me ...` | the upstream "nightly" FreeJ2ME-Plus changed. Only the smoke tests need it. `python ssasr.py setup freej2me --repin` accepts whatever is published now (the headless driver in `tools/java/HeadlessDriver.java` may then need small adjustments) |
| `names have problems: ...` | a `.names` file refers to a member that does not exist or clashes. `python ssasr.py names-check <build>` lists the problems; for propagated files re-run `propagate` |
| `name` ends with `compile: N errors remaining` | the automatic repairs (`tools/ssasr_tools/autofix.py`, `fixups.py`) do not cover that decompiler artefact. See [PIPELINE.md](PIPELINE.md) for how to add a repair or a hand edit in `patches/edits/<key>.json` |
| `javac exit 2` with `0 errors in 0 files` | the source tree to compile does not exist: you passed `--tree manual` without running `patch-apply`; use `--tree baseline` |
| `ProGuard failed` in `package` | usually a missing/corrupt `tools/bin/proguard-*.zip`; delete it and run `setup` |
| the rebuilt game shows a blank screen in an emulator | the emulator's screen size must match the build (see `docs/variants.md`); some emulators also want the `.jad` next to the jar |
| Windows: paths with spaces | clone to a short path without spaces; the tooling uses `pathlib` and is tested mainly on Linux |
