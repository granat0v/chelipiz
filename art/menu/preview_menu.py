#!/usr/bin/env python3
"""Offline preview of the Aquamarine night-garden menu (R23-R25).

This is NOT a screenshot of the game: it is a PIL transcription of the menu's paint code
(Garden.java, Emblem.java, Handwriting.java, MainMenuScreen.java, Loader.java) so the layout,
the palette and the baked art can be checked without a running Minecraft. Text is drawn with
the same bundled fonts at the same sizes, the baked textures under textures/menu/ are the
real ones, and the shapes follow the same coordinates; the soft shadows are approximated
with gaussians. The scale is computed the way AquaRenderer.computeScale does it.

Writes:
    screenshots/preview/r22/menu_main.png
    screenshots/preview/r22/loading_world.png
    screenshots/preview/r22/menu_backdrop.png
"""

import math
import os
import random

import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
RES = os.path.join(ROOT, "src", "client", "resources", "assets", "aquamarine2")
OUT = os.path.join(ROOT, "screenshots", "preview", "r22")
FONTS = os.path.join(RES, "fonts")
ART = os.path.join(RES, "textures", "menu")

W_PX, H_PX = 1280, 720
UI_SCALE = max(1.0, min(4.0, round(min(W_PX / 960.0, H_PX / 540.0) * 4.0) / 4.0))
W = W_PX / UI_SCALE
H = H_PX / UI_SCALE

# palette, straight from Garden.java
SKY_TOP = 0xFF030713
SKY_HORIZON = 0xFF142448
FIELD_FAR = 0xFF12203C
FIELD_NEAR = 0xFF060C1E
PATH_FAR = 0xFF223252
PATH_NEAR = 0xFF0C1526
FLOWER = 0xFFEAF2FF
FLOWER_GLOW = 0xFFA8C8FF
WARM = 0xFFFFC98A
STEM = 0xFF22395C
ACCENT = 0xFF62E6C4  # Presets "Аквамарин"
INK = 0xFFF2F4F8
INK_DIM = 0xB0DCE1EA
INK_FAINT = 0x5EDCE1EA

PATH = [(0.64, 1.10), (0.60, 0.92), (0.565, 0.74), (0.535, 0.58),
        (0.515, 0.44), (0.505, 0.335), (0.515, 0.27), (0.55, 0.225)]


# ------------------------------------------------------------------ colour helpers

def ch(c, shift):
    return (c >> shift) & 0xFF


def lerp_c(a, b, t):
    if t <= 0:
        return a
    if t >= 1:
        return b
    out = 0
    for sh in (24, 16, 8, 0):
        va, vb = ch(a, sh), ch(b, sh)
        out |= int(round(va + (vb - va) * t)) << sh
    return out


def alpha_c(c, a):
    return (int(round(ch(c, 24) * max(0.0, min(1.0, a)))) << 24) | (c & 0xFFFFFF)


def with_alpha(rgb, a):
    return ((a & 0xFF) << 24) | (rgb & 0xFFFFFF)


def rgba(c, mul=1.0):
    return (ch(c, 16), ch(c, 8), ch(c, 0), int(round(ch(c, 24) * mul)))


# ------------------------------------------------------------------ tiny canvas over PIL

class Canvas:
    """RGBA canvas at device pixels; logical coordinates are multiplied by UI_SCALE."""

    def __init__(self, w_px, h_px, scale):
        self.img = Image.new("RGBA", (w_px, h_px), (0, 0, 0, 0))
        self.s = scale

    def layer(self):
        return Image.new("RGBA", self.img.size, (0, 0, 0, 0))

    def blend(self, layer, clip=None):
        if clip is not None:
            x0, y0, x1, y1 = clip
            mask = Image.new("L", layer.size, 0)
            ImageDraw.Draw(mask).rectangle([x0, y0, x1, y1], fill=255)
            r, g, b, a = layer.split()
            a = Image.composite(a, Image.new("L", layer.size, 0), mask)
            layer = Image.merge("RGBA", (r, g, b, a))
        self.img = Image.alpha_composite(self.img, layer)

    # --- solid shapes
    def rect(self, x, y, w, h, radius, argb, mul=1.0):
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        s = self.s
        box = [x * s, y * s, (x + w) * s - 1, (y + h) * s - 1]
        col = rgba(argb, mul)
        if radius > 0.2:
            d.rounded_rectangle(box, radius=min(radius * s, (box[2] - box[0]) / 2, (box[3] - box[1]) / 2), fill=col)
        else:
            d.rectangle(box, fill=col)
        self.blend(lay)

    def gradient_v(self, x, y, w, h, top, bottom, mul=1.0):
        s = self.s
        x0, y0 = int(round(x * s)), int(round(y * s))
        x1, y1 = int(round((x + w) * s)), int(round((y + h) * s))
        x0, y0 = max(0, x0), max(0, y0)
        x1, y1 = min(self.img.size[0], x1), min(self.img.size[1], y1)
        if x1 <= x0 or y1 <= y0:
            return
        hh = y1 - y0
        t = np.linspace(0.0, 1.0, hh)[:, None]
        c0 = np.array(rgba(top, mul), dtype=np.float32)
        c1 = np.array(rgba(bottom, mul), dtype=np.float32)
        grad = (c0[None, :] * (1 - t) + c1[None, :] * t).astype(np.uint8)  # hh x 4
        arr = np.broadcast_to(grad[:, None, :], (hh, x1 - x0, 4)).copy()
        lay = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        lay.paste(Image.fromarray(arr, "RGBA"), (x0, y0))
        self.blend(lay)

    def gradient_h(self, x, y, w, h, left, right, mul=1.0):
        s = self.s
        x0, y0 = int(round(x * s)), int(round(y * s))
        x1, y1 = int(round((x + w) * s)), int(round((y + h) * s))
        x0, y0 = max(0, x0), max(0, y0)
        x1, y1 = min(self.img.size[0], x1), min(self.img.size[1], y1)
        if x1 <= x0 or y1 <= y0:
            return
        ww = x1 - x0
        t = np.linspace(0.0, 1.0, ww)
        c0 = np.array(rgba(left, mul), dtype=np.float32)
        c1 = np.array(rgba(right, mul), dtype=np.float32)
        grad = (c0[None, :] * (1 - t)[:, None] + c1[None, :] * t[:, None]).astype(np.uint8)  # ww x 4
        arr = np.broadcast_to(grad[None, :, :], (y1 - y0, ww, 4)).copy()
        lay = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        lay.paste(Image.fromarray(arr, "RGBA"), (x0, y0))
        self.blend(lay)

    def fade_line(self, x, y, w, h, argb, mul=1.0):
        """Horizontal fade out to both ends (Canvas.fadeLine)."""
        s = self.s
        x0, y0 = int(round(x * s)), int(round(y * s))
        x1, y1 = int(round((x + w) * s)), int(round((y + h) * s))
        x0, y0 = max(0, x0), max(0, y0)
        x1, y1 = min(self.img.size[0], x1), min(self.img.size[1], y1)
        if x1 <= x0 or y1 <= y0:
            return
        ww = x1 - x0
        u = np.abs(np.linspace(-1.0, 1.0, ww))
        # 1 - smoothstep(0.15, 1.0, |u|)
        e = np.clip((u - 0.15) / 0.85, 0.0, 1.0)
        e = e * e * (3 - 2 * e)
        a = ch(argb, 24) * mul * (1.0 - e)
        r, g, b = ch(argb, 16), ch(argb, 8), ch(argb, 0)
        arr = np.zeros((y1 - y0, ww, 4), dtype=np.uint8)
        arr[..., 0], arr[..., 1], arr[..., 2] = r, g, b
        arr[..., 3] = np.clip(a, 0, 255).astype(np.uint8)[None, :]
        lay = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        lay.paste(Image.fromarray(arr, "RGBA"), (x0, y0))
        self.blend(lay)

    def circle(self, cx, cy, r, argb, mul=1.0):
        if r <= 0.05 or ch(argb, 24) == 0:
            return
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        s = self.s
        d.ellipse([(cx - r) * s, (cy - r) * s, (cx + r) * s, (cy + r) * s], fill=rgba(argb, mul))
        self.blend(lay)

    def line(self, x1, y1, x2, y2, width, argb, mul=1.0):
        if ch(argb, 24) == 0 or width <= 0:
            return
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        s = self.s
        col = rgba(argb, mul)
        ax, ay, bx, by = x1 * s, y1 * s, x2 * s, y2 * s
        d.line([ax, ay, bx, by], fill=col, width=max(1, int(round(width * s))))
        rr = width * s * 0.5
        d.ellipse([ax - rr, ay - rr, ax + rr, ay + rr], fill=col)
        d.ellipse([bx - rr, by - rr, bx + rr, by + rr], fill=col)
        self.blend(lay)

    def ring(self, cx, cy, r, width, argb, mul=1.0):
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        s = self.s
        w = max(1, int(round(width * s)))
        d.ellipse([(cx - r) * s, (cy - r) * s, (cx + r) * s, (cy + r) * s], outline=rgba(argb, mul), width=w)
        self.blend(lay)

    def shadow_circle(self, cx, cy, r, blur, argb, mul=1.0):
        """Canvas.shadow: a gaussian glow around the shape; sigma = blur * s * 0.5."""
        if r <= 0 or blur <= 0:
            return
        s = self.s
        sigma = max(0.5, blur * s * 0.5)
        pad = int(math.ceil(sigma * 3 + 2))
        x0 = int(math.floor(cx * s - r * s)) - pad
        y0 = int(math.floor(cy * s - r * s)) - pad
        x1 = int(math.ceil(cx * s + r * s)) + pad
        y1 = int(math.ceil(cy * s + r * s)) + pad
        ww, hh = max(1, x1 - x0), max(1, y1 - y0)
        mask = Image.new("L", (ww, hh), 0)
        d = ImageDraw.Draw(mask)
        d.ellipse([cx * s - r * s - x0, cy * s - r * s - y0, cx * s + r * s - x0, cy * s + r * s - y0], fill=255)
        mask = mask.filter(ImageFilter.GaussianBlur(sigma))
        r_, g_, b_, a_ = rgba(argb, mul)
        lay = Image.new("RGBA", (ww, hh), (r_, g_, b_, 0))
        m = np.asarray(mask, dtype=np.uint16) * a_ // 255
        lay.putalpha(Image.fromarray(m.astype(np.uint8), "L"))
        full = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        full.paste(lay, (x0, y0))
        self.blend(full)

    def shadow_rect(self, x, y, w, h, radius, blur, argb, mul=1.0):
        if blur <= 0:
            return
        s = self.s
        sigma = max(0.5, blur * s * 0.5)
        pad = int(math.ceil(sigma * 3 + 2))
        x0 = int(math.floor(x * s)) - pad
        y0 = int(math.floor(y * s)) - pad
        x1 = int(math.ceil((x + w) * s)) + pad
        y1 = int(math.ceil((y + h) * s)) + pad
        ww, hh = max(1, x1 - x0), max(1, y1 - y0)
        mask = Image.new("L", (ww, hh), 0)
        d = ImageDraw.Draw(mask)
        d.rounded_rectangle([x * s - x0, y * s - y0, (x + w) * s - x0, (y + h) * s - y0],
                            radius=min(radius * s, ww / 2, hh / 2), fill=255)
        mask = mask.filter(ImageFilter.GaussianBlur(sigma))
        r_, g_, b_, a_ = rgba(argb, mul)
        lay = Image.new("RGBA", (ww, hh), (r_, g_, b_, 0))
        m = np.asarray(mask, dtype=np.uint16) * a_ // 255
        lay.putalpha(Image.fromarray(m.astype(np.uint8), "L"))
        full = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        full.paste(lay, (x0, y0))
        self.blend(full)

    def haze(self, x, y, w, h, radius, argb, second, time, mul=1.0):
        """Kind 16 roughly: the fill drifts between two colours in soft blobs, faint sheen at the top."""
        s = self.s
        x0, y0 = int(round(x * s)), int(round(y * s))
        x1, y1 = int(round((x + w) * s)), int(round((y + h) * s))
        x0c, y0c = max(0, x0), max(0, y0)
        x1c, y1c = min(self.img.size[0], x1), min(self.img.size[1], y1)
        ww, hh = x1 - x0, y1 - y0
        if ww <= 0 or hh <= 0 or x1c <= x0c or y1c <= y0c:
            return
        ux = np.linspace(0.0, 1.0, ww)[None, :]
        uy = np.linspace(0.0, 1.0, hh)[:, None]
        n = 0.5 + 0.25 * np.sin(ux * 2.3 + time * 0.9 + np.sin(uy * 1.7 - time * 0.6)) \
            + 0.25 * np.sin(ux * -1.4 + uy * 1.9 - time * 0.7)
        t = np.clip((n - 0.15) / 0.7, 0.0, 1.0)
        t = t * t * (3 - 2 * t)
        c0 = np.array(rgba(argb, mul), dtype=np.float32)
        c1 = np.array(rgba(with_alpha(second & 0xFFFFFF, ch(second, 24)), mul), dtype=np.float32)
        rgb = c0[None, None, :3] * (1 - t[..., None]) + c1[None, None, :3] * t[..., None]
        a = c0[3] * (1 - t) + c1[3] * t
        # rounded capsule mask
        mask = Image.new("L", (ww, hh), 0)
        ImageDraw.Draw(mask).rounded_rectangle([0, 0, ww - 1, hh - 1], radius=min(radius * s, hh / 2), fill=255)
        m = np.asarray(mask, dtype=np.float32) / 255.0
        arr = np.zeros((hh, ww, 4), dtype=np.uint8)
        arr[..., :3] = np.clip(rgb, 0, 255).astype(np.uint8)
        arr[..., 3] = np.clip(a * m, 0, 255).astype(np.uint8)
        lay = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        lay.paste(Image.fromarray(arr, "RGBA"), (x0, y0), Image.fromarray(arr, "RGBA"))
        # clip to the on-screen part
        self.blend(lay)

    def vignette(self, argb, mul=1.0):
        """Kind 14: alpha = 0.3862 * t^2, t = (|uv| - 0.1) / 0.9 over the whole frame."""
        ww, hh = self.img.size
        ux = np.linspace(-1.0, 1.0, ww)[None, :]
        uy = np.linspace(-1.0, 1.0, hh)[:, None]
        t = np.maximum(np.sqrt(ux * ux + uy * uy) - 0.1, 0.0) / 0.9
        a = np.clip(0.3862 * t * t, 0.0, 1.0) * ch(argb, 24) * mul
        arr = np.zeros((hh, ww, 4), dtype=np.uint8)
        arr[..., 0], arr[..., 1], arr[..., 2] = ch(argb, 16), ch(argb, 8), ch(argb, 0)
        arr[..., 3] = np.clip(a, 0, 255).astype(np.uint8)
        self.blend(Image.fromarray(arr, "RGBA"))

    # --- text and art
    def _font(self, name, size):
        return ImageFont.truetype(os.path.join(FONTS, name), max(4, int(round(size * self.s))))

    def text(self, face, s, x, cy, size, argb, mul=1.0, anchor="ls"):
        """Text with its cap height centered on cy (Canvas.text)."""
        if not s:
            return 0.0
        font = self._font(face, size)
        cap = 0.70  # NT Somic cap height ~ 70/100 of the em
        if face == "unbounded_medium.ttf":
            cap = 0.76
        baseline = (cy + size * cap * 0.5) * self.s
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        px = x * self.s
        d.text((px, baseline), s, font=font, fill=rgba(argb, mul), anchor="ls")
        self.blend(lay)
        return font.getlength(s) / self.s

    def text_width(self, face, s, size):
        return self._font(face, size).getlength(s) / self.s

    def text_centered(self, face, s, cx, cy, size, argb, mul=1.0):
        w = self.text_width(face, s, size)
        self.text(face, s, cx - w * 0.5, cy, size, argb, mul)
        return w

    def icon(self, cp, cx, cy, size, argb, mul=1.0):
        font = ImageFont.truetype(os.path.join(FONTS, "mingcute_ui.ttf"), max(4, int(round(size * self.s))))
        lay = self.layer()
        d = ImageDraw.Draw(lay)
        d.text((cx * self.s, cy * self.s), chr(cp), font=font, fill=rgba(argb, mul), anchor="mm")
        self.blend(lay)

    def image(self, path, x, y, w, h, argb=0xFFFFFFFF, mul=1.0):
        s = self.s
        im = Image.open(path).convert("RGBA")
        tw, th = max(1, int(round(w * s))), max(1, int(round(h * s)))
        im = im.resize((tw, th), Image.LANCZOS)
        a_scaled = np.asarray(im.split()[3], dtype=np.float32) * (ch(argb, 24) / 255.0) * mul
        r_scaled = np.asarray(im.split()[0], dtype=np.float32) * (ch(argb, 16) / 255.0)
        g_scaled = np.asarray(im.split()[1], dtype=np.float32) * (ch(argb, 8) / 255.0)
        b_scaled = np.asarray(im.split()[2], dtype=np.float32) * (ch(argb, 0) / 255.0)
        arr = np.stack([r_scaled, g_scaled, b_scaled, a_scaled], axis=-1).clip(0, 255).astype(np.uint8)
        lay = Image.new("RGBA", self.img.size, (0, 0, 0, 0))
        lay.paste(Image.fromarray(arr, "RGBA"), (int(round(x * s)), int(round(y * s))))
        self.blend(lay)


# ------------------------------------------------------------------ Garden.java transcription

def catmull(a, b, c, d, t):
    return 0.5 * (2 * b + (c - a) * t + (2 * a - 5 * b + 4 * c - d) * t * t + (-a + 3 * b - 3 * c + d) * t * t * t)


def build_samples():
    out = []
    n = len(PATH) - 1
    for i in range(n):
        p0 = PATH[max(0, i - 1)]
        p1 = PATH[i]
        p2 = PATH[i + 1]
        p3 = PATH[min(n, i + 2)]
        for s in range(6):
            t = s / 6.0
            out.append((catmull(p0[0], p1[0], p2[0], p3[0], t), catmull(p0[1], p1[1], p2[1], p3[1], t)))
    out.append(PATH[n])
    return out


SAMPLES = build_samples()


def wind_at(x, y, t, scale=1.0):
    wind = 0.55 * math.sin(t * 0.62 + x * 0.008 + y * 0.004) \
        + 0.30 * math.sin(t * 1.31 + x * 0.015 - y * 0.006 + 1.7) \
        + 0.15 * math.sin(t *2.7 + x * 0.03 + 4.2)
    gust = 0.82 + 0.36 * (0.5 + 0.5 * math.sin(t * 0.21)) ** 3.0
    return wind * gust * scale


def path_x_at(v):
    y = 0.225 + v * 0.875
    for i in range(len(PATH) - 1):
        if PATH[i][1] <= y <= PATH[i + 1][1]:
            t = (y - PATH[i][1]) / (PATH[i + 1][1] - PATH[i][1] + 0.0001)
            return PATH[i][0] + (PATH[i + 1][0] - PATH[i][0]) * t
    return 0.55


class GridRandom(random.Random):
    """The Java GridRandom: splitmix64, so the decor lands exactly where the game puts it."""

    def __init__(self, seed):
        super().__init__(0)
        self.state = (seed * 0x9E3779B97F4A7C15 + 1) & 0xFFFFFFFFFFFFFFFF

    def next(self, bits):
        self.state = (self.state + 0x9E3779B97F4A7C15) & 0xFFFFFFFFFFFFFFFF
        x = self.state
        x ^= x >> 27
        x = (x * 0x94D049BB133111EB) & 0xFFFFFFFFFFFFFFFF
        x ^= x >> 31
        return x >> (64 - bits)

    def nextInt(self, bound):
        if bound & (bound - 1) == 0:
            return (self.next(31) * bound) >> 31
        while True:
            bits = self.next(31)
            val = bits % bound
            if bits - val + (bound - 1) >= 0:
                return val

    def nextFloat(self):
        return self.next(24) / float(1 << 24)


def paint_garden(c, w, h, clock=4.3, grow=1.0, interactive=False, mouse=(-1000.0, -1000.0)):
    # --- sky
    horizon = h * 0.30
    c.gradient_v(0, 0, w, horizon + 4, SKY_TOP, SKY_HORIZON)
    for i in range(3):
        cx = w * (0.22 + 0.31 * i) + math.sin(clock * (0.021 + 0.007 * i) + i * 2.1) * w * 0.06
        cy = horizon * (0.30 + 0.22 * i)
        c.haze(cx - w * 0.30, cy - horizon * 0.12, w * 0.60, horizon * 0.24, horizon * 0.12,
               0x182B4A86, 0x0C2B4A86, clock)
    # stars (java.util.Random(7L) comes from the plain LCG; the look is what matters, the seed is kept)
    stars = random.Random(7)
    for i in range(64):
        x = stars.random() * w
        y = stars.random() * stars.random() * horizon * 0.92
        tw = 0.45 + 0.55 * math.sin(clock * (0.5 + (i % 7) * 0.13) + i * 2.1)
        r = 0.6 + (i % 5) * 0.22
        a = int(150 * tw)
        c.circle(x, y, r, (a << 24) | 0xDCE6FF)
        if i % 11 == 0:
            c.shadow_circle(x, y, r + 1, 6.0, with_alpha(0x8FB4FF, int(26 * tw)))
    mx, my = w * 0.38, horizon * 0.42
    c.shadow_circle(mx, my, h * 0.055, h * 0.24, 0x1E4E7FD9)
    c.shadow_circle(mx, my, h * 0.02, h * 0.08, 0x3D6E9BE8)
    c.circle(mx, my, h * 0.016, 0xFFE9F0FF)

    # --- hill
    crest = h * 0.30
    trees = random.Random(53)
    c.rect(0, crest - h * 0.028, w, h * 0.05, 0, 0xFF04080F)
    for i in range(34):
        x = trees.random() * w
        rr = h * (0.012 + 0.020 * trees.random())
        c.circle(x, crest - rr * 0.35, rr, 0xFF04080F)
    # field: rounded top mass, gradient
    field_top = crest
    c.gradient_v(-w * 0.1, field_top + h * 0.22, w * 1.2, h * 0.6, FIELD_FAR, FIELD_NEAR)
    c.rect(-w * 0.1, field_top, w * 1.2, h * 0.24, h * 0.22, FIELD_FAR)
    c.gradient_v(-w * 0.1, field_top, w * 1.2, h * 0.24, FIELD_FAR, lerp_c(FIELD_FAR, FIELD_NEAR, 0.35))
    c.shadow_rect(-w * 0.1, crest - h * 0.02, w * 1.2, h * 0.06, h * 0.03, h * 0.05, 0x33101E3E)
    for i in range(5):
        y = crest + h * (0.05 + i * 0.115)
        a = 0.10 - i * 0.014
        c.fade_line(w * 0.5 - w * (0.55 + i * 0.08), y, w * (1.1 + i * 0.16), h * 0.012, (int(a * 255) << 24) | 0x2A4A86)

    # --- path with edges, stones, tufts, steps (from buildSamples + GridRandom(77L))
    reveal = min(1.0, max(0.0, grow * 1.35))
    n = len(SAMPLES) - 1
    for i in range(n):
        seg_t = (i + 0.5) / n
        if seg_t > reveal:
            continue
        near = 1 - seg_t
        jitter = 1 + 0.06 * math.sin(i * 2.7) + 0.03 * math.sin(i * 7.1)
        width = (h * 0.155) * (0.18 + 0.82 * near * near) * jitter
        x0, y0 = SAMPLES[i][0] * w, SAMPLES[i][1] * h
        x1, y1 = SAMPLES[i + 1][0] * w, SAMPLES[i + 1][1] * h
        c.line(x0, y0, x1, y1, width, lerp_c(PATH_NEAR, PATH_FAR, near))
        sheen = math.sin(i * 0.9 + 1.3)
        c.line(x0 - width * 0.13, y0 - width * 0.10, x1 - width * 0.13, y1 - width * 0.10,
               width * 0.30, ((int(14 + 20 * near + 6 * sheen) & 0xFF) << 24) | 0x5E7CB4)
        c.line(x0, y0, x1, y1, 1.1, (int(12 + 16 * near) << 24) | 0x8FA8D2)

    r = GridRandom(77)
    stones = []
    for i in range(26):
        t = 0.04 + 0.92 * r.nextFloat()
        si = min(len(SAMPLES) - 2, int(t * (len(SAMPLES) - 1)))
        near = 1 - t
        width = 0.155 * (0.18 + 0.82 * near * near)
        side = -1 if r.nextFloat() < 0.5 else 1
        stones.append((SAMPLES[si][0] + side * width * (0.42 + 0.18 * r.nextFloat()),
                       SAMPLES[si][1] + (r.nextFloat() - 0.5) * 0.012, t,
                       (0.006 + 0.013 * r.nextFloat()) * (0.4 + 0.9 * near)))
    tufts = []
    for i in range(46):
        t = 0.02 + 0.96 * r.nextFloat()
        si = min(len(SAMPLES) - 2, int(t * (len(SAMPLES) - 1)))
        near = 1 - t
        width = 0.155 * (0.18 + 0.82 * near * near)
        side = -1 if r.nextFloat() < 0.5 else 1
        tufts.append((SAMPLES[si][0] + side * width * (0.50 + 0.10 * r.nextFloat()), SAMPLES[si][1],
                      (0.012 + 0.030 * r.nextFloat()) * (0.35 + 0.95 * near),
                      side * (0.25 + 0.35 * r.nextFloat()), t))
    steps = []
    for i in range(16):
        t = 0.05 + 0.9 * r.nextFloat()
        si = min(len(SAMPLES) - 2, int(t * (len(SAMPLES) - 1)))
        steps.append((SAMPLES[si][0], t, SAMPLES[si][1]))

    for sx, st, sy in steps:
        if st > reveal:
            continue
        c.shadow_circle(sx * w, sy * h, h * 0.012 * (0.4 + 0.6 * (1 - st)), h * 0.02, 0x59000208)
    for stx, sty, st, sr in stones:
        if st > reveal:
            continue
        k = 0.35 + 0.65 * (1 - st)
        x, y, rr = stx * w, sty * h, sr * h * k
        c.circle(x, y, rr, 0xFF1A2742)
        c.circle(x - rr * 0.28, y - rr * 0.32, rr * 0.42, (int(120 * k) << 24) | 0x6B84B4)
        c.circle(x - rr * 0.34, y - rr * 0.40, rr * 0.18, (int(170 * k) << 24) | 0xC6D6F2)
    for t in tufts:
        if t[4] > reveal:
            continue
        x, y, ln, lean = t[0] * w, t[1] * h, t[2] * h, t[3]
        wind = wind_at(x, y, clock) * 0.5
        c.line(x, y, x + (lean + wind) * ln, y - ln, max(1.0, ln * 0.10),
               (int(150 + 70 * (1 - t[4])) << 24) | 0x2C466E)

    # --- blades
    rb = GridRandom(31)
    for i in range(140):
        u = rb.nextFloat() * 1.3 - 0.15
        v = 0.32 + 0.68 * rb.nextFloat()
        phase = rb.nextFloat() * 6.2831853
        hgt = 6 + 16 * (1 - v) * (0.5 + rb.nextFloat())
        y = h * (0.32 + 0.74 * v)
        x = w * u
        wind = wind_at(x, y, clock + phase) * hgt * 0.55
        col = lerp_c(0xFF244068, 0xFF16294E, v)
        c.line(x, y, x + wind, y - hgt, 2.0, col)

    # --- baked grass tufts (GridRandom(517L) -> 64 tufts, sorted by depth)
    rg = GridRandom(517)
    grass = []
    for i in range(64):
        side = -1 if rg.nextFloat() < 0.5 else 1
        u = side * (0.06 + 0.52 * (rg.nextFloat() ** 0.8))
        v = 0.10 + 0.88 * rg.nextFloat()
        grass.append((u, v, 0.7 + 0.5 * rg.nextFloat(), rg.nextInt(3)))
    grass.sort(key=lambda g: g[1])
    grass_files = ["grass_a.png", "grass_b.png", "grass_c.png"]
    for u, depth, size_k, var in grass:
        scale = (0.30 + 0.95 * depth * depth) * size_k * (h / 540.0)
        y = h * (0.33 + 0.72 * depth)
        x = w * 0.5 + u * w * (0.28 + 0.62 * depth)
        sw = 46.0 * scale * grow
        if sw < 1:
            continue
        c.image(os.path.join(ART, grass_files[var]), x - sw * 0.5, y - sw * 0.92, sw, sw, 0xE6FFFFFF)

    # --- flowers (GridRandom(97L), 96, sorted by v)
    rf = GridRandom(97)
    flowers = []
    for i in range(96):
        tries = 0
        while True:
            side = -1 if rf.nextFloat() < 0.5 else 1
            u = side * (0.09 + 0.50 * (rf.nextFloat() ** 0.72))
            v = 0.04 + 0.94 * (rf.nextFloat() ** 0.85)
            tries += 1
            x_scene = 0.5 + u * (0.30 + 0.60 * v)
            on = abs(x_scene - path_x_at(v)) < 0.055 + 0.05 * (1 - v)
            if not on or tries >= 6:
                break
        size = 0.62 + 0.38 * rf.nextFloat()
        phase = rf.nextFloat() * 6.2831853
        grow_t = rf.nextFloat() * 0.55
        art_idx = rf.nextInt(4)
        flowers.append((u, v, size, phase, grow_t, art_idx))
    flowers.sort(key=lambda f: f[1])
    head_files = ["head_a.png", "head_b.png", "head_c.png", "head_d.png"]
    for u, v, size, phase, grow_t, art_idx in flowers:
        depth = v
        scale = (0.32 + 0.98 * depth * depth) * size * (h / 540.0)
        y_ground = h * (0.325 + 0.72 * v)
        x = w * 0.5 + u * w * (0.28 + 0.62 * depth)
        g = min(1.0, max(0.0, (grow * 1.55 - grow_t * 0.55) / 1.0))
        g = out_back(g)
        if g <= 0.01:
            continue
        wind = wind_at(x, y_ground, clock + phase)
        cursor = 0.0
        if interactive:
            dx, dy = x - mouse[0], (y_ground - 40 * scale) - mouse[1]
            d2 = dx * dx + dy * dy
            if d2 <= 130 * 130:
                d = math.sqrt(max(1.0, d2))
                cursor = (dx / d) * (1 - d / 130.0) * 0.5
        lean_now = (wind * 0.34 + cursor) * g
        head_r = 10.6 * scale * g
        stem = 46.0 * scale * g
        sway_x = lean_now * stem * 0.55
        c.shadow_circle(x, y_ground + 1.5 * scale, 3.2 * scale * g, 7 * scale, 0x5902060F)
        x0, y0 = x, y_ground
        x1, y1 = x + sway_x * 0.35, y_ground - stem * 0.55
        x2, y2 = x + sway_x, y_ground - stem
        stem_col = (175 << 24) | (STEM & 0xFFFFFF)
        c.line(x0, y0, x1, y1, 2.3 * scale * g, stem_col)
        c.line(x1, y1, x2, y2, 1.9 * scale * g, stem_col)
        la = -0.62 + lean_now * 0.25
        ll = stem * 0.34
        c.line(x + sway_x * 0.18, y0 - stem * 0.34, x + sway_x * 0.18 + math.cos(la) * ll,
               y0 - stem * 0.34 + math.sin(la) * ll, 2.4 * scale * g, (170 << 24) | (STEM & 0xFFFFFF))
        lb = -2.52 + lean_now * 0.25
        c.line(x + sway_x * 0.42, y0 - stem * 0.58, x + sway_x * 0.42 + math.cos(lb) * ll * 0.9,
               y0 - stem * 0.58 + math.sin(lb) * ll * 0.9, 2.1 * scale * g, (170 << 24) | (STEM & 0xFFFFFF))
        glow = 0.16
        c.shadow_circle(x2, y2 - head_r * 0.3, head_r * 1.02, head_r * 2.2,
                        with_alpha(FLOWER_GLOW, int(30 + 110 * glow)))
        s = head_r * 2.6
        hx, hy = x2 - sway_x * 0.10, y2 - head_r * 0.52
        c.image(os.path.join(ART, head_files[art_idx]), hx - s * 0.5, hy - s * 0.5, s, s)
        c.shadow_circle(x2, y2, head_r * 0.5, head_r * 0.9, with_alpha(WARM, 22))

    # --- fireflies (GridRandom(211L))
    rfi = GridRandom(211)
    for i in range(26):
        u = rfi.nextFloat()
        v = 0.35 + 0.6 * rfi.nextFloat()
        speed = 0.10 + 0.16 * rfi.nextFloat()
        phase = rfi.nextFloat() * 6.2831853
        t = clock * speed
        x = w * (0.06 + 0.88 * (0.5 + 0.5 * math.sin(t * 0.9 + phase * 7))) + math.sin(t * 0.31 + phase) * w * 0.05
        y = h * (v * 0.75 + 0.22) + math.sin(t * 0.53 + phase * 2.2) * h * 0.05
        glow = 0.35 + 0.65 * ((0.5 + 0.5 * math.sin(t * 1.4 + phase * 3)) ** 2.0)
        c.shadow_circle(x, y, 1.4, 7.0, with_alpha(0xBFE8FF, int(60 * glow)))
        c.circle(x, y, 1.25, (int(200 * glow) << 24) | 0xEAF6FF)

    # --- haze and vignette
    c.gradient_v(0, horizon - h * 0.02, w, h * 0.16, 0x1E23386E, 0x0023386E)
    c.vignette(0x38000208)


def out_back(t):
    t = max(0.0, min(1.0, t))
    c1 = 1.70158
    c3 = c1 + 1
    return 1 + c3 * (t - 1) ** 3 + c1 * (t - 1) ** 2


# ------------------------------------------------------------------ Emblem.java

def paint_emblem(c, cx, cy, radius, alpha=1.0, t=1.7):
    bob = math.sin(t * 0.9) * radius * 0.055 + math.sin(t * 1.7 + 1.2) * radius * 0.02
    cy += bob
    breathe = 1 + 0.012 * math.sin(t * 1.25 + 0.6)
    r = radius * breathe
    c.shadow_circle(cx, cy, r * 0.95, r * 1.1, 0x223D63B8, alpha)
    logo = os.path.join(ART, "logo.png")
    if os.path.exists(logo):
        s = r * 2.45
        c.image(logo, cx - s * 0.5, cy - s * 0.5, s, s, 0xFFFFFFFF, alpha)
    shimmer = (t * 0.14) % 1.0
    ang = math.pi * 0.25 + shimmer * math.pi * 2
    px = cx + math.cos(ang) * r * 0.78
    py = cy + math.sin(ang) * r * 0.78
    glint = max(0.0, math.sin(shimmer * math.pi))
    if glint > 0.02:
        c.shadow_circle(px, py, r * 0.1, r * 0.32, with_alpha(0xBFD4FF, int(90 * glint)), alpha)
        c.circle(px, py, r * 0.035, (int(200 * glint) << 24) | 0xEAF2FF, alpha)


# ------------------------------------------------------------------ Garden.decor

def paint_decor(c, w, h, alpha=1.0, t=4.3):
    paint_emblem(c, w * 0.5, h * 0.185, h * 0.108, alpha, t)
    y = h * 0.415
    breathe = 0.90 + 0.10 * math.sin(t * 0.8)
    c.shadow_rect(w * 0.5 - w * 0.22, y - 22, w * 0.44, 34, 16, 22, with_alpha(ACCENT, int(26 * breathe)), alpha)
    msg = "Добро пожаловать в Aquamarine! :3"
    c.text_centered("nt_somic_semibold.ttf", msg, w * 0.5, y, 17.0, 0xFFF4F8FF, alpha)
    line = w * 0.125
    c.fade_line(w * 0.5 - line * 0.5, y + 17, line, 1.6, (int(150 * breathe) << 24) | 0x4FE3C1, alpha)


# ------------------------------------------------------------------ Handwriting.java (fixed)

STROKES = [
    # (letter, width, [x0,y0,x1,y1,...]) in a 14-tall box, baseline y=14
    (0, 1.25, [0, 14, 4.2, 0, 8.4, 14]),
    (0, 1.05, [1.6, 8.6, 6.8, 8.6]),
    (0, 1.10, [8.4, 14, 10.4, 14]),
    (1, 1.15, [0, 7, 1.2, 2.2, 3.8, 0.6, 5.8, 2.4, 6, 5.2, 5.6, 6.6]),
    (1, 1.20, [6, 5.2, 6, 12.6, 4.2, 16.4]),
    (2, 1.15, [0, 3, 0, 9.4, 1.8, 12.4, 4.2, 12.6, 5.4, 9.8, 5.4, 3]),
    (2, 1.15, [5.4, 5.4, 5.4, 14]),
    (3, 1.15, [0, 4, 2.2, 2.2, 4.6, 3.2, 5.2, 6, 4.6, 8.8, 2.2, 9.6, 0.2, 8.4]),
    (3, 1.15, [5.2, 6, 5.2, 14]),
    (4, 1.15, [0, 14, 0, 3, 1.2, 0.8, 3, 1.2, 3.6, 4, 3.6, 14]),
    (4, 1.15, [3.6, 4, 4.8, 1, 6.6, 1.2, 7.2, 4, 7.2, 14]),
    (5, 1.15, [0, 4, 2.2, 2.2, 4.6, 3.2, 5.2, 6, 4.6, 8.8, 2.2, 9.6, 0.2, 8.4]),
    (5, 1.15, [5.2, 6, 5.2, 14]),
    (6, 1.20, [0, 14, 0, 3]),
    (6, 1.10, [0, 5.6, 1.4, 2.6, 3.4, 2, 5.2, 3.4]),
    (7, 1.20, [0, 3, 0, 14]),
    (7, 1.40, [0.2, -1.2, 0.2, -1.2]),
    (8, 1.15, [0, 14, 0, 3, 1.4, 0.8, 3.6, 1.2, 4.4, 4, 4.4, 14]),
    (9, 1.15, [0.4, 6.6, 5, 5.8, 5.2, 3.2, 3, 1.8, 0.8, 3, 0.2, 6.2, 1.2, 9.2, 3.6, 10.4, 5.6, 9]),
]
ADVANCES = [10.6, 7.4, 6.8, 6.6, 8.6, 6.6, 6.2, 2.2, 5.8, 7.0]


def pen_word(c, cx, cy, size, slant, progress, argb):
    k = size / 14.0
    offsets = []
    total = 0.0
    for a in ADVANCES:
        offsets.append(total)
        total += a
    width = total * k
    x0 = cx - width * 0.5 - slant * size * 0.28
    base = cy + size * 0.5
    top = base - size
    strokes = sum(len(s[2]) // 2 - 1 for s in STROKES)
    written = int(math.ceil(max(0.0, min(1.0, progress)) * strokes))
    seen = 0
    for letter, s_width, p in STROKES:
        x = x0 + offsets[letter] * k
        segs = len(p) // 2 - 1
        for i in range(segs):
            if seen >= written:
                return
            seen += 1
            seg = min(1.0, written - seen + 1.0)
            def sh(px, py):
                return px + (base - py) * slant * 0.22
            ay = top + p[i * 2 + 1] * k
            by = top + p[i * 2 + 3] * k
            ax = sh(x + p[i * 2] * k, ay)
            bx = sh(x + p[i * 2 + 2] * k, by)
            bx = ax + (bx - ax) * seg
            by = ay + (by - ay) * seg
            dx, dy = abs(bx - ax), abs(by - ay)
            thick = s_width * (0.72 + 0.38 * dy / max(1.0, dx + dy))
            is_dot = len(p) == 4 and p[0] == p[2] and p[1] == p[3]
            if is_dot:
                c.circle(ax, ay, s_width * k * 0.62, argb)
            else:
                c.line(ax, ay, bx, by, thick * k, argb)
                if i > 0 and seg >= 1.0:
                    c.circle(ax, ay, thick * k * 0.34, argb)


# ------------------------------------------------------------------ MainMenuScreen.java

ICON_LOGO = 0xE03B
ICON_CUBE = 0xE018
ICON_SERVER = 0xE045
ICON_SETTINGS = 0xE005
ICON_POWER = 0xE021
ICON_LAYERS = 0xE02D
ICON_EDIT = 0xE037


def paint_main_menu(c, w, h, clock=4.3, hover=0):
    paint_garden(c, w, h, clock=clock, grow=1.0, interactive=True, mouse=(w * 0.30, h * 0.55))
    paint_decor(c, w, h, 1.0, clock)
    ui = 1.0
    items = [("Одиночная игра", ICON_CUBE), ("Сетевая игра", ICON_SERVER), ("Моды", ICON_LAYERS),
             ("Настройки", ICON_SETTINGS), ("Выход из игры", ICON_POWER)]
    ITEM_H, LABEL, HEADER_H = 30.0, 13.5, 64.0
    left = max(34.0, w * 0.085)
    total = len(items) * ITEM_H
    top = max(24 + HEADER_H, (h - total + HEADER_H) * 0.5)

    # header: logo mark + "Aquamarine Client"
    in_ = min(1.0, max(0.0, ui / 0.7))
    cy = top - HEADER_H + 22
    c.shadow_rect(left - 4, cy - 15, 30, 30, 15, 18, with_alpha(ACCENT, 46))
    c.icon(ICON_LOGO, left + 11, cy, 28, ACCENT)
    tx = left + 34
    bw = c.text("unbounded_medium.ttf", "Aquamarine", tx, cy, 17.0, INK)
    gap = 17.0 * 0.28
    c.text("nt_somic_medium.ttf", "Client", tx + bw + gap, cy + 0.6, 17.0 * 0.82, with_alpha(ACCENT, 225))

    # hovered pill
    item_y = [top + i * ITEM_H + ITEM_H * 0.5 for i in range(len(items))]
    item_w = [26 + c.text_width("nt_somic_semibold.ttf", lbl, LABEL) + 30 for lbl, _ in items]
    if 0 <= hover < len(items):
        y, iw = item_y[hover], item_w[hover]
        c.rect(left - 12, y - 13, iw, 26, 13, 0x14FFFFFF)
        c.rect(left - 7, y - 5, 2.5, 10, 1.25, ACCENT)

    for i, (label, icon) in enumerate(items):
        y = item_y[i]
        hv = 1.0 if i == hover else 0.0
        color = lerp_c(INK_DIM, INK, hv)
        ox = hv * 3.0
        c.icon(icon, left + 7 + ox, y, 14, lerp_c(INK_FAINT, ACCENT, hv))
        c.text("nt_somic_semibold.ttf", label, left + 26 + ox, y + 0.5, LABEL, color)

    # bottom-left account chip
    name = "Steve"
    sub = "Оффлайн-аккаунт"
    chip_x = left - 12
    chip_y = h - 26 - 34
    chip_w = 12 + 24 + 10 + max(c.text_width("nt_somic_semibold.ttf", name, 11.5),
                                c.text_width("nt_somic_medium.ttf", sub, 9.0)) + 30
    c.rect(chip_x, chip_y, chip_w, 34, 17, 0x0EFFFFFF)
    c.rect(chip_x + 6, chip_y + 5, 24, 24, 5, 0xFF6C8EBF)  # face placeholder (SkinFaces draws the skin in game)
    c.text("nt_somic_semibold.ttf", name, chip_x + 40, chip_y + 12, 11.5, INK)
    c.text("nt_somic_medium.ttf", sub, chip_x + 40, chip_y + 24, 9.0, with_alpha(ACCENT, 220))
    c.icon(ICON_EDIT, chip_x + chip_w - 16, chip_y + 17, 11, INK_FAINT)

    # bottom-right credits
    credits = "Авторство"
    right = w - max(26.0, w * 0.035)
    cw = c.text_width("nt_somic_medium.ttf", credits, 9.0)
    c.text("nt_somic_medium.ttf", credits, right - cw, h - 22, 9.0, INK_FAINT)


# ------------------------------------------------------------------ Loader.java

def paint_loading(c, w, h, progress=0.62, caption="Загрузка мира", clock=4.3):
    paint_garden(c, w, h, clock=clock, grow=1.0, interactive=False)
    c.rect(0, 0, w, h, 0, 0x540A1024)
    cx, cy = w * 0.5, h * 0.42
    p = progress
    lying_flower(c, cx, cy, h * 0.14, p)
    size = h * 0.052
    write = max(0.12, p) * 1.15
    ink = lerp_c(0xFFB6C2D8, 0xFFF6F9FF, p)
    pen_word(c, cx, cy + h * 0.145, size, -0.30, write, with_alpha(ink, 235))
    if caption:
        c.text_centered("nt_somic_semibold.ttf", caption, cx, cy + h * 0.235, 11.5, with_alpha(0xDCE4F2, 220))
    bw = w * 0.16
    by = cy + h * 0.265
    c.fade_line(cx - bw * 0.5 - 10, by, bw + 20, 1.5, 0x24FFFFFF)
    fw = max(2.0, bw * p)
    c.gradient_h(cx - bw * 0.5, by, fw, 1.5, with_alpha(ACCENT, 60), ACCENT)
    c.shadow_circle(cx - bw * 0.5 + fw, by + 0.75, 1.6, 7.0, with_alpha(ACCENT, 150))


def ease_in_out_cubic(t):
    t = max(0.0, min(1.0, t))
    return 4 * t * t * t if t < 0.5 else 1 - (-2 * t + 2) ** 3 / 2


def lying_flower(c, cx, cy, r, p):
    q = ease_in_out_cubic(p)
    body = lerp_c(0xFF6E8098, 0xFFF4F8FF, q)
    a = int(150 + 105 * q)
    argb = (a << 24) | (body & 0xFFFFFF)
    glow = 6 + 22 * p
    c.shadow_circle(cx, cy, r * 0.7, glow * 2.4, with_alpha(0x9FC0FF, int(30 + 60 * p)))
    tilt = -0.55
    for i in range(5):
        ang = tilt + i * (math.pi * 2 / 5)
        dx = math.cos(ang)
        dy = math.sin(ang) * 0.62
        c.line(cx - dx * r * 0.1, cy - dy * r * 0.1, cx + dx * r, cy + dy * r, r * 0.42, argb)
        c.circle(cx + dx * r, cy + dy * r, r * 0.21, argb)
    c.circle(cx, cy, r * 0.34, (a << 24) | (lerp_c(0xFF8A7A62, 0xFFFFE9C8, p) & 0xFFFFFF))
    c.circle(cx - r * 0.08, cy - r * 0.1, r * 0.15, (a << 24) | 0xFFFFF4E2)
    sx, sy = cx - r * 1.02, cy + r * 0.28
    c.line(cx - r * 0.2, cy + r * 0.1, sx, sy, r * 0.09, argb)
    c.line(sx + r * 0.28, sy - r * 0.06, sx + r * 0.62, sy - r * 0.5, r * 0.16,
           (a << 24) | (lerp_c(0xFF5E7462, 0xFFD6E8CE, p) & 0xFFFFFF))


def paint_backdrop(c, w, h, clock=4.3):
    """A vanilla menu with our backdrop: the night garden and the emblem over the crest."""
    paint_garden(c, w, h, clock=clock, grow=1.0, interactive=False)
    paint_decor(c, w, h, 1.0, clock)


def main():
    os.makedirs(OUT, exist_ok=True)
    shots = [
        ("menu_main.png", paint_main_menu, dict(clock=4.3, hover=0)),
        ("loading_world.png", paint_loading, dict(progress=0.86, caption="Загрузка мира", clock=4.3)),
        ("menu_backdrop.png", paint_backdrop, dict(clock=4.3)),
    ]
    for name, fn, kw in shots:
        c = Canvas(W_PX, H_PX, UI_SCALE)
        fn(c, W, H, **kw)
        out = c.img.convert("RGB")
        path = os.path.join(OUT, name)
        out.save(path)
        print("wrote", os.path.relpath(path, ROOT), out.size)


if __name__ == "__main__":
    main()
