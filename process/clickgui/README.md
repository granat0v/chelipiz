# ClickGUI lab — Folders & Columns

Live ClickGUI prototype for Zombie Client on the real client data: 48 modules, 509 settings,
50 themes and the 10 Ambience layers. The interface is written in English, exactly as in the
game — module names, descriptions, settings and theme names all come straight from the source.

Two layouts share the same data and the same **Settings** modal:

- **Folders** (`#folders`, default) — the older window with folder tabs and module cards; a
  settings panel pops up next to the window, on the side of the card.
- **Columns** (`#columns`) — the live ClickGUI: six vertical category columns on the dark
  backdrop, the settings sheet unfolds right under the module row (down near the top of a
  column, up near the bottom), the page rail sits in the settings modal and every column is
  covered by a sheet on open.

## Running it

```
python3 process/clickgui/tools/serve.py
# open http://localhost:8080/
```

`tools/serve.py` serves `clickgui.html` straight from the root (`/`) with no directory listing:
`/?src=1` is the live version from `process/clickgui/`, where edits show up immediately without
a rebuild.

The ready-made self-contained file is `clickgui.html` in the repository root (CSS, JS and fonts
inlined), built from `process/clickgui/`:

```
python3 process/clickgui/tools/bundle.py
```

## What is inside

- `index.html` — the page shell: layout picker, theme picker, state reset, scaling to the window.
- `src/data.js` — generated from the client code: `tools/gen.py` reads
  `module/impl/**/*.java`, `Ambience.java` (layers), `InterfaceModule.java` (named material
  constants) and `ui/theme/Presets.java` (themes).
- `src/core.js` — module state, widgets (switch, keycap), the host layer (toasts, modals,
  menus, bind capture, Esc).
- `src/parts.js` — settings meters (`P.meters`), the module menu and the **Settings** pages
  from the gear: Interface, Themes, Ambience, Configs, Accounts, Keys.
- `src/layouts/a_folders.js` — the **Folders** layout (window title `Folders`).
- `src/layouts/a_columns.js` — the **Columns** layout (the live ClickGUI).
- `src/app.js` — the shell: layout by `#id`, theme, scene, scaling, mounting.

## The «Folders» layout

A wide ClickGUI window (660×504 inside the 960×540 screen): search and the settings gear on top,
one folder tab per category (the active one is lifted above the strip), module cards in three
columns underneath.

- click a card — the settings panel pops up next to the window on the side of the card (left
  half of the screen — panel on the left, right half — on the right); an open panel takes
  244 px, the window gives it room and slides the other way, then returns to the centre when
  the panel closes; the height follows the number of settings and long lists scroll inside the
  panel; a second click, `Esc`, the cross or a click on empty space closes it;
- the open panel is remembered in `localStorage` and comes back on the next ClickGUI start
  (reloading the page is the prototype's way of closing the ClickGUI altogether);
- double click — enable/disable the module; enabled cards are tinted with an 11 % accent;
- meters: a number drags along the whole row (`←`/`→` step it), a boolean toggles on click,
  a mode cycles its options (long lists open a menu), a multi shows chips, a colour shows a
  swatch and HEX;
- the gear opens **Settings**: Interface (the Interface module settings, which live here and
  never show up in a folder), Themes, Ambience (a master switch plus one collapsible block per
  layer, all 10 layers), Configs, Accounts, Keys;
- tabs switch by click, with digits `1`–`5` or with the wheel over the strip;
- search matches the name, the description and setting names, and opens the right folder by
  itself;
- binds are mouse-only (`M2` — MMB, `M3` — side mouse): keys are ignored in the capture, the
  left button is reserved, `Esc` cancels and «Clear bind» wipes it; pressing the assigned
  button inside the window toggles the module;
- keyboard: `1`–`5` folders, `←↑↓→` over the cards (an open panel follows the cursor),
  `Enter`/space toggles, `/` searches, `Esc` closes the panel;
- right click a tab to enable/disable the whole folder, right click a card for the module menu.

## The «Columns» layout

The live ClickGUI from the game, redrawn in the lab: six columns — Search, Combat, Movement,
Visuals, Player, Client — each 148 px wide with a 26 px header (name plus `on/total`) and 20 px
module rows. The Search column collects the matches of every category while you type, and the
other columns are filtered at the same time.

- a click on a row toggles the module; if it has settings, its sheet unfolds right under the
  row (down near the top of a column, up near the bottom), a click on `⌄` folds it back, and a
  click on the module that is already turned off folds the sheet at once;
- Ambience is tuned on its own page: in the columns its row is only the switch;
- the sheet is a smaller copy of the same meters (`P.meters`), so numbers drag, modes cycle and
  multis show chips exactly as in Folders;
- right click a row — the module menu (assign bind, reset, disable, hide from folder); right
  click a column header — enable all, disable all, show hidden;
- the gear opens the same **Settings** modal; every page is in the modal, Ambience included.

## Checking

```
python3 process/clickgui/tools/gen.py        # rebuild data.js from the client code
python3 process/clickgui/tools/bundle.py     # build clickgui.html
node --check process/clickgui/src/layouts/a_folders.js
node --check process/clickgui/src/layouts/a_columns.js
```

Fonts are the real client files (`assets/zombie/fonts/plex-sans.ttf`, `plex-mono.ttf`).

## Designs

Next door lives the second process — `design/clickgui/` (the `design/clickgui.html` showcase):
the very same ClickGUI «Folders» (a copy of this folder via `tools/sync.py`) in 11 dynamic
designs — Folders, Mist, Glow, Wave, Editorial, Neon, Drift, Terminal, Outline, Matter, Depth.
The strip scrolls by mouse, wheel and keys; what changes is the palette, the heading face, the
materials and the live graphics inside the window (mist, glow, waves, drift, grunge, depth),
while the layout and the behaviour stay the same. There is also a separate «Fonts» mode: ten
distinctive display families (Dela Gothic One, Seymour One, Orelega One, Rubik Mono One, Play,
Prata, Forum, Cormorant Unicase, Alegreya SC, Stalinist One) on the same «Glow» window — only
the letters are compared. The «Folders» layout itself does not change; see
`design/clickgui/README.md` for details.
