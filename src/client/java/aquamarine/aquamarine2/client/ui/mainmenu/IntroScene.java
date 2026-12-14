package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import com.mojang.blaze3d.textures.GpuTextureView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The opening of the game, played once before the main menu:
 * <ol>
 *   <li>a white screen, and out of the right a flower drawn in rainbow ASCII flies to the left,
 *       coming a little closer; its petals come loose on the way and one falls onto the screen;</li>
 *   <li>black paint splats splash over the white until the screen is dark;</li>
 *   <li>on the dark, a big pixel-glitch flower sweeps in an arc from the bottom-right corner to the
 *       bottom-left one;</li>
 *   <li>as it leaves, the night meadow is trampled out of the dark: the path climbs the hill, the
 *       white flowers grow;</li>
 *   <li>above the middle the welcome lights up and the mark levitates over it.</li>
 * </ol>
 * A click or a key hurries the intro along. After it the very same meadow stays alive behind the
 * menu, so the hand-off is seamless.
 */
public final class IntroScene {
    // timeline, seconds
    private static final float WHITE_END = 2.95f;
    private static final float INK_A = 2.30f;
    private static final float INK_END = 4.65f;
    private static final float PIXEL_A = 4.55f;
    private static final float PIXEL_B = 6.95f;
    private static final float GROW_A = 6.75f;
    private static final float GROW_B = 9.45f;
    private static final float WELCOME_A = 8.65f;
    private static final float WELCOME_B = 10.35f;
    private static final float END = 10.8f;

    // ------------------------------------------------------------------ the ASCII flower

    private static final class Glyph {
        float ox;
        float oy;
        char ch;
        int color;
        int petal;

        Glyph(float ox, float oy, char ch, int color, int petal) {
            this.ox = ox;
            this.oy = oy;
            this.ch = ch;
            this.color = color;
            this.petal = petal;
        }
    }

    private static final class Petal {
        float cx;
        float cy;
        float vx;
        float vy;
        float rot;
        float vr;
        float detachAt;
        boolean detached;
        boolean landed;
    }

    private static final class Drop {
        float x;
        float y;
        float r;
        float rot;
        float start;
        int variant;
    }

    private final List<Glyph> glyphs = new ArrayList<>();
    private final Petal[] petals = new Petal[6];
    private final Drop[] drops = new Drop[17];
    private final Random random = new Random(777);

    private float t;
    private boolean fast;
    private boolean done;

    public IntroScene() {
        buildFlower();
        for (int i = 0; i < petals.length; i++) {
            Petal p = new Petal();
            p.detachAt = 0.95f + i * 0.24f + random.nextFloat() * 0.1f;
            petals[i] = p;
        }
        // one late petal is the one that lands on the screen
        petals[5].detachAt = 2.05f;
        for (int i = 0; i < drops.length; i++) {
            Drop d = new Drop();
            // a scatter that starts where the petal fell and spreads over the screen
            d.x = 0.18f + random.nextFloat() * 0.72f;
            d.y = 0.12f + random.nextFloat() * 0.76f;
            d.r = 0.22f + random.nextFloat() * 0.42f;
            d.rot = (random.nextFloat() - 0.5f) * 1.2f;
            d.start = INK_A + random.nextFloat() * (INK_END - INK_A - 0.55f);
            d.variant = i % 3;
            drops[i] = d;
        }
    }

    /** The flower in [-1, 1] space: five petals of glyphs, a heart and a stem, each glyph rainbow. */
    private void buildFlower() {
        String[] edge = {".", ":", "*", "+", "~"};
        for (int p = 0; p < 5; p++) {
            double a = -Math.PI / 2 + p * (Math.PI * 2 / 5);
            // outline of one petal: two edges and a tip
            for (int e = -1; e <= 1; e += 2) {
                for (int i = 0; i < 8; i++) {
                    float k = i / 8f;
                    double r = 0.26 + 0.72 * k;
                    double half = 0.30 * Math.sin(Math.PI * Math.pow(Math.min(1f, k * 1.12f), 0.85));
                    double ax = Math.cos(a) * r + Math.cos(a + Math.PI / 2) * half * e;
                    double ay = Math.sin(a) * r + Math.sin(a + Math.PI / 2) * half * e;
                    add((float) ax, (float) ay, edge[Math.min(edge.length - 1, i / 2 + (e > 0 ? 1 : 0))], p);
                }
            }
            double tx = Math.cos(a) * 1.0;
            double ty = Math.sin(a) * 1.0;
            add((float) tx, (float) ty, "#", p);
            add((float) (tx * 0.93), (float) (ty * 0.93), "*", p);
        }
        // the heart of the flower
        for (int i = 0; i < 14; i++) {
            double a = i / 14.0 * Math.PI * 2;
            double r = 0.21;
            add((float) (Math.cos(a) * r), (float) (Math.sin(a) * r), i % 2 == 0 ? "0" : "O", -1);
        }
        add(0f, 0f, "@", -1);
        // a short stem
        add(-0.02f, 1.12f, "|", -1);
        add(-0.05f, 1.32f, "|", -1);
        add(-0.10f, 1.5f, "\\\\", -1);
        // a little sepal: these glyphs are the petal that later falls onto the screen
        add(0.30f, 0.46f, "~", 5);
        add(0.38f, 0.58f, "*", 5);
        add(0.34f, 0.70f, "+", 5);
        add(0.26f, 0.78f, ".", 5);
    }

    private void add(float x, float y, String ch, int petal) {
        double ang = Math.atan2(y, x);
        float hue = (float) ((ang / (Math.PI * 2) + 0.5 + Math.hypot(x, y) * 0.13) % 1.0);
        glyphs.add(new Glyph(x, y, ch.charAt(0), Colors.hsv(hue, 0.55f, 1f), petal));
    }

    // ------------------------------------------------------------------ frame

    public boolean done() {
        return done;
    }

    public void hurry() {
        fast = true;
    }

    /** Paints this frame of the intro; the meadow is {@link MenuWorld#MAIN}. */
    public void paint(Canvas c, float w, float h, float rawDt, float mx, float my) {
        float dt = fast ? rawDt * 3.6f : rawDt;
        t += dt;
        if (t >= END) {
            done = true;
        }
        MenuWorld world = MenuWorld.MAIN;

        // the dark under everything once the ink has fallen
        if (t < INK_END + 0.2f) {
            c.fill(Shape.rect(0f, 0f, w, h, 0f), 0xFFFFFFFF);
        } else if (t < GROW_A) {
            c.fill(Shape.rect(0f, 0f, w, h, 0f), 0xFF05060B);
        }

        if (t < WHITE_END + 0.4f) {
            float asciiA = 1f - Easing.clamp01((t - (WHITE_END - 0.1f)) / 0.5f);
            c.pushAlpha(asciiA);
            asciiFlight(c, w, h, dt);
            c.popAlpha();
        }
        if (t >= INK_A) {
            ink(c, w, h);
        }
        if (t >= PIXEL_A && t < PIXEL_B + 0.4f) {
            pixelSweep(c, w, h);
        }
        if (t >= GROW_A) {
            float grow = Easing.clamp01((t - GROW_A) / (GROW_B - GROW_A));
            float in = Easing.clamp01((t - GROW_A) / 0.85f);
            c.pushAlpha(in);
            MenuSceneRenderer.setGrowTarget(grow);
            MenuSceneRenderer.render(0.10f, false, 0f, 0f, 1f);
            c.popAlpha();
            world.paintWelcome(c, w, h, Easing.clamp01((t - WELCOME_A) / (WELCOME_B - WELCOME_A)));
        }
    }

    // ------------------------------------------------------------------ 1. the rainbow ASCII flower

    private void asciiFlight(Canvas c, float w, float h, float dt) {
        float p = Easing.clamp01((t - 0.15f) / 2.5f);
        float ease = Easing.inOutCubic(p);
        float fx = Easing.lerp(w * 1.32f, w * 0.06f, ease);
        float fy = h * 0.40f + (float) Math.sin(p * 2.6f) * h * 0.05f;
        float scale = h * (0.105f + 0.055f * p) * 1.15f;

        for (int i = 0; i < petals.length; i++) {
            Petal petal = petals[i];
            if (!petal.detached) {
                if (t >= petal.detachAt && p > 0.12f) {
                    petal.detached = true;
                    petal.cx = fx;
                    petal.cy = fy;
                    petal.vx = -60f - random.nextFloat() * 130f;
                    petal.vy = -30f + random.nextFloat() * 40f;
                    petal.vr = (random.nextFloat() - 0.5f) * 2.2f;
                    if (i == 5) {
                        // this one falls onto the screen and rests there
                        petal.vx = -18f;
                        petal.vy = 30f;
                        petal.vr = 0.35f;
                    }
                }
            } else {
                petal.cx += petal.vx * dt;
                petal.cy += petal.vy * dt;
                petal.vy += (petal.landed ? 0f : 330f) * dt;
                petal.rot += petal.vr * dt;
                if (i == 5 && !petal.landed && petal.cy > h * 0.90f) {
                    petal.landed = true;
                    petal.cy = h * 0.90f;
                    petal.vy = 0f;
                    petal.vx = 0f;
                    petal.vr = 0f;
                    petal.rot = 0.12f;
                }
            }
        }

        for (Glyph g : glyphs) {
            float x;
            float y;
            int color = g.color;
            if (g.petal >= 0 && petals[g.petal].detached) {
                Petal petal = petals[g.petal];
                float ca = (float) Math.cos(petal.rot);
                float sa = (float) Math.sin(petal.rot);
                x = petal.cx + (g.ox * ca - g.oy * sa) * scale;
                y = petal.cy + (g.ox * sa + g.oy * ca) * scale;
                if (petal.landed) {
                    color = Colors.lerp(color, 0xFFB9BFCC, 0.45f);
                }
            } else {
                x = fx + g.ox * scale;
                y = fy + g.oy * scale;
            }
            if (x < -30f || x > w + 30f || y < -30f || y > h + 30f) {
                continue;
            }
            c.textCentered(Fonts.TEXT_BOLD, String.valueOf(g.ch), x, y, scale * 0.38f, color);
        }
    }

    // ------------------------------------------------------------------ 2. the ink

    private void ink(Canvas c, float w, float h) {
        float base = Math.min(w, h);
        for (Drop d : drops) {
            float k = Easing.clamp01((t - d.start) / 0.55f);
            if (k <= 0f) {
                continue;
            }
            float grow = Easing.outBack(k);
            float r = d.r * base * 0.62f * grow;
            GpuTextureView view = MenuArt.ink(d.variant);
            if (view != null) {
                c.image(Shape.rect(d.x * w - r, d.y * h - r * 0.92f, r * 2f, r * 1.84f, 0f),
                        view, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            } else {
                c.circle(d.x * w, d.y * h, r * 0.8f, 0xFF07070A);
            }
        }
        // once the splats have landed, the rest of the light goes out of the screen
        float close = Easing.clamp01((t - (INK_END - 0.55f)) / 0.55f);
        if (close > 0f) {
            c.fill(Shape.rect(0f, 0f, w, h, 0f), Colors.withAlpha(0x05060B, (int) (255 * close)));
        }
    }

    // ------------------------------------------------------------------ 3. the glitch flower sweep

    private void pixelSweep(Canvas c, float w, float h) {
        float p = Easing.clamp01((t - PIXEL_A) / (PIXEL_B - PIXEL_A));
        float q = 1f - (float) Math.pow(1f - p, 1.6);
        // a big quadratic arc: bottom-right, close over the middle, down to bottom-left
        float x = bezier(w * 1.18f, w * 0.52f, -w * 0.42f, q);
        float y = bezier(h * 1.22f, h * 0.22f, h * 1.18f, q);
        float size = h * (0.42f + 0.24f * (float) Math.sin(Math.PI * p));
        float shear = 0.12f - 0.24f * p;

        GpuTextureView view = MenuArt.pixelFlower();
        if (view == null) {
            return;
        }
        // the sprite is drawn in strips with lateral offsets: a printed glitch, as on the reference
        int strips = 22;
        float sh = size / strips;
        long flick = (long) (t / 0.075f);
        Random gr = new Random(flick * 31 + 7);
        for (int j = 0; j < strips; j++) {
            float v0 = j / (float) strips;
            float v1 = (j + 1) / (float) strips;
            float off = (v0 - 0.5f) * shear * size * 1.6f;
            if (gr.nextFloat() < 0.16f) {
                off += (gr.nextFloat() - 0.5f) * size * 0.12f;
            }
            c.image(Shape.rect(x - size * 0.5f + off, y - size * 0.5f + j * sh, size, sh + 0.6f, 0f),
                    view, 0f, v0, 1f, v1, 0xFFFFFFFF, true);
        }
        // a soft glow under the sweep so it lights the dark for a moment
        float fade = Math.min(1f, Math.min(p, 1f - p) * 4f);
        c.shadow(Shape.circle(x, y, size * 0.4f), size * 0.8f, Colors.withAlpha(0xFFB27A, (int) (52 * fade)), false);
    }

    private static float bezier(float a, float b, float c, float t) {
        float k = 1f - t;
        return k * k * a + 2f * k * t * b + t * t * c;
    }
}
