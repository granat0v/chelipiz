# Концепты ClickGui v2 — промты

Каждый промт — самодостаточный: общий визуальный язык клиента (тёмное стекло, мятный акцент
#2FE6A7, Inter-подобный шрифт, тумблеры и слайдеры с круглой ручкой) + конкретная идея раскладки.
Требование к рендеру во всех промтах одинаковое: только крупный читаемый текст ровно как заданно,
никаких серых полос-заглушек и псевдотекста (именно они убили первую партию концептов).

## d01 — Док (плавающий док-бар под панелью)
Идея: широкая панель без левой навигации; категории живут в отдельной плавающей «пилюле» под окном —
панель целиком отдана модулям. Шапка: логотип+Zombie слева, поиск справа, аватар Discord у правого края.

## d02 — Сайдбар (классические настройки слева)
Идея: широкий левый сайдбар с подписанными разделами и профилем Discord внизу; справа — заголовок
раздела и карточки модулей, верхний модуль раскрыт со слайдерами и выпадашкой.

## d03 — Табы (вкладки под шапкой)
Идея: Discord-профиль слева в шапке, поиск справа; второй строкой — вкладки с иконками и акцентным
подчёркиванием активной; список модулей в одну колонку.

## d04 — Палитра (командная строка / поиск)
Идея: узкая модальная панель по центру — большой поиск, чипы категорий, результаты списком,
раскрытая строка со слайдерами; подсказки клавиш в подвале. Никаких разделов слева вообще.

## d05 — Рейл-минимал (узкая колонка иконок)
Идея: доработанный текущий рейл без волны и без Discord-шапки: только иконки слева, аватарка внизу
рейла, заголовок раздела + поиск справа. Самый «игровой» вариант.

## d06 — Инспектор (master-detail)
Идея: слева — простой список имён модулей, справа — деталь выбранного: большой тумблер, описание,
слайдеры, выпадашка и свотчи цвета. Настройки не «распахиваются» в списке, а живут в отдельной панели.

---

## Полные промты (как отправлялись генератору)

### d01-dock
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred with shallow depth of field,
so the UI pops. Centered main panel: dark navy frosted glass (#0D1420 at ~85% opacity), 1px faint
white hairline border, rounded corners 18px, occupying about 78% of frame width and 60% of height,
upper-center. Header row inside panel top (~56px tall): left — small mint-green rounded square tile
with a white stylized letter Z logo, next to bold white text "Zombie" (20px); right side — dark search
pill with magnifier icon and grey placeholder text "Поиск модулей...", and at the far right edge a
mint circle avatar with white letter "P" plus white text "Player500" to its left. Thin hairline divider
under header (plain straight line, no wave). Content: two columns of module rows, LARGE crisp readable
text only, six modules: "TargetESP" bold white with small grey subtitle "Метка цели в бою", toggle OFF;
"ESP" — "Игроки и мобы сквозь стены", toggle OFF; "Ambience" — "Погода, снег и время суток", toggle ON
mint with white knob and a thin mint accent bar on its left edge; "Chams" — "Модели игроков сквозь стены",
OFF; "Trails" — "Следы за спиной", OFF; "DamageNumbers" — "Числа урона над врагами", OFF. Toggle design:
pill 36x20px, ON = mint fill with white knob on the right, OFF = dark grey fill with light knob on the
left, plus a small chevron icon at the far right of each row. BELOW the panel, separated by a visible
gap of blurred game background, a separate floating dock bar: horizontal dark glass pill with hairline
border, centered, ~40% frame width, 6 items icon above tiny label: sword "Бой", running figure
"Движение", eye "Визуал" ACTIVE (soft mint rounded-rectangle background behind icon+label, mint text),
person "Игрок", sun "Атмосфера", layout-grid "HUD". Typography: clean Inter-like sans-serif, titles
semibold white #FFFFFF, subtitles muted blue-grey #8FA0B5. Accent color mint #2FE6A7 everywhere.
CRITICAL: render every word exactly as written, crisp and readable, large labels; absolutely no grey
placeholder bars, no lorem ipsum, no fake blurry micro-text, no gibberish letters, no window control
buttons (no red/yellow/green circles), no hands, no people, no watermark.

### d02-sidebar
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred with shallow depth of field.
Centered panel: dark navy frosted glass (#0D1420 at ~85% opacity), 1px faint white hairline border,
rounded corners 18px, occupying about 80% of frame width and 70% of height. LEFT SIDEBAR taking 24% of
panel width, slightly different shade (#111826), separated by a vertical hairline: top — small mint
rounded-square tile with white stylized Z logo + bold white "Zombie" (17px). Below, vertical menu rows
with simple line icons and LARGE labels (15px): sword "Бой" muted, running figure "Движение" muted,
eye "Визуал" ACTIVE with soft mint rounded-rectangle background filling the whole row and mint text,
person "Игрок" muted, sun "Атмосфера" muted, layout-grid "HUD" muted, gear "Настройки" muted. Bottom of
sidebar after a hairline: mint circle avatar with white "P", white name "Player500" (13px) and tiny grey
text under it "Discord не в сети". RIGHT CONTENT area (76%): big bold white title "Визуал" (24px) at top,
small grey subtitle "Модули раздела". Below, ONE expanded module card with hairline border and rounded
corners: row with bold white "Ambience" (18px) and mint toggle ON at right; inside the card two slider
rows: label "Дождь" white 14px, horizontal track with mint fill ~70% and white round knob, value "85%"
at right in white; label "Снег" same with "85%"; then a dropdown row: label "Небо", right-aligned dark
pill with white text "Закат" and small chevron-down icon. Under the card, two plain collapsed rows
separated by hairlines with LARGE text: "TargetESP" white bold + toggle OFF right; "ESP" white bold +
toggle OFF right. Toggle design: pill 36x20px, ON mint with white knob right, OFF dark grey knob left.
Typography: clean Inter-like sans-serif, white #FFFFFF titles, muted blue-grey #8FA0B5 secondary text.
Accent mint #2FE6A7. CRITICAL: render every word exactly as written, crisp readable large text; no grey
placeholder bars, no lorem ipsum, no blurry fake micro-text, no gibberish, no macOS window buttons, no
hands, no people, no watermark, no top header on the right side (search is absent by design).

### d03-tabs
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred with shallow depth of field.
Centered panel: dark navy frosted glass (#0D1420 at ~85% opacity), 1px faint white hairline border,
rounded corners 18px, occupying about 80% of frame width and 68% of height. HEADER row (~52px): left —
mint circle avatar with white letter "P", white bold text "Player500" (15px) with tiny grey text under
it "Discord не в сети"; right — dark search pill with magnifier icon and grey placeholder "Поиск
модулей...". Second row — TAB STRIP directly under header, full panel width, thin hairline below it:
six tabs, each a simple line icon + LARGE label (14px): sword "Бой", running figure "Движение", eye
"Визуал" ACTIVE in mint color with a mint underline bar (3px thick, rounded ends) centered under the tab
on the hairline, person "Игрок", sun "Атмосфера", layout-grid "HUD" — inactive tabs muted blue-grey.
Content below: single-column module list, four rows with LARGE text separated by hairlines: "Ambience"
bold white (17px) + grey subtitle "Погода, снег и время суток" + mint toggle ON at right + directly
under its subtitle one slim slider (mint fill 70%, white round knob, value "85%" right); "TargetESP" +
"Метка цели в бою" + toggle OFF; "ESP" + "Игроки и мобы сквозь стены" + toggle OFF; "Crosshair" +
"Прицел от первого лица" + toggle OFF. Toggle design: pill 36x20px, ON mint with white knob right, OFF
dark grey knob left. Typography: clean Inter-like sans-serif, white #FFFFFF titles, muted blue-grey
#8FA0B5 subtitles. Accent mint #2FE6A7. CRITICAL: render every word exactly as written, crisp readable
large text; no grey placeholder bars, no lorem ipsum, no blurry fake micro-text, no gibberish letters,
no window control buttons, no icons-only sidebar on the left, no hands, no people, no watermark.

### d04-palette
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred AND darkened (dimmed to ~40%
brightness) so a modal panel stands out. Centered NARROW panel: only about 38% of frame width and 68%
of height, very dark navy frosted glass (#0B111C at ~92% opacity), 1px faint white hairline border,
rounded corners 16px, strong soft shadow. Top search row: mint magnifier icon + typed white bold text
"amb" (20px) with a thin vertical text cursor after it, small grey keyboard hint "Esc" pill at far
right. Under search a thin hairline, then a small outlined mint chip with mint text "Визуал". Results
list with LARGE readable text (15-16px): first row highlighted with lighter background (#1A2436 rounded
rect): small square icon tile with cloud/sun glyph + bold white "Ambience" + mint toggle ON at right;
expanded under it two slider rows indented: "Дождь" label + mint-filled track 70% + white round knob +
value "85%" right; "Снег" same "85%". Then plain rows separated by hairlines: "ESP" white + toggle OFF;
"TargetESP" white + toggle OFF; "Trails" white + toggle ON mint. Footer: hairline + tiny muted grey
hints text "↑↓ выбор · Enter включить · Esc закрыть" (11px). Toggle design: pill 36x20px, ON mint with
white knob right, OFF dark grey knob left. Typography: clean Inter-like sans-serif, white #FFFFFF,
muted blue-grey #8FA0B5 secondary. Accent mint #2FE6A7. CRITICAL: render every word exactly as written,
crisp readable text, keep text amount small; no grey placeholder bars, no lorem ipsum, no blurry fake
micro-text, no gibberish letters, no window control buttons, no sidebar, no tabs, no hands, no people,
no watermark.

### d05-rail
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred with shallow depth of field.
Centered panel: dark navy frosted glass (#0D1420 at ~85% opacity), 1px faint white hairline border,
rounded corners 18px, occupying about 74% of frame width and 68% of height. LEFT NARROW ICON RAIL ~64px
wide, slightly darker shade (#0A0F18), separated by vertical hairline: vertical stack of six simple
line icons centered in the rail with generous spacing — sword, running figure, eye ACTIVE (mint icon on
a soft mint rounded-square background), person, sun, gear — inactive icons muted blue-grey; thin
hairline divider near rail bottom; at the very bottom of the rail a small mint circle avatar with white
letter "P". Absolutely no text labels in the rail. RIGHT AREA: header row with bold white title "Визуал"
(20px) on the left and a dark search pill on the right with magnifier icon and grey placeholder "Поиск";
plain straight hairline under the header (NO wave decoration, NO Discord name anywhere in the header).
Content: two columns of module rows with LARGE crisp text, six modules: "Ambience" bold white + grey
subtitle "Погода, снег и время суток" + mint toggle ON (with thin mint accent bar on left edge of the
row); "TargetESP" — "Метка цели в бою" — toggle OFF; "ESP" — "Игроки и мобы сквозь стены" — OFF; "Chams"
— "Модели игроков сквозь стены" — OFF; "Trails" — "Следы за спиной" — OFF; "DamageNumbers" — "Числа
урона над врагами" — OFF. Toggle design: pill 36x20px, ON mint with white knob right, OFF dark grey knob
left, small chevron icon at far right of each row. Typography: clean Inter-like sans-serif, white
#FFFFFF titles, muted blue-grey #8FA0B5 subtitles. Accent mint #2FE6A7. CRITICAL: render every word
exactly as written, crisp readable large text; no grey placeholder bars, no lorem ipsum, no blurry fake
micro-text, no gibberish letters, no window control buttons, no text labels in the left rail, no wave
line under the header, no hands, no people, no watermark.

### d06-inspector
16:9 screenshot-style game UI concept, sharp and clean. Background: a Minecraft landscape screenshot
(bright blue sky, blocky green plains, pixel oak trees) heavily blurred with shallow depth of field.
Centered panel: dark navy frosted glass (#0D1420 at ~85% opacity), 1px faint white hairline border,
rounded corners 18px, occupying about 82% of frame width and 70% of height. MASTER-DETAIL layout. LEFT
LIST column ~34% of panel width: small muted grey uppercase label "Модули · Визуал" (12px) at top; below
a vertical list of module names in LARGE text (16px), one per row with generous spacing: "Ambience"
SELECTED — bold white text on a soft mint-tinted rounded-rectangle background filling the row, small
chevron-right icon at row right edge; then muted rows: "TargetESP", "ESP", "Chams", "Trails",
"DamageNumbers" in soft white/grey. Vertical hairline separates list from detail. RIGHT DETAIL pane:
top row — huge bold white "Ambience" (26px) on the left and a large mint toggle switch ON at the far
right (pill 48x26px, white knob right); under it grey description text "Погода, дождь, снег и время
суток" (13px). Settings rows with LARGE labels (15px white): slider row "Дождь" — track with mint fill
70%, white round knob, value "85%" at right; slider row "Снег" — same, "85%"; slider row "Влажность
земли" — "62%"; dropdown row "Режим неба" — right-aligned dark pill with white text "Закат" and chevron
down; color row "Цвет тумана" — three small round color swatches (mint green, warm orange, sky blue),
the blue one selected with a white ring around it. Rows separated by faint hairlines. Typography: clean
Inter-like sans-serif, white #FFFFFF titles, muted blue-grey #8FA0B5 secondary text. Accent mint
#2FE6A7. CRITICAL: render every word exactly as written, crisp readable large text; no grey placeholder
bars, no lorem ipsum, no blurry fake micro-text, no gibberish letters, no window control buttons, no
cards grid, no sidebar categories, no hands, no people, no watermark.
