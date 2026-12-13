"""Renders the art of the new main-menu intro into
src/client/resources/assets/aquamarine2/textures/gui/menu/:

- logo_metal.png   the Aquamarine mark as dark beveled metal with rim light (from gen/logo_sdf.bin),
- ink_0..2.png     black paint splats that stain the white opening screen (watercolor logic of a real
                   splat: an organic body, flung tendrils, satellite droplets, feathered edges),
- pixel_flower.png the glitchy pixel flower that sweeps the black screen between the ink and the path.

Everything is modelled from noise and distance fields with fixed seeds, so the art is reproducible
and no two splats look alike. Supersampled 2x where it matters, straight alpha.

    python art/menu/make_intro_art.py
"""
import math
import os

import numpy as np
from PIL import Image

HERE = os.path.dirname(__file__)
GEN = os.path.join(HERE, "gen")
OUT = os.path.join(HERE, "..", "..", "src", "client", "resources", "assets", "aquamarine2",
                   "textures", "gui", "menu")


# ------------------------------------------------------------------ noise helpers

def value_noise(h, w, scale, seed):
    """Bilinear value noise on a h x w grid, cells of `scale` pixels."""
    rng = np.random.default_rng(seed)
    gh, gw = int(h / scale) + 3, int(w / scale) + 3
    g = rng.random((gh, gw))
    yy, xx = np.mgrid[0:h, 0:w].astype(np.float64)
    gy = yy / scale
    gx = xx / scale
    y0 = np.floor(gy).astype(int)
    x0 = np.floor(gx).astype(int)
    fy = gy - y0
    fx = gx - x0
    fy = fy * fy * (3 - 2 * fy)
    fx = fx * fx * (3 - 2 * fx)
    a = g[y0, x0]
    b = g[y0, x0 + 1]
    c = g[y0 + 1, x0]
    d = g[y0 + 1, x0 + 1]
    return (a * (1 - fx) + b * fx) * (1 - fy) + (c * (1 - fx) + d * fx) * fy


def fbm(h, w, scale, seed, octaves=4):
    s = 0.0
    amp = 1.0
    total = 0.0
    for o in range(octaves):
        s += amp * value_noise(h, w, scale / (1.6 ** o), seed + o * 71)
        total += amp
        amp *= 0.55
    return s / total


# ------------------------------------------------------------------ ink splats

def ink_splat(seed, N=512, S=2):
    """One black paint splat: organic body with lobes, flung tendrils and satellite droplets."""
    n = N * S
    rng = np.random.default_rng(seed)
    yy, xx = np.mgrid[0:n, 0:n].astype(np.float64) / S
    cx = cy = N * 0.5
    dx = xx - cx
    dy = yy - cy
    r = np.hypot(dx, dy)
    ang = np.arctan2(dy, dx)

    # body: radius modulated by angular noise -> irregular lobes like a real splat
    lobes = np.zeros_like(ang)
    for k, amp in ((2.0, 0.13), (3.0, 0.11), (5.0, 0.07), (7.0, 0.045), (11.0, 0.028), (17.0, 0.016),
                   (23.0, 0.010), (31.0, 0.006)):
        lobes += amp * np.sin(ang * k + rng.random() * math.tau)
    R = N * (0.27 + 0.05 * rng.random())
    edge = R * (1.0 + lobes)

    # crisp watercolor rim with a faint inner mottle
    mottle = fbm(n, n, 22 * S, seed + 500)
    rim = (edge - r) / (R * 0.022)
    body = np.clip(rim, 0.0, 1.0)
    body = body * body * (3 - 2 * body)
    alpha = body * (0.93 + 0.07 * mottle)

    # tendrils: flung chains of droplets that merge into a streak, like real splash arms
    for _ in range(int(5 + rng.random() * 3)):
        th = rng.random() * math.tau
        length = R * (1.2 + 0.7 * rng.random())
        curve = (rng.random() - 0.5) * 1.3
        bx = cx + math.cos(th) * R * 0.55
        by = cy + math.sin(th) * R * 0.55
        steps = int(9 + rng.random() * 7)
        for i in range(steps):
            tt = i / (steps - 1.0)
            wob = math.sin(tt * 5.0 + rng.random() * 0.4) * 0.06 * length
            lx = bx + math.cos(th) * length * tt - math.sin(th) * curve * tt * tt * length * 0.45 + math.cos(th + 1.57) * wob
            ly = by + math.sin(th) * length * tt + math.cos(th) * curve * tt * tt * length * 0.45 + math.sin(th + 1.57) * wob
            br = R * (0.16 * (1.0 - tt) ** 1.25 + 0.012)
            d = np.hypot(xx - lx, yy - ly)
            m = np.clip((br - d) / (br * 0.5 + 0.6), 0, 1)
            m = m * m * (3 - 2 * m)
            alpha = np.maximum(alpha, m * (0.82 + 0.12 * mottle))

    # soft watercolor bleed just outside the rim
    bleed = np.clip((edge + R * 0.045 - r) / (R * 0.055), 0.0, 1.0) * (1.0 - body)
    alpha = np.maximum(alpha, bleed * (0.16 + 0.12 * mottle))

    # satellite droplets and fine specks around the body
    for _ in range(int(11 + rng.random() * 8)):
        th = rng.random() * math.tau
        dist = R * (1.12 + 0.8 * rng.random())
        bx = cx + math.cos(th) * dist
        by = cy + math.sin(th) * dist
        br = R * (0.014 + 0.05 * rng.random() ** 2)
        d = np.hypot(xx - bx, yy - by)
        m = np.clip((br - d) / max(0.5, br * 0.22), 0, 1)
        m = m * m * (3 - 2 * m)
        alpha = np.maximum(alpha, m * 0.95)
    for _ in range(int(16 + rng.random() * 10)):
        th = rng.random() * math.tau
        dist = R * (1.02 + 1.1 * rng.random())
        bx = cx + math.cos(th) * dist
        by = cy + math.sin(th) * dist
        d = np.hypot(xx - bx, yy - by)
        alpha = np.maximum(alpha, np.clip((1.5 * S - d) / (0.9 * S), 0, 1) * 0.9)

    alpha = np.clip(alpha, 0.0, 1.0)
    img = np.zeros((n, n, 4), dtype=np.uint8)
    img[..., 0:3] = (7, 7, 10)
    img[..., 3] = (alpha * 255).astype(np.uint8)
    return Image.fromarray(img, "RGBA").resize((N, N), Image.LANCZOS)


# ------------------------------------------------------------------ pixel flower

def pixel_flower(N=64):
    """The glitch flower: chunky pixels, warm white core with amber and ember streaks, like a
    badly decoded photo of a blossom. Diagonal composition: stem down-left, bloom up-right."""
    rng = np.random.default_rng(7)
    cells = np.zeros((N, N, 4), dtype=np.float64)  # rgba 0..1

    def put(x, y, col, a=1.0):
        x = int(x)
        y = int(y)
        if 0 <= x < N and 0 <= y < N:
            cells[y, x, 0:3] = col
            cells[y, x, 3] = max(cells[y, x, 3], a)

    white = np.array([1.0, 0.97, 0.90])
    cream = np.array([1.0, 0.88, 0.66])
    amber = np.array([1.0, 0.68, 0.30])
    ember = np.array([0.96, 0.42, 0.14])
    red = np.array([0.82, 0.22, 0.10])

    def mottle(t):
        """Warm ramp with dithered cells, like the reference's pointillist pixels."""
        r = rng.random()
        if t < 0.30:
            return white * (0.97 + 0.03 * r) if r > 0.12 else cream
        if t < 0.58:
            return cream * (0.95 + 0.05 * r) if r > 0.22 else white
        if t < 0.80:
            return amber * (0.92 + 0.08 * r) if r > 0.25 else cream
        return ember if r > 0.35 else red

    # stem: a thick diagonal of warm cells with bright core
    for i in range(48):
        t = i / 47.0
        x = 7 + t * 27
        y = 58 - t * 23 + 2.0 * math.sin(t * 6.0)
        for w in range(-2, 3):
            col = mottle(0.45 + 0.25 * abs(w) / 2.5)
            put(x + w, y, col)
            put(x + w, y + 1, col * (0.82 + 0.12 * rng.random()))

    # leaves: chunky pads along the stem
    for (lx, ly, dx, dy, ln) in ((16, 50, -1, -1, 10), (23, 42, 1, -1, 9), (11, 55, -1, 0, 8)):
        for i in range(ln):
            t = i / ln
            wide = int(2.6 * math.sin(math.pi * min(1.0, t * 1.15)) + 1)
            for w in range(-wide, wide + 1):
                put(lx + dx * i, ly + dy * i * 0.85 + w, mottle(0.55 + 0.35 * t))

    # bloom: six petals as fleshy pixel pads radiating up-right from (33, 27)
    px, py = 33, 27
    for a_deg, ln, tip in ((-162, 15, True), (-126, 20, False), (-92, 23, False),
                           (-58, 20, False), (-24, 16, True), (12, 12, True)):
        a = math.radians(a_deg)
        for i in range(ln):
            t = i / ln
            # pad width: swells in the middle, rounds off at the tip
            thick = 1.2 + 3.4 * math.sin(math.pi * min(1.0, 0.12 + t * 0.95)) * (1.0 - 0.45 * t)
            x = px + math.cos(a) * i * 1.5
            y = py + math.sin(a) * i * 1.5
            for w in range(-int(thick), int(thick) + 1):
                col = mottle(min(1.0, t * 0.9 + 0.18 * abs(w) / (thick + 1) + (0.10 if tip else 0.0)))
                put(x - math.sin(a) * w, y + math.cos(a) * w, col)

    # bright dense core of the bloom
    for i in range(120):
        th = rng.random() * math.tau
        rr = rng.random() ** 0.55 * 6.0
        put(px + math.cos(th) * rr, py + math.sin(th) * rr * 0.92, mottle(0.05 + 0.2 * rr / 6.0))

    # ember streaks flowing through the lower petals, like the reference
    for i in range(26):
        t = i / 25.0
        put(px - 14 + t * 12 + 2 * math.sin(t * 8), py + 12 + t * 14, mottle(0.85))
        put(px - 15 + t * 11, py + 13 + t * 15, mottle(0.9))

    # glitch: shifted scanline slices and stray hot pixels
    for _ in range(5):
        y0 = int(rng.random() * N)
        hgt = int(1 + rng.random() * 3)
        shift = int((rng.random() - 0.5) * 8)
        cells[y0:y0 + hgt] = np.roll(cells[y0:y0 + hgt], shift, axis=1)
    for _ in range(30):
        x = int(rng.random() * N)
        y = int(rng.random() * N)
        if cells[y, x, 3] > 0.2:
            cells[y, x, 0:3] = np.clip(cells[y, x, 0:3] * (1.08 + 0.3 * rng.random()), 0, 1)

    img = np.zeros((N, N, 4), dtype=np.uint8)
    img[..., 0:3] = (np.clip(cells[..., 0:3], 0, 1) * 255).astype(np.uint8)
    img[..., 3] = (cells[..., 3] * 255).astype(np.uint8)
    return Image.fromarray(img, "RGBA")


# ------------------------------------------------------------------ metal logo

def logo_metal(N=512, S=2):
    """The mark as dark beveled metal: the glyph is a fat rounded stroke, so the surface is a
    tube running along it (normals from the dome height), key light from above giving broad
    sweeps along the tube tops, a cool rim on the right, faint hairline scratches."""
    src = np.frombuffer(open(os.path.join(GEN, "logo_sdf.bin"), "rb").read(), dtype=np.uint8)
    field = Image.fromarray(src.reshape(160, 160), "L").resize((N * S, N * S), Image.BICUBIC)
    v = np.asarray(field, dtype=np.float64) / 255.0
    s = (0.5 - v) * 0.6  # >0 inside the stroke, 0 on the edge

    coverage = np.clip(s / 0.004, 0.0, 1.0)

    # rounded tube across the stroke: t = 0 at the edge, 1 on the medial line
    w = max(0.02, float(np.percentile(s, 99.5)))
    t = np.clip(s / w, 0.0, 1.0)
    h = np.sqrt(np.clip(1.0 - (1.0 - t) ** 2, 0.0, 1.0))
    # smooth the dome a little so the highlights sweep instead of speckling
    hs = h.copy()
    for _ in range(2):
        hs = (hs + np.roll(hs, 1, 0) + np.roll(hs, -1, 0) + np.roll(hs, 1, 1) + np.roll(hs, -1, 1)) / 5.0

    # the tube height in pixels: half the stroke width, so the slopes read at this resolution
    unit = (N * S) / 2.0  # pixels per logo unit
    gy, gx = np.gradient(hs * w * unit * 0.62)
    nl = np.sqrt(gx * gx + gy * gy + 1.0)
    nx, ny, nz = -gx / nl, -gy / nl, 1.0 / nl

    # brushed streaks: barely-there anisotropic variation along the faces
    streak = (value_noise(N * S, N * S, 2.5 * S, 12) - 0.5) * 0.018 + \
             (value_noise(N * S, N * S, 60 * S, 13) - 0.5) * 0.03

    def light(lx, ly, lz, power, strength, tint):
        l = math.sqrt(lx * lx + ly * ly + lz * lz)
        lx, ly, lz = lx / l, ly / l, lz / l
        hx, hy, hz = lx, ly, lz + 1.0
        hl = math.sqrt(hx * hx + hy * hy + hz * hz)
        spec = np.maximum(nx * hx / hl + ny * hy / hl + nz * hz / hl, 0.0) ** power
        diff = np.maximum(nx * lx + ny * ly + nz * lz, 0.0)
        return (spec * strength)[..., None] * np.array(tint), diff * strength

    base = np.array([0.052, 0.056, 0.072])
    top_grad = 1.0 - 0.30 * (np.mgrid[0:N * S, 0:N * S][0] / (N * S))
    col = base[None, None, :] * (0.8 + 0.5 * top_grad)[..., None] * (1.0 + streak)[..., None]

    s1, d1 = light(-0.30, -0.88, 0.42, 16.0, 0.75, (1.0, 0.98, 0.93))    # broad key from above
    s2, d2 = light(-0.30, -0.88, 0.42, 90.0, 0.85, (1.0, 1.0, 1.0))      # tight core highlight
    s3, d3 = light(0.82, -0.18, 0.38, 22.0, 0.30, (0.60, 0.74, 1.0))     # cool rim from the right
    s4, d4 = light(-0.10, 0.85, 0.30, 12.0, 0.10, (0.9, 0.88, 1.0))      # faint bounce below
    col = col + s1 + s2 + s3 + s4
    col = col + (d1 * 0.30 + d2 * 0.10 + d3 * 0.10)[..., None] * np.array([0.13, 0.14, 0.19])

    # hairline scratches across the faces
    scr = np.zeros((N * S, N * S))
    rng = np.random.default_rng(3)
    for _ in range(18):
        x0, y0 = rng.random() * N * S, rng.random() * N * S
        ang = rng.random() * math.tau
        ln = (40 + rng.random() * 160) * S
        steps = int(ln)
        ca, sa = math.cos(ang), math.sin(ang)
        ii = np.arange(steps)
        xs = np.clip((x0 + ca * ii).astype(int), 0, N * S - 1)
        ys = np.clip((y0 + sa * ii).astype(int), 0, N * S - 1)
        scr[ys, xs] = np.maximum(scr[ys, xs], 0.045 * (1 - ii / steps))
    col = col + scr[..., None] * np.array([0.85, 0.88, 1.0])

    col = np.clip(col, 0.0, 1.0)
    out = np.zeros((N * S, N * S, 4), dtype=np.uint8)
    out[..., 0:3] = (col * 255).astype(np.uint8)
    out[..., 3] = (coverage * 255).astype(np.uint8)
    return Image.fromarray(out, "RGBA").resize((N, N), Image.LANCZOS)


def main():
    os.makedirs(OUT, exist_ok=True)
    print("logo_metal ...")
    logo_metal().save(os.path.join(OUT, "logo_metal.png"))
    for i in range(3):
        print(f"ink_{i} ...")
        ink_splat(101 + i * 37).save(os.path.join(OUT, f"ink_{i}.png"))
    print("pixel_flower ...")
    pixel_flower().save(os.path.join(OUT, "pixel_flower.png"))
    print("done ->", OUT)


if __name__ == "__main__":
    main()
