# Text pack format (`EN`)

Each entry of the `EN` pack (a normal pack, see `pack-format.md`) is a **string table**:

```
u32  count
u32  end[count]       exclusive end offset of string i, relative to the start of the string data
...  string data      UTF-8, strings concatenated, not NUL terminated
```

String i is `data[end[i-1] : end[i]]` (`end[-1]` = 0). The table must end exactly at the end of the entry (checked by
`tools/ssasr_tools/texts.py`). Decoded with `python ssasr.py texts <build>` into `work/texts/<build>/EN.json`.

W810 (and most other builds) have 5 entries / 380 strings:

| entry | strings | content (observed) |
|---|---|---|
| 0 | 12 | soft key labels (SELECT, OK, BACK, CANCEL, NEXT, SKIP, YES, NO, MENU), legal notice, platform notice, landscape warning |
| 1 | 3 | loading text ("LOADING...", "PRESS 5 TO CONTINUE", ...) |
| 2 | 271 | main body of text: menus, help, tutorial messages, results |
| 3 | 94 | pause menu, options and similar |
| 4 | 0 | empty |

Conventions seen in the strings: `|` and `\n` are line breaks (the font code treats `|` as a break with zero width); some strings
contain placeholder characters for console logos. The text itself is copyrighted game content: it is only extracted into the
git-ignored `work/` folder.
