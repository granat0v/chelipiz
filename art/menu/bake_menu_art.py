#!/usr/bin/env python3
"""Bakes the pre-rendered 3D art of the main menu into textures.

- logo.png   — the Aquamarine emblem cut out of the studio 3D render (art/menu/logo_3d.png)
- head_*.png — umbel flower heads: a dome of lit florets (moon key light, rim, sheen, SSS)
- stem.png   — a lit stem with two leaves
- grass_*.png — tufts of grass blades

Everything is rendered offline with soft shading and antialiasing, so the game
draws real baked 3D instead of flat vector shapes. Regenerate:
    /usr/bin/python3 art/menu/bake_menu_art.py
"""
import math
import os

import numpy as np
from PIL import Image, ImageFilter

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
SRC = os.path.join(ROOT, "art", "menu", "logo_3d.png")
OUT = os.path.join(ROOT, "src", "client", "resources", "assets", "aquamarine2", "textures", "menu")
os.makedirs(OUT, exist_ok=True)

LIGHT = np.array([-0.52, -0.62, 0.59])
LIGHT = LIGHT / np.linalg.norm(LIGHT)
HALF = LIGHT + np.array([0.0, 0.0, 1.0])
HALF = HALF / np.linalg.norm(HALF)


# --------------------------------------------------------------------------- balls

def shade_ball(buf, cx, cy, r, base, ao=1.0, rimcol=(0.62, 0.72, 0.95), specol=(1, 1, 1),
               ssscol=(0.85, 0.9, 1.0), sss=0.22, spec=0.30):
    h, w, _ = buf.shape
    x0 = max(0, int(cx - r - 2)); x1 = min(w, int(cx + r + 3))
    y0 = max(0, int(cy - r - 2)); y1 = min(h, int(cy + r + 3))
    if x1 <= x0 or y1 <= y0:
        return
    yy, xx = np.mgrid[y0:y1, x0:x1]
    dx = (xx - cx) / r
    dy = (yy - cy) / r
    d2 = dx * dx + dy * dy
    inside = d2 <= 1.0
    if not inside.any():
        return
    nz = np.sqrt(np.clip(1.0 - d2, 0, 1))
    lam = np.clip(dx * LIGHT[0] + dy * LIGHT[1] + nz * LIGHT[2], 0, 1)
    sp = np.clip(dx * HALF[0] + dy * HALF[1] + nz * HALF[2], 0, 1) ** 30
    rim = np.clip(1.0 - nz, 0, 1) ** 2.2
    glow = np.clip(lam * 1.12, 0, 1) ** 1.7
    shade = (0.26 + 0.66 * lam) * ao
    base = np.asarray(base, dtype=np.float32) / 255.0
    col = (base * shade[..., None]
           + np.asarray(rimcol) * (rim * 0.42)[..., None]
           + np.asarray(specol) * (sp * spec)[..., None]
           + np.asarray(ssscol) * (glow * sss)[..., None])
    cov = np.clip((1.0 - np.sqrt(d2)) * r * 0.85 + 0.5, 0, 1)
    a = cov
    reg = buf[y0:y1, x0:x1]
    reg[..., :3] = np.clip(col, 0, 1) * a[..., None] + reg[..., :3] * (1 - a[..., None])
    reg[..., 3] = a + reg[..., 3] * (1 - a)


def shade_ellipse(buf, cx, cy, rx, ry, base, angle=0.0, **kw):
    """A flattened lit ellipsoid (leaves, blades)."""
    h, w, _ = buf.shape
    rr = max(rx, ry) + 2
    x0 = max(0, int(cx - rr)); x1 = min(w, int(cx + rr + 1))
    y0 = max(0, int(cy - rr)); y1 = min(h, int(cy + rr + 1))
    if x1 <= x0 or y1 <= y0:
        return
    yy, xx = np.mgrid[y0:y1, x0:x1]
    ca, sa = math.cos(angle), math.sin(angle)
    ux = ((xx - cx) * ca + (yy - cy) * sa) / rx
    uy = (-(xx - cx) * sa + (yy - cy) * ca) / ry
    d2 = ux * ux + uy * uy
    if not (d2 <= 1.0).any():
        return
    nz = np.sqrt(np.clip(1.0 - d2, 0, 1))
    # normal of the flattened body, rotated back
    nx = (ux * ca - uy * sa)
    ny = (ux * sa + uy * ca)
    lam = np.clip(nx * LIGHT[0] + ny * LIGHT[1] + nz * LIGHT[2], 0, 1)
    sp = np.clip(nx * HALF[0] + ny * HALF[1] + nz * HALF[2], 0, 1) ** 22
    rim = np.clip(1.0 - nz, 0, 1) ** 2.0
    shade = (0.28 + 0.62 * lam) * kw.get("ao", 1.0)
    base = np.asarray(base, dtype=np.float32) / 255.0
    col = (base * shade[..., None]
           + np.asarray(kw.get("rimcol", (0.62, 0.72, 0.95))) * (rim * 0.34)[..., None]
           + np.asarray(kw.get("specol", (1, 1, 1))) * (sp * kw.get("spec", 0.22))[..., None])
    cov = np.clip((1.0 - np.sqrt(d2)) * min(rx, ry) * 0.9 + 0.5, 0, 1)
    a = cov
    reg = buf[y0:y1, x0:x1]
    reg[..., :3] = np.clip(col, 0, 1) * a[..., None] + reg[..., :3] * (1 - a[..., None])
    reg[..., 3] = a + reg[..., 3] * (1 - a)


def finish(buf, path, blur=1.1):
    img = Image.fromarray((np.clip(buf, 0, 1) * 255).astype(np.uint8), "RGBA")
    if blur > 0:
        r, g, b, a = img.split()
        rgb = Image.merge("RGB", (r, g, b)).filter(ImageFilter.GaussianBlur(blur))
        a = a.filter(ImageFilter.GaussianBlur(blur * 0.5))
        img = Image.merge("RGBA", (*rgb.split(), a))
    img.save(path)
    print("baked", os.path.relpath(path, ROOT), img.size)


# --------------------------------------------------------------------------- logo

def bake_logo():
    src = Image.open(SRC).convert("RGB")
    lum = np.asarray(src, dtype=np.float32) / 255.0
    lum = lum[..., 0] * 0.30 + lum[..., 1] * 0.59 + lum[..., 2] * 0.11
    # the plate catches light (lum >= ~0.05); the studio black stays transparent
    alpha = np.clip((lum - 0.014) / 0.030, 0, 1)
    a_img = Image.fromarray((alpha * 255).astype(np.uint8), "L")
    a_img = a_img.filter(ImageFilter.GaussianBlur(0.8))
    out = src.convert("RGBA")
    out.putalpha(a_img)
    bbox = a_img.point(lambda p: 255 if p > 8 else 0).getbbox()
    if bbox:
        m = 12
        bbox = (max(0, bbox[0] - m), max(0, bbox[1] - m), min(out.width, bbox[2] + m), min(out.height, bbox[3] + m))
        out = out.crop(bbox)
    # square canvas with margin
    s = max(out.size)
    canv = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    canv.paste(out, ((s - out.width) // 2, (s - out.height) // 2))
    canv = canv.resize((1024, 1024), Image.LANCZOS)
    canv.save(os.path.join(OUT, "logo.png"))
    print("baked logo.png", canv.size)


# --------------------------------------------------------------------------- flowers

def bake_head(name, seed, florets, tilt=0.0, bud=False):
    size = 640
    buf = np.zeros((size, size, 4), dtype=np.float32)
    rng = np.random.default_rng(seed)
    R = size * 0.335
    cx = cy = size * 0.52
    balls = []
    rings = [(16, 0.98, -0.16, 0.235), (12, 0.70, -0.44, 0.205), (8, 0.40, -0.68, 0.170)]
    if bud:
        rings = [(10, 0.72, -0.10, 0.26), (7, 0.42, -0.40, 0.22)]
    for ri, (count, ringr, yoff, fr) in enumerate(rings):
        for i in range(count):
            a = i / count * 2 * math.pi + ri * 0.53 + rng.uniform() * 0.12
            dx = math.cos(a) * ringr * R
            dy = yoff * R + math.sin(a) * ringr * R * 0.40
            rr = fr * R * (0.92 + 0.16 * rng.uniform())
            ao = 1.06 - 0.22 * ri + 0.05 * rng.uniform()
            warm = 1.0 if ri < 2 else 1.0
            base = (236 - ri * 6, 243 - ri * 6, 253 - ri * 4)
            if rng.uniform() < 0.07:
                base = (248, 241, 224)   # a warm floret here and there
            balls.append((dx, dy, rr, ao, base, warm))
    # a couple of tiny crown buds
    for i in range(5 if not bud else 3):
        a = rng.uniform() * 2 * math.pi
        balls.append((math.cos(a) * R * 0.18, -R * (0.70 + 0.14 * rng.uniform()), R * 0.085,
                      1.1, (244, 248, 255), 1))
    # tilt the whole head a touch
    ct, st = math.cos(tilt), math.sin(tilt)
    for b in balls:
        x, y = b[0] * ct - b[1] * st, b[0] * st + b[1] * ct
        shade_ball(buf, cx + x, cy + y, b[2], b[4], ao=b[3])
    finish(buf, os.path.join(OUT, name), blur=1.0)


def bake_stem():
    w, h = 224, 768
    buf = np.zeros((h, w, 4), dtype=np.float32)
    x0, y0 = w * 0.5, h * 0.98
    x1, y1 = w * 0.46, h * 0.03
    n = 120
    for i in range(n):
        t = i / (n - 1)
        x = x0 + (x1 - x0) * t + math.sin(t * 1.8) * w * 0.05
        y = y0 + (y1 - y0) * t
        r = w * (0.055 - 0.016 * t)
        shade_ellipse(buf, x, y, r, r * 1.15, (62, 92, 132), angle=0, spec=0.18)
    # two leaves
    for k in range(26):
        u = k / 25
        shade_ellipse(buf, w * 0.42 - u * w * 0.22, h * 0.52 - u * h * 0.10, w * 0.24 * (0.35 + 0.65 * math.sin(min(1, 0.15 + u) * math.pi)), w * 0.070 * (0.4 + 0.6 * math.sin(min(1, 0.15 + u) * math.pi)), (72, 104, 140), angle=-0.55, spec=0.16)
        shade_ellipse(buf, w * 0.52 + u * w * 0.18, h * 0.34 - u * h * 0.09, w * 0.20 * (0.35 + 0.65 * math.sin(min(1, 0.15 + u) * math.pi)), w * 0.062 * (0.4 + 0.6 * math.sin(min(1, 0.15 + u) * math.pi)), (66, 96, 132), angle=-2.55, spec=0.16)
    finish(buf, os.path.join(OUT, "stem.png"), blur=1.0)


def bake_grass(name, seed):
    size = 320
    buf = np.zeros((size, size, 4), dtype=np.float32)
    rng = np.random.default_rng(seed)
    for b in range(7):
        x = size * (0.2 + 0.6 * rng.uniform())
        y = size * 0.97
        ln = size * (0.38 + 0.42 * rng.uniform())
        lean = (rng.uniform() - 0.5) * 0.7
        segs = 42
        for i in range(segs):
            t = i / (segs - 1)
            bx = x + lean * ln * t * t + math.sin(t * 2.2 + b) * size * 0.02
            by = y - ln * t
            r = size * 0.016 * (1 - 0.72 * t) + size * 0.0035
            col = (38 + int(26 * t), 62 + int(30 * t), 100 + int(38 * t))
            shade_ellipse(buf, bx, by, r, r * 1.9, col, spec=0.12)
    finish(buf, os.path.join(OUT, name), blur=0.9)


if __name__ == "__main__":
    bake_logo()
    bake_head("head_a.png", 11, 22)
    bake_head("head_b.png", 23, 18, tilt=0.12)
    bake_head("head_c.png", 37, 14, tilt=-0.10)
    bake_head("head_d.png", 51, 8, bud=True)
    bake_stem()
    bake_grass("grass_a.png", 61)
    bake_grass("grass_b.png", 73)
    bake_grass("grass_c.png", 89)
