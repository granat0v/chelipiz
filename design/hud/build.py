#!/usr/bin/env python3
"""Builds design/hud/index.html: HUD references (forms and layouts only).

Step 1 of the HUD process: zones, composition and element forms on the logical
960x540 screen. No colours, fonts, radii, glass or motion are chosen here.
Run: python3 design/hud/build.py
"""

from __future__ import annotations

import html
from pathlib import Path

HERE = Path(__file__).resolve().parent
OUT = HERE / "index.html"

# --------------------------------------------------------------------------- svg helpers

def esc(s) -> str:
    return html.escape(str(s), quote=True)


def box(x, y, w, h, cls, rx=0):
    r = f' rx="{rx}"' if rx else ""
    return (f'<rect x="{x + 0.5:g}" y="{y + 0.5:g}" width="{w - 1:g}" height="{h - 1:g}"'
            f'{r} class="{cls}"/>')


def srect(x, y, w, h, cls, rx=0):
    r = f' rx="{rx}"' if rx else ""
    return f'<rect x="{x:g}" y="{y:g}" width="{w:g}" height="{h:g}"{r} class="{cls}"/>'


def text(x, baseline, s, cls="s-txt", anchor="start"):
    return f'<text x="{x:g}" y="{baseline:g}" class="{cls}" text-anchor="{anchor}">{esc(s)}</text>'


def ctext(x, cy, s, cls="s-txt", anchor="start"):
    return text(x, cy + 4, s, cls, anchor)


def line(x1, y1, x2, y2, cls="s-hair", extra=""):
    return f'<line x1="{x1:g}" y1="{y1:g}" x2="{x2:g}" y2="{y2:g}" class="{cls}" {extra}/>'


def circ(cx, cy, r, cls):
    return f'<circle cx="{cx:g}" cy="{cy:g}" r="{r:g}" class="{cls}"/>'


def hotbar(x, y, size, gap, n=9, selected=2, cls="s-slot", rx=3):
    out = []
    for i in range(n):
        sx = x + i * (size + gap)
        out.append(box(sx, y, size, size, cls, rx))
        if i == selected:
            out.append(box(sx, y, size, size, "s-on", rx))
    return "".join(out)


def grid_group():
    out = ['<g class="s-grid">']
    for x in range(0, 961, 8):
        cls = "s-gridmajor" if x % 32 == 0 else "s-gridline"
        out.append(line(x, 0, x, 540, cls))
    for y in range(0, 541, 8):
        cls = "s-gridmajor" if y % 32 == 0 else "s-gridline"
        out.append(line(0, y, 960, y, cls))
    out.append('<rect x="16.5" y="16.5" width="927" height="507" class="s-guide" fill="none"/>')
    out.append(line(480, 0, 480, 540, "s-guide", 'stroke-dasharray="3 5"'))
    out.append(line(0, 270, 960, 270, "s-guide", 'stroke-dasharray="3 5"'))
    out.append("</g>")
    return "".join(out)


def dims(*tags):
    return '<g class="s-dims">' + "".join(tags) + "</g>"


def dtag(x, y, s, anchor="start"):
    return f'<text x="{x:g}" y="{y:g}" class="s-dtag" text-anchor="{anchor}">{esc(s)}</text>'


MODULES = [
    ("Sprint", None), ("TargetEsp", "Ring"), ("Chams", "Players"),
    ("Trajectories", None), ("Crosshair", None), ("Tags", None),
    ("Halo", None), ("MotionBlur", "12"), ("Optimazer", None),
]

MODULES_10 = ["Sprint", "TargetEsp", "Chams", "Trajectories", "Crosshair",
              "Tags", "Halo", "MotionBlur", "Optimazer", "Ambience"]

BINDS = [("Zoom", "C"), ("FreeLook", "B"), ("Trajectories", "G"), ("Chams", "H")]


def module_panel(x, y, w=168, rows=MODULES):
    pad = 12
    h = pad * 2 + len(rows) * 18 + (len(rows) - 1) * 2
    out = [box(x, y, w, h, "s-panel", 6)]
    for i, (name, suffix) in enumerate(rows):
        cy = y + pad + i * 20 + 9
        out.append(ctext(x + pad, cy, name, "s-txt"))
        if suffix:
            out.append(ctext(x + w - pad, cy, suffix, "s-meta-sm", "end"))
    return "".join(out)


def watermark(x, y):
    return (box(x, y, 24, 24, "s-slot", 3)
            + ctext(x + 32, y + 5, "ZOMBIE", "s-txtb")
            + ctext(x + 32, y + 19, "244 fps · 18 ms · 21:40", "s-meta"))


def media_mini(x, y):
    return (box(x, y, 168, 40, "s-panel", 6)
            + box(x + 8, y + 6, 28, 28, "s-slot", 3)
            + srect(x + 44, y + 12, 96, 4, "s-bar")
            + srect(x + 44, y + 22, 56, 4, "s-bar2")
            + srect(x + 44, y + 32, 100, 2, "s-track")
            + srect(x + 44, y + 32, 40, 2, "s-fill"))


def target_card(x, y):
    out = [box(x, y, 184, 52, "s-panel", 6)]
    out.append(circ(x + 26, y + 26, 18, "s-slot"))
    out.append(ctext(x + 52, y + 12, "Steve", "s-txtb"))
    out.append(srect(x + 52, y + 24, 100, 4, "s-track"))
    out.append(srect(x + 52, y + 24, 70, 4, "s-fill"))
    out.append(ctext(x + 172, y + 26, "20.0", "s-meta", "end"))
    for i in range(4):
        out.append(box(x + 52 + i * 13, y + 34, 10, 10, "s-slot", 2))
    return "".join(out)


def scoreboard(x, y, w=148, h=128):
    widths = [90, 64, 106, 56, 76, 88]
    out = [box(x, y, w, h, "s-panel", 6)]
    out.append(ctext(x + 10, y + 14, "Анархия (9)", "s-txtb"))
    for i, bw in enumerate(widths):
        out.append(srect(x + 10, y + 32 + i * 14, bw, 5, "s-bar"))
    return "".join(out)


def keybind_rows(x, y, first_keycap=False, right_edge=None):
    """Rows of name + keycap. first_keycap: keycap leads on the left; else keycap is right-aligned."""
    out = []
    for i, (name, key) in enumerate(BINDS):
        cy = y + i * 22
        if first_keycap:
            out.append(box(x, cy - 8, 16, 16, "s-keycap", 3))
            out.append(text(x + 8, cy + 4, key, "s-kc-txt", "middle"))
            out.append(ctext(x + 24, cy, name, "s-txt"))
        else:
            out.append(box(right_edge - 16, cy - 8, 16, 16, "s-keycap", 3))
            out.append(text(right_edge - 8, cy + 4, key, "s-kc-txt", "middle"))
            out.append(ctext(right_edge - 24, cy, name, "s-txt", "end"))
    return "".join(out)


def notif_rows(x, y):
    out = []
    rows = ["Sprint включён", "Chams выключен"]
    for i, s in enumerate(rows):
        cy = y + i * 16
        out.append(circ(x + 3, cy, 3, "s-dot"))
        out.append(ctext(x + 12, cy, s, "s-txt"))
    return "".join(out)


def potion_rows(x, y, rows=3):
    out = []
    for i in range(rows):
        cy = y + i * 18
        out.append(circ(x + 3, cy, 2.5, "s-dot"))
        out.append(srect(x + 10, cy - 2, 34, 4, "s-bar"))
        out.append(ctext(x + 84, cy, "1:20", "s-meta-sm", "end"))
    return "".join(out)


# --------------------------------------------------------------------------- concepts

def concept_island():
    p = []
    p.append(watermark(16, 16))
    p.append(media_mini(16, 56))
    p.append(notif_rows(16, 114))
    p.append(module_panel(776, 16, 168))
    p.append(scoreboard(796, 236, 148, 128))

    # boss bar pill
    p.append(box(400, 398, 160, 8, "s-panel2", 4))
    p.append(srect(424, 400, 112, 4, "s-track"))
    p.append(srect(424, 400, 72, 4, "s-fill"))

    p.append(target_card(388, 338))

    # island
    p.append(box(300, 414, 360, 110, "s-panel", 8))
    p.append(box(312, 426, 84, 44, "s-panel2", 6))
    for i in range(4):
        cx = 316 + i * 20
        p.append(box(cx, 436, 16, 16, "s-slot", 2))
        p.append(srect(cx, 455, 16, 2, "s-bar2"))
    p.append(box(400, 426, 160, 44, "s-panel2", 6))
    p.append(circ(420, 448, 14, "s-slot"))
    p.append(ctext(442, 437, "Steve", "s-txtb"))
    p.append(srect(442, 448, 78, 4, "s-track"))
    p.append(srect(442, 448, 55, 4, "s-fill"))
    p.append(ctext(552, 450, "20.0", "s-meta", "end"))
    p.append(box(564, 426, 84, 44, "s-panel2", 6))
    for i in range(2):
        cy = 442 + i * 16
        p.append(circ(576, cy, 2.5, "s-dot"))
        p.append(srect(584, cy - 2, 32, 4, "s-bar"))
        p.append(ctext(640, cy, "1:20", "s-meta-sm", "end"))
    p.append(srect(356, 474, 248, 4, "s-track"))
    p.append(srect(356, 474, 174, 4, "s-fill"))
    p.append(srect(356, 480, 248, 4, "s-track"))
    p.append(srect(356, 480, 86, 4, "s-fill"))
    p.append(box(328, 488, 24, 24, "s-slot", 3))
    p.append(hotbar(356, 488, 24, 4, 9, 2))

    p.append(keybind_rows(0, 448, first_keycap=False, right_edge=944))
    p.append(ctext(16, 512, "X 128  Y 64  Z −312  ·  4.2 m/s", "s-meta"))

    d = dims(
        dtag(480, 12, "поля экрана 16", "middle"),
        dtag(780, 230, "168 × 202"),
        dtag(392, 334, "184 × 52"),
        dtag(566, 406, "160 × 8"),
        dtag(304, 410, "360 × 110"),
        dtag(452, 522, "24 · шаг 4"),
    )
    return "".join(p), d


def concept_corners():
    p = []
    p.append(watermark(16, 16))
    p.append(notif_rows(16, 68))

    # module rows, right aligned, no panel
    for i, name in enumerate(MODULES_10):
        cy = 25 + i * 20
        p.append(ctext(924, cy, name, "s-txt", "end"))
        p.append(srect(932, cy - 6, 2, 12, "s-bar"))

    # scoreboard, no panel
    p.append(ctext(944, 254, "Анархия (9)", "s-txtb", "end"))
    for i, bw in enumerate([90, 64, 106, 56, 76, 88]):
        p.append(srect(944 - bw, 268 + i * 14, bw, 5, "s-bar"))

    # target mini
    p.append(ctext(420, 456, "Steve", "s-txtb"))
    p.append(ctext(540, 456, "20.0", "s-meta", "end"))
    p.append(srect(420, 466, 120, 3, "s-track"))
    p.append(srect(420, 466, 84, 3, "s-fill"))

    # bars + hotbar (vanilla scale)
    p.append(srect(390, 488, 180, 4, "s-track"))
    p.append(srect(390, 488, 126, 4, "s-fill"))
    p.append(srect(390, 494, 180, 4, "s-track"))
    p.append(srect(390, 494, 62, 4, "s-fill"))
    p.append(box(364, 504, 20, 20, "s-slot", 3))
    p.append(hotbar(390, 504, 20, 0, 9, 2))

    # armor row left of hotbar (ends 8 px before the offhand slot)
    for i in range(4):
        cx = 264 + i * 24
        p.append(box(cx, 496, 20, 20, "s-slot", 3))
        p.append(srect(cx, 520, 20, 2, "s-bar2"))

    p.append(potion_rows(580, 480, 3))
    p.append(keybind_rows(0, 448, first_keycap=False, right_edge=944))
    p.append(ctext(16, 512, "X 128  Y 64  Z −312  ·  4.2 m/s", "s-meta"))

    d = dims(
        dtag(480, 12, "поля экрана 16", "middle"),
        dtag(776, 12, "строка 18 · шаг 2"),
        dtag(420, 446, "120 × 24"),
        dtag(392, 534, "слот 20 · шаг 0"),
    )
    return "".join(p), d


def concept_rail():
    p = []
    p.append(srect(0, 0, 960, 40, "s-panel", 0))
    p.append(line(0, 40.5, 960, 40.5, "s-hair"))
    p.append(box(16, 10, 20, 20, "s-slot", 3))
    p.append(ctext(44, 20, "ZOMBIE", "s-txtb"))
    p.append(line(112, 12, 112, 28, "s-hair"))
    p.append(ctext(124, 20, "X 128  Y 64  Z −312", "s-meta"))
    p.append(ctext(944, 20, "244 fps · 18 ms · 21:40", "s-meta", "end"))

    p.append(module_panel(776, 52, 168))
    p.append(target_card(388, 52))
    p.append(notif_rows(16, 62))
    p.append(keybind_rows(16, 124, first_keycap=True))
    p.append(media_mini(16, 212))

    # armor column bottom-left
    for i in range(4):
        cy = 438 + i * 22
        p.append(box(16, cy, 20, 20, "s-slot", 3))
        p.append(ctext(42, cy + 10, "84%", "s-meta-sm"))

    p.append(scoreboard(796, 330, 148, 128))

    # bars + tiles hotbar
    p.append(srect(356, 462, 248, 4, "s-track"))
    p.append(srect(356, 462, 174, 4, "s-fill"))
    p.append(srect(356, 468, 248, 4, "s-track"))
    p.append(srect(356, 468, 86, 4, "s-fill"))
    p.append(box(316, 488, 24, 24, "s-slot", 3))
    p.append(box(344, 476, 272, 48, "s-panel", 8))
    p.append(hotbar(356, 488, 24, 4, 9, 2))

    p.append(potion_rows(838, 480, 3))

    d = dims(
        dtag(530, 24, "высота рейки 40", "middle"),
        dtag(780, 266, "168 × 202"),
        dtag(392, 48, "184 × 52"),
        dtag(348, 535, "плитки 272 × 48 · слот 24 · шаг 4"),
    )
    return "".join(p), d


def concept_cards():
    p = []
    p.append(box(16, 16, 176, 44, "s-panel", 6))
    p.append(box(24, 26, 24, 24, "s-slot", 3))
    p.append(ctext(56, 32, "ZOMBIE", "s-txtb"))
    p.append(ctext(56, 46, "244 fps · 18 ms · 21:40", "s-meta-sm"))

    for i, s in enumerate(["Sprint включён", "Chams выключен"]):
        yy = 68 + i * 26
        p.append(box(16, yy, 176, 22, "s-panel2", 5))
        p.append(circ(26, yy + 11, 3, "s-dot"))
        p.append(ctext(36, yy + 11, s, "s-txt"))

    p.append(box(16, 124, 128, 92, "s-panel", 6))
    for i, (name, key) in enumerate(BINDS):
        yy = 132 + i * 20
        p.append(box(24, yy, 16, 16, "s-keycap", 3))
        p.append(text(32, yy + 12, key, "s-kc-txt", "middle"))
        p.append(ctext(46, yy + 8, name, "s-txt"))

    p.append(media_mini(16, 224))
    p.append(box(16, 272, 152, 28, "s-panel", 6))
    p.append(ctext(26, 286, "X 128  Y 64  Z −312", "s-meta-sm"))

    p.append(box(16, 480, 100, 44, "s-panel", 6))
    for i in range(4):
        cx = 24 + i * 22
        p.append(box(cx, 486, 18, 18, "s-slot", 3))
        p.append(srect(cx, 507, 18, 2, "s-bar2"))

    # module pills, right aligned
    for i, (name, suffix) in enumerate(MODULES[:8]):
        est = 24 + int(7.2 * len(name))
        w = max(64, (est + 3) // 4 * 4)
        if suffix:
            w += 4 + int(6.4 * len(suffix))
        x = 944 - w
        y = 16 + i * 24
        p.append(box(x, y, w, 20, "s-panel2", 5))
        p.append(ctext(x + 12, y + 10, name, "s-txt"))
        if suffix:
            p.append(ctext(x + w - 10, y + 10, suffix, "s-meta-sm", "end"))

    p.append(scoreboard(820, 228, 124, 120))

    p.append(box(824, 448, 120, 76, "s-panel", 6))
    for i in range(3):
        cy = 468 + i * 20
        p.append(circ(834, cy, 2.5, "s-dot"))
        p.append(srect(842, cy - 2, 36, 4, "s-bar"))
        p.append(ctext(932, cy, "1:20", "s-meta-sm", "end"))

    p.append(target_card(388, 404))

    p.append(box(344, 464, 272, 60, "s-panel", 6))
    p.append(srect(356, 472, 248, 4, "s-track"))
    p.append(srect(356, 472, 174, 4, "s-fill"))
    p.append(srect(356, 478, 248, 4, "s-track"))
    p.append(srect(356, 478, 86, 4, "s-fill"))
    p.append(box(312, 488, 24, 24, "s-slot", 3))
    p.append(hotbar(356, 488, 24, 4, 9, 2))

    d = dims(
        dtag(480, 12, "поля карточек 12 · зазор 8", "middle"),
        dtag(198, 42, "176 × 44"),
        dtag(392, 398, "184 × 52"),
        dtag(348, 535, "карточка хотбара 272 × 60"),
        dtag(944, 214, "плашка 20 · шаг 4", "end"),
    )
    return "".join(p), d


def concept_dock():
    p = []
    p.append(watermark(16, 16))
    p.append(media_mini(16, 56))

    for i, s in enumerate(["Sprint включён", "Chams выключен"]):
        yy = 16 + i * 26
        p.append(box(768, yy, 176, 22, "s-panel2", 5))
        p.append(circ(778, yy + 11, 3, "s-dot"))
        p.append(ctext(788, yy + 11, s, "s-txt"))

    p.append(module_panel(776, 76, 168))
    p.append(scoreboard(796, 300, 148, 128))
    p.append(target_card(388, 416))

    # dock
    p.append(box(16, 476, 928, 48, "s-panel", 8))
    p.append(ctext(32, 500, "X 128  Y 64  Z −312", "s-meta"))
    for i in range(4):
        p.append(box(188 + i * 22, 491, 18, 18, "s-slot", 3))
    p.append(srect(390, 482, 180, 4, "s-track"))
    p.append(srect(390, 482, 126, 4, "s-fill"))
    p.append(srect(390, 488, 180, 4, "s-track"))
    p.append(srect(390, 488, 62, 4, "s-fill"))
    p.append(hotbar(390, 496, 20, 0, 9, 2))
    for i in range(3):
        p.append(box(590 + i * 22, 491, 18, 18, "s-slot", 3))
    p.append(box(788, 492, 16, 16, "s-keycap", 3))
    p.append(text(796, 504, "C", "s-kc-txt", "middle"))
    p.append(ctext(808, 500, "Zoom", "s-txt"))
    p.append(box(856, 492, 16, 16, "s-keycap", 3))
    p.append(text(864, 504, "B", "s-kc-txt", "middle"))
    p.append(ctext(876, 500, "FreeLook", "s-txt"))

    d = dims(
        dtag(32, 536, "док 928 × 48"),
        dtag(592, 472, "8"),
        dtag(392, 410, "184 × 52"),
        dtag(780, 292, "168 × 202"),
        dtag(574, 536, "слот 20 · шаг 0"),
    )
    return "".join(p), d


CONCEPTS = [
    dict(
        id="c-island", title="Остров", idea="Всё важное собрано в один нижний блок — взгляд не бегает по экрану.",
        build=concept_island,
        rows=[
            ("Блок", "360 × 110 по центру, нижнее поле 16. Внутри три зоны: броня 84 × 44 | капсула 160 × 44 | зелья 84 × 44, затем хотбар."),
            ("Вертикаль", "зона 44 → зазор 4 → HP 4 → зазор 2 → XP 4 → зазор 4 → хотбар 24; внутренние поля 12."),
            ("Над блоком", "таргет-карточка 184 × 52; через 8 — полоса босса 160 × 8; ещё через 8 — блок."),
            ("Края", "слева сверху: ватермарка → медиа 168 × 40 → уведомления. Справа: список модулей 168 × 202, скорборд 148 × 128, бинды 16-строчные внизу."),
            ("Риск", "низ кадра плотный: блок занимает 37% ширины; на светлом фоне остров читается только за счёт материала (шаг дизайна)."),
        ],
    ),
    dict(
        id="c-corners", title="Углы", idea="Никаких подложек: только строки, прижатые к краям. Самый чистый кадр.",
        build=concept_corners,
        rows=[
            ("Хотбар", "ванильный масштаб: слот 20 без зазоров, левая рука отдельно через 6; HP/XP 180 × 4."),
            ("Таргет", "мини-форма 120 × 24 над хотбаром; зазор до HP 14."),
            ("Броня и зелья", "броня рядом с хотбаром слева (4 × 20), зелья справа строками по 16."),
            ("Края", "список модулей строками 18 к правому краю; скорборд без подложки; бинды в правом нижнем углу; координаты одной строкой слева снизу."),
            ("Риск", "текст без подложек зависит от фона мира: на снегу и небе нужна тёмная обводка/тень (проверим кадрами на шаге дизайна)."),
        ],
    ),
    dict(
        id="c-rail", title="Рейка", idea="Верхняя полоса 40 объединяет ватермарку, координаты и статы; всё остальное живёт под ней.",
        build=concept_rail,
        rows=[
            ("Рейка", "960 × 40 во всю ширину: знак 20 + имя · разделитель · координаты слева, fps/пинг/время справа."),
            ("Под рейкой", "слева: уведомления, бинды (кейкап → имя), медиа, колонка брони с процентом; справа: список модулей 168 × 202, скорборд, зелья."),
            ("Центр", "таргет-карточка 184 × 52 сразу под рейкой; хотбар-плитки 272 × 48 с левой рукой отдельно; HP/XP 248 × 4 над плитками."),
            ("Особенность", "координаты уехали в рейку — нижний левый угол свободен."),
            ("Риск", "рейка спорит с полосой босса: полосы боссов придётся уводить под рейку или к таргету."),
        ],
    ),
    dict(
        id="c-cards", title="Карточки", idea="Каждый элемент — своя карточка с полями 12; зазор между карточками 8.",
        build=concept_cards,
        rows=[
            ("Сетка карточек", "внешнее поле 16, зазор 8, внутри карточек поля 8–12; радиусы условны."),
            ("Низ", "карточка хотбара 272 × 60 (HP/XP внутри сверху), таргет 184 × 52 над ней через 8, броня 100 × 44 слева."),
            ("Правая колонка", "модули — плашки 20 с шагом 4 (ширина по содержимому), скорборд-карточка 124 × 120, карточка зелий 120 × 76."),
            ("Левая колонка", "ватермарка-карточка 176 × 44, уведомления, бинды, медиа, координаты."),
            ("Риск", "много рамок в кадре: на динамичной игре может читаться как шум; проверить на кадрах боя."),
        ],
    ),
    dict(
        id="c-dock", title="Док", idea="Одна нижняя полоса на всю ширину несёт хотбар, броню, зелья, координаты и бинды.",
        build=concept_dock,
        rows=[
            ("Док", "928 × 48, поля 16 по краям; слева координаты, затем броня 4 × 18, по центру хотбар 20 + HP/XP 180 × 4, справа иконки зелий и бинды."),
            ("Над доком", "таргет-карточка 184 × 52 через 8 над полосой."),
            ("Верх", "слева: ватермарка, медиа; справа: уведомления, список модулей 168 × 202, скорборд 148 × 128."),
            ("Особенность", "верх и середина экрана полностью свободны: мир виден целиком."),
            ("Риск", "полоса перекрывает 48 px мира по всей ширине; на ультрашироких экранах растянется."),
        ],
    ),
]


def svg_stage(body, d, label):
    return (f'<svg viewBox="0 0 960 540" role="img" aria-label="{esc(label)}" '
            f'xmlns="http://www.w3.org/2000/svg">'
            f'<rect x="0" y="0" width="960" height="540" fill="#0f0f10"/>'
            f'{grid_group()}<g>{body}</g>{d}</svg>')


# --------------------------------------------------------------------------- element forms (html, 1:1 logical px)

def e(cls, x, y, w, h, extra="", content=""):
    return f'<div class="{cls}" style="left:{x}px;top:{y}px;width:{w}px;height:{h}px;{extra}">{content}</div>'


def t(cls, x, cy, s, align="left", w=None, size=12):
    top = cy - round(size * 0.5, 1)
    if align == "left":
        return f'<div class="{cls}" style="left:{x}px;top:{top}px">{s}</div>'
    return (f'<div class="{cls}" style="left:{x}px;top:{top}px;width:{w}px;'
            f'text-align:{align}">{s}</div>')


def form_tiles():
    items = []

    # 01 watermark
    a = (e("w-slot", 0, 0, 24, 24)
         + t("wtb", 32, 8, "ZOMBIE")
         + t("wm", 32, 26, "244 fps · 18 ms · 21:40"))
    b = (e("w-panel", 0, 0, 216, 28)
         + e("w-slot", 8, 6, 16, 16)
         + t("wtb", 32, 14, "ZOMBIE")
         + e("w-hair", 92, 8, 1, 12)
         + t("wm", 100, 14, "244 fps · 18 ms"))
    c = e("w-slot", 0, 0, 24, 24)
    items.append(dict(
        n="01", name="Ватермарка", role="знак, имя клиента, fps · пинг · время",
        tiles=[(200, 44, a, "A", "без подложки: знак 24, имя 12 / 600, мета 11 mono; шаг строк 8"),
               (216, 28, b, "B", "одной строкой на плашке: высота 28, знак 16, разделитель 1 × 12"),
               (24, 24, c, "C", "только знак 24; имя и мета — по наведению")],
    ))

    # 02 module list
    rows_a = []
    for i, (name, suf) in enumerate(MODULES):
        y = i * 20
        txt = f'<span class="wt">{esc(name)}</span>'
        if suf:
            txt += f'<span class="wms"> {esc(suf)}</span>'
        rows_a.append(t("wt", 0, y + 9, txt, "right", 172))
        rows_a.append(e("w-bar", 178, y + 3, 2, 12))
    a = "".join(rows_a)
    rows_b = [e("w-panel", 0, 0, 168, 202)]
    for i, (name, suf) in enumerate(MODULES):
        cy = 12 + i * 20 + 9
        rows_b.append(t("wt", 12, cy, esc(name)))
        if suf:
            rows_b.append(t("wms", 12, cy, esc(suf), "right", 144))
    b = "".join(rows_b)
    names_c = MODULES[:6]
    rows_c = []
    for i, (name, _suf) in enumerate(names_c):
        w = max(64, (24 + int(7.2 * len(name)) + 3) // 4 * 4)
        rows_c.append(e("w-panel2", 188 - w, i * 24, w, 20))
        rows_c.append(t("wt", 188 - w + 12, i * 24 + 10, esc(name)))
    c = "".join(rows_c)
    groups = [MODULES[:3], MODULES[3:7], MODULES[7:9]]
    rows_d = [e("w-panel", 0, 0, 168, 218)]
    y = 12
    for gi, group in enumerate(groups):
        for name, suf in group:
            cy = y + 9
            rows_d.append(t("wt", 12, cy, esc(name)))
            if suf:
                rows_d.append(t("wms", 12, cy, esc(suf), "right", 144))
            y += 20
        if gi < len(groups) - 1:
            y += 8
    d = "".join(rows_d)
    items.append(dict(
        n="02", name="Список модулей", role="включённые модули и их режимы",
        tiles=[(190, 178, a, "A", "строки 18, шаг 2, выравнивание по правому краю, метка 2 × 12"),
               (168, 202, b, "B", "панель 168, поля 12, строки 18 / шаг 2, суффикс 10 mono справа"),
               (188, 140, c, "C", "плашка на строку: 20, шаг 4, ширина по содержимому, край справа"),
               (168, 218, d, "D", "группы: внутри 2, между группами 8; панель 168")],
    ))

    # 03 target hud
    a = (e("w-panel", 0, 0, 184, 52)
         + e("w-slot", 8, 8, 36, 36, "border-radius:50%")
         + t("wtb", 52, 14, "Steve")
         + e("w-track", 52, 26, 100, 4) + e("w-fill", 52, 26, 70, 4)
         + t("wm", 136, 26, "20.0", "right", 40)
         + "".join(e("w-slot", 52 + i * 13, 38, 10, 10) for i in range(4)))
    b = (e("w-panel2", 0, 0, 176, 44)
         + e("w-slot", 6, 6, 32, 32, "border-radius:50%;outline:2px solid #d6d6dc;outline-offset:-2px")
         + t("wtb", 46, 14, "Steve")
         + e("w-track", 46, 24, 84, 4) + e("w-fill", 46, 24, 60, 4)
         + t("wm", 128, 26, "20.0", "right", 40))
    c = (t("wtb", 0, 7, "Steve")
         + t("wm", 80, 7, "20.0", "right", 40)
         + e("w-track", 0, 18, 120, 3) + e("w-fill", 0, 18, 84, 3))
    items.append(dict(
        n="03", name="Target HUD", role="цель под прицелом: имя, здоровье, броня",
        tiles=[(184, 52, a, "A", "карточка 184 × 52: аватар 36, полоса 100 × 4, броня 4 × 10, поля 8 / 12"),
               (176, 44, b, "B", "капсула 176 × 44: круг 32 с кольцом, имя и полоса в одну строку"),
               (120, 24, c, "C", "мини 120 × 24: имя + число, полоса 120 × 3")],
    ))

    # 04 hotbar
    slots_a = e("w-slot", 0, 24, 20, 20) + "".join(
        e("w-slot", 26 + i * 20, 24, 20, 20) + (e("w-on", 26 + i * 20, 24, 20, 20) if i == 2 else "")
        for i in range(9))
    a = (e("w-track", 26, 0, 180, 4) + e("w-fill", 26, 0, 126, 4)
         + e("w-track", 26, 6, 180, 4) + e("w-fill", 26, 6, 62, 4) + slots_a)
    slots_b = "".join(
        e("w-slot", 44 + i * 28, 12, 24, 24) + (e("w-on", 44 + i * 28, 12, 24, 24) if i == 2 else "")
        for i in range(9))
    b = e("w-slot", 0, 12, 24, 24) + e("w-panel", 32, 0, 272, 48) + slots_b
    slots_c = "".join(
        e("w-tile", i * 28, 0, 24, 24) + (e("w-on", i * 28, 0, 24, 24) if i == 2 else "")
        for i in range(9))
    c = slots_c
    items.append(dict(
        n="04", name="Хотбар", role="слоты, левая рука, здоровье и опыт",
        tiles=[(206, 44, a, "A", "ванильный масштаб: слот 20, полосы 180 × 4, левая рука отдельно 20"),
               (304, 48, b, "B", "плитки 24, шаг 4; подложка 272 × 48 с полями 12; левая рука своей плиткой"),
               (248, 24, c, "C", "без подложки: слот 24, шаг 4, выделен только выбранный")],
    ))

    # 05 armor
    a = "".join(e("w-slot", i * 22, 0, 18, 18) + e("w-bar2", i * 22, 22, 18, 2) for i in range(4))
    b = "".join(e("w-slot", 0, i * 24, 20, 20) + t("wms", 26, i * 24 + 10, "84%") for i in range(4))
    items.append(dict(
        n="05", name="Броня", role="надетые вещи и их прочность",
        tiles=[(84, 26, a, "A", "ряд 4 × (18 × 18), шаг 4; полоса прочности 18 × 2"),
               (58, 92, b, "B", "колонка: ячейка 20, процент 11 mono, шаг 4")],
    ))

    # 06 potions
    pot = [("Speed", "1:20"), ("Night Vision", "0:44"), ("Strength", "2:15")]
    a = "".join(e("w-dot", 0, i * 18 + 5, 6, 6) + t("wt", 12, i * 18 + 8, n)
                + t("wms", 96, i * 18 + 8, tm, "right", 44) for i, (n, tm) in enumerate(pot))
    b = "".join(e("w-panel2", 0, i * 24, 152, 20) + e("w-dot", 10, i * 24 + 7, 6, 6)
                + t("wt", 22, i * 24 + 10, n) + t("wms", 100, i * 24 + 10, tm, "right", 44)
                for i, (n, tm) in enumerate(pot))
    items.append(dict(
        n="06", name="Зелья и эффекты", role="активные эффекты и оставшееся время",
        tiles=[(140, 52, a, "A", "строки 16, шаг 2: точка 6, имя 12, время 11 mono справа"),
               (152, 68, b, "B", "плашка на эффект: 20, шаг 4, ширина по содержимому")],
    ))

    # 07 keybinds
    a = "".join(e("w-key", 0, i * 20, 16, 16, content=esc(BINDS[i][1])) + t("wt", 24, i * 20 + 8, BINDS[i][0])
                for i in range(4))
    cells = [("C", "Zoom"), ("B", "FreeLook"), ("G", "Trajectories"),
             ("H", "Chams"), ("V", "Sprint"), ("R", "Refill")]
    b = "".join(e("w-key", (i % 3) * 56, (i // 3) * 40, 20, 20, content=esc(k))
                + t("wms", (i % 3) * 56, (i // 3) * 40 + 32, n)
                for i, (k, n) in enumerate(cells))
    items.append(dict(
        n="07", name="Бинды", role="клавиши модулей и их названия",
        tiles=[(136, 76, a, "A", "список: кейкап 16, имя 12, шаг 4"),
               (164, 76, b, "B", "плитка: кейкап 20, подпись 11 под ним, шаг 8")],
    ))

    # 08 coordinates
    a = t("wm", 0, 7, "X 128   Y 64   Z −312   4.2 m/s   244 fps   18 ms")
    b = (e("w-panel", 0, 0, 148, 56)
         + t("wms", 10, 14, "XYZ 128 64 −312")
         + t("wms", 10, 28, "Nether 16 4 −39")
         + t("wms", 10, 42, "4.2 m/s · 244 fps"))
    items.append(dict(
        n="08", name="Координаты и статы", role="позиция, скорость, fps, пинг",
        tiles=[(310, 14, a, "A", "одна строка mono 11, группы через 12"),
               (148, 56, b, "B", "панель 148 × 56, поля 10, три строки 11 mono")],
    ))

    # 09 notifications
    nrows = ["Sprint включён", "Chams выключен"]
    a = "".join(e("w-dot", 0, i * 24 + 4, 8, 8) + t("wt", 16, i * 24 + 8, s) for i, s in enumerate(nrows))
    b = "".join(e("w-panel2", 0, i * 28, 176, 24) + e("w-dot", 12, i * 28 + 8, 8, 8)
                + t("wt", 28, i * 28 + 12, s) for i, s in enumerate(nrows))
    items.append(dict(
        n="09", name="Уведомления", role="включения модулей, сносы тотемов, смерти",
        tiles=[(176, 44, a, "A", "строки без подложки: точка 8, текст 11, шаг 4"),
               (176, 56, b, "B", "плашка 24, шаг 4, ширина 176")],
    ))

    # 10 scoreboard
    sw = [92, 64, 104, 56, 76, 88]
    a = (e("w-panel", 0, 0, 148, 120) + t("wtb", 10, 18, "Анархия (9)")
         + "".join(e("w-bar", 10, 32 + i * 14, w, 5) for i, w in enumerate(sw)))
    b = "".join(e("w-bar", 128 - w, 6 + i * 14, w, 5) for i, w in enumerate(sw))
    items.append(dict(
        n="10", name="Скорборд", role="таблица сервера",
        tiles=[(148, 120, a, "A", "панель 148, поля 10, строки 14"),
               (128, 104, b, "B", "без подложки: строки 14, выравнивание по правому краю")],
    ))

    # 11 media
    a = (e("w-panel", 0, 0, 168, 40)
         + e("w-slot", 8, 6, 28, 28)
         + e("w-bar", 44, 8, 96, 4) + e("w-bar2", 44, 18, 60, 4)
         + e("w-track", 44, 28, 100, 2) + e("w-fill", 44, 28, 40, 2))
    b = (t("wtb", 0, 8, "…and the morning comes", "center", 280, 13)
         + t("wm", 0, 26, "Artist — Track", "center", 280))
    items.append(dict(
        n="11", name="Медиа и лирика", role="мини-плеер и строка текущей строки",
        tiles=[(168, 40, a, "A", "мини-плеер 168 × 40: обложка 28, две строки, полоса 100 × 2"),
               (280, 36, b, "B", "строка лирики по центру: активная 13, следующая 11 dim, шаг 4")],
    ))

    return items


# --------------------------------------------------------------------------- page

CSS = r"""
@font-face { font-family: "Plex Sans"; src: url("../../src/client/resources/assets/zombie/fonts/plex-sans.ttf") format("truetype"); font-weight: 400 600; font-display: swap; }
@font-face { font-family: "Plex Mono"; src: url("../../src/client/resources/assets/zombie/fonts/plex-mono.ttf") format("truetype"); font-weight: 400; font-display: swap; }
:root {
  color-scheme: dark;
  --deep: #0f0f10;
  --page: #141415;
  --card: #19191b;
  --raised: #232325;
  --line: rgba(237, 237, 237, 0.08);
  --line-strong: rgba(237, 237, 237, 0.16);
  --text: #ededed;
  --text-2: #a1a1a6;
  --text-3: #85858b;
  --accent: #F0442E;
  --sans: "Plex Sans", system-ui, -apple-system, "Segoe UI", sans-serif;
  --mono: "Plex Mono", ui-monospace, "SFMono-Regular", Menlo, monospace;
}
* { box-sizing: border-box; }
html { scroll-behavior: smooth; }
body { margin: 0; background: var(--page); color: var(--text); font-family: var(--sans); font-size: 14px; line-height: 1.5; -webkit-font-smoothing: antialiased; }
.shell { width: min(1400px, 100%); margin: 0 auto; padding: 0 32px; }
.mono { font-family: var(--mono); }

header.top { padding: 48px 0 8px; }
.crumb { margin: 0 0 12px; font-family: var(--mono); font-size: 12px; color: var(--text-3); }
.crumb a { color: var(--text-2); text-decoration: none; }
.crumb a:hover { color: var(--text); }
h1 { margin: 0; font-size: 36px; font-weight: 500; letter-spacing: -0.02em; line-height: 1.15; }
.lead { max-width: 760px; margin: 14px 0 0; color: var(--text-2); font-size: 16px; }
.scope { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 0; margin: 28px 0 0; border: 1px solid var(--line); border-radius: 12px; background: var(--card); overflow: hidden; }
.scope > div { padding: 18px 20px; }
.scope > div + div { border-left: 1px solid var(--line); }
.scope h2 { margin: 0 0 8px; font-size: 13px; font-weight: 500; color: var(--text); }
.scope ul { margin: 0; padding: 0 0 0 16px; color: var(--text-2); font-size: 13px; }
.scope li + li { margin-top: 4px; }

.process { margin: 40px 0 0; padding: 0; list-style: none; display: grid; grid-template-columns: repeat(6, minmax(0, 1fr)); gap: 20px; }
.process li { padding-top: 12px; border-top: 1px solid var(--line); }
.process li.current { border-top: 2px solid var(--accent); padding-top: 11px; }
.process .num { font-family: var(--mono); font-size: 12px; color: var(--text-3); }
.process li.current .num { color: var(--accent); }
.process .ttl { margin-top: 4px; font-size: 14px; font-weight: 500; color: var(--text-2); }
.process li.current .ttl { color: var(--text); }
.process .dsc { margin-top: 4px; font-size: 12px; color: var(--text-3); line-height: 1.45; }

section { margin-top: 56px; }
.head { display: flex; align-items: baseline; justify-content: space-between; gap: 16px; flex-wrap: wrap; }
h2.sec { margin: 0; font-size: 21px; font-weight: 500; letter-spacing: -0.01em; }
.hint { font-family: var(--mono); font-size: 12px; color: var(--text-3); }
.sub { margin: 8px 0 0; max-width: 720px; color: var(--text-2); font-size: 13px; }

.bar { display: flex; align-items: center; justify-content: space-between; gap: 16px; flex-wrap: wrap; margin: 20px 0 14px; }
.tabs { display: flex; flex-wrap: wrap; gap: 4px; }
.tab { padding: 8px 14px; border: 1px solid transparent; border-radius: 8px; background: transparent; color: var(--text-2); font: 500 13px/1 var(--sans); cursor: pointer; transition: background .16s, color .16s; }
.tab:hover { color: var(--text); background: var(--card); }
.tab.on { background: var(--raised); color: var(--text); }
.toggles { display: flex; gap: 16px; }
.tg { display: inline-flex; align-items: center; gap: 8px; font-family: var(--mono); font-size: 12px; color: var(--text-2); cursor: pointer; user-select: none; }
.tg input { accent-color: var(--text); width: 14px; height: 14px; margin: 0; }

.pane { display: none; }
.pane.on { display: grid; grid-template-columns: minmax(0, 960px) minmax(260px, 1fr); gap: 24px; align-items: start; }
.stage { border: 1px solid var(--line); border-radius: 12px; overflow: hidden; background: var(--deep); }
.stage svg { display: block; width: 100%; height: auto; }
.notes { padding: 4px 0 0; }
.notes h3 { margin: 0; font-size: 18px; font-weight: 500; }
.notes .idea { margin: 8px 0 16px; color: var(--text-2); font-size: 13px; }
.notes dl { margin: 0; display: grid; gap: 12px; }
.notes dt { font-family: var(--mono); font-size: 11px; color: var(--text-3); }
.notes dd { margin: 2px 0 0; color: var(--text-2); font-size: 13px; }
.legend { display: flex; flex-wrap: wrap; gap: 6px 18px; margin: 16px 0 0; padding: 12px 16px; border: 1px solid var(--line); border-radius: 10px; background: var(--card); font-family: var(--mono); font-size: 11px; color: var(--text-2); }
.legend span { display: inline-flex; align-items: center; gap: 8px; }
.chip { display: inline-block; width: 18px; height: 12px; border-radius: 3px; }
.chip.panel { background: #16161a; border: 1px solid #2f2f37; }
.chip.panel2 { background: #1c1c21; border: 1px solid #33333b; }
.chip.slot { background: #202026; border: 1px solid #33333b; }
.chip.bar { background: #42424c; }
.chip.fill { background: #d6d6dc; }
.chip.on { background: transparent; border: 1.25px solid #ececf1; }
.chip.tag { background: #b9b9c2; width: 10px; height: 10px; border-radius: 1px; }

.element { margin-top: 36px; padding-top: 20px; border-top: 1px solid var(--line); }
.element:first-of-type { border-top: 0; padding-top: 0; }
.ehead { display: flex; align-items: baseline; gap: 12px; }
.ehead .idx { font-family: var(--mono); font-size: 12px; color: var(--text-3); }
.ehead h3 { margin: 0; font-size: 17px; font-weight: 500; }
.ehead .role { color: var(--text-3); font-size: 13px; }
.tiles { display: flex; flex-wrap: wrap; gap: 16px; margin-top: 14px; align-items: stretch; }
.tile { display: flex; flex-direction: column; border: 1px solid var(--line); border-radius: 10px; background: var(--card); overflow: hidden; }
.tile-stage { flex: 1; display: flex; align-items: center; justify-content: center; padding: 24px; background-color: var(--deep); background-image: radial-gradient(rgba(255,255,255,0.07) 1px, transparent 1px); background-size: 8px 8px; }
.tile-cap { display: flex; gap: 10px; padding: 10px 14px 12px; border-top: 1px solid var(--line); font-size: 12px; color: var(--text-2); line-height: 1.45; max-width: 340px; }
.tile-cap .tag { font-family: var(--mono); font-size: 11px; color: var(--text-3); padding-top: 1px; }

.w { position: relative; flex: 0 0 auto; }
.w > div { position: absolute; box-sizing: border-box; }
.w-panel { background: #16161a; border: 1px solid #2f2f37; border-radius: 6px; }
.w-panel2 { background: #1c1c21; border: 1px solid #33333b; border-radius: 5px; }
.w-slot { background: #202026; border: 1px solid #33333b; border-radius: 3px; }
.w-tile { background: #1c1c21; border-radius: 3px; }
.w-track { background: #2a2a31; border-radius: 1px; }
.w-fill { background: #d6d6dc; border-radius: 1px; }
.w-bar { background: #42424c; border-radius: 1px; }
.w-bar2 { background: #2f2f37; border-radius: 1px; }
.w-on { outline: 1.25px solid #ececf1; outline-offset: -1px; border-radius: 3px; }
.w-hair { background: #2b2b33; }
.w-dot { border-radius: 50%; background: #8e8e97; }
.w-key { background: #232329; border: 1px solid #3a3a43; border-radius: 3px; display: flex; align-items: center; justify-content: center; font: 400 10px/1 var(--mono); color: #e2e2e8; }
.wt { font: 400 12px/1 var(--sans); color: #cfcfd5; white-space: nowrap; }
.wtb { font: 600 12px/1 var(--sans); color: #ececf1; white-space: nowrap; }
.wm { font: 400 11px/1 var(--mono); color: #9b9ba3; white-space: nowrap; }
.wms { font: 400 10px/1 var(--mono); color: #8b8b93; white-space: nowrap; }

footer { margin: 72px 0 0; padding: 24px 0 48px; border-top: 1px solid var(--line); color: var(--text-3); font-size: 12px; }
footer code { font-family: var(--mono); color: var(--text-2); }

/* svg wireframe classes */
.s-panel { fill: #16161a; stroke: #2f2f37; stroke-width: 1; }
.s-panel2 { fill: #1c1c21; stroke: #33333b; stroke-width: 1; }
.s-slot { fill: #202026; stroke: #33333b; stroke-width: 1; }
.s-keycap { fill: #232329; stroke: #3a3a43; stroke-width: 1; }
.s-track { fill: #2a2a31; }
.s-fill { fill: #d6d6dc; }
.s-bar { fill: #42424c; }
.s-bar2 { fill: #2f2f37; }
.s-hair { stroke: #2b2b33; stroke-width: 1; fill: none; }
.s-on { fill: none; stroke: #ececf1; stroke-width: 1.25; }
.s-dot { fill: #8e8e97; }
.s-txt { font-family: var(--sans); font-size: 12px; fill: #cfcfd5; }
.s-txtb { font-family: var(--sans); font-size: 12px; font-weight: 600; fill: #ececf1; }
.s-meta { font-family: var(--mono); font-size: 11px; fill: #9b9ba3; }
.s-meta-sm { font-family: var(--mono); font-size: 10px; fill: #8b8b93; }
.s-kc-txt { font-family: var(--mono); font-size: 10px; fill: #e2e2e8; }
.s-gridline { stroke: #ffffff; stroke-opacity: 0.045; stroke-width: 1; }
.s-gridmajor { stroke: #ffffff; stroke-opacity: 0.075; stroke-width: 1; }
.s-guide { stroke: #ffffff; stroke-opacity: 0.14; stroke-width: 1; fill: none; }
.s-dtag { font-family: var(--mono); font-size: 10px; fill: #b9b9c2; paint-order: stroke; stroke: #0f0f10; stroke-width: 3px; stroke-linejoin: round; }
.s-grid { display: none; }
body.show-grid .s-grid { display: inline; }
body.no-dims .s-dims { display: none; }

@media (max-width: 1120px) {
  .pane.on { grid-template-columns: minmax(0, 1fr); }
  .process { grid-template-columns: repeat(3, minmax(0, 1fr)); }
}
@media (max-width: 720px) {
  .shell { padding: 0 20px; }
  .scope { grid-template-columns: minmax(0, 1fr); }
  .scope > div + div { border-left: 0; border-top: 1px solid var(--line); }
  .process { grid-template-columns: repeat(2, minmax(0, 1fr)); }
}
"""

JS = r"""
(() => {
  const tabs = [...document.querySelectorAll("[data-target]")];
  const panes = [...document.querySelectorAll(".pane")];
  function select(id) {
    tabs.forEach(tab => {
      const on = tab.dataset.target === id;
      tab.classList.toggle("on", on);
      tab.setAttribute("aria-pressed", String(on));
    });
    panes.forEach(pane => pane.classList.toggle("on", pane.id === id));
  }
  tabs.forEach(tab => tab.addEventListener("click", () => select(tab.dataset.target)));
  document.addEventListener("keydown", event => {
    if (event.key !== "ArrowLeft" && event.key !== "ArrowRight") return;
    if (event.target instanceof HTMLInputElement) return;
    const i = tabs.findIndex(tab => tab.classList.contains("on"));
    if (i < 0) return;
    const next = tabs[(i + (event.key === "ArrowRight" ? 1 : tabs.length - 1)) % tabs.length];
    select(next.dataset.target);
  });
  const grid = document.getElementById("toggle-grid");
  grid.addEventListener("change", () => document.body.classList.toggle("show-grid", grid.checked));
  const dims = document.getElementById("toggle-dims");
  dims.addEventListener("change", () => document.body.classList.toggle("no-dims", !dims.checked));
})();
"""

PROCESS = [
    ("01", "Формы и раскладки", "Зоны, состав и формы элементов на логическом экране 960 × 540. Без цвета, шрифта и материала.", True),
    ("02", "Выбор", "Отметить композицию (A–E) и формы элементов, которые идут в работу.", False),
    ("03", "Токены", "Шаг 4 px, высоты строк 16 / 18 / 20 / 24, ширины панелей, отступы 8 / 12 / 16, радиусы.", False),
    ("04", "Шрифт", "Проверка Plex Sans / Plex Mono и альтернатив на кадрах, размеры 10 / 11 / 12 / 13.", False),
    ("05", "Дизайн и материал", "Акцент темы, стекло и размытие, тени, состояния, движение.", False),
    ("06", "Реализация", "HUD на Canvas (zombie.client.render), захват кадров и сверка с референсом.", False),
]

SCOPE_FIXED = [
    "Экран 960 × 540 логических единиц, сетка 4 px, поля 16",
    "Композиции A–E: зоны и взаимное положение элементов",
    "Формы элементов: варианты A / B / C / D",
    "Обязательные элементы: список модулей, ватермарка, хотбар",
]
SCOPE_OPEN = [
    "Цвета и акцент: берутся из темы на шаге дизайна",
    "Шрифт и размеры: шаг 04",
    "Радиусы, стекло, размытие, тени: шаг 05",
    "Анимации и состояния: шаг 05",
]


def build() -> str:
    concepts = []
    tabs = []
    for i, c in enumerate(CONCEPTS):
        body, d = c["build"]()
        svg = svg_stage(body, d, f"Раскладка HUD: {c['title']}")
        rows = "".join(f"<dt>{esc(k)}</dt><dd>{esc(v)}</dd>" for k, v in c["rows"])
        on = " on" if i == 0 else ""
        tabs.append(f'<button class="tab{on}" type="button" data-target="{c["id"]}" '
                    f'aria-pressed="{"true" if i == 0 else "false"}">{esc(c["title"])}</button>')
        concepts.append(
            f'<div class="pane{on}" id="{c["id"]}">'
            f'<div><div class="stage">{svg}</div>'
            f'<div class="legend">'
            f'<span><i class="chip panel"></i>панель</span>'
            f'<span><i class="chip panel2"></i>плашка</span>'
            f'<span><i class="chip slot"></i>слот</span>'
            f'<span><i class="chip bar"></i>контент</span>'
            f'<span><i class="chip fill"></i>заполнение</span>'
            f'<span><i class="chip on"></i>выбран</span>'
            f'<span><i class="chip tag"></i>размер</span>'
            f'</div></div>'
            f'<div class="notes"><h3>{esc(c["title"])}</h3><p class="idea">{esc(c["idea"])}</p>'
            f'<dl>{rows}</dl></div></div>'
        )

    process = "".join(
        f'<li class="{"current" if cur else ""}"><div class="num">{num}</div>'
        f'<div class="ttl">{esc(title)}</div><div class="dsc">{esc(desc)}</div></li>'
        for num, title, desc, cur in PROCESS
    )

    fixed = "".join(f"<li>{esc(s)}</li>" for s in SCOPE_FIXED)
    open_ = "".join(f"<li>{esc(s)}</li>" for s in SCOPE_OPEN)

    forms = []
    for el in form_tiles():
        tiles = ""
        for w, h, inner, tag, cap in el["tiles"]:
            tiles += (f'<figure class="tile" style="margin:0">'
                      f'<div class="tile-stage"><div class="w" style="width:{w}px;height:{h}px">{inner}</div></div>'
                      f'<figcaption class="tile-cap"><span class="tag">{esc(tag)}</span>'
                      f'<span>{esc(cap)}</span></figcaption></figure>')
        forms.append(
            f'<article class="element">'
            f'<div class="ehead"><span class="idx">{el["n"]}</span><h3>{esc(el["name"])}</h3>'
            f'<span class="role">{esc(el["role"])}</span></div>'
            f'<div class="tiles">{tiles}</div></article>'
        )

    return f"""<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Zombie Client — HUD: формы и раскладки</title>
<style>{CSS}</style>
</head>
<body>
<div class="shell">
  <header class="top">
    <p class="crumb">Zombie Client · HUD · <a href="../clickgui/index.html">ClickGUI</a> · шаг 01</p>
    <h1>Формы и раскладки HUD</h1>
    <p class="lead">Референсы нового HUD: только геометрия, зоны и состав элементов на логическом экране 960 × 540. Цвет, шрифт, радиусы, стекло и анимации здесь намеренно не выбраны — это следующие шаги процесса.</p>
    <div class="scope">
      <div><h2>Фиксируем на этом шаге</h2><ul>{fixed}</ul></div>
      <div><h2>Не выбираем сейчас</h2><ul>{open_}</ul></div>
    </div>
    <ol class="process">{process}</ol>
  </header>

  <section id="layouts">
    <div class="head"><h2 class="sec">Композиции экрана</h2><span class="hint">960 × 540 · поля 16 · переключение ← →</span></div>
    <p class="sub">Пять раскладок одного и того же набора элементов. Контент внутри элементов один и тот же, поэтому сравниваются только положение и плотность.</p>
    <div class="bar">
      <div class="tabs" role="group" aria-label="Композиции">{''.join(tabs)}</div>
      <div class="toggles">
        <label class="tg"><input type="checkbox" id="toggle-grid">сетка 8 / 32</label>
        <label class="tg"><input type="checkbox" id="toggle-dims" checked>размеры</label>
      </div>
    </div>
  </section>
  {''.join(concepts)}

  <section id="forms">
    <div class="head"><h2 class="sec">Формы элементов</h2><span class="hint">масштаб 1 : 1 в логических px</span></div>
    <p class="sub">Варианты формы каждого элемента. Один и тот же элемент в разных композициях может брать любую из этих форм — выбор отмечаем на шаге 02.</p>
    {''.join(forms)}
  </section>

  <footer>
    <p>Zombie Client · HUD · референсы форм и раскладок<br>
    Страница собирается скриптом <code>python3 design/hud/build.py</code>. Правки — в <code>design/hud/build.py</code>, затем пересборка.</p>
  </footer>
</div>
<script>{JS}</script>
</body>
</html>
"""


if __name__ == "__main__":
    html_out = build()
    OUT.write_text(html_out, encoding="utf-8")
    print(f"Wrote {OUT.relative_to(HERE.parents[1])} ({len(html_out)} bytes)")
