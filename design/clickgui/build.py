#!/usr/bin/env python3
"""Builds design/clickgui/index.html: ClickGUI references (forms and layouts only).

Step 01 of the ClickGUI process: ten window compositions on the logical 960x540
screen plus the form variants of their elements. No colours, fonts, radii,
glass or motion are chosen here.
Run: python3 design/clickgui/build.py
"""

from __future__ import annotations

import html
from pathlib import Path

HERE = Path(__file__).resolve().parent
OUT = HERE / "index.html"


def esc(s) -> str:
    return html.escape(str(s), quote=True)


# --------------------------------------------------------------------------- svg helpers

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


def icon(cx, cy, size=16, cls="s-icon"):
    """Icon placeholder: a quiet square of the icon slot size, centred on cx, cy."""
    h = size / 2
    return srect(cx - h, cy - h, size, size, cls, 2)


def switch(x, y, on=False, w=28, h=14, knob=10):
    out = [srect(x, y, w, h, "s-swon" if on else "s-swoff", h / 2)]
    kx = x + (w - knob - 2) if on else x + 2
    out.append(circ(kx + knob / 2, y + h / 2, knob / 2, "s-knob-on" if on else "s-knob-off"))
    return "".join(out)


def switch_r(right, y, on=False):
    return switch(right - 28, y, on)


def keycap(x, y, label, w=24, h=18):
    return box(x, y, w, h, "s-keycap", 3) + text(x + w / 2, y + h / 2 + 3.6, label, "s-kc-txt", "middle")


def search_field(x, y, w, placeholder="Поиск", key=None):
    h = 28
    out = [box(x, y, w, h, "s-well", 5), icon(x + 16, y + h / 2, 12), ctext(x + 30, y + h / 2, placeholder, "s-meta")]
    if key:
        out.append(keycap(x + w - 10 - 40, y + 5, key, 40, 18))
    return "".join(out)


def chip(x, y, label, active=False, h=24, pad=12):
    w = pad * 2 + len(label) * 6.6
    w = round(w / 4) * 4
    return box(x, y, w, h, "s-chip-on" if active else "s-chip", 5) + ctext(x + pad, y + h / 2, label,
                                                                          "s-txtb" if active else "s-txt-dim"), w


def chips(x, y, labels, active=0, gap=8, h=24):
    out, pen = [], x
    for i, label in enumerate(labels):
        svg, w = chip(pen, y, label, i == active, h)
        out.append(svg)
        pen += w + gap
    return "".join(out)


def tabs_underline(x, y, labels, active=0, w=64, gap=8):
    out, pen = [], x
    for i, label in enumerate(labels):
        out.append(ctext(pen + w / 2, y + 18, label, "s-txtb" if i == active else "s-txt-dim", "middle"))
        if i == active:
            out.append(srect(pen, y + 34, w, 2, "s-fill", 1))
        pen += w + gap
    return "".join(out)


def card(x, y, w, h, name, desc, bind=None, on=False, bar=False):
    """Module card: name, description, bind keycap, switch. Wireframe form, no finished styling."""
    out = [box(x, y, w, h, "s-card", 6)]
    if bar and on:
        out.append(srect(x + 0.5, y + 12, 2, h - 24, "s-fill"))
    pad = 12
    out.append(ctext(x + pad, y + 18, name, "s-txtb"))
    if desc:
        out.append(ctext(x + pad, y + 36, desc, "s-meta-sm"))
    if bind:
        out.append(keycap(x + pad, y + h - 28, bind, 24, 18))
    out.append(switch(x + w - pad - 28, y + h - 24, on))
    return "".join(out)


def card_tall(x, y, w, h, name, desc, bind, on, rows=("Range", "Fill")):
    out = [box(x, y, w, h, "s-card", 6)]
    pad = 16
    out.append(ctext(x + pad, y + 22, name, "s-txtb"))
    out.append(ctext(x + pad, y + 42, desc, "s-meta"))
    out.append(line(x + pad, y + 56, x + w - pad, y + 56, "s-hair"))
    ry = y + 68
    for i, label in enumerate(rows):
        out.append(ctext(x + pad, ry + i * 24, label, "s-meta"))
        out.append(srect(x + pad + 56, ry + i * 24 - 1.5, w - pad * 2 - 56, 3, "s-track", 1.5))
        out.append(srect(x + pad + 56, ry + i * 24 - 1.5, (w - pad * 2 - 56) * (0.62 - i * 0.25), 3, "s-fill", 1.5))
    out.append(keycap(x + pad, y + h - 30, bind, 24, 18))
    out.append(switch(x + w - pad - 28, y + h - 28, on))
    return "".join(out)


def row_setting(x, y, w, kind, label, value="", on=False, fill=0.5):
    """One settings row: label on the left, control on the right. Rows are 44 tall."""
    cy = y + 22
    out = [ctext(x, cy, label, "s-txt")]
    right = x + w
    if kind == "slider":
        tw = 180
        tx = right - tw
        out.append(ctext(tx - 10, cy, value, "s-meta", "end"))
        out.append(srect(tx, cy - 1.5, tw, 3, "s-track", 1.5))
        out.append(srect(tx, cy - 1.5, tw * fill, 3, "s-fill", 1.5))
        out.append(circ(tx + tw * fill, cy, 4, "s-knob"))
    elif kind == "switch":
        out.append(switch_r(right, cy - 7, on))
    elif kind == "mode":
        out.append(ctext(right - 16, cy, value, "s-txt-dim", "end"))
        out.append(icon(right - 8, cy, 8, "s-icon"))
    elif kind == "chips":
        widths = [round((20 + len(lab) * 6.6) / 4) * 4 for lab in value]
        total = sum(widths) + 6 * (len(value) - 1)
        if len(label) * 6.6 + 16 + total <= w:
            pen = right
            for lab, wch in zip(reversed(value), reversed(widths)):
                pen -= wch
                out.append(box(pen, cy - 10, wch, 20, "s-chip", 4))
                out.append(ctext(pen + 10, cy, lab, "s-txt-dim"))
                pen -= 6
        else:
            # narrow panel: label on its own line, chips below it
            out = [ctext(x, y + 14, label, "s-meta")]
            pen = x
            for lab, wch in zip(value, widths):
                out.append(box(pen, y + 22, wch, 20, "s-chip", 4))
                out.append(ctext(pen + 10, y + 32, lab, "s-txt-dim"))
                pen += wch + 6
    elif kind == "bind":
        out.append(keycap(right - 40, cy - 9, value, 40, 18))
    return "".join(out)


def module_row(x, y, w, name, bind, on=False, h=36, desc=None):
    out = []
    if on:
        out.append(srect(x, y + (h - 16) / 2, 2, 16, "s-fill"))
    out.append(ctext(x + 12, y + h / 2, name, "s-txtb" if on else "s-txt"))
    if desc:
        out.append(ctext(x + 92, y + h / 2, desc, "s-meta-sm"))
    if bind:
        out.append(keycap(x + w - 60, y + (h - 18) / 2, bind, 24, 18))
    out.append(switch_r(x + w - 12, y + (h - 14) / 2, on))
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


def chips_inline(label, value, w):
    widths = [round((20 + len(lab) * 6.6) / 4) * 4 for lab in value]
    total = sum(widths) + 6 * (len(value) - 1)
    return len(label) * 6.6 + 16 + total <= w, widths


def settings_block(x, y, w, rows, divider=True):
    """Lays setting rows top-down. Inline rows are 44 tall, stacked chip rows 68. Returns (svg, bottom)."""
    out = []
    pen = y
    for i, r in enumerate(rows):
        kind = r[0]
        if kind == "slider":
            out.append(row_setting(x, pen, w, "slider", r[1], r[2], r[3], r[4]))
            h = 44
        elif kind == "switch":
            out.append(row_setting(x, pen, w, "switch", r[1], "", r[3]))
            h = 44
        elif kind == "mode":
            out.append(row_setting(x, pen, w, "mode", r[1], r[2]))
            h = 44
        else:
            inline, _ = chips_inline(r[1], r[2], w)
            out.append(row_setting(x, pen, w, "chips", r[1], r[2]))
            h = 44 if inline else 68
        if divider and i < len(rows) - 1:
            out.append(srect(x, pen + h, w, 1, "s-hair"))
        pen += h
    return "".join(out), pen


PAGES = [("Модули", 0), ("Конфиги", 1), ("Темы", 2), ("Аккаунты", 3), ("Настройки", 4)]
CATS = [("Визуал", 23), ("Игрок", 11), ("Клиент", 2), ("Движение", 1), ("Бой", 1)]
MODS_V = [
    ("ESP", "Игроки, мобы и предметы сквозь стены", "B", True),
    ("TargetEsp", "Подсветка цели боя", "H", True),
    ("Chams", "Своя модель игрока сквозь стены", "H", False),
    ("HandChams", "Эффект на руке и предмете", None, False),
    ("Crosshair", "Векторный прицел с дугой удара", None, True),
    ("DamageNumbers", "Урон и здоровье над хотбаром", None, False),
    ("KillEffect", "Молния или сакура там, где пал враг", None, False),
    ("TotemPopChams", "Копия игрока при сносе тотема", None, False),
    ("Trajectories", "Куда прилетит стрела или жемчуг", "G", False),
    ("BlockEsp", "Подсветка блоков", None, False),
    ("HoleEsp", "Безопасные дыры", None, False),
    ("TnTTimer", "Таймер взрыва ТНТ", None, False),
    ("FullBright", "Яркость без ночного зрения", None, False),
    ("MotionBlur", "Смаз движения", None, True),
    ("AspectRatio", "Соотношение сторон кадра", None, False),
    ("BetterMinecraft", "Улучшения ванильной игры", None, False),
    ("Zoom", "Приближение", "C", False),
    ("FreeLook", "Свободный обзор", None, False),
]


# --------------------------------------------------------------------------- concepts

def c_sidebar():
    p = []
    # sidebar
    p.append(box(16, 16, 200, 508, "s-panel", 6))
    p.append(box(32, 32, 24, 24, "s-slot", 4))
    p.append(ctext(64, 44, "ZOMBIE", "s-txtb"))
    for i, (name, _) in enumerate(PAGES):
        yy = 76 + i * 36
        if i == 0:
            p.append(box(24, yy, 184, 32, "s-panel2", 5))
            p.append(srect(24, yy + 8, 2, 16, "s-fill"))
        p.append(icon(48, yy + 16, 16))
        p.append(ctext(68, yy + 16, name, "s-txtb" if i == 0 else "s-txt"))
    p.append(srect(32, 264, 168, 1, "s-hair"))
    p.append(ctext(32, 282, "Категории", "s-meta-sm"))
    for i, (name, count) in enumerate(CATS):
        yy = 296 + i * 30
        p.append(ctext(48, yy + 14, name, "s-txt"))
        p.append(ctext(200, yy + 14, str(count), "s-meta-sm", "end"))
        p.append(srect(32, yy + 6, 2, 16, "s-bar2"))
    p.append(srect(32, 456, 168, 1, "s-hair"))
    p.append(box(32, 480, 24, 24, "s-slot", 4))
    p.append(ctext(64, 488, "Steve", "s-txtb"))
    p.append(ctext(64, 502, "Офлайн", "s-meta-sm"))

    # main
    p.append(ctext(232, 32, "Модули", "s-title"))
    p.append(ctext(232, 52, "Визуал · 23 модуля", "s-meta"))
    p.append(search_field(704, 20, 240, "Поиск модулей", "Ctrl F"))
    p.append(chips(232, 62, ["Все", "Включённые", "С биндом"], 0))
    x0, y0, w, h, gx, gy = 232, 100, 224, 92, 16, 12
    for i, (name, desc, bind, on) in enumerate(MODS_V[:12]):
        cx = x0 + (i % 3) * (w + gx)
        cy = y0 + (i // 3) * (h + gy)
        p.append(card(cx, cy, w, h, name, desc, bind, on, bar=True))
    p.append(srect(936, 100, 4, 120, "s-track", 2))

    d = dims(
        dtag(480, 12, "поля окна 16", "middle"),
        dtag(24, 72, "сайдбар 200 × 508"),
        dtag(232, 96, "сетка 3 × 224 · зазор 16 / 12"),
        dtag(880, 212, "карточка 224 × 92"),
        dtag(244, 98, "▲"),
    )
    return "".join(p), d


def c_topbar():
    p = []
    p.append(box(0, 0, 960, 56, "s-panel", 0))
    p.append(box(16, 18, 20, 20, "s-slot", 4))
    p.append(ctext(44, 28, "ZOMBIE", "s-txtb"))
    p.append(line(112, 18, 112, 38, "s-hair"))
    p.append(tabs_underline(124, 12, ["Бой", "Движение", "Визуал", "Игрок", "Клиент"], 2, 72, 4))
    p.append(search_field(600, 14, 200, "Поиск", "Ctrl F"))
    p.append(icon(930, 28, 20))

    p.append(ctext(16, 82, "Визуал", "s-title"))
    p.append(ctext(96, 82, "23 модуля", "s-meta"))
    svg, w = chip(896 - 60, 70, "Сорт ▾", False)
    p.append(svg)

    x0, y0, w, h, gx, gy = 16, 104, 220, 92, 16, 12
    for i, (name, desc, bind, on) in enumerate(MODS_V[:16]):
        cx = x0 + (i % 4) * (w + gx)
        cy = y0 + (i // 4) * (h + gy)
        p.append(card(cx, cy, w, h, name, desc, bind, on, bar=True))
    p.append(srect(936, 104, 4, 124, "s-track", 2))

    d = dims(
        dtag(480, 12, "рельса 56 во всю ширину", "middle"),
        dtag(126, 8, "вкладка 72 · зазор 4 · подчёркивание 2"),
        dtag(16, 100, "сетка 4 × 220 · зазор 16 / 12"),
        dtag(880, 232, "карточка 220 × 92"),
    )
    return "".join(p), d


def c_list():
    p = []
    # left list panel
    p.append(box(16, 16, 288, 508, "s-panel", 6))
    p.append(ctext(32, 36, "Модули", "s-title-sm"))
    p.append(search_field(32, 56, 256, "Поиск", "Ctrl F"))
    for i, (name, count) in enumerate(CATS):
        yy = 100 + i * 30
        if i == 0:
            p.append(box(24, yy, 272, 28, "s-panel2", 5))
        p.append(ctext(40, yy + 14, name, "s-txtb" if i == 0 else "s-txt"))
        p.append(ctext(288, yy + 14, str(count), "s-meta-sm", "end"))
    p.append(srect(32, 256, 256, 1, "s-hair"))
    p.append(ctext(32, 274, "Визуал", "s-meta-sm"))
    for i, (name, _desc, bind, on) in enumerate(MODS_V[:7]):
        yy = 286 + i * 32
        p.append(module_row(24, yy, 272, name, bind, on, 30))

    # right detail panel
    p.append(box(320, 16, 624, 508, "s-panel", 6))
    p.append(box(336, 28, 24, 24, "s-slot", 4))
    p.append(ctext(368, 36, "ESP", "s-txtb"))
    p.append(ctext(368, 52, "Игроки, мобы и предметы сквозь стены: рамка или своя модель", "s-meta-sm"))
    p.append(switch_r(928, 34, True))
    p.append(srect(336, 72, 592, 1, "s-hair"))
    rows = [
        ("chips", "Типы", ["Box", "Model"]),
        ("chips", "Цели", ["Players", "Mobs", "Animals", "Items"]),
        ("slider", "Дальность", "64 бл", False, 0.24),
        ("slider", "Заливка", "15%", False, 0.25),
        ("slider", "Толщина линии", "2.5 px", False, 0.3),
        ("mode", "Стиль рамки", "Plain", False, 0),
        ("slider", "Свечение", "50%", False, 0.5),
        ("switch", "Цвет при ударе", "", True, 0),
    ]
    block, bottom = settings_block(336, 88, 592, rows)
    p.append(block)
    p.append(box(336, 472, 96, 28, "s-panel2", 5))
    p.append(ctext(384, 486, "Сбросить", "s-txt-dim", "middle"))
    p.append(box(440, 472, 96, 28, "s-panel2", 5))
    p.append(ctext(488, 486, "Бинд: B", "s-txt-dim", "middle"))
    p.append(box(832, 472, 96, 28, "s-chip", 5))
    p.append(ctext(880, 486, "Скрыть", "s-txt-dim", "middle"))

    d = dims(
        dtag(480, 12, "поля окна 16", "middle"),
        dtag(24, 96, "панель списка 288 × 508"),
        dtag(336, 84, "строка настройки 44 · чипы в узком месте переносятся (68)"),
        dtag(524, 466, "кнопки 96 × 28 · зазор 8"),
        dtag(24, 280, "строка модуля 30"),
    )
    return "".join(p), d


def c_palette():
    p = []
    p.append(srect(0, 0, 960, 540, "s-dim"))
    p.append(box(200, 60, 560, 460, "s-panel", 8))
    p.append(icon(222, 88, 16))
    p.append(ctext(244, 88, "Найти модуль, настройку, описание", "s-txt-dim"))
    p.append(keycap(700, 78, "Esc", 40, 20))
    p.append(srect(200, 116, 560, 1, "s-hair"))
    p.append(chips(216, 128, ["Все", "Визуал", "Игрок", "Клиент", "Движение", "Бой"], 1))
    p.append(ctext(744, 140, "18 из 47", "s-meta-sm", "end"))
    res = MODS_V[:8]
    for i, (name, desc, bind, on) in enumerate(res):
        yy = 160 + i * 40
        if i == 0:
            p.append(box(208, yy, 544, 36, "s-panel2", 5))
            p.append(srect(208, yy + 10, 2, 16, "s-fill"))
        p.append(icon(232, yy + 18, 16))
        p.append(ctext(256, yy + 12, name, "s-txtb"))
        p.append(ctext(256, yy + 27, desc, "s-meta-sm"))
        if bind:
            p.append(keycap(716, yy + 9, bind, 24, 18))
        p.append(ctext(748 - 24, yy + 18, "Визуал", "s-meta-sm", "end"))
    p.append(srect(200, 480, 560, 1, "s-hair"))
    p.append(keycap(216, 492, "ЛКМ", 36, 18))
    p.append(ctext(258, 501, "вкл", "s-meta-sm"))
    p.append(keycap(292, 492, "ПКМ", 36, 18))
    p.append(ctext(334, 501, "настройки", "s-meta-sm"))
    p.append(keycap(404, 492, "СКМ", 36, 18))
    p.append(ctext(446, 501, "бинд", "s-meta-sm"))
    p.append(ctext(744, 501, "↑↓ выбрать · Enter", "s-meta-sm", "end"))

    d = dims(
        dtag(208, 52, "палитра 560 × 460 по центру"),
        dtag(586, 368, "строка результата 40"),
        dtag(484, 234, "поиск 56 · фильтры 40"),
        dtag(700, 76, "Esc 40 × 20"),
        dtag(208, 256, "подсветка выбранного 36"),
    )
    return "".join(p), d


def c_three_col():
    p = []
    # icon rail
    p.append(box(16, 16, 64, 508, "s-panel", 6))
    for i in range(5):
        yy = 40 + i * 48
        if i == 0:
            p.append(box(30, yy - 10, 36, 36, "s-panel2", 6))
            p.append(srect(30, yy + 6, 2, 16, "s-fill"))
        p.append(icon(48, yy + 8, 20))
    p.append(srect(36, 448, 24, 1, "s-hair"))
    p.append(icon(48, 468, 20))
    p.append(box(36, 488, 24, 24, "s-slot", 4))

    # cards 2 columns
    x0, y0, w, h, gx, gy = 96, 16, 248, 92, 16, 12
    for i, (name, desc, bind, on) in enumerate(MODS_V[:10]):
        cx = x0 + (i % 2) * (w + gx)
        cy = y0 + (i // 2) * (h + gy)
        p.append(card(cx, cy, w, h, name, desc, bind, on, bar=True))
    p.append(srect(600, 16, 4, 124, "s-track", 2))

    # inspector
    p.append(box(624, 16, 320, 508, "s-panel", 6))
    p.append(box(640, 28, 24, 24, "s-slot", 4))
    p.append(ctext(672, 36, "ESP", "s-txtb"))
    p.append(switch_r(928, 34, True))
    p.append(ctext(640, 68, "Игроки, мобы и предметы сквозь стены:", "s-meta-sm"))
    p.append(ctext(640, 84, "рамка или своя модель", "s-meta-sm"))
    p.append(srect(640, 100, 288, 1, "s-hair"))
    rows = [
        ("chips", "Типы", ["Box", "Model"]),
        ("chips", "Цели", ["Players", "Mobs", "Animals", "Items"]),
        ("slider", "Дальность", "64", False, 0.24),
        ("slider", "Заливка", "15%", False, 0.25),
        ("mode", "Стиль", "Plain", False, 0),
        ("slider", "Свечение", "50%", False, 0.5),
        ("switch", "Цвет при ударе", "", True, 0),
    ]
    block, bottom = settings_block(640, 112, 288, rows)
    p.append(block)
    p.append(box(640, 480, 136, 28, "s-panel2", 5))
    p.append(ctext(708, 494, "Сбросить", "s-txt-dim", "middle"))
    p.append(box(784, 480, 144, 28, "s-panel2", 5))
    p.append(ctext(856, 494, "Бинд: B", "s-txt-dim", "middle"))

    d = dims(
        dtag(48, 12, "рейл 64", "middle"),
        dtag(96, 12, "сетка 2 × 248 · зазор 16 / 12"),
        dtag(624, 12, "инспектор 320 × 508"),
        dtag(640, 480 - 12, "кнопки 136 / 144 × 28"),
        dtag(352, 372, "карточка 248 × 92"),
    )
    return "".join(p), d


def c_shelf():
    p = []
    p.append(box(16, 16, 72, 508, "s-panel", 6))
    for i in range(5):
        yy = 40 + i * 48
        if i == 0:
            p.append(box(34, yy - 10, 36, 36, "s-panel2", 6))
            p.append(srect(34, yy + 6, 2, 16, "s-fill"))
        p.append(icon(52, yy + 8, 20))
    p.append(srect(40, 448, 24, 1, "s-hair"))
    p.append(icon(52, 468, 20))
    p.append(box(40, 488, 24, 24, "s-slot", 4))

    p.append(ctext(104, 32, "Визуал", "s-title"))
    p.append(ctext(104, 52, "23 модуля · 6 включено", "s-meta"))
    p.append(search_field(704, 20, 240, "Поиск", "Ctrl F"))

    sections = [("Визуал · 23", 0), ("Эффекты мира", 3), ("Камера и экран", 6)]
    for si, (label, start) in enumerate(sections):
        sy = 84 + si * 140
        p.append(ctext(104, sy, label, "s-meta"))
        p.append(srect(104, sy + 8, 840, 1, "s-hair"))
        for ci in range(3):
            mod = MODS_V[start + ci]
            p.append(card(104 + ci * (272 + 12), sy + 20, 272, 88, mod[0], mod[1], mod[2], mod[3], bar=True))

    d = dims(
        dtag(52, 12, "рейл 72", "middle"),
        dtag(104, 78, "секция: подпись 20 → линия 8 → карточки 88 → зазор 24"),
        dtag(104, 504 - 12, "карточка 272 × 88 · зазор 12"),
        dtag(704, 12, "поиск 240 × 32"),
    )
    return "".join(p), d


def c_dock():
    p = []
    p.append(ctext(16, 32, "Модули", "s-title"))
    p.append(ctext(16, 52, "Все категории · 38 модулей", "s-meta"))
    p.append(search_field(704, 20, 240, "Поиск", "Ctrl F"))
    p.append(chips(16, 62, ["Все", "Включённые", "С биндом"], 0))

    x0, y0, w, h, gx, gy = 16, 100, 296, 148, 20, 16
    for i, (name, desc, bind, on) in enumerate(MODS_V[:6]):
        cx = x0 + (i % 3) * (w + gx)
        cy = y0 + (i // 3) * (h + gy)
        p.append(card_tall(cx, cy, w, h, name, desc, bind or "—", on))

    p.append(box(16, 468, 928, 56, "s-panel", 6))
    for i, (name, _) in enumerate(PAGES):
        bx = 32 + i * 92
        if i == 0:
            p.append(box(bx - 8, 480, 88, 32, "s-panel2", 5))
            p.append(srect(bx - 8, 488, 2, 16, "s-fill"))
        p.append(icon(bx + 8, 496, 16))
        p.append(ctext(bx + 22, 496, name, "s-txtb" if i == 0 else "s-txt-dim"))
    p.append(srect(736, 480, 1, 32, "s-hair"))
    p.append(icon(776, 496, 20))
    p.append(box(824, 484, 24, 24, "s-slot", 4))
    p.append(ctext(856, 492, "Steve", "s-txt"))
    p.append(ctext(856, 506, "Офлайн", "s-meta-sm"))

    d = dims(
        dtag(16, 96, "сетка 3 × 296 · зазор 20 / 16"),
        dtag(480, 76, "карточка 296 × 148"),
        dtag(480, 462, "док 928 × 56"),
        dtag(36, 478, "кнопка 88 × 32 · зазор 4"),
        dtag(780, 478, "аккаунт справа"),
    )
    return "".join(p), d


def c_two_col():
    p = []
    p.append(box(16, 16, 180, 508, "s-panel", 6))
    p.append(ctext(32, 36, "Разделы", "s-meta-sm"))
    for i, (name, count) in enumerate(CATS):
        yy = 48 + i * 32
        if i == 0:
            p.append(box(24, yy, 164, 28, "s-panel2", 5))
            p.append(srect(24, yy + 6, 2, 16, "s-fill"))
        p.append(ctext(40, yy + 14, name, "s-txtb" if i == 0 else "s-txt"))
        p.append(ctext(180, yy + 14, str(count), "s-meta-sm", "end"))
    p.append(srect(32, 216, 148, 1, "s-hair"))
    for i, (name, _) in enumerate(PAGES[1:]):
        yy = 228 + i * 32
        p.append(icon(40, yy + 14, 14))
        p.append(ctext(56, yy + 14, name, "s-txt"))
    p.append(srect(32, 496, 148, 1, "s-hair"))
    p.append(ctext(32, 512, "v1.0 · 38 модулей", "s-meta-sm"))

    p.append(search_field(212, 16, 360, "Поиск модулей", "Ctrl F"))
    p.append(chips(716, 20, ["Все", "Вкл", "Бинд"], 0, 8, 24))
    x, y, w, h, gap = 212, 64, 358, 72, 8
    for i, (name, desc, bind, on) in enumerate(MODS_V[:5]):
        yy = y + i * (h + gap)
        p.append(box(x, yy, w, h, "s-card", 6))
        if on:
            p.append(srect(x + 0.5, yy + 12, 2, h - 24, "s-fill"))
        p.append(ctext(x + 16, yy + 24, name, "s-txtb"))
        p.append(ctext(x + 16, yy + 46, desc, "s-meta-sm"))
        if bind:
            p.append(keycap(x + w - 16 - 40, yy + 12, bind, 40, 18))
        p.append(switch_r(x + w - 16, yy + h - 20, on))
    p.append(srect(936, 64, 4, 160, "s-track", 2))
    p.append(ctext(212, 492, "Показано 10 из 38", "s-meta-sm"))
    p.append(box(748, 474, 180, 24, "s-panel2", 5))
    p.append(ctext(838, 486, "Загрузить ещё", "s-txt-dim", "middle"))

    d = dims(
        dtag(16, 12, "панель 180 × 508"),
        dtag(212, 60, "сетка 2 × 358 · зазор 16 / 8"),
        dtag(570, 148, "карточка 358 × 72"),
        dtag(600, 12, "поиск 360 × 32"),
    )
    return "".join(p), d


def c_table():
    p = []
    p.append(ctext(16, 32, "Модули", "s-title"))
    p.append(search_field(16, 56, 320, "Поиск модулей", "Ctrl F"))
    # row 2: category chips left, state segment right
    p.append(chips(16, 96, ["Все", "Бой", "Движение", "Визуал", "Игрок", "Клиент"], 0))
    for i, lab in enumerate(["Все", "Вкл", "С биндом"]):
        sx = 656 + i * 96
        p.append(box(sx, 96, 96, 24, "s-panel2" if i == 0 else "s-chip", 5))
        p.append(ctext(sx + 48, 108, lab, "s-txtb" if i == 0 else "s-txt-dim", "middle"))

    # table head
    cols = [("Модуль", 32), ("Категория", 424), ("Бинд", 600), ("Вкл", 888)]
    for label, cx in cols:
        p.append(ctext(cx, 142, label, "s-meta-sm"))
    p.append(srect(16, 156, 928, 1, "s-hair"))
    rows = [
        ("ESP", "Визуал", "B", True),
        ("TargetEsp", "Визуал", "H", True),
        ("Chams", "Визуал", None, False),
        ("HandChams", "Визуал", None, False),
        ("Crosshair", "Визуал", None, True),
        ("DamageNumbers", "Визуал", None, False),
        ("KillEffect", "Визуал", None, False),
        ("Trajectories", "Визуал", "G", False),
        ("BlockEsp", "Визуал", None, False),
    ]
    for i, (name, cat, bind, on) in enumerate(rows):
        yy = 164 + i * 36
        if i % 2 == 0:
            p.append(srect(16, yy, 928, 36, "s-rowalt"))
        if on:
            p.append(srect(16, yy + 10, 2, 16, "s-fill"))
        p.append(ctext(32, yy + 18, name, "s-txtb" if on else "s-txt"))
        p.append(ctext(424, yy + 18, cat, "s-meta"))
        if bind:
            p.append(keycap(600, yy + 9, bind, 24, 18))
        else:
            p.append(ctext(600, yy + 18, "—", "s-meta-sm"))
        p.append(switch_r(916, yy + 11, on))
        p.append(icon(936, yy + 18, 8, "s-icon"))
    p.append(srect(16, 164 + 9 * 36, 928, 1, "s-hair"))
    p.append(ctext(16, 512, "Показано 9 из 23 · колесо — прокрутка", "s-meta-sm"))
    p.append(keycap(824, 500, "Del", 32, 18))
    p.append(ctext(864, 510, "сброс настроек", "s-meta-sm"))

    d = dims(
        dtag(480, 12, "поля окна 16", "middle"),
        dtag(360, 52, "поиск 320 × 32"),
        dtag(480, 90, "ряд фильтров 24: чипы категорий слева, сегмент справа"),
        dtag(480, 158, "строка таблицы 36 · зебра"),
        dtag(600, 144, "колонки: 32 / 424 / 600 / 888"),
    )
    return "".join(p), d


def c_windows():
    p = []
    p.append(srect(0, 0, 960, 540, "s-dim"))
    # window A: modules
    p.append(box(40, 64, 380, 400, "s-panel", 8))
    p.append(srect(40, 64, 380, 32, "s-panel2", 8))
    p.append(icon(60, 80, 16))
    p.append(ctext(76, 80, "Модули", "s-txtb"))
    p.append(icon(396, 80, 12, "s-icon"))
    p.append(srect(40, 96, 380, 1, "s-hair"))
    p.append(search_field(56, 112, 348, "Поиск", "Ctrl F"))
    p.append(chips(56, 152, ["Все", "Визуал", "Игрок", "Клиент"], 1))
    for i, (name, _desc, bind, on) in enumerate(MODS_V[:7]):
        yy = 192 + i * 36
        p.append(module_row(56, yy, 348, name, bind, on, 36))
        if i < 6:
            p.append(srect(56, yy + 36, 348, 1, "s-hair"))
    p.append(ctext(56, 446, "38 модулей", "s-meta-sm"))

    # window B: settings
    p.append(box(440, 104, 320, 360, "s-panel", 8))
    p.append(srect(440, 104, 320, 32, "s-panel2", 8))
    p.append(ctext(456, 120, "ESP · настройки", "s-txtb"))
    p.append(switch_r(744, 113, True))
    p.append(srect(440, 136, 320, 1, "s-hair"))
    rows = [("chips", "Типы", ["Box", "Model"]), ("slider", "Дальность", "64 бл", False, 0.24),
            ("slider", "Заливка", "15%", False, 0.25), ("mode", "Стиль рамки", "Plain", False, 0),
            ("slider", "Свечение", "50%", False, 0.5), ("switch", "Цвет при ударе", "", True, 0)]
    block, bottom = settings_block(456, 148, 288, rows)
    p.append(block)
    p.append(box(456, 424, 120, 28, "s-panel2", 5))
    p.append(ctext(516, 438, "Сбросить", "s-txt-dim", "middle"))
    p.append(box(584, 424, 160, 28, "s-panel2", 5))
    p.append(ctext(664, 438, "Бинд: B", "s-txt-dim", "middle"))

    # window C: account, partly under B's edge
    p.append(box(744, 352, 196, 148, "s-panel", 8))
    p.append(srect(744, 352, 196, 32, "s-panel2", 8))
    p.append(ctext(768, 368, "Аккаунт", "s-txtb"))
    p.append(icon(920, 368, 12, "s-icon"))
    p.append(srect(744, 384, 196, 1, "s-hair"))
    p.append(box(768, 400, 40, 40, "s-slot", 6))
    p.append(ctext(820, 412, "Steve", "s-txtb"))
    p.append(ctext(820, 428, "Офлайн", "s-meta-sm"))
    p.append(box(768, 452, 156, 32, "s-panel2", 5))
    p.append(ctext(846, 468, "Сменить аккаунт", "s-txt-dim", "middle"))

    d = dims(
        dtag(40, 56, "окно A 380 × 400"),
        dtag(440, 96, "окно B 320 × 360"),
        dtag(744, 344, "окно C 196 × 148 под краем B"),
        dtag(480, 28, "окна перекрываются · заголовок 32"),
        dtag(456, 116, "шапка 32 · строки 36"),
    )
    return "".join(p), d


CONCEPTS = [
    dict(id="w-sidebar", title="Сайдбар", idea="Постоянный левый рельс с разделами и категориями; справа — сетка карточек.",
         build=c_sidebar, rows=[
             ("Сетка", "сайдбар 200 × 508; карточки 3 × 224, зазор 16 по горизонтали и 12 по вертикали, поля окна 16."),
             ("Шапка", "заголовок «Модули» слева, поиск 240 × 32 справа, под ним чипы фильтров 24."),
             ("Карточка", "224 × 92: имя на 18, описание 11 mono на 36, бинд 24 × 18 внизу слева, switch 28 × 14 справа."),
             ("Навигация", "страницы — строки 32 с шагом 4; категории — строки 28 с шагом 2, активный пункт с полосой 2 × 16."),
             ("Риск", "сайдбар отнимает 200 px: на 960 помещается 3 колонки; при масштабе интерфейса 1× станет тесно."),
         ]),
    dict(id="w-topbar", title="Верхняя рельса", idea="Категории — вкладки в верхней полосе 56, под ними сетка 4 × 220.",
         build=c_topbar, rows=[
             ("Рельса", "960 × 56: знак 20, имя, разделитель, 5 вкладок по 72 с зазором 4, поиск 200 × 28, шестерёнка 20."),
             ("Вкладки", "текст по центру вкладки, подчёркивание 2 × 72 на активной, отступ 34 от верха."),
             ("Сетка", "карточки 4 × 220, зазор 16 / 12, начало 104; 16 карточек видны без прокрутки."),
             ("Порядок", "категория задаёт только содержимое сетки; заголовок и счётчик стоят одной строкой слева."),
             ("Риск", "длинные названия категорий на других языках не влезут в 72: нужна адаптивная ширина вкладки."),
         ]),
    dict(id="w-list", title="Список и инспектор", idea="Классические два столбца: список модулей слева, настройки выбранного — справа.",
         build=c_list, rows=[
             ("Столбцы", "список 288 × 508; инспектор 624 × 508; между ними зазор 16."),
             ("Список", "категории строками 30, затем модули строками 30 с switch 28 × 14 и бинд-кейкапом 24 × 18."),
             ("Настройки", "строка 44 с разделителем 1: подпись слева, контрол справа (чипы, слайдер 180 × 3, режим, switch)."),
             ("Кнопки", "внизу инспектора: «Сбросить», «Бинд: B», «Скрыть» — 96 × 28 с зазором 8."),
             ("Риск", "при 47 модулях список требует прокрутки уже на 7 строках — полоса прокрутки обязательна."),
         ]),
    dict(id="w-palette", title="Палитра команд", idea="Одно поле поиска с результатами — как командная строка; всё остальное по клавишам.",
         build=c_palette, rows=[
             ("Палитра", "560 × 460 по центру экрана, затемнение фона; поиск 56, фильтры 40, результаты по 40, подвал 44."),
             ("Результат", "строка 40: иконка 16, имя, описание 11 mono, справа категория и бинд-кейкап 24 × 18."),
             ("Подвал", "три подсказки клавиш: ЛКМ — вкл, ПКМ — настройки, СКМ — бинд; справа навигация ↑↓ / Enter."),
             ("Выбор", "активная строка на плашке 36 с полосой 2 × 16 слева."),
             ("Риск", "без постоянной сетки карточек настройки модуля открываются отдельно — нужен отдельный экран/панель."),
         ]),
    dict(id="w-threecol", title="Рейл и инспектор", idea="Узкий иконочный рейл 64, две колонки карточек и правая панель настроек одновременно.",
         build=c_three_col, rows=[
             ("Рейл", "64 × 508: иконки категорий 20 в шаге 48, внизу шестерёнка и аккаунт 24 × 24."),
             ("Карточки", "2 × 248 × 92, зазор 16 / 12; 10 карточек на экране, полоса прокрутки у правого края сетки."),
             ("Инспектор", "320 × 508: шапка 24 + переключатель, описание 2 строки 11 mono, 7 строк настроек (44, чипы переносятся), две кнопки 28."),
             ("Состояние", "выбранная карточка и открытый инспектор — одно и то же состояние; переключение без перехода на другой экран."),
             ("Риск", "три зоны конкурируют за внимание: 96 px отданы рейлу и 320 px инспектору, сетка сжата до 2 колонок."),
         ]),
    dict(id="w-shelf", title="Полка", idea="Категории — секции одна под другой, внутри горизонтальные ряды карточек.",
         build=c_shelf, rows=[
             ("Рейл", "72 × 508 — как в предыдущей раскладке, иконки 20."),
             ("Секция", "подпись 20 → линия через 8 → ряд карточек 88 → зазор 24; три секции на экране."),
             ("Карточка", "272 × 88, зазор 12; всё в одну вертикальную прокрутку без вкладок и фильтров."),
             ("Шапка", "заголовок категории 20, счётчик модулей 11 mono, поиск 240 × 32."),
             ("Риск", "при 23 модулях в «Визуале» секция займёт 8 рядов — прокрутка длинная, нужен индекс категорий слева."),
         ]),
    dict(id="w-dock", title="Док", idea="Разделы переезжают в нижний док 56, сверху — широкие карточки с парой настроек.",
         build=c_dock, rows=[
             ("Док", "928 × 56: кнопка 88 × 32 на раздел, шестерёнка 20, аккаунт 24 × 24 справа."),
             ("Карточки", "3 × 296 × 148, зазор 20 / 16; внутри: имя 18, описание, линия, 2 мини-строки настроек, бинд и switch."),
             ("Шапка", "заголовок, счётчик, поиск 240 × 32, чипы 24."),
             ("Порядок", "док — единственная навигация; фильтры категорий остаются чипами в шапке."),
             ("Риск", "джойстик мыши внизу экрана: доку нужен хоткей и защита от случайного наведения в бою."),
         ]),
    dict(id="w-twocol", title="Разделы и две колонки", idea="Левая панель разделов 180, справа широкие карточки-строки в две колонки.",
         build=c_two_col, rows=[
             ("Панель", "180 × 508: категории строками 32 с полосой 2 × 16, ниже разделы 32 с иконкой 14, внизу версия."),
             ("Сетка", "2 × 358 × 72, зазор 16 / 8; строка-карточка: имя, описание, ключ справа сверху, switch справа снизу."),
             ("Шапка", "поиск 360 × 32 слева, три чипа состояния справа; счётчик и «Загрузить ещё» внизу."),
             ("Карточка", "высокие строки дают место описанию и бинду без переполнения."),
             ("Риск", "плотность ниже: на экране 10 карточек против 12–16 в других раскладках."),
         ]),
    dict(id="w-table", title="Строки", idea="Один плотный список-таблица: модуль, категория, бинд, переключатель.",
         build=c_table, rows=[
             ("Шапка", "заголовок 20, поиск 320 × 32, чипы категорий 24, справа сегмент состояния на 3 части по 96."),
             ("Таблица", "колонки 32 / 424 / 600 / 888; строка 36, зебра на чётных, разделитель 1 под шапкой."),
             ("Строка", "имя 12/600 у включённых, категория 11 mono, бинд-кейкап 24 × 18 или тире, switch 28 × 14, шеврон 8."),
             ("Подвал", "счётчик «9 из 23» слева, подсказка Del — сброс настроек справа."),
             ("Риск", "настройки модуля открываются отдельно (боковая панель или второй экран): в таблице для них нет места."),
         ]),
    dict(id="w-windows", title="Плавающие окна", idea="Разделы — независимые окна: список модулей, настройки и аккаунт, которые можно двигать.",
         build=c_windows, rows=[
             ("Окна", "A «Модули» 380 × 400, B «ESP · настройки» 320 × 360, C «Аккаунт» 196 × 148 под правым краем B."),
             ("Заголовок", "32 со знаком 16, именем и крестиком 12; у окна настроек в заголовке ещё и switch."),
             ("Содержимое", "A: поиск 348 × 28, чипы, строки 36 с разделителем; B: строки настроек 44; C: аватар 40, имя, кнопка 188 × 32."),
             ("Слои", "окна перекрываются и помнят позицию; затемнение фона только под активным окном."),
             ("Риск", "управление окнами (перетаскивание, z-порядок, память позиций) — самый дорогой в реализации вариант."),
         ]),
]


def svg_stage(body, d, label):
    return (f'<svg viewBox="0 0 960 540" role="img" aria-label="{esc(label)}" '
            f'xmlns="http://www.w3.org/2000/svg">'
            f'<rect x="0" y="0" width="960" height="540" fill="#0f0f10"/>'
            f'{grid_group()}<g>{body}</g>{d}</svg>')


# --------------------------------------------------------------------------- element forms (html, 1:1)

def e(cls, x, y, w, h, extra="", content=""):
    return f'<div class="{cls}" style="left:{x}px;top:{y}px;width:{w}px;height:{h}px;{extra}">{content}</div>'


def t(cls, x, cy, s, align="left", w=None, size=12):
    top = cy - round(size * 0.5, 1)
    if align == "left":
        return f'<div class="{cls}" style="left:{x}px;top:{top}px">{s}</div>'
    return (f'<div class="{cls}" style="left:{x}px;top:{top}px;width:{w}px;'
            f'text-align:{align}">{s}</div>')


def hswitch(x, y, on=False):
    return f'<div class="w-sw{" on" if on else ""}" style="left:{x}px;top:{y}px"><i></i></div>'


def hkey(x, y, label, w=24, h=18):
    return (f'<div class="w-key" style="left:{x}px;top:{y}px;width:{w}px;height:{h}px">'
            f'{esc(label)}</div>')


def form_tiles():
    items = []

    # 01 navigation
    a = (e("w-panel", 0, 0, 300, 56, "border-radius:0")
         + e("w-slot", 16, 18, 20, 20)
         + t("wtb", 44, 28, "ZOMBIE")
         + e("w-vr", 112, 18, 1, 20)
         + "".join(t("wtb" if i == 2 else "wtd", 136 + i * 40, 28, s, "left", 40)
                   for i, s in enumerate(["Бой", "Движ", "Визуал", "Игрок", "Клиент"]))
         + e("w-fill", 216, 52, 40, 2))
    b = (e("w-panel", 0, 0, 200, 196)
         + e("w-panel2", 8, 8, 184, 32)
         + e("w-fill", 8, 16, 2, 16)
         + e("w-icon", 24, 16, 16, 16)
         + t("wtb", 48, 24, "Модули")
         + "".join(e("w-icon", 24, 52 + i * 36, 16, 16) + t("wtd", 48, 60 + i * 36, s)
                   for i, s in enumerate(["Конфиги", "Темы", "Аккаунты", "Настройки"])))
    c = (e("w-panel", 0, 0, 64, 196)
         + e("w-panel2", 14, 8, 36, 36) + e("w-fill", 14, 18, 2, 16)
         + "".join(e("w-icon", 24, 62 + i * 48, 20, 20) for i in range(4))
         + e("w-vr", 20, 252 - 40, 24, 1))
    d = (e("w-panel", 0, 0, 300, 56)
         + "".join((e("w-panel2", 8 + i * 92, 12, 88, 32) if i == 0 else "")
                   + e("w-icon", 20 + i * 92, 20, 16, 16)
                   + t("wtb" if i == 0 else "wtd", 42 + i * 92, 28, s)
                   for i, s in enumerate(["Модули", "Конфиги", "Темы", "Акк.", "Настр."])))
    items.append(dict(
        n="01", name="Навигация по разделам", role="модули, конфиги, темы, аккаунты, настройки",
        tiles=[(300, 56, a, "A", "верхняя рельса 56: вкладки по 40, активная с подчёркиванием 2 × 40"),
               (200, 196, b, "B", "сайдбар 200: строки 32 с шагом 4, активная на плашке с полосой 2 × 16"),
               (64, 196, c, "C", "иконочный рейл 64: иконки 20 в шаге 48, активная на плашке 36 × 36"),
               (300, 56, d, "D", "нижний док 56: кнопка 88 × 32 с иконкой 16 и подписью")],
    ))

    # 02 search
    a = (e("w-well", 0, 0, 240, 28)
         + e("w-icon", 8, 8, 12, 12)
         + t("wm", 26, 14, "Поиск модулей")
         + hkey(192, 5, "Ctrl F", 40, 18))
    b = e("w-panel2", 0, 0, 32, 32, "", '<span class="wicon" style="left:8px;top:8px"></span>')
    c = (e("w-well", 0, 0, 560, 56)
         + e("w-icon", 18, 22, 16, 16)
         + t("wtd", 42, 28, "Найти модуль, настройку, описание")
         + hkey(504, 18, "Esc", 40, 20))
    items.append(dict(
        n="02", name="Поиск", role="модули, описания и настройки — по строке",
        tiles=[(240, 28, a, "A", "поле 240 × 28: иконка 12, подсказка 11 mono, кейкап Ctrl F справа"),
               (32, 32, b, "B", "только кнопка-иконка 32 × 32 на рельсе; поле открывается по Ctrl + F"),
               (560, 56, c, "C", "поле палитры 560 × 56: иконка 16, текст 13, Esc 40 × 20")],
    ))

    # 03 filters
    a = "".join(e("w-chip" + (" on" if i == 0 else ""), i * 76, 0, 68, 24,
                  content=f'<span class="wchip{" on" if i == 0 else ""}">{s}</span>')
                for i, s in enumerate(["Все", "Вкл", "С биндом"]))
    b = (e("w-tab on", 0, 0, 72, 36, content='<span class="wchip on">Визуал</span><i style="left:0;top:34px;width:72px;height:2px"></i>')
         + e("w-tab", 76, 0, 72, 36, content='<span class="wchip">Игрок</span>')
         + e("w-tab", 152, 0, 72, 36, content='<span class="wchip">Клиент</span>'))
    c = (e("w-seg", 0, 0, 288, 24)
         + e("w-panel2", 0, 0, 96, 24)
         + "".join(t("wtb" if i == 0 else "wtd", i * 96, 12, s, "center", 96)
                   for i, s in enumerate(["Все", "Вкл", "С биндом"])))
    items.append(dict(
        n="03", name="Фильтры", role="категория и состояние модулей",
        tiles=[(240, 24, a, "A", "чипы 24 с зазором 8: активный 68 × 24 с инверсией, остальные контуром"),
               (228, 36, b, "B", "вкладки категорий 72 × 36 с подчёркиванием 2 на активной"),
               (288, 24, c, "C", "сегмент состояния 288 × 24 из трёх частей по 96")],
    ))

    # 04 module card
    a = (e("w-card", 0, 0, 224, 92)
         + e("w-fill", 0, 12, 2, 68)
         + t("wtb", 12, 18, "ESP")
         + t("wms", 12, 36, "Игроки, мобы и предметы сквозь стены")
         + hkey(12, 64, "B")
         + hswitch(184, 68, True))
    b = (e("w-card", 0, 0, 358, 72)
         + e("w-fill", 0, 12, 2, 48)
         + t("wtb", 16, 24, "TargetEsp")
         + t("wms", 16, 46, "Подсветка цели боя")
         + hkey(302, 12, "H", 40, 18)
         + hswitch(326, 52, True))
    c = (e("w-card", 0, 0, 296, 148)
         + t("wtb", 16, 22, "Trajectories")
         + t("wm", 16, 42, "Куда прилетит стрела или жемчуг")
         + e("w-hair", 16, 56, 264, 1)
         + t("wm", 16, 68, "Дальность") + e("w-track", 76, 66.5, 204, 3) + e("w-fill", 76, 66.5, 120, 3)
         + t("wm", 16, 92, "Точки") + e("w-track", 76, 90.5, 204, 3) + e("w-fill", 76, 90.5, 70, 3)
         + hkey(16, 118, "G")
         + hswitch(252, 120, False))
    d = (e("w-panel2", 0, 0, 160, 20)
         + t("wtb", 12, 10, "ESP")
         + t("wms", 118, 10, "Визуал", "right", 32))
    items.append(dict(
        n="04", name="Карточка модуля", role="имя, описание, бинд, переключатель",
        tiles=[(224, 92, a, "A", "карточка 224 × 92: имя 18, описание 36, бинд 24 × 18 внизу, switch 28 × 14"),
               (358, 72, b, "B", "строка-карточка 358 × 72: бинд-кейкап 40 × 18 справа сверху, switch справа снизу"),
               (296, 148, c, "C", "широкая карточка 296 × 148: две мини-настройки внутри, линия после описания"),
               (160, 20, d, "D", "плашка 160 × 20: имя и категория 10 mono справа")],
    ))

    # 05 list row
    a = (e("w-panel2", 0, 0, 348, 36)
         + e("w-fill", 0, 10, 2, 16)
         + t("wtb", 12, 18, "ESP")
         + t("wms", 80, 18, "Игроки, мобы и предметы сквозь стены")
         + hkey(284, 9, "B")
         + hswitch(308, 11, True))
    b = (e("w-panel2", 0, 0, 272, 30)
         + t("wtd", 16, 15, "Chams")
         + hkey(228, 6, "H")
         + hswitch(236, 8, False))
    c = (e("w-panel2", 0, 0, 560, 40)
         + e("w-fill", 0, 12, 2, 16)
         + e("w-icon", 16, 12, 16, 16)
         + t("wtb", 44, 12, "ESP")
         + t("wms", 44, 27, "Игроки, мобы и предметы сквозь стены")
         + t("wms", 470, 20, "Визуал", "right", 48)
         + hkey(528, 11, "B"))
    items.append(dict(
        n="05", name="Строка модуля", role="плотный список: 9–10 строк на экране",
        tiles=[(348, 36, a, "A", "строка 36 на плашке: полоса 2 × 16, имя, описание 11 mono, кейкап 24 × 18, switch"),
               (272, 30, b, "B", "строка 30 в списке: имя, кейкап и switch у правого края"),
               (560, 40, c, "C", "строка результата палитры 40: иконка 16, две строки текста, категория и кейкап")],
    ))

    # 06 settings rows
    a = (t("wt", 0, 14, "Дальность")
         + t("wm", 232, 14, "64 бл", "right", 40)
         + e("w-track", 100, 12.5, 120, 3) + e("w-fill", 100, 12.5, 29, 3)
         + e("w-knob", 126, 10, 8, 8))
    b = t("wt", 0, 14, "Цвет при ударе") + hswitch(252, 7, True)
    c = (e("w-chip2", 0, 0, 128, 28) + t("wt", 12, 14, "Plain") + e("w-icon", 108, 10, 8, 8))
    d = (t("wt", 0, 14, "Типы")
         + "".join(e("w-chip" + (" on" if i == 0 else ""), 140 + i * 68, 2, 64, 24,
                     content=f'<span class="wchip{" on" if i == 0 else ""}">{s}</span>')
                   for i, s in enumerate(["Box", "Model"])))
    e_ = (e("w-chip2", 0, 0, 148, 28)
          + e("w-tone", 6, 6, 16, 16)
          + t("wm", 30, 14, "#F0442E")
          + e("w-icon", 128, 10, 8, 8))
    items.append(dict(
        n="06", name="Строка настройки", role="слайдер, переключатель, режим, мультивыбор, цвет",
        tiles=[(280, 36, a, "A", "слайдер: подпись, значение 11 mono справа, трек 120 × 3, ручка 8 × 8"),
               (280, 36, b, "B", "переключатель: подпись слева, switch 28 × 14 у правого края"),
               (128, 28, c, "C", "режим: поле 128 × 28, значение и стрелка 8 × 8"),
               (280, 28, d, "D", "мультивыбор: чипы 64 × 24 с зазором 4, активный с инверсией"),
               (148, 28, e_, "E", "цвет: поле 148 × 28, образец 16 × 16, hex 11 mono, стрелка")],
    ))

    # 07 bind capture
    a = (e("w-panel2", 0, 0, 132, 28)
         + hkey(8, 5, "B", 24, 18)
         + t("wtd", 40, 14, "ждать клавишу…"))
    b = (e("w-card", 0, 0, 224, 92)
         + t("wtb", 12, 18, "ESP")
         + hkey(12, 60, "…", 24, 18)
         + hswitch(184, 64, True))
    items.append(dict(
        n="07", name="Захват бинда", role="назначение клавиши модулю",
        tiles=[(132, 28, a, "A", "строка захвата 132 × 28: текущий кейкап 24 × 18 и подсказка-приглашение"),
               (224, 92, b, "B", "в карточке: место кейкапа занимает индикатор ожидания")],
    ))

    # 08 footer
    a = (t("wms", 0, 10, "Показано 9 из 23")
         + hkey(140, 1, "Del", 32, 18) + t("wms", 178, 10, "сброс настроек")
         + hkey(280, 1, "Ctrl F", 40, 18) + t("wms", 326, 10, "поиск"))
    b = (t("wms", 0, 10, "v1.0 · 38 модулей")
         + e("w-vr", 140, 2, 1, 16)
         + t("wms", 152, 10, "Steve · офлайн"))
    items.append(dict(
        n="08", name="Подвал", role="счётчики, подсказки, активный аккаунт",
        tiles=[(420, 20, a, "A", "строка 20: счётчик 11 mono и пары кейкап 32 × 18 + подпись"),
               (280, 20, b, "B", "подвал панели: версия, разделитель 1 × 16, активный аккаунт")],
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
header.top { padding: 48px 0 8px; }
.crumb { margin: 0 0 12px; font-family: var(--mono); font-size: 12px; color: var(--text-3); }
.crumb a { color: var(--text-2); text-decoration: none; }
.crumb a:hover { color: var(--text); }
h1 { margin: 0; font-size: 36px; font-weight: 500; letter-spacing: -0.02em; line-height: 1.15; }
.lead { max-width: 780px; margin: 14px 0 0; color: var(--text-2); font-size: 16px; }
.scope { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); margin: 28px 0 0; border: 1px solid var(--line); border-radius: 12px; background: var(--card); overflow: hidden; }
.scope > div { padding: 18px 20px; }
.scope > div + div { border-left: 1px solid var(--line); }
.scope h2 { margin: 0 0 8px; font-size: 13px; font-weight: 500; }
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
.sub { margin: 8px 0 0; max-width: 760px; color: var(--text-2); font-size: 13px; }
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
.chip.card { background: #17171b; border: 1px solid #303038; }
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
.tile-cap { display: flex; gap: 10px; padding: 10px 14px 12px; border-top: 1px solid var(--line); font-size: 12px; color: var(--text-2); line-height: 1.45; max-width: 360px; }
.tile-cap .tag { font-family: var(--mono); font-size: 11px; color: var(--text-3); padding-top: 1px; }
.w { position: relative; flex: 0 0 auto; }
.w > div { position: absolute; box-sizing: border-box; }
.w-panel { background: #16161a; border: 1px solid #2f2f37; border-radius: 6px; }
.w-panel2 { background: #1c1c21; border: 1px solid #33333b; border-radius: 5px; }
.w-card { background: #17171b; border: 1px solid #303038; border-radius: 6px; }
.w-slot { background: #202026; border: 1px solid #33333b; border-radius: 3px; }
.w-well { background: #131317; border: 1px solid #2b2b33; border-radius: 5px; }
.w-chip { background: #1a1a1f; border: 1px solid #33333b; border-radius: 5px; }
.w-chip.on { background: #26262c; border-color: #6b6b75; }
.w-chip2 { background: #1c1c21; border: 1px solid #33333b; border-radius: 5px; }
.w-seg { background: #17171b; border: 1px solid #2b2b33; border-radius: 5px; }
.w-tab { border-radius: 5px; }
.w-track { background: #2a2a31; border-radius: 1.5px; }
.w-fill { background: #d6d6dc; border-radius: 1px; }
.w-hair { background: #2b2b33; }
.w-vr { background: #2b2b33; }
.w-icon { background: #3d3d47; border-radius: 2px; }
.wicon { position: absolute; width: 12px; height: 12px; background: #3d3d47; border-radius: 2px; }
.w-knob { background: #ececf1; border-radius: 50%; }
.w-tone { background: #F0442E; border-radius: 3px; }
.w-key { background: #232329; border: 1px solid #3a3a43; border-radius: 3px; display: flex; align-items: center; justify-content: center; font: 400 10px/1 var(--mono); color: #e2e2e8; }
.w-sw { width: 28px; height: 14px; border-radius: 7px; background: #2a2a31; }
.w-sw i { position: absolute; top: 2px; left: 2px; width: 10px; height: 10px; border-radius: 50%; background: #8e8e97; }
.w-sw.on { background: #3a3a44; }
.w-sw.on i { left: 16px; background: #ececf1; }
.wt { font: 400 12px/1 var(--sans); color: #cfcfd5; white-space: nowrap; }
.wtb { font: 600 12px/1 var(--sans); color: #ececf1; white-space: nowrap; }
.wtd { font: 400 12px/1 var(--sans); color: #9b9ba3; white-space: nowrap; }
.wm { font: 400 11px/1 var(--mono); color: #9b9ba3; white-space: nowrap; }
.wms { font: 400 10px/1 var(--mono); color: #8b8b93; white-space: nowrap; }
.wchip { font: 500 11px/1 var(--sans); color: #9b9ba3; white-space: nowrap; }
.wchip.on { color: #ececf1; }
footer { margin: 72px 0 0; padding: 24px 0 48px; border-top: 1px solid var(--line); color: var(--text-3); font-size: 12px; }
footer code { font-family: var(--mono); color: var(--text-2); }
.s-panel { fill: #16161a; stroke: #2f2f37; stroke-width: 1; }
.s-panel2 { fill: #1c1c21; stroke: #33333b; stroke-width: 1; }
.s-card { fill: #17171b; stroke: #303038; stroke-width: 1; }
.s-slot { fill: #202026; stroke: #33333b; stroke-width: 1; }
.s-well { fill: #131317; stroke: #2b2b33; stroke-width: 1; }
.s-chip { fill: #1a1a1f; stroke: #33333b; stroke-width: 1; }
.s-chip-on { fill: #26262c; stroke: #6b6b75; stroke-width: 1; }
.s-keycap { fill: #232329; stroke: #3a3a43; stroke-width: 1; }
.s-track { fill: #2a2a31; }
.s-fill { fill: #d6d6dc; }
.s-bar { fill: #42424c; }
.s-bar2 { fill: #2f2f37; }
.s-hair { stroke: #2b2b33; stroke-width: 1; fill: none; }
.s-rowalt { fill: #ffffff; fill-opacity: 0.025; }
.s-dim { fill: #0a0a0c; fill-opacity: 0.72; }
.s-icon { fill: #3d3d47; }
.s-swoff { fill: #2a2a31; }
.s-swon { fill: #3a3a44; }
.s-knob-off { fill: #8e8e97; }
.s-knob-on { fill: #ececf1; }
.s-knob { fill: #ececf1; }
.s-txt { font-family: var(--sans); font-size: 12px; fill: #cfcfd5; }
.s-txtb { font-family: var(--sans); font-size: 12px; font-weight: 600; fill: #ececf1; }
.s-txt-dim { font-family: var(--sans); font-size: 12px; fill: #9b9ba3; }
.s-title { font-family: var(--sans); font-size: 20px; font-weight: 500; fill: #ececf1; }
.s-title-sm { font-family: var(--sans); font-size: 16px; font-weight: 500; fill: #ececf1; }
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
  const dimsToggle = document.getElementById("toggle-dims");
  dimsToggle.addEventListener("change", () => document.body.classList.toggle("no-dims", !dimsToggle.checked));
})();
"""

PROCESS = [
    ("01", "Формы и раскладки", "Окна, зоны и формы элементов на логическом экране 960 × 540. Без цвета, шрифта и материала.", True),
    ("02", "Выбор", "Отметить композицию (A–J) и формы элементов, которые идут в работу.", False),
    ("03", "Токены", "Шаг 4, высоты строк 30 / 36 / 40 / 44, ширины панелей, отступы, радиусы.", False),
    ("04", "Шрифт", "Plex Sans / Plex Mono и альтернативы на кадрах, размеры 10 / 11 / 12 / 20.", False),
    ("05", "Дизайн и материал", "Акцент темы, стекло и размытие, тени, состояния, движение окон.", False),
    ("06", "Реализация", "ClickGui на Canvas (zombie.client.render), захват кадров и сверка с референсом.", False),
]

SCOPE_FIXED = [
    "Экран 960 × 540 логических единиц, сетка 4 px, поля 16",
    "Десять композиций: навигация, сетка, панели, инспектор, палитра, окна",
    "Формы элементов: навигация, поиск, фильтры, карточка, строка, настройки, бинд, подвал",
    "Состав взят из кода: 5 категорий, 38 модулей, страницы Конфиги / Темы / Аккаунты / Настройки",
]
SCOPE_OPEN = [
    "Цвета и акцент: берутся из темы на шаге дизайна",
    "Шрифт и размеры: шаг 04",
    "Радиусы, стекло, размытие, тени: шаг 05",
    "Анимации, состояния, размеры окна и масштаб: шаг 05",
]


def build() -> str:
    concepts, tabs = [], []
    for i, c in enumerate(CONCEPTS):
        body, d = c["build"]()
        svg = svg_stage(body, d, f"Раскладка ClickGUI: {c['title']}")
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
            f'<span><i class="chip card"></i>карточка</span>'
            f'<span><i class="chip slot"></i>слот / иконка</span>'
            f'<span><i class="chip bar"></i>контент</span>'
            f'<span><i class="chip fill"></i>заполнение / включено</span>'
            f'<span><i class="chip on"></i>контур выбора</span>'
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
<title>Zombie Client — ClickGUI: формы и раскладки</title>
<style>{CSS}</style>
</head>
<body>
<div class="shell">
  <header class="top">
    <p class="crumb">Zombie Client · <a href="../hud/index.html">HUD</a> · ClickGUI · шаг 01</p>
    <h1>Формы и раскладки ClickGUI</h1>
    <p class="lead">Десять композиций нового ClickGUI и формы его элементов: только геометрия, зоны и состав на логическом экране 960 × 540. Цвет, шрифт, радиусы, стекло и анимации здесь намеренно не выбраны — это следующие шаги процесса.</p>
    <div class="scope">
      <div><h2>Фиксируем на этом шаге</h2><ul>{fixed}</ul></div>
      <div><h2>Не выбираем сейчас</h2><ul>{open_}</ul></div>
    </div>
    <ol class="process">{process}</ol>
  </header>

  <section id="layouts">
    <div class="head"><h2 class="sec">Композиции окна</h2><span class="hint">960 × 540 · поля 16 · A–J · переключение ← →</span></div>
    <p class="sub">Десять способов разложить один и тот же набор: навигация по разделам и категориям, поиск, список модулей, настройки выбранного модуля. Контент внутри один и тот же, поэтому сравниваются только структура и плотность.</p>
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
    <p class="sub">Варианты формы каждого элемента окна. В любой композиции элемент может брать любую из этих форм — выбор отмечаем на шаге 02.</p>
    {''.join(forms)}
  </section>

  <footer>
    <p>Zombie Client · ClickGUI · референсы форм и раскладок<br>
    Страница собирается скриптом <code>python3 design/clickgui/build.py</code>. Правки — в <code>design/clickgui/build.py</code>, затем пересборка.</p>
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
