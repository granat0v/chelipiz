"""Renders the Santa hat that sits on the corner of the main menu logo into
src/client/resources/assets/aquamarine2/textures/gui/santa_hat.png.

The hat is modelled, not painted: the red body is a swept tube along a bent centre line (its cross-section gives
the normal for the light), the fur band and the pompom are noisy fluffy volumes with their own soft shading,
and the band casts a soft shadow onto the body. Supersampled 3x, straight alpha.

    python art/menu/santa_hat.py
"""
import os

import numpy as np
from PIL import Image

S = 3
N = 160 * S
OUT = os.path.join(os.path.dirname(__file__), "..", "..", "src", "client", "resources", "assets", "aquamarine2",
                   "textures", "gui", "santa_hat.png")
rng = np.random.default_rng(11)

yy, xx = np.mgrid[0:N, 0:N].astype(np.float64) / S  # in 160-unit space


def value_noise(scale, seed):
    g = np.random.default_rng(seed).random((int(160 / scale) + 3, int(160 / scale) + 3))
    gx = xx / scale
    gy = yy / scale
    x0 = np.floor(gx).astype(int)
    y0 = np.floor(gy).astype(int)
    fx = gx - x0
    fy = gy - y0
    fx = fx * fx * (3 - 2 * fx)
    fy = fy * fy * (3 - 2 * fy)
    a = g[y0, x0]
    b = g[y0, x0 + 1]
    c = g[y0 + 1, x0]
    d = g[y0 + 1, x0 + 1]
    return (a * (1 - fx) + b * fx) * (1 - fy) + (c * (1 - fx) + d * fx) * fy


def fbm(scale, seed, octaves=4):
    out = np.zeros_like(xx)
    amp = 0.5
    for o in range(octaves):
        out += value_noise(scale / (2 ** o), seed + o) * amp
        amp *= 0.5
    return out


def bezier(p0, p1, p2, p3, t):
    u = 1 - t
    return (u ** 3)[:, None] * p0 + (3 * u * u * t)[:, None] * p1 + (3 * u * t * t)[:, None] * p2 + (t ** 3)[:, None] * p3


# ---------------------------------------------------------------- the red body: a swept, tapering tube
p0 = np.array([62.0, 118.0])   # middle of the band
p1 = np.array([70.0, 62.0])
p2 = np.array([104.0, 22.0])
p3 = np.array([136.0, 52.0])   # tip, bent over to the right
ts = np.linspace(0, 1, 260)
centre = bezier(p0, p1, p2, p3, ts)
radius = 40.0 * (1 - ts) ** 1.05 + 3.2 * ts

best_d = np.full(xx.shape, 1e9)   # signed distance to the swept surface (negative inside)
best_s = np.zeros_like(xx)        # across-section coordinate -1..1
best_t = np.zeros_like(xx)
for i in range(len(ts)):
    cx, cy = centre[i]
    r = radius[i]
    dx = xx - cx
    dy = yy - cy
    dist = np.sqrt(dx * dx + dy * dy)
    d = dist - r
    better = d < best_d
    if i + 1 < len(ts):
        tx, ty = centre[i + 1] - centre[i]
    else:
        tx, ty = centre[i] - centre[i - 1]
    tl = np.hypot(tx, ty) + 1e-9
    nx, ny = -ty / tl, tx / tl  # across direction
    s = (dx * nx + dy * ny) / max(r, 1e-6)
    best_d = np.where(better, d, best_d)
    best_s = np.where(better, s, best_s)
    best_t = np.where(better, ts[i], best_t)

body = np.clip(0.5 - best_d * S * 0.5, 0, 1)
# the body ends inside the fur band
body *= np.clip((126.0 - yy) * S * 0.5, 0, 1)
s = np.clip(best_s, -1, 1)
# normal of the round cross-section, light from the upper left and a little in front
nz = np.sqrt(np.clip(1 - s * s, 0, 1))
light = np.array([-0.55, -0.45, 0.70])
light /= np.linalg.norm(light)
# the across axis turns along the curve; approximate its screen direction from the centre line tangent
tan = np.gradient(centre, axis=0)
ang = np.arctan2(tan[:, 1], tan[:, 0])
ang_px = np.interp(best_t, ts, ang)
ax = -np.sin(ang_px)
ay = np.cos(ang_px)
nxp = s * ax
nyp = s * ay
diff = np.clip(nxp * light[0] + nyp * light[1] + nz * light[2], 0, 1)
# velvet: a soft sheen at grazing angles and a fine fabric grain
sheen = (1 - nz) ** 2.2 * 0.35
grain = (fbm(1.6, 3, 2) - 0.5) * 0.10
# folds where the hat bends over: soft dark creases across the tube
fold = np.exp(-((best_t - 0.58) / 0.09) ** 2) * (0.5 + 0.5 * np.sin(best_s * 3.0 + best_t * 40.0)) * 0.35
red_dark = np.array([0.36, 0.03, 0.07])
red_mid = np.array([0.78, 0.07, 0.13])
red_hi = np.array([0.98, 0.33, 0.33])
k = np.clip(diff * 1.05 + grain - fold, 0, 1)[..., None]
col_body = np.where(k < 0.6, red_dark + (red_mid - red_dark) * (k / 0.6), red_mid + (red_hi - red_mid) * ((k - 0.6) / 0.4))
col_body = col_body + sheen[..., None] * np.array([1.0, 0.55, 0.55])

# ---------------------------------------------------------------- the fur band: a fluffy, slightly curved roll
band_cx, band_cy = 62.0, 122.0
bx = xx - band_cx
by = yy - band_cy - 0.0042 * bx * bx      # curves down at the ends like a band around a head
fluff_edge = (fbm(4.0, 21, 3) - 0.5) * 4.2 + (fbm(1.2, 27, 2) - 0.5) * 1.6
# a capsule: half length 38, half height 12, with tufts along the outline
band_d = np.hypot(np.maximum(np.abs(bx) - 38.0, 0), by) - 12.0 + fluff_edge
band = np.clip(0.5 - band_d * S * 0.35, 0, 1)
by = by / 12.0
band_n = np.clip(-by, -1, 1)
band_shade = 0.55 + 0.45 * np.clip(band_n * 0.75 + 0.35, 0, 1) * np.clip(1.0 - np.maximum(np.abs(bx) - 30.0, 0) / 14.0, 0.55, 1)
fur = value_noise(0.9, 31) * 0.5 + fbm(2.6, 33, 3) * 0.5
band_col = np.array([0.97, 0.97, 1.0])[None, None, :] * (band_shade * (0.80 + 0.32 * fur))[..., None]
band_col = band_col * np.array([1.0, 1.0, 1.0]) + (1 - band_shade)[..., None] * np.array([-0.10, -0.06, 0.02])

# the band's soft shadow on the body, just above it
shadow = np.exp(-np.clip((band_cy - 14.0 - yy), 0, None) / 6.0) * (yy < band_cy) * 0.55
col_body *= (1 - shadow)[..., None]

# ---------------------------------------------------------------- the pompom
pcx, pcy, pr = 138.0, 62.0, 15.0
pd = np.hypot(xx - pcx, yy - pcy)
pfl = (fbm(3.0, 41, 3) - 0.5) * 0.32
pom = np.clip(0.5 - (pd / pr - 1.0 + pfl) * pr * S * 0.35, 0, 1)
pnx = (xx - pcx) / pr
pny = (yy - pcy) / pr
pnz = np.sqrt(np.clip(1 - pnx ** 2 - pny ** 2, 0, 1))
pdiff = np.clip(pnx * light[0] + pny * light[1] + pnz * light[2], 0, 1)
pfur = fbm(1.6, 47, 3)
pom_col = np.array([0.98, 0.98, 1.0])[None, None, :] * (0.55 + 0.45 * pdiff + 0.12 * (pfur - 0.5))[..., None]
pom_col += (1 - pdiff)[..., None] * np.array([-0.08, -0.05, 0.03])

# ---------------------------------------------------------------- composite, back to front
rgb = np.zeros((N, N, 3))
alpha = np.zeros((N, N))


def over(c, a):
    global rgb, alpha
    a3 = a[..., None]
    rgb = c * a3 + rgb * (1 - a3)
    alpha = a + alpha * (1 - a)


# a faint contact shadow under everything (it sits on the logo)
cs = np.exp(-(((xx - 62) / 58) ** 2 + ((yy - 136) / 9) ** 2)) * 0.35
over(np.zeros((N, N, 3)), cs)
over(np.clip(col_body, 0, 1), body)
over(np.clip(pom_col, 0, 1), pom)
over(np.clip(band_col, 0, 1), band)

# straight alpha: undo the premultiplication of the composite
out_rgb = np.where(alpha[..., None] > 1e-4, rgb / np.maximum(alpha[..., None], 1e-4), 0)
img = np.dstack([np.clip(out_rgb, 0, 1) * 255, np.clip(alpha, 0, 1) * 255]).astype(np.uint8)
# downsample premultiplied (no dark fringes), then back to straight alpha
pm = np.dstack([np.clip(rgb, 0, 1), np.clip(alpha, 0, 1)]).reshape(160, S, 160, S, 4).mean(axis=(1, 3))
# a jaunty tilt to the right, rotated while premultiplied
pm = np.pad(pm, ((24, 24), (24, 24), (0, 0)))
pm8 = Image.fromarray((pm * 255).astype(np.uint8), "RGBA").rotate(-16, resample=Image.BICUBIC)
pm = np.asarray(pm8).astype(np.float64) / 255.0
a_ = pm[..., 3:4]
st = np.where(a_ > 1e-4, pm[..., :3] / np.maximum(a_, 1e-4), 0)
img = np.dstack([np.clip(st, 0, 1) * 255, a_ * 255]).astype(np.uint8)
Image.fromarray(img, "RGBA").save(OUT)  # 208 x 208
print("wrote", os.path.abspath(OUT))
