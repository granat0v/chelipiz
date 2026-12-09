"""Keys the generated hand-with-phone render (art/menu/gen/hand_phone_a.png) for the main menu.

Background: flat magenta -> alpha (with despill and un-mixing of the edge pixels).
Screen: flat green -> a separate mask; the shader maps the phone display into it through a homography fitted to
the four corners printed at the end (pixel coordinates of the cropped image, top-left origin).
Outputs src/client/resources/assets/aquamarine2/menu/hand_phone.png (RGBA) and hand_screen.png (L).
"""
import numpy as np
from PIL import Image

SRC = 'art/menu/gen/hand_phone_a.png'
OUT = 'src/client/resources/assets/aquamarine2/menu/'

im = np.asarray(Image.open(SRC).convert('RGB')).astype(np.float64)
R, G, B = im[..., 0], im[..., 1], im[..., 2]
bg = np.median(im[:40, :40].reshape(-1, 3), axis=0)

# magenta key: how far min(R,B) rises above G, relative to the background's
m = np.minimum(R, B) - G
mb = np.minimum(bg[0], bg[2]) - bg[1]
alpha = 1.0 - np.clip((m - 18.0) / (mb * 0.72 - 18.0), 0.0, 1.0)
# un-mix the background from the edge pixels
a = np.maximum(alpha, 1e-3)[..., None]
col = (im - (1.0 - a) * bg[None, None, :]) / a
col = np.clip(col, 0, 255)
# despill: no pixel of the subject is magenta-ish
mm = np.minimum(col[..., 0], col[..., 2])
over = np.maximum(mm - col[..., 1] - 6.0, 0.0)
col[..., 2] = np.where(over > 0, np.minimum(col[..., 2], col[..., 1] + 6.0 + (col[..., 0] - col[..., 1]) * 0.55), col[..., 2])

# green screen
g = G - np.maximum(R, B)
screen = np.clip((g - 40.0) / 140.0, 0.0, 1.0)
# grow the mask by a pixel so no green fringe is left, then grey the fringe
from PIL import ImageFilter
sm = Image.fromarray((screen * 255).astype(np.uint8)).filter(ImageFilter.MaxFilter(5))
screen2 = np.asarray(sm).astype(np.float64) / 255.0
gg = col[..., 1] - np.maximum(col[..., 0], col[..., 2])
fix = (gg > 4) & (screen2 > 0)
lum = (col[..., 0] * 0.3 + col[..., 1] * 0.59 + col[..., 2] * 0.11)
for c in range(3):
    col[..., c] = np.where(fix, np.minimum(lum, 40.0), col[..., c])
alpha = np.maximum(alpha, screen2)

# corners: lines fitted to the middle of each edge of the mask, intersected
mask = screen > 0.5
rows = np.nonzero(mask.any(1))[0]
cols = np.nonzero(mask.any(0))[0]
def fit(u, v):
    k = len(u)
    sl = slice(int(k * 0.15), int(k * 0.85))
    return np.polyfit(u[sl], v[sl], 1)
lx = np.array([np.nonzero(mask[r])[0].min() for r in rows], dtype=float)
rx = np.array([np.nonzero(mask[r])[0].max() + 1 for r in rows], dtype=float)
ty = np.array([np.nonzero(mask[:, c])[0].min() for c in cols], dtype=float)
by = np.array([np.nonzero(mask[:, c])[0].max() + 1 for c in cols], dtype=float)
L = fit(rows.astype(float), lx)   # x = a*y + b
Rr = fit(rows.astype(float), rx)
T = fit(cols.astype(float), ty)   # y = a*x + b
Bb = fit(cols.astype(float), by)
def cross(xl, yl):
    # x = xl[0]*y + xl[1], y = yl[0]*x + yl[1]
    y = (yl[0] * xl[1] + yl[1]) / (1 - yl[0] * xl[0])
    return np.array([xl[0] * y + xl[1], y])
tl = cross(L, T)
tr = cross(Rr, T)
br = cross(Rr, Bb)
bl = cross(L, Bb)

# colour under transparent pixels: bled outward from the subject, so mipmaps and filtering do not pull in garbage
def box(img, r):
    out = img.copy()
    for axis in (0, 1):
        c = np.cumsum(np.pad(out, [(r + 1, r) if i == axis else (0, 0) for i in range(out.ndim)], mode='edge'), axis=axis)
        sl_hi = [slice(None)] * out.ndim
        sl_lo = [slice(None)] * out.ndim
        sl_hi[axis] = slice(2 * r + 1, None)
        sl_lo[axis] = slice(0, -2 * r - 1)
        out = (c[tuple(sl_hi)] - c[tuple(sl_lo)]) / (2 * r + 1)
    return out
w = (alpha > 0.5).astype(np.float64)
fill = col.copy()
known = w.copy()
for r in (2, 4, 8, 16, 32):
    num = box(fill * known[..., None], r)
    den = box(known, r)[..., None]
    est = num / np.maximum(den, 1e-6)
    upd = (known < 0.5) & (den[..., 0] > 1e-4)
    fill[upd] = est[upd]
    known = np.maximum(known, upd.astype(np.float64))
edge = alpha < 0.5
col[edge] = fill[edge] * (1 - alpha[edge, None] * 2) + col[edge] * (alpha[edge, None] * 2)

# crop to the subject (plus a margin), keep the right and bottom edges where the arm leaves the frame
ay, ax = np.nonzero(alpha > 0.02)
x0 = max(0, ax.min() - 8)
y0 = max(0, ay.min() - 8)
x1 = im.shape[1]
y1 = im.shape[0]
rgba = np.dstack([col, alpha * 255.0])[y0:y1, x0:x1]
Image.fromarray(np.clip(rgba + 0.5, 0, 255).astype(np.uint8), 'RGBA').save(OUT + 'hand_phone.png', optimize=True)
Image.fromarray((screen2[y0:y1, x0:x1] * 255).astype(np.uint8), 'L').save(OUT + 'hand_screen.png', optimize=True)
off = np.array([x0, y0], dtype=np.float64)
print('size', x1 - x0, y1 - y0)
for name, p in (('tl', tl), ('tr', tr), ('br', br), ('bl', bl)):
    q = p - off
    print(name, q[0], q[1])
