"""Renders the sprites of the vanilla widgets in the Aquamarine style (dark rounded glass-like surfaces with a hairline
edge, in the colours of the client's panels) into src/client/resources/assets/aquamarine2/textures/gui/sprites/menu/.
MenuSkin swaps the vanilla sprites for these while "Custom menus" is on.

Sprites are drawn at 4x the GUI size (the nine-slice metadata keeps the GUI size), so the corners stay round on
large GUI scales.

    python art/menus/make_menu_skin.py
"""
import json
import os

import numpy as np
from PIL import Image

ROOT = os.path.join(os.path.dirname(__file__), "..", "..", "src", "client", "resources", "assets", "aquamarine2",
                    "textures", "gui")
SPRITES = os.path.join(ROOT, "sprites", "menu")
TEXTURES = os.path.join(ROOT, "menu")
K = 4  # texels per GUI pixel


def sd_round_box(px, py, cx, cy, hw, hh, r):
    qx = np.abs(px - cx) - (hw - r)
    qy = np.abs(py - cy) - (hh - r)
    outside = np.hypot(np.maximum(qx, 0), np.maximum(qy, 0))
    inside = np.minimum(np.maximum(qx, qy), 0)
    return outside + inside - r


class Canvas:
    def __init__(self, w, h):
        self.w, self.h = w, h
        self.rgba = np.zeros((h * K, w * K, 4), np.float64)  # premultiplied
        ys, xs = np.mgrid[0:h * K, 0:w * K]
        self.x = (xs + 0.5) / K
        self.y = (ys + 0.5) / K

    def over(self, color, cov):
        r, g, b, a = color
        a = a * np.clip(cov, 0, 1)
        src = np.stack([r * a, g * a, b * a, a], -1)
        self.rgba = src + self.rgba * (1 - a[..., None])

    def box(self, x, y, w, h, r, color):
        d = sd_round_box(self.x, self.y, x + w / 2, y + h / 2, w / 2, h / 2, r)
        self.over(color, 0.5 - d * K)

    def ring(self, x, y, w, h, r, width, color):
        d = sd_round_box(self.x, self.y, x + w / 2, y + h / 2, w / 2, h / 2, r)
        self.over(color, np.minimum(0.5 - d * K, 0.5 + (d + width) * K))

    def segment(self, ax, ay, bx, by, half, color):
        pax, pay = self.x - ax, self.y - ay
        bax, bay = bx - ax, by - ay
        t = np.clip((pax * bax + pay * bay) / (bax * bax + bay * bay), 0, 1)
        d = np.hypot(pax - bax * t, pay - bay * t) - half
        self.over(color, 0.5 - d * K)

    def save(self, name, scaling=None, folder=SPRITES):
        os.makedirs(folder, exist_ok=True)
        a = self.rgba[..., 3:4]
        rgb = np.where(a > 1e-6, self.rgba[..., :3] / np.maximum(a, 1e-6), 0)
        img = np.concatenate([rgb, a], -1)
        Image.fromarray(np.round(np.clip(img, 0, 1) * 255).astype(np.uint8), "RGBA").save(
            os.path.join(folder, name + ".png"))
        if scaling:
            with open(os.path.join(folder, name + ".png.mcmeta"), "w") as f:
                json.dump({"gui": {"scaling": scaling}}, f, indent=2)


def rgb(hexv, a):
    return ((hexv >> 16 & 255) / 255, (hexv >> 8 & 255) / 255, (hexv & 255) / 255, a)


PANEL = 0x10131A
PANEL_HI = 0x1D222B
WHITE = 0xFFFFFF


def nine(w, h, border):
    return {"type": "nine_slice", "width": w, "height": h, "border": border}


def button(name, fill, edge, top_light):
    c = Canvas(40, 20)
    c.box(0, 0, 40, 20, 5, fill)
    # a faint light along the top, like the rim of the client's glass panels
    c.ring(0, 0, 40, 20, 5, 1, edge)
    if top_light:
        c.box(5, 0.0, 30, 1.0, 0.5, rgb(WHITE, top_light))
    c.save(name, nine(40, 20, 6))


def field(name, edge):
    c = Canvas(40, 20)
    c.box(0, 0, 40, 20, 5, rgb(0x07080B, 0.72))
    c.ring(0, 0, 40, 20, 5, 1, edge)
    c.save(name, nine(40, 20, 6))


def slider_track(name, edge):
    c = Canvas(40, 20)
    c.box(0, 0, 40, 20, 5, rgb(PANEL, 0.58))
    c.ring(0, 0, 40, 20, 5, 1, edge)
    c.save(name, nine(40, 20, 6))


def slider_handle(name, a):
    # a slim line, so the label under it stays readable
    c = Canvas(8, 20)
    c.box(3, 4, 2, 12, 1, rgb(WHITE, a))
    c.save(name, nine(8, 20, {"left": 3, "top": 5, "right": 3, "bottom": 5}))


def checkbox(name, selected, hover):
    c = Canvas(17, 17)
    if selected:
        c.box(0.5, 0.5, 16, 16, 4.5, rgb(0xEDEFF2, 0.96 if hover else 0.88))
        dark = rgb(0x0B0D11, 1.0)
        c.segment(4.6, 8.8, 7.3, 11.4, 0.85, dark)
        c.segment(7.3, 11.4, 12.4, 5.6, 0.85, dark)
    else:
        c.box(0.5, 0.5, 16, 16, 4.5, rgb(PANEL_HI if hover else PANEL, 0.7))
        c.ring(0.5, 0.5, 16, 16, 4.5, 1, rgb(WHITE, 0.3 if hover else 0.12))
    c.save(name)


def scroller():
    c = Canvas(6, 32)
    c.box(2, 1, 2, 30, 1, rgb(WHITE, 0.42))
    c.save("scroller", nine(6, 32, {"left": 0, "top": 3, "right": 0, "bottom": 3}))
    c = Canvas(6, 32)
    c.box(2, 1, 2, 30, 1, rgb(WHITE, 0.06))
    c.save("scroller_background", nine(6, 32, {"left": 0, "top": 3, "right": 0, "bottom": 3}))


def tab(name, selected, hover):
    c = Canvas(130, 24)
    if hover or selected:
        c.box(0, 1, 130, 22, 6, rgb(PANEL_HI if hover else PANEL, 0.55))
    if selected:
        c.box(30, 21, 70, 2, 1, rgb(WHITE, 0.85))
    c.save(name, nine(130, 24, {"left": 8, "top": 4, "right": 8, "bottom": 4}))


def lock(name, locked, state):
    fill = {"": rgb(PANEL, 0.66), "_highlighted": rgb(PANEL_HI, 0.8), "_disabled": rgb(PANEL, 0.36)}[state]
    edge = {"": 0.09, "_highlighted": 0.32, "_disabled": 0.04}[state]
    ink = rgb(WHITE, {"": 0.85, "_highlighted": 1.0, "_disabled": 0.4}[state])
    c = Canvas(20, 20)
    c.box(0, 0, 20, 20, 5, fill)
    c.ring(0, 0, 20, 20, 5, 1, rgb(WHITE, edge))
    lift = 0 if locked else 1.6
    c.ring(7, 4.5 - lift, 6, 8, 3, 1.1, ink)
    if not locked:
        c.box(6.4, 7.5, 1.8, 2.6, 0.4, fill)  # the open side of the shackle
    c.box(5.5, 9, 9, 7, 1.6, ink)
    c.box(9.4, 11.3, 1.2, 2.4, 0.6, fill)
    c.save(name)


def textures():
    os.makedirs(TEXTURES, exist_ok=True)
    img = np.zeros((32, 32, 4), np.uint8)
    img[..., 3] = 72
    Image.fromarray(img, "RGBA").save(os.path.join(TEXTURES, "list_background.png"))
    img = np.zeros((32, 32, 4), np.uint8)
    img[..., 3] = 58
    Image.fromarray(img, "RGBA").save(os.path.join(TEXTURES, "background.png"))
    # header and footer separators: one hairline next to the list
    head = np.zeros((2, 32, 4), np.uint8)
    head[1] = (255, 255, 255, 26)
    Image.fromarray(head, "RGBA").save(os.path.join(TEXTURES, "header_separator.png"))
    foot = np.zeros((2, 32, 4), np.uint8)
    foot[0] = (255, 255, 255, 26)
    Image.fromarray(foot, "RGBA").save(os.path.join(TEXTURES, "footer_separator.png"))


def main():
    button("button", rgb(PANEL, 0.66), rgb(WHITE, 0.09), 0.05)
    button("button_highlighted", rgb(PANEL_HI, 0.8), rgb(WHITE, 0.32), 0.1)
    button("button_disabled", rgb(PANEL, 0.36), rgb(WHITE, 0.04), 0.0)
    field("text_field", rgb(WHITE, 0.1))
    field("text_field_highlighted", rgb(WHITE, 0.36))
    slider_track("slider", rgb(WHITE, 0.09))
    slider_track("slider_highlighted", rgb(WHITE, 0.26))
    slider_handle("slider_handle", 0.6)
    slider_handle("slider_handle_highlighted", 0.95)
    checkbox("checkbox", False, False)
    checkbox("checkbox_highlighted", False, True)
    checkbox("checkbox_selected", True, False)
    checkbox("checkbox_selected_highlighted", True, True)
    scroller()
    tab("tab", False, False)
    tab("tab_highlighted", False, True)
    tab("tab_selected", True, False)
    tab("tab_selected_highlighted", True, True)
    for state in ("", "_highlighted", "_disabled"):
        lock("locked_button" + state, True, state)
        lock("unlocked_button" + state, False, state)
    textures()


if __name__ == "__main__":
    main()
