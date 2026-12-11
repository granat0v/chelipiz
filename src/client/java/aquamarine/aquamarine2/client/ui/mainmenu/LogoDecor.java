package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Winter dressing of the main menu logo.
 * <ul>
 *     <li><b>Snow on the letters</b>: every glyph of the name carries a cap of snow, measured from the glyph's own ink
 *     top and width, built from narrow cells of varying depth so it reads as a lumpy drift. The cursor brushes it
 *     off - the faster it moves, the more falls, in little clumps that tumble down - and light flakes drifting
 *     over the logo land on the caps and build them back up.</li>
 *     <li><b>A garland</b> sagging under the name in three swags, with LED bulbs in rainbow colours that breathe in a
 *     slow chase, each with a soft glow.</li>
 *     <li><b>A Santa hat</b> (a rendered texture, see art/menu/santa_hat.py) on the corner of the mark.</li>
 * </ul>
 */
final class LogoDecor {
    private static final float CELL = 1.25f;
    private static final int MAX_CLUMPS = 140;
    private static final int FLAKES = 22;

    private static final class Cap {
        float x0;
        float x1;
        float top;       // the common, level snow line across the whole word
        float inkTop;    // this glyph's own ink top (the snow sits on it)
        float[] depth;
    }

    private final List<Cap> caps = new ArrayList<>();
    private String layoutKey = "";
    private final Random random = new Random(7);
    private float time;
    private float lastMx = Float.NaN;
    private float lastMy;
    private float maxDepth = 2f;

    private final float[] cx = new float[MAX_CLUMPS];
    private final float[] cy = new float[MAX_CLUMPS];
    private final float[] cvx = new float[MAX_CLUMPS];
    private final float[] cvy = new float[MAX_CLUMPS];
    private final float[] clife = new float[MAX_CLUMPS];
    private final float[] csize = new float[MAX_CLUMPS];
    private int clumps;

    private final float[] fx = new float[FLAKES];
    private final float[] fy = new float[FLAKES];
    private final float[] fv = new float[FLAKES];
    private final float[] fs = new float[FLAKES];
    private final float[] fp = new float[FLAKES];
    private boolean flakesInit;

    private static NativeImageBackedTexture hat;
    private static boolean hatFailed;

    /** Lays the snow caps over the text drawn by {@code Canvas.text(font, text, x, cy, size, ...)}. */
    private void layout(SdfFont font, String text, float x, float centreY, float size) {
        String key = font.name() + '|' + text + '|' + x + '|' + centreY + '|' + size;
        if (key.equals(layoutKey)) {
            return;
        }
        boolean first = layoutKey.isEmpty();
        layoutKey = key;
        List<float[]> old = new ArrayList<>();
        for (Cap cap : caps) {
            old.add(cap.depth);
        }
        caps.clear();
        float k = size / font.base();
        float baseline = centreY + font.capHeight() * k * 0.5f;
        float pen = x;
        SdfFont.Glyph prev = null;
        maxDepth = size * 0.2f;
        int index = 0;
        // first pass: the ink top of every glyph; the snow sits on one level line across the whole word
        // (the top of the tallest glyph) so it reads as a smooth drift, not a staircase
        List<SdfFont.Glyph> glyphs = new ArrayList<>();
        List<Float> gx0 = new ArrayList<>();
        List<Float> gx1 = new ArrayList<>();
        float snowTop = Float.MAX_VALUE;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            SdfFont.Glyph g = font.glyph(cp);
            if (prev != null) {
                pen += font.kerning(prev, g) * k;
            }
            if (!g.empty() && g.width() > 0f) {
                float spread = font.spread();
                float x0 = pen + (g.xoff() + spread) * k + 0.3f;
                float x1 = pen + (g.xoff() + g.width() - spread) * k - 0.3f;
                glyphs.add(g);
                gx0.add(x0);
                gx1.add(x1);
                float inkTop = baseline + (g.yoff() + spread) * k;
                if (inkTop < snowTop) {
                    snowTop = inkTop;
                }
            }
            pen += g.advance() * k;
            prev = g;
        }
        snowTop -= size * 0.04f; // a touch above the tallest ink so no glyph pokes through
        for (int gi = 0; gi < glyphs.size(); gi++) {
            SdfFont.Glyph g = glyphs.get(gi);
            Cap cap = new Cap();
            cap.x0 = gx0.get(gi);
            cap.x1 = gx1.get(gi);
            cap.inkTop = baseline + (g.yoff() + font.spread()) * k;
            cap.top = snowTop;
            int cells = Math.max(2, Math.round((cap.x1 - cap.x0) / CELL));
            cap.depth = new float[cells];
            float[] keep = index < old.size() ? old.get(index) : null;
            for (int c = 0; c < cells; c++) {
                if (!first && keep != null && keep.length == cells) {
                    cap.depth[c] = keep[c];
                } else {
                    // a drift: deeper in the middle of the letter, lower at its ends, a little uneven
                    float u = (c + 0.5f) / cells;
                    float hump = (float) Math.sin(Math.PI * u);
                    cap.depth[c] = 0.35f + 0.5f * (float) Math.pow(hump, 0.7) + random.nextFloat() * 0.2f;
                }
            }
            caps.add(cap);
            index++;
        }
    }

    /**
     * Updates and draws the snow on the name and the falling flakes. {@code mx, my} is the cursor in the same
     * logical space; {@code alpha} fades it in with the logo.
     */
    void snow(Canvas c, SdfFont font, String text, float x, float centreY, float size, float mx, float my, float dt,
              float alpha) {
        layout(font, text, x, centreY, size);
        time += dt;
        float speed = 0f;
        if (!Float.isNaN(lastMx) && dt > 0f) {
            speed = (float) Math.hypot(mx - lastMx, my - lastMy) / dt;
        }
        float mvx = Float.isNaN(lastMx) || dt <= 0f ? 0f : (mx - lastMx) / dt;
        lastMx = mx;
        lastMy = my;
        float reach = 9f + Math.min(8f, speed * 0.012f);
        float brush = Math.min(1f, speed / 260f);

        int shade = 0xFF9FB1C9;
        for (Cap cap : caps) {
            int n = cap.depth.length;
            float w = (cap.x1 - cap.x0) / n;
            for (int i = 0; i < n; i++) {
                float px = cap.x0 + (i + 0.5f) * w;
                float d = cap.depth[i];
                float h = d * maxDepth;
                float py = cap.top - h * 0.5f;
                float dist = (float) Math.hypot(px - mx, py - my);
                if (dist < reach && d > 0.02f && brush > 0.02f) {
                    float take = Math.min(d, (1f - dist / reach) * brush * dt * 14f);
                    cap.depth[i] = d - take;
                    if (random.nextFloat() < take * 6f) {
                        spawnClump(px, cap.top - h, (px - mx) * 1.6f + mvx * 0.06f, -8f - random.nextFloat() * 14f);
                    }
                } else if (d < 1f) {
                    // snow settles back slowly by itself, much faster where flakes land
                    cap.depth[i] = Math.min(1f, d + dt * 0.018f);
                }
            }
            // keep neighbours from tearing apart: snow slumps into a smooth drift
            for (int i = 1; i < n - 1; i++) {
                float avg = (cap.depth[i - 1] + cap.depth[i + 1]) * 0.5f;
                cap.depth[i] += (avg - cap.depth[i]) * Math.min(1f, dt * 1.8f);
            }
        }

        c.pushAlpha(alpha);
        // the snow's shadow right on each glyph's ink top, so the white cap separates from the white letter
        for (Cap cap : caps) {
            int n = cap.depth.length;
            float w = (cap.x1 - cap.x0) / n;
            for (int i = 0; i < n; i++) {
                float d = cap.depth[i];
                if (d > 0.08f) {
                    c.rect(cap.x0 + i * w - 0.2f, cap.inkTop - 0.1f, w + 0.4f, 1.5f, 0.7f,
                            Canvas.multiplyAlpha(0x60101826, Math.min(1f, d * 2f)));
                }
            }
        }
        // the caps: a single level drift across the word. The top is lumpy (cap.top - h), the bottom
        // follows each letter's ink top (cap.inkTop) so the snow sits on every glyph without a staircase.
        for (Cap cap : caps) {
            int n = cap.depth.length;
            float w = (cap.x1 - cap.x0) / n;
            for (int i = 0; i < n; i++) {
                float h = cap.depth[i] * maxDepth;
                if (h < 0.25f) {
                    continue;
                }
                float px = cap.x0 + i * w;
                float top = cap.top - h;
                float bodyH = Math.max(0.4f, cap.inkTop - top + 0.55f);
                c.rect(px - 0.35f, top, w + 0.7f, bodyH, Math.min(h, w) * 0.6f,
                        Canvas.multiplyAlpha(shade, 0.95f));
            }
            for (int i = 0; i < n; i++) {
                float h = cap.depth[i] * maxDepth;
                if (h < 0.25f) {
                    continue;
                }
                float px = cap.x0 + i * w;
                float top = cap.top - h;
                c.rect(px - 0.2f, top - 0.15f, w + 0.4f, h * 0.72f, Math.min(h * 0.72f, w) * 0.6f,
                        0xFFF7FAFF);
            }
            // glints: a few cells catch the light and sparkle now and then
            for (int i = 0; i < n; i += 3) {
                float h = cap.depth[i] * maxDepth;
                float tw = (float) Math.sin(time * 2.3f + i * 1.7f + cap.x0 * 0.37f);
                if (h > 0.8f && tw > 0.93f) {
                    float px = cap.x0 + (i + 0.5f) * w;
                    c.circle(px, cap.top - h + 0.3f, 0.45f, Canvas.multiplyAlpha(0xFFFFFFFF, (tw - 0.93f) / 0.07f));
                }
            }
        }

        // clumps knocked off by the cursor tumble down and fade
        for (int i = 0; i < clumps; i++) {
            clife[i] -= dt;
            if (clife[i] <= 0f) {
                clumps--;
                cx[i] = cx[clumps];
                cy[i] = cy[clumps];
                cvx[i] = cvx[clumps];
                cvy[i] = cvy[clumps];
                clife[i] = clife[clumps];
                csize[i] = csize[clumps];
                i--;
                continue;
            }
            cvy[i] += 70f * dt;
            cvx[i] *= (float) Math.pow(0.4, dt);
            cx[i] += cvx[i] * dt;
            cy[i] += cvy[i] * dt;
            float a = Math.min(1f, clife[i] / 0.5f);
            c.circle(cx[i], cy[i], csize[i], Canvas.multiplyAlpha(0xFFEFF4FB, a * 0.95f));
        }

        // light flakes drifting over the logo; the ones that reach a cap land on it
        float left = caps.isEmpty() ? x : caps.get(0).x0 - 30f;
        float right = caps.isEmpty() ? x + 100f : caps.get(caps.size() - 1).x1 + 20f;
        float topY = centreY - 34f;
        float bottomY = centreY + 30f;
        if (!flakesInit) {
            flakesInit = true;
            for (int i = 0; i < FLAKES; i++) {
                resetFlake(i, left, right, topY, bottomY, true);
            }
        }
        for (int i = 0; i < FLAKES; i++) {
            float oy = fy[i];
            fy[i] += fv[i] * dt;
            fx[i] += (float) Math.sin(time * 0.9f + fp[i]) * 3f * dt;
            boolean landed = false;
            for (Cap cap : caps) {
                if (fx[i] >= cap.x0 && fx[i] <= cap.x1) {
                    int n = cap.depth.length;
                    int cell = Math.min(n - 1, (int) ((fx[i] - cap.x0) / (cap.x1 - cap.x0) * n));
                    float surface = cap.top - cap.depth[cell] * maxDepth;
                    if (oy < surface && fy[i] >= surface) {
                        cap.depth[cell] = Math.min(1f, cap.depth[cell] + 0.22f);
                        landed = true;
                    }
                    break;
                }
            }
            if (landed || fy[i] > bottomY || fx[i] < left - 10f || fx[i] > right + 10f) {
                resetFlake(i, left, right, topY, bottomY, false);
                continue;
            }
            float edge = Math.min(1f, Math.min((fy[i] - topY) / 8f, (bottomY - fy[i]) / 10f));
            c.circle(fx[i], fy[i], fs[i], Canvas.multiplyAlpha(0xFFF2F6FF, 0.55f * Math.max(0f, edge)));
        }
        c.popAlpha();
    }

    private void spawnClump(float x, float y, float vx, float vy) {
        if (clumps >= MAX_CLUMPS) {
            return;
        }
        int i = clumps++;
        cx[i] = x;
        cy[i] = y;
        cvx[i] = vx + (random.nextFloat() - 0.5f) * 10f;
        cvy[i] = vy;
        clife[i] = 0.7f + random.nextFloat() * 0.6f;
        csize[i] = 0.35f + random.nextFloat() * 0.55f;
    }

    private void resetFlake(int i, float left, float right, float top, float bottom, boolean anywhere) {
        fx[i] = left + random.nextFloat() * (right - left);
        fy[i] = anywhere ? top + random.nextFloat() * (bottom - top) : top - random.nextFloat() * 6f;
        fv[i] = 5f + random.nextFloat() * 7f;
        fs[i] = 0.35f + random.nextFloat() * 0.5f;
        fp[i] = random.nextFloat() * 6.28f;
    }

    // ------------------------------------------------------------------ garland

    private static final int[] LED = {0xFFFF4D5E, 0xFFFFA23A, 0xFFFFE15A, 0xFF5BE38A, 0xFF4FB8FF, 0xFFB07CFF};

    /** A garland from {@code x0} to {@code x1}, hung at {@code y}, in {@code swags} sagging spans. */
    void garland(Canvas c, float x0, float x1, float y, int swags, float alpha) {
        if (x1 - x0 < 20f) {
            return;
        }
        float span = (x1 - x0) / swags;
        float sag = Math.min(7f, span * 0.16f) + (float) Math.sin(time * 0.8f) * 0.25f;
        int steps = 14;
        c.pushAlpha(alpha);
        // the wire: a dark green cord, a hair of highlight on top
        for (int s = 0; s < swags; s++) {
            float ax = x0 + s * span;
            float px = ax;
            float py = y;
            for (int i = 1; i <= steps; i++) {
                float u = i / (float) steps;
                float qx = ax + span * u;
                float qy = y + sag * 4f * u * (1f - u);
                c.line(px, py, qx, qy, 0.9f, 0xFF2C4434);
                px = qx;
                py = qy;
            }
            // the little hook the garland hangs from
            c.circle(ax, y, 0.9f, 0xFF2A332C);
        }
        c.circle(x1, y, 0.9f, 0xFF2A332C);
        // the bulbs, hanging off the wire between the hooks
        int perSwag = Math.max(2, Math.round(span / 9.5f));
        int index = 0;
        for (int s = 0; s < swags; s++) {
            float ax = x0 + s * span;
            for (int b = 0; b < perSwag; b++) {
                float u = (b + 0.5f) / perSwag;
                float bx = ax + span * u;
                float by = y + sag * 4f * u * (1f - u);
                int col = LED[index % LED.length];
                // a slow chase: each bulb breathes a little after its neighbour
                float wave = 0.5f + 0.5f * (float) Math.sin(time * 1.6f - index * 0.62f);
                float lit = 0.45f + 0.55f * wave * wave;
                float tilt = (u - 0.5f) * 0.9f;
                float cxB = bx + tilt * 1.2f;
                float cyB = by + 3.4f;
                c.shadow(Shape.circle(cxB, cyB, 1.7f), 6.5f, Canvas.multiplyAlpha(col, 0.55f * lit), false);
                c.rect(bx - 0.9f, by + 0.2f, 1.8f, 1.5f, 0.4f, 0xFF2B302D);
                c.rect(cxB - 1.25f, cyB - 1.9f, 2.5f, 3.9f, 1.25f, mix(darken(col), col, lit));
                c.circle(cxB - 0.35f, cyB - 0.6f, 0.55f, Canvas.multiplyAlpha(0xFFFFFFFF, 0.35f + 0.5f * lit));
                index++;
            }
        }
        c.popAlpha();
    }

    private static int darken(int argb) {
        int r = (argb >> 16 & 0xFF) * 2 / 5;
        int g = (argb >> 8 & 0xFF) * 2 / 5;
        int b = (argb & 0xFF) * 2 / 5;
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static int mix(int a, int b, float t) {
        int r = Math.round((a >> 16 & 0xFF) + ((b >> 16 & 0xFF) - (a >> 16 & 0xFF)) * t);
        int g = Math.round((a >> 8 & 0xFF) + ((b >> 8 & 0xFF) - (a >> 8 & 0xFF)) * t);
        int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
        return 0xFF000000 | r << 16 | g << 8 | bl;
    }

    // ------------------------------------------------------------------ hat

    /**
     * The hat with its fur band centred on (bandX, bandY), {@code size} logical units wide. The texture is 208 px
     * with the band's middle at (75, 140).
     */
    void hat(Canvas c, float bandX, float bandY, float size) {
        GpuTextureView view = hatView();
        if (view == null) {
            return;
        }
        float k = size / 208f;
        float x = bandX - 75f * k;
        float y = bandY - 140f * k;
        c.image(Shape.rect(x, y, size, size, 0f), view, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
    }

    private static GpuTextureView hatView() {
        if (hat == null && !hatFailed) {
            try {
                byte[] bytes = Resources.readBytes("assets/aquamarine2/textures/gui/santa_hat.png");
                NativeImage image = NativeImage.read(bytes);
                hat = new NativeImageBackedTexture(() -> "aquamarine2 santa hat", image);
            } catch (Exception e) {
                hatFailed = true;
            }
        }
        return hat == null ? null : hat.getGlTextureView();
    }
}
