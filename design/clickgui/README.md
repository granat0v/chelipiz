# ClickGUI — designs

The second process next to the lab: **the very same ClickGUI («Folders»), the same code and the
same data — but in 11 dynamic designs plus a separate mode of 10 type samples**. The showcase
does not re-implement the interface: it copies the real `process/clickgui/src` (`tools/sync.py`)
and lays a design on top — palette, heading face, materials and live graphics. Everything the
main ClickGUI can do (the settings panel next to the window, search, the gear, binds, the
right-click menu, `1–5`, `/`, `Esc`) works in every design.

## Paging through the strip

The strip shows 960×540 screens: the current one in the centre, its neighbours dimmed at the
edges.

- **mouse**: drag the stage left/right (a swipe with inertia), or the wheel;
- **buttons** `‹` `›` at the edges of the stage;
- **keyboard**: `←` `→` (or `Shift+←/→`, `[` `]`), `1–9`, `0` — the last design;
- **the bar on top**: dots with names (showing the current design and its neighbours);
- the `3 / 11` counter under the stage.

A swipe does not start when the gesture begins inside the settings panel, a meter, a switch, a
tab or a menu — those have their own gestures (meters drag with the mouse, as in the main
ClickGUI).

## Two modes

The switch in the right part of the top bar: **designs** and **fonts**. Both modes show the same
ClickGUI («Folders») on the «Zombie» theme.

- **designs** — 11 different visual versions of the window (palette, materials, heading face,
  live graphics);
- **fonts** — one and the same «Glow» window (the effects are the same: a warm 36 s halo and
  light following the cursor), where only the typeface changes: card names, tabs, descriptions,
  the client name — one distinctive display family across the whole interface, so the
  difference is in the letters, not in the decoration.

In «Fonts» mode: a bar of ten names at the bottom, digits `1–9`, `0`, `←` `→`, `[` `]`; under
the window a note with a one-line reason. The address remembers the choice (`#type-dela`) and
opens the mode straight away.

| # | Font | Weight | Why it is here |
| --- | --- | --- | --- |
| 01 | Dela Gothic One | 14.5 px · 400 | a very dense display gothic, a single weight — heavy wide letters with a signboard character |
| 02 | Seymour One | 11.5 px · 400 · `-.01em` | an extra-wide bold display — brick-like letters, maximum character with simple shapes |
| 03 | Orelega One | 16.5 px · 400 · `.005em` | a display serif with heavy serifs — a rare breed, neither a grotesque nor a template |
| 04 | Rubik Mono One | 12 px · 400 · `-.01em` | a wide monospaced display — techno character, every letter on the same step |
| 05 | Play | 17.5 px · 400 · `.005em` | a wide geometric display with a techno character — not the default UI grotesque |
| 06 | Prata | 17.5 px · 400 | a high-contrast magazine serif with very thin strokes |
| 07 | Forum | 18.5 px · 400 · `.005em` | a serif with Roman proportions and a wide rhythm — strict, architectural |
| 08 | Cormorant Unicase | 17 px · 600 · `.01em` | unicase: lowercase is drawn as capitals, high contrast |
| 09 | Alegreya SC | 17 px · 800 · `.005em` | a caps serif at weight 800 — a title line |
| 010 | Stalinist One | 10 px · 400 · `-.01em` | a neon sign: ornamented capitals, the most distinctive of the lot |

The set is «distinctive display families»: not the grotesque UI standard (it was tried and
dropped — Inter/Geist and the «wide» Unbounded/Days One/Tektur/Play-as-a-grotesque read like a
template), but signboards, display serifs, unicase and mono-display. The sizes are tuned to the
width of the cards — long names (`SwingAnimation`, `DamageNumbers`) are not clipped in any of
them. A sample's family goes on the whole window except the mono metadata (`.key`, `.tag`,
`gui-menu-right`); the «Glow» effects are untouched.

Other distinctive candidates that did not make the cut (they live in `/tmp`, not in the
repository): Ruslan Display (black, capitals only), Ledger (caps serif), Philosopher 700,
Kurale, Vollkorn, Alegreya, Podkova, Yeseva One / Russo One / Yeseva (already used as design
headings).

## The eleven designs

The effects live **inside the ClickGUI window and the settings panel** (the `.fxw` layer in
`.fld-win` / `.fld-pop`), not on the backdrop behind the window. Nothing flashes: only slow,
smooth loops (10–46 s) and reactions to actions.

| # | Design | Heading font | What lives and moves inside the window |
| --- | --- | --- | --- |
| 1 | Folders | the base face (Plex Sans) | the base: graphite window, hairline strokes, one accent, even 120–180 ms timing |
| 2 | Mist | Montserrat 300, spaced | three soft clouds drift for 26–38 s, frosted glass, an enabled card glows and gives off steam |
| 3 | Glow | Yeseva One | black night, a warm halo turns for 36 s, light in the grid follows the cursor, enabled items burn |
| 4 | Wave | Montserrat 400, 14 px | concentric arcs every 7 s, cards ride in by column, a ring on click, spring switches, meters chase the value |
| 5 | Editorial | Cormorant 400, 19 px | a soft paper vignette, hairline rules instead of cards, an accent rule follows the cursor row |
| 6 | Neon | Russo One | a light cone sweeps for 46 s, outlines and enabled items glow, a flash crosses the card on toggle |
| 7 | Drift | Cormorant 600, 16 px | three ribbon waves for 22–30 s, frosted window, a wave under the active tab, a swaying glow under an enabled card |
| 8 | Terminal | Roboto Mono | static scanlines, a 10 s sweep bar, rows read `./Name`, categories in brackets, a cursor marks what is on |
| 9 | Outline | Montserrat 200, spaced | a see-through window, a millimetre grid, the accent breathes along the edges for 11 s, 1 px strokes, hatched meters |
| 10 | Matter | Lora 500 | two warm blobs breathe for 24–32 s, 16–26 px radii, springy switches, an overshooting panel, a card that dents on click |
| 11 | Depth | Oswald 300 | a perspective stage, the window turned 6° and following the cursor, a star field for 44 s, the active tab steps forward |

## Updating

The design sources are **copies** of `process/clickgui`: after changing anything in the lab,
re-sync and rebuild both self-contained pages:

```
python3 design/clickgui/tools/sync.py      # process/clickgui/src → design/clickgui/src
python3 design/clickgui/tools/bundle.py    # → design/clickgui.html
python3 process/clickgui/tools/bundle.py   # → clickgui.html
```

`design/clickgui.html` and `clickgui.html` are self-contained (the Plex fonts, every script and
every style are inlined) and open straight from disk.
