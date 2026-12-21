# InGamePromotion (`Cls_v`): Gameloft IGP client

Gameloft's "In Game Promotion" module: a few full-screen pages that advertise other Gameloft games and a button that opens the
phone browser on the store URL. It is the "More games" entry of the main menu (`RacingGame` shows it only when
`InGamePromotion.isAvailable()`). Names: `mappings/.../54-igp.names`.

## Lifecycle (called from `RacingGame`)

1. `initialize(midlet, canvas, w, h)` (once, at start-up): parses `dataIGP` entry 0 and the JAD properties, builds the page table.
   `isAvailable()` is true when at least one page has a usable URL (otherwise the menu entry is hidden).
2. `enterIGP(loadingText, language)`: resets the session, opens/creates the RecordStore `igp19` (never written), sets itself as the canvas `CommandListener` when the host passed a listener.
3. Every frame the game calls `updateAndHandleKey(key)` (returns true when IGP is finished) and `paint(g)`; `setSuspended(bool)` is
   called when the game is interrupted.
4. Selecting the button stores the URL in `pendingUrl`; `paint` then calls `MIDlet.platformRequest(url)`, sleeps 200 ms and calls `notifyDestroyed()`: the game exits and the phone browser opens.

State machine (`state`): 0 loading (one `dataIGP` entry per frame, progress bar), 1 browsing, 2 loading the images of the newly
selected page, 3 confirm dialog (unreachable), 4 finished, 5 suspended, 6 open URL.
Keys: 21 up, 23 left, 24 right, 25/27 select (soft left / fire), 26 back (soft right), 32 down. Left/right switch between available pages (wrapping, skipping pages without URL), up/down scroll the lists.

## Pages and JAD properties

Pages: one per promoted game (`IGP-PROMOS`), generic promo page (`PROMO`), What's New list (`WN`), Best Sellers list (`BS`), operator page (`OP`), plus an extra landing page when the first header flag is set (operator-only mode).
A page is available when its URL is non-empty and not `DEL` / `NO` / `0`.

W810 JAD values (this build): `URL-TEMPLATE-GAME` and `URL-OPERATOR` = `http://dedomil.net/games/` (the code checks for
`ingameads.gameloft.com/redir` in the template), `URL-PT: 0` (no tagline), `IGP-PROMOS: SOUN=SOUN;ASC2=ASC2;ASP4=ASP4;`,
`IGP-WN: REDR=REDR_WN;MHM2=...`, `IGP-BS: BLB2=BLB2_BS;...`, `IGP-CATEGORIES: WN=WN;BS=BS;PROMO=PROMO;OP=OP;`, `IGP-VERSION: 2.1`.

URL building: with `URL-TEMPLATE-GAME` present, `IGP-xxx` properties are `KEY=value;KEY=value;` lists; the value replaces `XXXX` in the template
(`GLDT` uses the template as is, `CATALOG` the operator URL). Without a template each page uses its own `URL-<KEY>`, `URL-WN-<item>`, `URL-BS-<item>`, `URL-PROMO`, `URL-OPERATOR`.
When the template contains `ingameads.gameloft.com/redir` (`isRedirectTemplate`) the code appends `&ctg=SCnn` (promo counter) / `&ctg=CCTL` (operator) and
`&lg=<language>` at open time. Other property: `URL-PT` promo tagline, max two lines of screen width, upper-cased.

## `dataIGP` file (jar root, 33771 bytes on W810)

```
u16 count N; u32 offset[N]      offsets relative to the end of this table (2 + 4N); entry i = bytes offset[i]..offset[i+1] (N-1 entries; 9 here)
entry 0   header:  u16 payloadLength; u16 len + game code ("SORA"); string[] languages ("EN"); string[] promoKeys (SOUN ASC2 ASP4);
                   string[] whatsNewKeys (REDR MHM2 BRC3 RF10 WN); string[] bestSellerKeys (BLB2 BUB2 MMN2 UNOG BS); string[] categoryKeys;
                   u16 flags (1 entry here, 0); u16 len + version string "2.1" ("2.1z" = 16 bit glyph x/y)
          string[] = u16 count, then u16 len + bytes each
entry 1   texts:   per language a block (u16 len + bytes, skipped for languages before the current one); then u16 (ignored), u16 byteLength + UTF-8 text bytes,
                   u16 (ignored), u16 stringCount, u16 start offsets (stringCount-1), strings are upper-cased after decoding
entry 2   font:    u16 len + PNG (the font atlas, recoloured twice by patching the PLTE chunk + CRC32); u16 tableLength, u16 maxChar;
                   records u16 charCode + {x, y, w, h} (u8 each; 6 bytes with u16 x/y for "2.1z")
entry 3   14 UI images, each u16 len + PNG (arrows, soft key icons, Gameloft logo, list "more" icon), indices 12 and 13 are skipped
entry 4   one image per promoted game (page art)
entry 5   generic promo page: image, then per-language images skipped up to the language, then the language badge
entry 6/7 icons of the What's New / Best Sellers items (one PNG per key except the last, which reuses the "more" icon)
entry 8   operator page image (and a second image for JP / DOCOMO)
```

Text table layout (ids): captions for the promo pages first, then `landingHeadingTextId`, `landingBodyTextId`, button labels (`defaultButtonTextId`, `promoButtonTextId`),
command labels, the confirm text, What's New and Best Sellers item labels and `loadingTextId` (see `assignTextIds`).

Rendering uses the IGP's own bitmap font (the atlas in entry 2, drawn glyph by glyph with `drawRegion`), line wrapping with `|` break marks for CJK, a vertical gradient helper and alpha rectangles via `drawRGB`.
Soft key icons are drawn by the module unless the host supplied a `CommandListener`, in which case LCDUI `Command`s (OK, BACK) are used.
