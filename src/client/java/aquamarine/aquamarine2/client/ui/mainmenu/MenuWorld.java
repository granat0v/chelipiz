package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import com.mojang.blaze3d.textures.GpuTextureView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The night meadow behind the main menu: a deep blue field under stars, a trampled path climbing a
 * gentle hill and rounding down over its crest, and white glowing flowers growing along both sides of
 * the path. Everything is drawn on the 2D canvas out of shaded capsules and discs, so each flower has
 * its own light and shadow and the whole meadow lives: the flowers sway in a randomised wind, lean
 * away from the cursor, and when clicked they pulse and let a handful of notes out.
 * <p>
 * The same scene is the backdrop of the loading screens and of the other menus (dimmed), and the
 * intro grows it out of black with {@code grow}.
 */
public final class MenuWorld {
    /** Shared meadow of the menu and the loading screens. */
    public static final MenuWorld MAIN = new MenuWorld();

    // palette (image-3 night mood: deep navy sky, blue-green field, warm white flowers)
    private static final int SKY_TOP = 0xFF04071C;
    private static final int SKY_MID = 0xFF081231;
    private static final int SKY_LOW = 0xFF12234C;
    private static final int HORIZON_GLOW = 0xFF24406E;
    private static final int HILL = 0xFF0A1730;
    private static final int HILL_RIM = 0xFF16294F;
    private static final int GROUND_FAR = 0xFF0C1A36;
    private static final int GROUND_NEAR = 0xFF071128;
    private static final int PATH_CORE = 0xFF2B3E69;
    private static final int PATH_EDGE = 0xFF1A2A52;
    private static final int GRASS = 0xFF14284C;
    private static final int GRASS_TIP = 0xFF1E3866;

    private static final float HORIZON = 0.42f;   // sky/ground line, fraction of h
    private static final float CREST_Y = 0.30f;   // the hill top the path climbs to
    private static final float HILL_W = 0.42f;    // hill half width, fraction of w

    // ------------------------------------------------------------------ parts of the meadow

    private static final class Star {
        float x;
        float y;
        float size;
        float phase;
        float speed;
    }

    private static final class Tuft {
        float x;
        float y;
        float len;
        float lean;
        int tint;
    }

    static final class Flower {
        float u;          // 0 at the near end of the path, 1 at the crest
        float side;       // -1 left of the path, +1 right
        float gap;        // distance from the path edge
        float size;       // base size in logical units
        float phase;      // wind phase
        float speed;      // wind speed
        float bend;       // current lean (radians-ish, applied as a lateral offset)
        float bendTarget;
        float pulse;      // click pulse, decays
        float bloom;      // 0..1 growth
        int petals;       // 5 or 6
        float tone;       // 0..1 cool-warm variation between flowers
    }

    private static final class Note {
        float x;
        float y;
        float vx;
        float vy;
        float rot;
        float vr;
        float life;
        float maxLife;
        int shape;
        int tint;
        float size;
    }

    private final Star[] stars = new Star[72];
    private final Tuft[] tufts = new Tuft[150];
    private final List<Flower> flowers = new ArrayList<>();
    private final List<Note> notes = new ArrayList<>();
    private final Random random = new Random(20261213);
    private static final long START = System.nanoTime();
    private float time;

    private MenuWorld() {
        for (int i = 0; i < stars.length; i++) {
            Star s = new Star();
            s.x = random.nextFloat();
            s.y = random.nextFloat() * 0.92f;
            s.size = 0.5f + random.nextFloat() * 1.4f;
            s.phase = random.nextFloat() * 6.28f;
            s.speed = 0.4f + random.nextFloat() * 1.2f;
            stars[i] = s;
        }
        for (int i = 0; i < tufts.length; i++) {
            Tuft t = new Tuft();
            t.x = random.nextFloat();
            // biased to the near field
            t.y = (float) Math.pow(random.nextFloat(), 1.7);
            t.len = 3.5f + random.nextFloat() * 8f;
            t.lean = (random.nextFloat() - 0.5f) * 0.8f;
            t.tint = random.nextFloat() < 0.35f ? GRASS_TIP : GRASS;
            tufts[i] = t;
        }
        // flowers along both sides of the path, denser in the middle distance
        for (int i = 0; i < 22; i++) {
            Flower f = new Flower();
            f.u = 0.08f + (i / 21f) * 0.88f + (random.nextFloat() - 0.5f) * 0.05f;
            f.side = (i % 2 == 0) ? -1f : 1f;
            f.gap = 10f + random.nextFloat() * 46f + f.u * 26f;
            f.size = 0.85f + random.nextFloat() * 0.5f;
            f.phase = random.nextFloat() * 6.28f;
            f.speed = 0.65f + random.nextFloat() * 0.8f;
            f.petals = random.nextFloat() < 0.45f ? 6 : 5;
            f.tone = random.nextFloat();
            flowers.add(f);
        }
    }

    // ------------------------------------------------------------------ the path

    /** Centre line, half width and ground height of the path at u (0 near, 1 the crest). */
    private float[] pathAt(float u, float w, float h) {
        float t = Easing.clamp01(u);
        float ease = 1f - (float) Math.pow(1f - t, 2.1);
        float y = h * (1.02f - 0.72f * ease);
        // the very end rounds down, as if the path ran over a crest
        if (t > 0.9f) {
            float k = (t - 0.9f) / 0.1f;
            y += h * 0.022f * k * k;
        }
        float x = w * (0.5f + 0.085f * (float) Math.sin(t * 3.3f + 0.5f) * (1f - t) - 0.015f * t);
        float half = w * (0.185f * (float) Math.pow(1f - t, 1.35) + 0.012f);
        return new float[]{x, y, half};
    }

    /** The silhouette of the ground at x: the horizon, raised by the hill in the middle. */
    private float groundTop(float x, float w, float h) {
        float d = (x / w - 0.5f) / HILL_W;
        float hill = (float) Math.exp(-d * d * 1.15f);
        return h * (HORIZON - (HORIZON - CREST_Y) * hill);
    }

    // ------------------------------------------------------------------ painting

    /**
     * Draws the meadow.
     *
     * @param grow        0..1 intro growth (path climbing out of the near field, flowers blooming)
     * @param dim         0..1 how dark and calm the scene is (loading screens and other menus)
     * @param interactive false when the cursor must not touch the flowers
     */
    public void paint(Canvas c, float w, float h, float dt, float mx, float my, float grow, float dim,
                      boolean interactive) {
        time = (float) ((System.nanoTime() - START) / 1.0e9);
        update(w, h, dt, mx, my, interactive);
        float g = Easing.clamp01(grow);

        sky(c, w, h, dim);
        hillAndGround(c, w, h, g, dim);
        path(c, w, h, g, dim);
        if (g > 0.05f) {
            grass(c, w, h, g, dim);
        }
        flowers(c, w, h, g, dim, dt);
        notes(c, dim);
        if (dim < 0.5f) {
            mist(c, w, h);
        }
    }

    private void sky(Canvas c, float w, float h, float dim) {
        float skyH = h * (HORIZON + 0.06f);
        c.gradientV(Shape.rect(0f, 0f, w, skyH, 0f), SKY_TOP, SKY_MID);
        // the glow of the horizon under the sky gradient
        c.gradientV(Shape.rect(0f, skyH - h * 0.14f, w, h * 0.14f, 0f), 0x00000000, Colors.withAlpha(HORIZON_GLOW, dim < 0.5f ? 120 : 70));
        // stars only live in the dark half of the sky
        for (Star s : stars) {
            float tw = 0.55f + 0.45f * (float) Math.sin(time * s.speed + s.phase);
            float a = tw * (1f - s.y * 0.55f) * (1f - dim * 0.6f);
            c.circle(s.x * w, s.y * skyH * 0.92f, s.size, Colors.withAlpha(0xC9D8FF, (int) (150 * a)));
            if (s.size > 1.4f) {
                c.circle(s.x * w, s.y * skyH * 0.92f, s.size * 2.6f, Colors.withAlpha(0x5A79C4, (int) (26 * a)));
            }
        }
        // slow dark clouds near the horizon
        for (int i = 0; i < 4; i++) {
            float cx = ((i * 0.31f + time * 0.006f * (i % 2 == 0 ? 1f : -1f)) % 1.2f - 0.1f) * w;
            float cy = h * (0.12f + 0.07f * i);
            float cw = w * (0.30f + 0.08f * i);
            float ch = h * (0.028f + 0.008f * i);
            c.fill(Shape.rect(cx - cw * 0.5f, cy, cw, ch, ch * 0.5f), Colors.withAlpha(0x0E1A3C, 120));
            c.fill(Shape.rect(cx - cw * 0.32f, cy - ch * 0.35f, cw * 0.52f, ch * 0.8f, ch * 0.4f), Colors.withAlpha(0x101E42, 90));
        }
    }

    private void hillAndGround(Canvas c, float w, float h, float grow, float dim) {
        float groundH = h * (1f - HORIZON + 0.02f);
        c.gradientV(Shape.rect(0f, h * HORIZON - h * 0.02f, w, groundH, 0f), GROUND_FAR, GROUND_NEAR);
        // the hill mass rising above the horizon line, lit along its rim
        float top = h * CREST_Y;
        float steps = 28f;
        for (int i = 0; i < steps; i++) {
            float x0 = w * i / steps;
            float x1 = w * (i + 1) / steps + 1f;
            float yTop = groundTop((x0 + x1) * 0.5f, w, h);
            if (yTop < h * HORIZON - 1f) {
                float rim = (h * HORIZON - yTop) / Math.max(1f, h * (HORIZON - CREST_Y));
                int col = Colors.lerp(HILL, HILL_RIM, Easing.clamp01(rim * 1.15f) * 0.85f);
                c.rect(x0, yTop - 1f, x1 - x0, h * HORIZON - yTop + 2f, 0f, Colors.withAlpha(col, (int) (255 * (0.25f + 0.75f * grow))));
            }
        }
    }

    private void path(Canvas c, float w, float h, float grow, float dim) {
        // strips from the crest down to the near end: wide in the foreground, a ribbon at the top
        int strips = 64;
        float reveal = grow * 1.12f;
        for (int i = strips - 1; i >= 0; i--) {
            float u = i / (float) (strips - 1);
            if (u > reveal) {
                continue;
            }
            float[] p = pathAt(u, w, h);
            float[] q = pathAt(Math.min(1f, u + 1f / strips), w, h);
            float y0 = p[1];
            float y1 = Math.max(q[1], p[1] - 1.5f);
            float hh = Math.max(1.2f, y0 - y1 + 1f);
            float soft = Easing.clamp01((reveal - u) * 14f);
            // the trampled band: a dark shoulder, a lighter core, darkening with distance
            float half = p[2];
            float x = p[0];
            int edge = Colors.lerp(PATH_EDGE, GROUND_FAR, u * 0.45f);
            int core = Colors.lerp(PATH_CORE, PATH_EDGE, u * 0.55f);
            c.rect(x - half - 2f, y1, half * 2f + 4f, hh, 0f, Colors.withAlpha(edge, (int) (190 * soft)));
            c.rect(x - half * 0.72f, y1, half * 1.44f, hh, 0f, Colors.withAlpha(core, (int) (205 * soft)));
            c.rect(x - half * 0.34f, y1, half * 0.68f, hh, 0f,
                    Colors.withAlpha(Colors.lerp(core, 0xFF3A5183, 0.45f), (int) (120 * soft)));
        }
        // a few pale stones glinting on the near path
        for (int i = 0; i < 14; i++) {
            float u = (i * 0.061f + 0.02f) % 0.62f;
            if (u > reveal) {
                continue;
            }
            float[] p = pathAt(u, w, h);
            float sx = p[0] + (float) Math.sin(i * 12.9f) * p[2] * 0.66f;
            c.circle(sx, p[1] - 1.2f, 1.1f + (i % 3) * 0.7f, Colors.withAlpha(0xFF4A639A, 90));
        }
    }

    private void grass(Canvas c, float w, float h, float grow, float dim) {
        for (Tuft t : tufts) {
            float gy = h * (HORIZON + (1f - HORIZON) * t.y);
            float gx = t.x * w;
            // only the ground, and only below the hill rim
            if (gy < groundTop(gx, w, h) + 2f) {
                continue;
            }
            float depth = 0.35f + 0.65f * t.y;
            float sway = (float) Math.sin(time * 0.7f + t.x * 9f) * 1.4f * depth;
            float len = t.len * depth * (0.3f + 0.7f * grow);
            float a = (0.4f + 0.6f * depth) * (1f - dim * 0.55f);
            c.line(gx, gy, gx + (t.lean + sway) * len, gy - len, 1.2f + depth * 1.4f,
                    Colors.withAlpha(t.tint, (int) (150 * a)));
        }
    }

    // ------------------------------------------------------------------ flowers

    private void flowers(Canvas c, float w, float h, float grow, float dim, float dt) {
        // far flowers first so the near ones overlap them
        for (int i = flowers.size() - 1; i >= 0; i--) {
            Flower f = flowers.get(i);
            float[] p = pathAt(f.u, w, h);
            float depth = 0.22f + 0.78f * (1f - f.u);   // near = big
            float size = (11f + 36f * depth) * f.size;
            float x = p[0] + f.side * (p[2] + f.gap * (0.35f + 0.65f * depth) * 0.9f);
            float yBase = Math.max(p[1], groundTop(x, w, h) + 2f);
            // staggered bloom: the flowers nearer the path open first
            float bloom = Easing.clamp01((grow - (0.18f + f.u * 0.62f)) / 0.24f);
            f.bloom = bloom;
            if (bloom <= 0.01f) {
                continue;
            }
            float b = Easing.outCubic(bloom);
            float wind = (float) Math.sin(time * f.speed + f.phase) * (2.2f + size * 0.05f)
                    + (float) Math.sin(time * f.speed * 2.3f + f.phase * 1.7f) * 1.1f;
            float lean = wind * 0.55f + f.bend * 26f;
            drawFlower(c, x, yBase, size * (0.25f + 0.75f * b), lean, b, dim, f);
        }
    }

    private void drawFlower(Canvas c, float x, float yBase, float size, float lean, float bloom,
                            float dim, Flower f) {
        float tipX = x + lean * size * 0.016f;
        float tipY = yBase - size * 1.52f;
        float glow = (0.55f + 0.45f * bloom) * (1f - dim * 0.5f) * (1f + 1.7f * f.pulse);

        // stem: two shaded capsules bending with the wind
        float midX = x + lean * size * 0.005f;
        float midY = yBase - size * 0.8f;
        int stemDark = 0xFF1B3054;
        int stemLit = 0xFF2E4B7E;
        c.line(x, yBase, midX, midY, size * 0.10f, stemDark);
        c.line(midX, midY, tipX, tipY, size * 0.085f, stemDark);
        c.line(x - size * 0.016f, yBase, midX - size * 0.016f, midY, size * 0.038f, stemLit);
        c.line(midX - size * 0.012f, midY, tipX - size * 0.012f, tipY, size * 0.032f, stemLit);

        // two leaves on the stem
        leaf(c, midX, midY + size * 0.18f, -f.side, -0.55f - f.tone * 0.25f, size * 0.62f, dim);
        leaf(c, x + (tipX - x) * 0.3f, yBase - size * 0.52f, f.side, -0.9f + f.tone * 0.2f, size * 0.52f, dim);

        // the glow of the blossom spills over the petals
        c.shadow(Shape.circle(tipX, tipY, size * 0.66f), size * 1.9f,
                Colors.withAlpha(0xBFD4FF, (int) (60 * glow)), false);
        c.shadow(Shape.circle(tipX, tipY, size * 0.3f), size * 0.9f,
                Colors.withAlpha(0xFFF2D8, (int) (44 * glow)), false);

        // petals: the back ones first (smaller, cooler), then the lit ones
        float open = bloom;
        for (int i = 0; i < f.petals; i++) {
            boolean back = i >= f.petals - 2;
            float a = (float) (i / (double) f.petals) * 6.2832f + f.phase * 0.35f
                    + (float) Math.sin(time * 1.1f + f.phase + i) * 0.05f;
            float len = size * (back ? 0.52f : 0.72f) * (0.45f + 0.55f * open)
                    * (1f + 0.12f * f.pulse);
            petal(c, tipX, tipY, a, len, size * (back ? 0.24f : 0.30f), back, dim, f.tone);
        }
        // the warm heart of the flower
        float core = size * 0.16f * (0.5f + 0.5f * open);
        c.circle(tipX, tipY - size * 0.03f, core * 1.5f, Colors.withAlpha(0xFFE9C8, (int) (70 * (1f - dim * 0.5f))));
        c.circle(tipX, tipY - size * 0.03f, core, Colors.withAlpha(0xFFFFF2, (int) (225 * (1f - dim * 0.4f))));
        c.circle(tipX - core * 0.3f, tipY - core * 0.45f, core * 0.42f, Colors.withAlpha(0xFFFFFFFF, 200));
    }

    private void petal(Canvas c, float cx, float cy, float ang, float len, float wid, boolean back,
                       float dim, float tone) {
        float dx = (float) Math.cos(ang) * len;
        float dy = (float) Math.sin(ang) * len;
        // a cool shadow side and a lit face: three nested capsules taper toward the tip
        int shadow = Colors.lerp(0xFF8CA4D6, 0xFFB7C8EC, tone * 0.5f);
        int mid = Colors.lerp(0xFFDCE7FB, 0xFFF2F6FF, tone * 0.5f);
        if (back) {
            shadow = Colors.lerp(0xFF5E74A8, 0xFF7C92C2, tone * 0.5f);
            mid = Colors.lerp(0xFF9FB3DC, 0xFFB9C8E8, tone * 0.5f);
        }
        float light = (1f - dim * 0.45f);
        c.line(cx, cy, cx + dx, cy + dy, wid * 2f, Colors.withAlpha(shadow, (int) (225 * light)));
        c.line(cx + dx * 0.06f, cy + dy * 0.06f - wid * 0.12f, cx + dx * 0.82f, cy + dy * 0.82f - wid * 0.12f,
                wid * 1.15f, Colors.withAlpha(mid, (int) (235 * light)));
        c.line(cx + dx * 0.16f, cy + dy * 0.16f - wid * 0.22f, cx + dx * 0.62f, cy + dy * 0.62f - wid * 0.22f,
                wid * 0.52f, Colors.withAlpha(0xFFFFFFFF, (int) (150 * light)));
    }

    private void leaf(Canvas c, float x, float y, float side, float ang, float len, float dim) {
        float dx = (float) Math.cos(ang) * side * len;
        float dy = (float) Math.sin(ang) * len;
        float light = 1f - dim * 0.5f;
        c.line(x, y, x + dx, y + dy, len * 0.30f, Colors.withAlpha(0xFF203657, (int) (230 * light)));
        c.line(x, y - len * 0.03f, x + dx * 0.8f, y + dy * 0.8f - len * 0.03f, len * 0.14f,
                Colors.withAlpha(0xFF35548A, (int) (210 * light)));
        c.line(x, y, x + dx * 0.92f, y + dy * 0.92f, len * 0.05f, Colors.withAlpha(0xFF5D7EB8, (int) (120 * light)));
    }

    // ------------------------------------------------------------------ notes

    private void notes(Canvas c, float dim) {
        for (int i = notes.size() - 1; i >= 0; i--) {
            Note n = notes.get(i);
            float k = 1f - n.life / n.maxLife;
            float a = Easing.clamp01(Math.min(k * 4f, (1f - k) * 2.6f)) * (1f - dim * 0.5f);
            if (a <= 0.01f) {
                continue;
            }
            c.pushTranslate(n.x, n.y);
            c.pushAlpha(a);
            float s = n.size;
            switch (n.shape) {
                case 0 -> noteQuarter(c, s, n.tint);
                case 1 -> noteEighth(c, s, n.tint);
                case 2 -> noteBeam(c, s, n.tint);
                case 3 -> noteSpark(c, s, n.tint);
                default -> noteSixteenth(c, s, n.tint);
            }
            c.popAlpha();
            c.popTransform();
        }
    }

    /** A note head with a stem. */
    private void noteQuarter(Canvas c, float s, int tint) {
        c.line(0f, 0f, s * 0.34f, -s * 0.32f, s * 0.5f, tint);
        c.line(s * 0.30f, -s * 0.3f, s * 0.30f, -s * 1.7f, s * 0.16f, tint);
    }

    private void noteEighth(Canvas c, float s, int tint) {
        noteQuarter(c, s, tint);
        c.line(s * 0.30f, -s * 1.7f, s * 0.92f, -s * 1.32f, s * 0.18f, tint);
        c.line(s * 0.92f, -s * 1.32f, s * 0.78f, -s * 0.96f, s * 0.13f, tint);
    }

    private void noteSixteenth(Canvas c, float s, int tint) {
        noteQuarter(c, s, tint);
        c.line(s * 0.30f, -s * 1.7f, s * 0.92f, -s * 1.32f, s * 0.18f, tint);
        c.line(s * 0.30f, -s * 1.34f, s * 0.88f, -s * 0.98f, s * 0.15f, tint);
    }

    private void noteBeam(Canvas c, float s, int tint) {
        c.line(0f, 0f, s * 0.34f, -s * 0.32f, s * 0.5f, tint);
        c.line(-s * 0.5f, s * 0.42f, -s * 0.16f, s * 0.1f, s * 0.5f, tint);
        c.line(s * 0.30f, -s * 0.3f, s * 0.30f, -s * 1.6f, s * 0.15f, tint);
        c.line(-s * 0.20f, s * 0.12f, -s * 0.20f, -s * 1.18f, s * 0.15f, tint);
        c.line(-s * 0.20f, -s * 1.18f, s * 0.30f, -s * 1.6f, s * 0.2f, tint);
    }

    private void noteSpark(Canvas c, float s, int tint) {
        c.line(-s * 0.7f, 0f, s * 0.7f, 0f, s * 0.12f, tint);
        c.line(0f, -s * 0.7f, 0f, s * 0.7f, s * 0.12f, tint);
        c.line(-s * 0.4f, -s * 0.4f, s * 0.4f, s * 0.4f, s * 0.1f, tint);
        c.line(-s * 0.4f, s * 0.4f, s * 0.4f, -s * 0.4f, s * 0.1f, tint);
        c.circle(0f, 0f, s * 0.2f, tint);
    }

    // ------------------------------------------------------------------ life

    private void update(float w, float h, float dt, float mx, float my, boolean interactive) {
        for (Flower f : flowers) {
            // the cursor pushes the flowers it passes
            f.bendTarget = 0f;
            if (interactive && f.bloom > 0.35f) {
                float[] p = pathAt(f.u, w, h);
                float depth = 0.22f + 0.78f * (1f - f.u);
                float x = p[0] + f.side * (p[2] + f.gap * (0.35f + 0.65f * depth) * 0.9f);
                float y = p[1] - 20f * depth;
                float dx = x - mx;
                float dy = y - my;
                float d2 = dx * dx + dy * dy;
                float r = 130f * depth + 60f;
                if (d2 < r * r) {
                    float d = (float) Math.sqrt(d2) + 1f;
                    f.bendTarget = (dx / d) * (1f - d / r) * 1.6f;
                }
            }
            f.bend += (f.bendTarget - f.bend) * (1f - (float) Math.exp(-dt * 7f));
            f.pulse = Math.max(0f, f.pulse - dt * 1.7f);
        }
        for (int i = notes.size() - 1; i >= 0; i--) {
            Note n = notes.get(i);
            n.life += dt;
            if (n.life >= n.maxLife) {
                notes.remove(i);
                continue;
            }
            n.x += n.vx * dt;
            n.y += n.vy * dt;
            n.vy -= dt * 26f;                      // light notes rise
            n.vx += (float) Math.sin(time * 2.1f + n.rot * 3f) * dt * 18f;   // and flutter
            n.rot += n.vr * dt;
        }
    }

    /** A click in the meadow: the flower under the cursor pulses and sings. */
    public boolean click(float w, float h, float mx, float my) {
        for (int i = flowers.size() - 1; i >= 0; i--) {
            Flower f = flowers.get(i);
            if (f.bloom < 0.45f) {
                continue;
            }
            float[] p = pathAt(f.u, w, h);
            float depth = 0.22f + 0.78f * (1f - f.u);
            float size = (11f + 36f * depth) * f.size;
            float x = p[0] + f.side * (p[2] + f.gap * (0.35f + 0.65f * depth) * 0.9f);
            float y = p[1] - size * 1.52f;
            float dx = x - mx;
            float dy = y - my;
            if (dx * dx + dy * dy < (size * 1.5f + 14f) * (size * 1.5f + 14f)) {
                f.pulse = 1f;
                sing(x, y, size, f.tone);
                return true;
            }
        }
        return false;
    }

    /** Lets a few notes out of a flower. */
    private void sing(float x, float y, float size, float tone) {
        int count = 3 + random.nextInt(4);
        for (int i = 0; i < count; i++) {
            Note n = new Note();
            n.x = x + (random.nextFloat() - 0.5f) * size * 0.7f;
            n.y = y - size * 0.2f;
            n.vx = (random.nextFloat() - 0.5f) * 56f;
            n.vy = -22f - random.nextFloat() * 44f;
            n.rot = (random.nextFloat() - 0.5f) * 0.7f;
            n.vr = (random.nextFloat() - 0.5f) * 1.9f;
            n.maxLife = 2.1f + random.nextFloat() * 1.7f;
            n.life = 0f;
            n.shape = random.nextInt(5);
            n.size = 7.5f + random.nextFloat() * 4.5f + size * 0.05f;
            if (tone > 0.5f && random.nextFloat() < 0.35f) {
                n.tint = Colors.withAlpha(Theme.accent, 235);
            } else {
                n.tint = Colors.withAlpha(0xEAF0FF, 235);
            }
            notes.add(n);
        }
    }

    // ------------------------------------------------------------------ atmosphere and the welcome

    private void mist(Canvas c, float w, float h) {
        // two quiet bands of light over the field
        c.gradientV(Shape.rect(0f, h * 0.52f, w, h * 0.10f, 0f), 0x00000000, 0x161B3355);
        c.gradientV(Shape.rect(0f, h * 0.62f, w, h * 0.12f, 0f), 0x00000000, 0x0E14283F);
        // and a soft vignette pulling the corners down
        c.vignette(0f, 0f, w, h, 0x5904061A);
    }

    /**
     * The levitating mark and the welcome line above the middle of the screen.
     *
     * @param appear 0..1 the whole welcome lighting up
     */
    public void paintWelcome(Canvas c, float w, float h, float appear) {
        float a = Easing.outCubic(Easing.clamp01(appear));
        if (a <= 0.002f) {
            return;
        }
        float logoSize = h * 0.185f;
        float lx = w * 0.5f;
        float ly = h * 0.225f + (float) Math.sin(time * 0.9f) * h * 0.011f
                + (float) Math.sin(time * 1.7f + 1.1f) * h * 0.004f;

        // the halo under the mark breathes with it
        float breathe = 0.72f + 0.28f * (float) Math.sin(time * 1.6f);
        c.pushAlpha(a);
        c.shadow(Shape.rect(lx - logoSize * 0.42f, ly - logoSize * 0.42f, logoSize * 0.84f, logoSize * 0.84f,
                logoSize * 0.2f), logoSize * 0.55f, Colors.withAlpha(Theme.accent, (int) (64 * breathe)), false);
        GpuTextureView logo = MenuArt.logo();
        if (logo != null) {
            c.image(Shape.rect(lx - logoSize * 0.5f, ly - logoSize * 0.5f, logoSize, logoSize, 0f),
                    logo, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        }

        // the welcome lights up word by word, just above the middle
        String welcome = "Добро пожаловать в Aquamarine! :3";
        float size = Math.min(23f, w * 0.026f);
        float y = h * 0.435f;
        float rise = (1f - a) * 10f;
        float glow = (1f - a) * 0.7f + 0.12f;
        c.shadow(Shape.rect(w * 0.5f - w * 0.3f, y - size, w * 0.6f, size * 2f, size), 26f,
                Colors.withAlpha(0x8FB0FF, (int) (70 * glow)), false);
        String[] words = welcome.split(" ");
        float total = 0f;
        for (String word : words) {
            total += Fonts.DISPLAY.width(word, size) + size * 0.32f;
        }
        total -= size * 0.32f;
        float x = w * 0.5f - total * 0.5f;
        float head = a * 1.25f;
        for (int i = 0; i < words.length; i++) {
            float wordA = Easing.clamp01((head - i * 0.11f) / 0.42f);
            if (wordA > 0.01f) {
                int col = Colors.lerp(0xFF6C7A9B, 0xFFF4F8FF, wordA);
                c.pushAlpha(wordA);
                c.text(Fonts.DISPLAY, words[i], x, y - rise * (1f - wordA), size, col);
                c.popAlpha();
            }
            x += Fonts.DISPLAY.width(words[i], size) + size * 0.32f;
        }
        c.popAlpha();
    }
}
