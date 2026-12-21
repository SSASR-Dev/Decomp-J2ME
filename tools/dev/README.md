# Developer scripts

Run from the repository root (`python tools/dev/<script>.py ...`). They need the pipeline outputs in `work/` (run `ssasr.py name <build>` and `ssasr.py build --reference <key> <build>` first).

| Script | Purpose |
|---|---|
| `errs.py <build>` | list the javac errors left in `work/named/<build>/src` |
| `nameall.py <keys...>` | `name` several devices and print the remaining compile errors |
| `full_refresh.py` | re-name every profiled build, snapshot all references, smoke-test each (about an hour) |
| `groupcheck.py <ref> <keys...>` | build devices from `reference/<ref>` plus their own profile and smoke-test them |
| `hybrid_bisect.py <key> [classes]` | original bytecode (renamed) with one recompiled class swapped in; `UPTO=n` limits the smoke script, `INVERSE=1` swaps all but one |
| `method_bisect.py <key> <Class> <upto>` | same at method level (Krakatau): which recompiled method changes the picture |
| `trace_diff.py <key> <Class> <upto>` | trace draw calls (`T.java` wraps `Graphics`, `GameEngine` wrappers instrumented) of the original vs recompiled class |

`T.java` must be compiled once: `javac -source 1.3 -target 1.1 -cp midpapi20.jar:cldcapi11.jar tools/dev/T/T.java` (JDK 8).
