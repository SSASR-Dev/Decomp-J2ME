# How the pipeline works

[BUILDING.md](BUILDING.md) tells you which commands to run. This page explains what they do and why, so that you can
change names, add repairs or add a build with confidence. Commands are listed in [COMMANDS.md](COMMANDS.md).

## The problem

The 47 original JARs were produced by Gameloft's build system for 47 handsets and then shrunk and obfuscated with
ProGuard. Classes are called `a`, `b`, `aa`; many fields and methods are called `a` in many places; ProGuard inlined
device constants and removed dead code differently per build; and the decompiler (Vineflower) turns the resulting
bytecode into Java that mostly does not compile, because the bytecode reuses one local-variable slot for an `int` in one
place and a `boolean` or an `Object` in another, which Java source cannot express.

The pipeline solves this in layers, and every layer is checked by compiling, and, in the end, by running the game.

```
orig/*.jar
   | uniq          unique temporary names (Cls_g, m_a_17, i_b)                    work/uniq/<b>.jar
   | (W810, KU990 only) decompile -> baseline (fixups + repairs) -> compile         work/compiled/<b>
   | propagate     carry W810/KU990 names to every build by bytecode matching     mappings/<b>/90-propagated.names
   | name          tiny-remapper -> Vineflower -> fixups -> repairs -> edits ->    work/named/<b>/src
   |               simplify -> compile check (must reach 0 errors)
   | snapshot      + locals pass (readable local names)                            reference/<key>/
   | merge         //#if sources: high tier (src/main/java), lite, semc, s40v2     src/...
   | buildall      javac 1.3/1.1 + preverify + original resources                  dist/<b>.jar + .jad
   v
tests: selftest (formats, names, merges, compiles) and smoke (the game in an emulator, original vs rebuilt)
```

A build is identified by its file name (`SonicRacing_SonyEricsson_W810_EN_IGP_EU_116`) and by a short **device key**
(`W810`, `K1`, `S40V3A`; see `tools/ssasr_tools/unify.py: device_key`) that names directories such as `reference/<key>`.

## Stage details

### `uniq`: unique temporary names (`uniq.py`)

ProGuard reuses names, so two different members can both be `a`. `uniq` renames, with tiny-remapper, every obfuscated
class to `Cls_<orig>` / `Ifc_<orig>`, every method to `m_<orig>_<k>` (one `k` per distinct name + descriptor in the build,
so overriding methods stay consistent) and every field to `<type tag>_<orig>` (`i_a` for an `int a`, `ai_b` for `int[] b`,
`str_c`...). For the mid and lite builds (those without a `devices/<key>.json`) a field name that occurs in more than one
class gets the class as suffix (`ai_b_g`): without it Vineflower prints `AnimatedSprite.ai_b` as plain `ai_b` inside a
subclass of a class that also has an `ai_b`, silently changing the program (this crashed W300I). The inner-class
attributes are stripped because the original builds have none and the decompiler otherwise invents classes.

### `decompile`, `baseline`, `compile` (W810 and KU990 only)

For the two curated builds the temporary names are applied to a *compiled* tree, so the names stay attached to bytecode
that is known to be correct:

1. `decompile -t vineflower` writes `work/decomp/<b>/vineflower` (options `-dgs=1 -mpm=120`).
2. `baseline` copies it to `work/baseline/<b>` and applies the mechanical fixups in `fixups.py` (below), then repeats
   "compile, parse the javac errors, apply a repair" (`autofix.py`) until no repair applies.
3. `compile --tree baseline` compiles with JDK 8, `-source 1.3 -target 1.1`, against the CLDC 1.1 / MIDP 2.0 stub jars
   (`tools/bin`): `work/compiled/<b>`.

All other builds skip this and use the uniquely named original classes directly.

### `propagate`: names for the other builds (`match.py`)

`ssasr.py propagate W810 --pivot KU990 <build>` matches the reference build's classes, methods and fields to the target's
by tokenised bytecode (opcodes, constants, and the already matched callees; it iterates until nothing new matches) and
writes `mappings/<build>/90-propagated.names`. Every matched member gets the reference's final name. Unmatched members get
`u...` names (or `k...` names when the pivot build matches them), and matched members that the reference never named keep
the reference's temporary name, so that the named sources of two builds line up textually. Constraints it enforces: no two
fields of a class share a name, no two methods share a name and parameter list (Java cannot overload on the return type),
and an override carries the name of the method it overrides.

For the merged tiers (`devices/<tier>-tier.json`), the members are then propagated again from the tier's **base build**,
which replaces their `90-propagated.names`; this is what makes members of a tier textually similar enough to merge.

### `name`: the named, compiling source (`naming.py`, `fixups.py`, `autofix.py`)

For a build: concatenate the names files (`mappings/<build>/*.names`, see below), build a tiny mapping, run tiny-remapper
over the compiled/uniquely named classes, run Vineflower again, then make the result compile:

1. **fixups** (`fixups.FIXUPS`, text-level, run once): restore a structure Vineflower destroys (`fix_rgb_draw_path`), drop
   `this = this;`, drop `static {}` in interfaces, split chained interface constants, drop bare `varN;` statements, and
   `canonicalize_local_names`, which renumbers locals by first appearance so that equal code gives equal text in
   different builds.
2. **widen** (`autofix.widen_narrow_locals`): Vineflower types a register `byte`/`short` when its first value is a small
   constant (`byte v = 25; while (v <= 1800) v += 8;` would wrap), so such locals become `int` when the method increments
   them or compares them with an out-of-range literal.
3. **repairs** (`autofix.REPAIRS`, error-driven): compile, read javac's error and caret column, apply the first matching
   repair, repeat. The repairs implement the recurring decompiler artefacts: a register used as `boolean` and `int`
   (retype the local; wrap an expression only where a value is *really* converted, never the value stored into a register),
   a boolean parameter that is reassigned as an int (keep it, add an `int` copy), a register split into
   `boolean varNb` + `byte varN`, undeclared locals, dead stores and calls on null constants, `throws Exception` on
   methods whose `Exceptions` attribute ProGuard dropped, arrays held in `Object` registers, and so on. Each repair has a
   docstring that says what it fixes.
4. **edits** (`patches/edits/<key>.json`, then `_common.json`): exact text replacements, `{"file", "old", "new", "why"}`,
   for the few cases that need a human (about 15 in total). An edit whose text is not found is reported (per-device
   edits) or ignored (`_common.json`). Edits run after the first repair pass, and the repairs run once more.
5. **simplify** (`autofix.simplify_wraps`): earlier rounds leave `((x != 0) ? 1 : 0)` where `x` is really an `int`; they
   are replaced by `x` wherever javac accepts it, lines it rejects are restored.
6. compile check. The result, `work/named/<b>/src`, has to have 0 errors, and its `fixups.log` records every change.

> **Pitfall.** A method can compile *and look identical in two builds* and still be wrong in one. Vineflower once turned
> `if (effects) { px = effect(px); } draw(px);` into `if (!effects) return;`, so alpha-faded banners disappeared in some
> builds only; found by running the game, not by compiling. That is why the smoke tests and the bisect scripts exist.

### Names files (`mappings/<build>/*.names`)

```
# comment
C <TempClass> <NewClassName>                 | what the class is
F <TempClass> <tempField>  <newFieldName>    | what the field holds
M <TempClass> <tempMethod> <newMethodName>   | what the method does
```

Temporary names are the ones `uniq` made. A method named in a superclass is renamed in all overrides. Naming rules are in
[naming-rules.md](naming-rules.md). Only the W810 files (`00-classes.names` ... `56-last-leftovers.names`) are written by
hand; run `python ssasr.py names-check W810` after editing, then `propagate` + `name` for the builds you want updated.

### `snapshot` and the locals pass (`locals.py`)

`snapshot` copies `work/named/<b>/src` to `reference/<key>/` (only if it compiles) and runs the locals pass: `varN`
locals and parameters get names from their initialiser (`new StringBuffer()` -> `buffer`, `getTrackBranch()` ->
`trackBranch`, `this.speed` -> `speed`), their type (`Graphics g`, `Image image`) or loop nesting (`i`, `j`, `k`). The
pass is source-level, never reuses an identifier of the file, and anything it cannot name keeps `varN`.

### Merged sources (`unify.py`, `features.py`, `devices.py`)

* `unify` merges the named sources of several builds into one tree with `//#if <condition>` ... `//#elif` ... `//#endif`
  blocks, where a condition is a set of device symbols (`DEV_<key>`, or a named feature switch such as `HAS_SHAPE_MODULES`
  where the differing blocks line up with a `DeviceConfig` value). `preprocess` evaluates them back, exactly: the merge is
  verified to be lossless for every build.
* **High tier** (22 builds that have a `DeviceConfig` class): `src/main/java`. The per-device values are *not* merged as
  text; `DeviceConfig.java` and the `*Layout.java` interfaces are generated from `devices/<key>.json`
  (`devices extract` writes those files from the named sources, `devices check` verifies them).
* **Tiers** (`devices/<tier>-tier.json`: `lite` 16 builds, `semc` 5, `s40v2` 2): the mid and lite builds have no
  `DeviceConfig`; ProGuard folded the device constants into the code, so those differences stay as `//#if` blocks, and the
  config/layout classes are merged as ordinary files. `lite merge|check|build --tier <t>`.
* `rebuild`/`selftest` prove the round trip: preprocessing a merged tree for a device and running the locals pass gives
  byte for byte `reference/<key>`.

### `package` / `buildall`

`javac` (JDK 8, `-source 1.3 -target 1.1`, CLDC 1.1/MIDP 2.0 stubs) -> a jar made of the compiled classes plus **every
non-class entry of the original jar unchanged** -> ProGuard in `-microedition -dontshrink -dontoptimize -dontobfuscate`
mode as the preverifier -> a JAD with the real jar size (generated from the jar's manifest; an original JAD in `orig/jad/` is optional and, if present, supplies the extra properties). `buildall` additionally checks that the resources are identical
to the original's and that no class is missing.

## Tests

| Check | What it proves | Run |
|---|---|---|
| `selftest` (12 checks) | original files unchanged; 573 pack files repack byte-identically; all tracks/sprites/texts parse; names consistent with bytecode; generated `DeviceConfig` equals the original for 22 devices; merged trees lossless and regenerate the references; all 47 references compile | `python ssasr.py selftest` (`--only <substring>`) |
| `smoke` | the rebuilt game behaves like the original in a headless FreeJ2ME-Plus: boot, menus, tutorial race screenshots | `python ssasr.py smoke <build>` |
| `smoke --script menus` | Options/Help/About screens, 8 static frames | |
| `smoke --script sound` | the sequence of sounds (instrumented audio player: type and size of every sound) and the saved record stores | |
| `smoke --script drive` | two-minute soak: no exceptions, the picture keeps changing | |
| `tools/dev/*` | bisect tools used to find behaviour bugs: swap one recompiled class or method into the original bytecode, trace draw calls | see `tools/dev/README.md` |

The game is real-time, so racing frames never match pixel for pixel; boot and menu frames do. How to read the numbers is in
[PLAN.md](PLAN.md).

## Common tasks

| I want to... | Do |
|---|---|
| name a method/field/class | add a line to `mappings/<W810 build>/NN-*.names`; `names-check W810`; then `rebuild --stages propagate,name,snapshot,merge,selftest` (or `name <build>` and `snapshot <build>` for one build; `devices extract` + `unify` if it touched a `DeviceConfig`) |
| fix a decompile artefact in all builds | add a repair to `autofix.REPAIRS` (or a text fixup in `fixups.FIXUPS`), rerun `name` for the builds it affects; check with the smoke test on one of them |
| fix it in one build only | add a `{"file","old","new","why"}` entry to `patches/edits/<key>.json` |
| add another build | put the jar (and jad) in `orig/`, `python ssasr.py hash` (rewrites `orig.sha256`), `uniq`, `propagate W810 --pivot KU990 <build>`, `name <build>`, fix remaining errors, `snapshot`; add it to a tier or give it a profile |
| see what a repair did | `work/named/<build>/fixups.log` |
| understand the game | [architecture/](architecture/) (formats, engine, game flow, race logic, racer physics, UI) |
