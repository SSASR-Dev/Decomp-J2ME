# Naming and commenting rules

These apply to everything in `mappings/` and `src/`.

## Names
- Descriptive, modern Java style: `UpperCamelCase` classes, `lowerCamelCase` methods and fields, `UPPER_SNAKE_CASE` constants.
- Name things by what they do (`RoadRenderer`, `drawRoadSegment`, `lapCount`), not by where they appear or what the
  obfuscator called them.
- Nothing is named after a guess. If you are unsure, use a neutral name with a `maybe` prefix, for example `maybeTrackId`,
  and add a `TODO(verify)` comment. Rename once it is confirmed.
- Game states, key codes, sprite IDs and pack IDs become named constants (or `final` classes of constants), never bare numbers.
- No `float` or `double` anywhere in game code: CLDC 1.0 has no floating point. Use fixed-point integers and document the format.
- Keep `GloftSORA` as the MIDlet class name: it is referenced by the JAD and manifest.

## Comments
- Every class gets a short Javadoc comment saying what it is responsible for and which builds contain it.
- Comment the *why* (formats, units, fixed-point scale, device quirks), not what the code obviously does.
- Per-device code uses `//#if` / `//#else` / `//#endif` blocks, and the comment on the block says which build differences it covers.
- Record uncertainty and open questions with `TODO(verify)` and `FIXME`.

## Temporary names
Names starting with `Cls_`, `Ifc_`, `m_` or a type tag followed by `_` (such as `i_a`) are automatic placeholders from
`python ssasr.py uniq`. They are never committed in `src/`.
