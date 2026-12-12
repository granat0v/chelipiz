package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.sound.UiSounds;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The night garden of the main menu: a moonlit field of white glowing flowers beside a trampled path that runs
 * up to the crest of a hill and curves away over it. The flowers grow out of the ground, sway in a wandering
 * wind, lean away from the cursor and, when clicked, breathe a soft glow and let musical notes float up.
 * Everything is painter-drawn on the canvas with a small amount of real 3D math: each flower head is a disc in
 * space (tilted, shaken by the wind) whose petals are projected to the screen before they are painted.
 */
final class Garden {
    // palette: the night of the reference - deep navy sky, blue field, moonlit path
    static final int SKY_TOP = 0xFF050B1E;
    static final int SKY_HORIZON = 0xFF1B2C55;
    static final int FIELD_FAR = 0xFF152442;
    static final int FIELD_NEAR = 0xFF0B142C;
    static final int PATH_FAR = 0xFF3A4E77;
    static final int PATH_NEAR = 0xFF22345C;
    static final int FLOWER = 0xFFF2F7FF;
    static final int FLOWER_GLOW = 0x9CBBDFF;
    static final int WARM = 0xFFFFC98A;

    /** Path curve: bottom of the screen up to the crest, then rounding down over the hill. */
    private static final float[][] PATH = {
            {0.64f, 1.10f}, {0.60f, 0.92f}, {0.565f, 0.74f}, {0.535f, 0.58f},
            {0.515f, 0.44f}, {0.505f, 0.335f}, {0.515f, 0.27f}, {0.55f, 0.225f}
    };

    // ------------------------------------------------------------------ state

    private static boolean grown;
    private static float clock;
    private static long lastNanos;
    private static float growT;
    private static float mouseX = -1000f;
    private static float mouseY = -1000f;
    private static float sw = 960f;
    private static float sh = 540f;

    private static final List<Flower> FLOWERS = new ArrayList<>();
    private static final List<Note> NOTES = new ArrayList<>();
    private static final List<Blade> BLADES = new ArrayList<>();
    private static final Random SEED = new Random(20261212L);

    private Garden() {
    }

    /** Rebuilds the field for a new screen size (keeps the flowers between frames). */
    static void reset(boolean full) {
        clock = 0f;
        lastNanos = 0L;
        grown = !full;
        growT = full ? 0f : 1f;
        if (FLOWERS.isEmpty() || full) {
            plant();
        }
        NOTES.clear();
    }

    static void mouse(float x, float y) {
        mouseX = x;
        mouseY = y;
    }

    /** A click in the garden: the nearest flowers pulse and sing. */
    static void click(float x, float y, float w, float h) {
        int sung = 0;
        boolean notes = aquamarine.aquamarine2.client.module.impl.MainMenu.notesOn();
        for (Flower f : FLOWERS) {
            float dx = f.sx - x;
            float dy = f.sy - y;
            float r = 70f + f.scale * 40f;
            if (dx * dx + dy * dy < r * r) {
                f.pulse = 1f;
                f.leanV += (dx >= 0f ? 1f : -1f) * 2.2f;
                if (notes) {
                    int n = 2 + SEED.nextInt(3);
                    for (int i = 0; i < n && NOTES.size() < 40; i++) {
                        NOTES.add(new Note(f.sx + (SEED.nextFloat() - 0.5f) * 18f, f.sy - 14f, SEED));
                    }
                }
                sung++;
            }
        }
        if (sung > 0) {
            UiSounds.play(Sfx.TICK, 0.4f, 1.35f);
        }
    }

    // ------------------------------------------------------------------ the frame

    /**
     * Paints the garden. {@code grow} is 0..1 while the flowers are still coming up (the intro), the rest of
     * the time 1. {@code interactive} enables the wind from the cursor.
     */
    static void paint(Canvas c, float w, float h, float dt, float grow, boolean interactive) {
        sw = w;
        sh = h;
        long now = System.nanoTime();
        if (lastNanos == 0L) {
            lastNanos = now;
        }
        float step = Math.min(0.05f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        if (dt <= 0f) {
            dt = step;
        }
        clock += dt;
        growT += (grow - growT) * (1f - (float) Math.exp(-dt * 2.2f));
        if (!interactive) {
            mouseX = -1000f;
            mouseY = -1000f;
        }

        sky(c, w, h);
        hill(c, w, h);
        path(c, w, h);
        blades(c, w, h, dt);
        flowers(c, w, h, dt);
        notes(c, w, h, dt);
        haze(c, w, h);
    }

    // ------------------------------------------------------------------ sky and ground

    private static void sky(Canvas c, float w, float h) {
        float horizon = h * 0.30f;
        c.fill(Shape.rect(0f, 0f, w, horizon + 4f), 0xFF000000);
        c.gradientV(Shape.rect(0f, 0f, w, horizon + 4f), SKY_TOP, SKY_HORIZON);
        // stars: pinned to the sky, slow twinkle
        Random stars = new Random(7L);
        for (int i = 0; i < 64; i++) {
            float x = stars.nextFloat() * w;
            float y = stars.nextFloat() * stars.nextFloat() * horizon * 0.92f;
            float tw = 0.45f + 0.55f * (float) Math.sin(clock * (0.5f + (i % 7) * 0.13f) + i * 2.1f);
            float r = 0.6f + (i % 5) * 0.22f;
            int a = (int) (150f * tw);
            c.circle(x, y, r, (a << 24) | 0xDCE6FF);
            if (i % 11 == 0) {
                c.shadow(Shape.circle(x, y, r + 1f), 6f, Colors.withAlpha(0x8FB4FF, (int) (26 * tw)), false);
            }
        }
        // a wide, cold moon glow hanging over the crest
        float mx = w * 0.52f;
        float my = horizon * 0.42f;
        c.shadow(Shape.circle(mx, my, h * 0.055f), h * 0.24f, 0x1E4E7FD9, false);
        c.shadow(Shape.circle(mx, my, h * 0.02f), h * 0.08f, 0x3D6E9BE8, false);
        c.circle(mx, my, h * 0.016f, 0xE9F0FF);
    }

    private static void hill(Canvas c, float w, float h) {
        // the field: a big rounded mass whose crest runs across the screen
        float crest = h * 0.30f;
        Shape field = Shape.rect(-w * 0.1f, crest, w * 1.2f, h * 0.8f, h * 0.22f);
        c.gradientV(field, FIELD_FAR, FIELD_NEAR);
        // long soft shadows of the rolling ground
        c.shadow(Shape.rect(-w * 0.1f, crest - h * 0.02f, w * 1.2f, h * 0.06f, h * 0.03f), h * 0.05f, 0x33101E3E, false);
        for (int i = 0; i < 5; i++) {
            float y = crest + h * (0.05f + i * 0.115f);
            float a = 0.10f - i * 0.014f;
            c.fadeLine(Shape.rect(w * 0.5f - w * (0.55f + i * 0.08f), y, w * (1.1f + i * 0.16f), h * 0.012f, h * 0.006f),
                    ((int) (a * 255f) << 24) | 0x2A4A86);
        }
    }

    /** The trampled path as a smooth Catmull-Rom curve, stamped in by {@link #growT}. */
    private static void path(Canvas c, float w, float h) {
        if (SAMPLES == null) {
            buildSamples();
        }
        float reveal = Easing.clamp01(growT * 1.35f);
        int n = SAMPLES.length - 1;
        for (int i = 0; i < n; i++) {
            float segT = (i + 0.5f) / n;
            if (segT > reveal) {
                continue;
            }
            float near = 1f - segT;
            float width = (h * 0.16f) * (0.18f + 0.82f * near * near);
            float x0 = SAMPLES[i][0] * w;
            float y0 = SAMPLES[i][1] * h;
            float x1 = SAMPLES[i + 1][0] * w;
            float y1 = SAMPLES[i + 1][1] * h;
            // the bed of the path, then the moonlight lying on it and the trampled edges
            c.line(x0, y0, x1, y1, width, Colors.lerp(PATH_NEAR, PATH_FAR, near));
            c.line(x0 - width * 0.16f, y0 - width * 0.12f, x1 - width * 0.16f, y1 - width * 0.12f,
                    width * 0.42f, ((int) (22 + 34 * near) << 24) | 0x7FA0D8);
            c.line(x0, y0, x1, y1, 1.2f, ((int) (18 + 22 * near) << 24) | 0xA8C4FF);
        }
        // dust of the stamping-in
        if (growT > 0.02f && growT < 0.98f) {
            int i = (int) (reveal * n);
            if (i >= 0 && i < n) {
                float x = SAMPLES[i][0] * w;
                float y = SAMPLES[i][1] * h;
                float p = 1f - Math.abs(reveal * n - i - 0.5f) * 2f;
                c.shadow(Shape.circle(x, y, h * 0.02f), h * 0.045f, Colors.withAlpha(0x9FB8E6, (int) (70 * Math.max(0f, p))), false);
            }
        }
    }

    /** Samples of the smooth path curve: {x, y} in 0..1 of the screen. */
    private static float[][] SAMPLES;

    private static void buildSamples() {
        List<float[]> out = new ArrayList<>();
        int n = PATH.length - 1;
        for (int i = 0; i < n; i++) {
            float[] p0 = PATH[Math.max(0, i - 1)];
            float[] p1 = PATH[i];
            float[] p2 = PATH[i + 1];
            float[] p3 = PATH[Math.min(n, i + 2)];
            for (int s = 0; s < 6; s++) {
                float t = s / 6f;
                out.add(new float[]{catmull(p0[0], p1[0], p2[0], p3[0], t), catmull(p0[1], p1[1], p2[1], p3[1], t)});
            }
        }
        out.add(new float[]{PATH[n][0], PATH[n][1]});
        SAMPLES = out.toArray(new float[0][]);
    }

    private static float catmull(float a, float b, float cc, float d, float t) {
        return 0.5f * (2f * b + (cc - a) * t + (2f * a - 5f * b + 4f * cc - d) * t * t
                + (-a + 3f * b - 3f * cc + d) * t * t * t);
    }

    // ------------------------------------------------------------------ grass

    private static void blades(Canvas c, float w, float h, float dt) {
        if (BLADES.isEmpty()) {
            Random r = new GridRandom(31L);
            for (int i = 0; i < 220; i++) {
                BLADES.add(new Blade(r));
            }
        }
        for (Blade b : BLADES) {
            b.paint(c, w, h);
        }
    }

    /** Deterministic random with a decent spread (a plain Random clumps too much). */
    private static final class GridRandom extends Random {
        private long state;

        GridRandom(long seed) {
            state = seed * 0x9E3779B97F4A7C15L + 1L;
        }

        @Override
        protected int next(int bits) {
            state += 0x9E3779B97F4A7C15L;
            long x = state;
            x ^= x >>> 27;
            x *= 0x94D049BB133111EBL;
            x ^= x >>> 31;
            return (int) (x >>> (64 - bits));
        }
    }

    private static final class Blade {
        float u;
        float v;
        float len;
        float lean;
        float phase;

        Blade(Random r) {
            // scattered over the field, denser near the bottom
            v = 0.32f + 0.68f * (float) Math.pow(r.nextDouble(), 0.8);
            u = r.nextFloat() * 1.3f - 0.15f;
            len = 6f + 16f * (1f - v) * (0.5f + r.nextFloat());
            lean = (r.nextFloat() - 0.5f) * 0.6f;
            phase = r.nextFloat() * 6.2831853f;
        }

        void paint(Canvas c, float w, float h) {
            float y = h * (0.32f + 0.74f * v);
            float x = w * u + (float) Math.sin(clock * 0.4f + phase) * 3f * v;
            if (y < h * 0.31f || y > h * 1.02f || x < -20f || x > w + 20f) {
                return;
            }
            float wind = windAt(x, y, clock);
            float sway = (lean + wind * 0.5f) * len;
            float depth = 0.25f + 0.75f * v;
            int col = Colors.lerp(0x24406E, 0x16294E, v);
            int a = (int) (120f * depth);
            c.line(x, y, x + sway, y - len, 1.1f + 1.6f * v, (a << 24) | (col & 0xFFFFFF));
        }
    }

    /** A wandering wind shared by grass and flowers: two slow waves and a faster flutter. */
    static float windAt(float x, float y, float t) {
        float wind = 0.55f * (float) Math.sin(t * 0.62f + x * 0.008f + y * 0.004f)
                + 0.30f * (float) Math.sin(t * 1.31f + x * 0.015f - y * 0.006f + 1.7f)
                + 0.15f * (float) Math.sin(t * 2.7f + x * 0.03f + 4.2f);
        return wind * aquamarine.aquamarine2.client.module.impl.MainMenu.windScale();
    }

    // ------------------------------------------------------------------ flowers

    private static void plant() {
        FLOWERS.clear();
        Random r = new GridRandom(97L);
        for (int i = 0; i < 26; i++) {
            FLOWERS.add(new Flower(r, i));
        }
    }

    private static void flowers(Canvas c, float w, float h, float dt) {
        if (FLOWERS.isEmpty()) {
            plant();
        }
        // far first: painter's order
        FLOWERS.sort((a, b) -> Float.compare(a.v, b.v));
        for (Flower f : FLOWERS) {
            f.update(dt);
            f.paint(c, w, h);
        }
    }

    /**
     * One flower: a disc of petals in space. The head leans in the wind and away from the cursor; the petals
     * are projected through the disc basis (so they foreshorten as the head tilts) and painted as capsules.
     */
    private static final class Flower {
        float u;
        float v;
        float side;
        float size;
        float petals;
        float hue;
        float phase;
        float grow;
        float pulse;
        float lean;
        float leanV;
        float scale = 1f;
        float sx;
        float sy;

        Flower(Random r, int index) {
            side = r.nextBoolean() ? 1f : -1f;
            u = side * (0.10f + 0.42f * (float) Math.pow(r.nextDouble(), 0.75));
            v = 0.06f + 0.9f * r.nextFloat();
            // keep the path clear
            float pathU = 0.52f + 0.12f * (1f - v);
            if (Math.abs(u - (pathU - 0.5f) * 2f) < 0.13f) {
                u += side * 0.16f;
            }
            size = 0.55f + 0.45f * (1f - v) + 0.12f * r.nextFloat();
            petals = 5 + r.nextInt(3); // 5..7
            hue = r.nextFloat() * 6.2831853f;
            phase = r.nextFloat() * 6.2831853f;
            grow = r.nextFloat();
        }

        void update(float dt) {
            leanV += -lean * 14f * dt;
            leanV *= (float) Math.exp(-dt * 3.4f);
            lean += leanV * dt;
            pulse = Math.max(0f, pulse - dt * 1.1f);
        }

        void paint(Canvas c, float w, float h) {
            // perspective placement along the field: v is how near the flower is
            float depth = v;
            scale = (0.34f + 0.86f * depth * depth) * size * (h / 540f);
            float yGround = h * (0.325f + 0.72f * v);
            float x = w * 0.5f + u * w * (0.28f + 0.62f * depth);
            sx = x;
            sy = yGround;

            // growth: the whole meadow rises during the intro, staggered by its own grow time
            float g = Easing.clamp01((growT * 1.55f - grow * 0.55f) / 1f);
            g = Easing.outBack(g);
            if (g <= 0.01f) {
                return;
            }

            float wind = windAt(x, yGround, clock + phase);
            float cursor = cursorPush(x, yGround);
            float leanNow = (wind * 0.34f + lean + cursor) * g;
            float headR = 13f * scale * g;
            float stem = 42f * scale * g;
            float swayX = leanNow * stem * 0.55f;

            // stem: two curved segments
            float x0 = x;
            float y0 = yGround;
            float x1 = x + swayX * 0.35f;
            float y1 = yGround - stem * 0.55f;
            float x2 = x + swayX;
            float y2 = yGround - stem;
            int stemCol = Colors.lerp(0x2E4B7C, 0x54709F, depth);
            c.line(x0, y0, x1, y1, 2.6f * scale * g, (170 << 24) | (stemCol & 0xFFFFFF));
            c.line(x1, y1, x2, y2, 2.2f * scale * g, (170 << 24) | (stemCol & 0xFFFFFF));

            // head: petals through a tilted disc basis
            float tilt = 0.85f + leanNow * 0.8f;              // radians from face-on
            float front = 0.15f + leanNow * 1.3f + (float) Math.sin(clock * 0.4f + phase) * 0.08f;
            float glow = 0.16f + pulse * 0.85f;
            if (glow > 0.02f) {
                c.shadow(Shape.circle(x2, y2, headR * 1.15f), headR * (2.6f + pulse * 3f),
                        Colors.withAlpha(FLOWER_GLOW, (int) (38 + 120 * glow)), false);
            }
            float count = petals;
            for (int i = 0; i < (int) count; i++) {
                float a = (i / count) * 6.2831853f + phase * 0.15f + leanNow * 0.4f;
                float dx = (float) Math.cos(a);
                float dy = (float) Math.sin(a) * (float) Math.cos(tilt) - 0.22f * (float) Math.sin(tilt);
                float len = headR * (1.15f + 0.12f * (float) Math.sin(a * 2f + phase));
                // light comes from the moon, upper left
                float lit = 0.55f + 0.45f * Math.max(0f, -dx * 0.5f - dy * 0.7f);
                int petal = Colors.lerp(0xB9C8E8, FLOWER, lit * (0.8f + 0.2f * pulse));
                c.line(x2 - dx * headR * 0.15f, y2 - dy * headR * 0.15f,
                        x2 + dx * len, y2 + dy * len,
                        headR * 0.52f, (235 << 24) | (petal & 0xFFFFFF));
                // the tip of the petal: a little round end so each petal reads as a teardrop
                c.circle(x2 + dx * len, y2 + dy * len, headR * 0.27f, (235 << 24) | (petal & 0xFFFFFF));
                c.line(x2 + dx * headR * 0.35f, y2 + dy * headR * 0.35f,
                        x2 + dx * len * 0.8f, y2 + dy * len * 0.8f,
                        headR * 0.14f, (110 << 24) | 0xFFFFFF);
            }
            // heart of the flower
            c.circle(x2, y2, headR * 0.52f, 0xFFE8D9B8);
            c.circle(x2 - headR * 0.12f, y2 - headR * 0.14f, headR * 0.26f, 0xFFFFF4E2);
            c.shadow(Shape.circle(x2, y2, headR * 0.5f), headR * 0.9f,
                    Colors.withAlpha(WARM, (int) (26 + 90 * pulse)), false);
        }

        /** The flower leans away when the cursor comes close. */
        private float cursorPush(float x, float y) {
            float dx = x - mouseX;
            float dy = (y - 40f * scale) - mouseY;
            float d2 = dx * dx + dy * dy;
            float r = 130f;
            if (d2 > r * r) {
                return 0f;
            }
            float d = (float) Math.sqrt(Math.max(1f, d2));
            return (dx / d) * (1f - d / r) * 0.5f;
        }
    }

    // ------------------------------------------------------------------ notes

    static final int[] NOTE_SHAPES = {0, 1, 2, 3, 4};

    private static void notes(Canvas c, float w, float h, float dt) {
        for (int i = NOTES.size() - 1; i >= 0; i--) {
            Note n = NOTES.get(i);
            n.update(dt);
            if (n.life <= 0f) {
                NOTES.remove(i);
            } else {
                n.paint(c);
            }
        }
    }

    /** A little musical note that floats up out of a singing flower. Classic shapes, no two alike. */
    private static final class Note {
        float x;
        float y;
        float vx;
        float vy;
        float life = 1f;
        float age;
        float size;
        float spin;
        float spinV;
        int shape;
        int color;

        Note(float x, float y, Random r) {
            this.x = x;
            this.y = y;
            vx = (r.nextFloat() - 0.5f) * 26f;
            vy = -32f - r.nextFloat() * 30f;
            size = 13f + r.nextFloat() * 11f;
            spin = (r.nextFloat() - 0.5f) * 0.6f;
            spinV = (r.nextFloat() - 0.5f) * 1.4f;
            shape = NOTE_SHAPES[r.nextInt(NOTE_SHAPES.length)];
            float hue = r.nextFloat();
            color = Colors.hsv(hue, 0.45f, 1f);
        }

        void update(float dt) {
            age += dt;
            life = Math.max(0f, 1f - age / 3.6f);
            vy += 7f * dt;
            vx += (float) Math.sin(age * 1.8f + x * 0.02f) * 16f * dt;
            x += vx * dt;
            y += vy * dt;
            spin += spinV * dt;
        }

        void paint(Canvas c) {
            float a = Easing.inOutCubic(life) * 0.92f;
            int col = (int) (a * 255f) << 24 | (color & 0xFFFFFF);
            float s = size;
            c.pushTranslate(x, y);
            c.pushAlpha(a);
            // the shape skews a little with its spin
            float skew = (float) Math.sin(spin) * 0.25f;
            switch (shape) {
                case 0 -> eighth(c, s, col, skew);
                case 1 -> quarter(c, s, col, skew);
                case 2 -> beamed(c, s, col, skew);
                case 3 -> twinFlag(c, s, col, skew);
                default -> spiral(c, s, col, skew);
            }
            c.popAlpha();
            c.popTransform();
        }

        /** stem, head, and a curved flag */
        private static void eighth(Canvas c, float s, int col, float skew) {
            c.line(-s * 0.32f, s * 0.16f, -s * 0.32f + skew * s, -s * 0.9f, s * 0.14f, col);
            c.fill(Shape.circle(-s * 0.32f, s * 0.16f, s * 0.30f), col);
            c.arc(-s * 0.32f + skew * s, -s * 0.9f, s * 0.42f, -0.6f, 1.8f, s * 0.13f, col);
        }

        /** plain quarter note */
        private static void quarter(Canvas c, float s, int col, float skew) {
            c.fill(Shape.circle(0f, s * 0.18f, s * 0.30f), col);
            c.line(s * 0.26f, s * 0.10f, s * 0.26f + skew * s, -s * 0.85f, s * 0.13f, col);
        }

        /** two heads under a beam */
        private static void beamed(Canvas c, float s, int col, float skew) {
            float x1 = -s * 0.52f;
            float x2 = s * 0.28f;
            c.fill(Shape.circle(x1, s * 0.2f, s * 0.24f), col);
            c.fill(Shape.circle(x2, s * 0.32f, s * 0.24f), col);
            c.line(x1 + s * 0.2f, s * 0.14f, x1 + s * 0.2f + skew * s, -s * 0.8f, s * 0.11f, col);
            c.line(x2 + s * 0.2f, s * 0.26f, x2 + s * 0.2f + skew * s, -s * 0.68f, s * 0.11f, col);
            c.line(x1 + s * 0.2f + skew * s, -s * 0.8f, x2 + s * 0.2f + skew * s, -s * 0.68f, s * 0.17f, col);
        }

        /** a note with a double flag */
        private static void twinFlag(Canvas c, float s, int col, float skew) {
            c.fill(Shape.circle(-s * 0.3f, s * 0.16f, s * 0.28f), col);
            c.line(-s * 0.06f, s * 0.10f, -s * 0.06f + skew * s, -s * 0.95f, s * 0.12f, col);
            c.arc(-s * 0.06f + skew * s, -s * 0.92f, s * 0.36f, -0.5f, 1.6f, s * 0.11f, col);
            c.arc(-s * 0.06f + skew * s, -s * 0.62f, s * 0.32f, -0.5f, 1.6f, s * 0.10f, col);
        }

        /** a little treble curl */
        private static void spiral(Canvas c, float s, int col, float skew) {
            float x = skew * s * 0.5f;
            c.line(x, s * 0.45f, x, -s * 0.85f, s * 0.12f, col);
            c.arc(x, -s * 0.38f, s * 0.34f, 1.4f, 5.2f, s * 0.11f, col);
            c.arc(x, s * 0.05f, s * 0.30f, 1.4f, 5.2f, s * 0.11f, col);
            c.fill(Shape.circle(x - s * 0.3f, s * 0.42f, s * 0.16f), col);
        }
    }

    // ------------------------------------------------------------------ overlay

    /** A thin night haze over the far field so the crest melts into the sky. */
    private static void haze(Canvas c, float w, float h) {
        float horizon = h * 0.33f;
        c.gradientV(Shape.rect(0f, horizon - h * 0.07f, w, h * 0.14f), 0x001B2C55, 0x2E1B2C55);
        c.vignette(0f, 0f, w, h, 0x59000410);
    }

    /**
     * What sits over the garden: the emblem hovering over the crest and the welcome line lighting up below it.
     * Only the main menu (and the ClickGui opened from it) wears these; the vanilla menus keep a bare garden.
     */
    static void decor(Canvas c, float w, float h, float alpha) {
        float emblemR = h * 0.105f;
        Emblem.paint(c, w * 0.5f, h * 0.185f, emblemR, alpha, clock);

        float textY = h * 0.415f;
        float appear = Easing.inOutCubic(Easing.clamp01(alpha));
        // the line "lights up": from a dim blue-grey to bright white, with the glow blooming behind it
        int ink = Colors.lerp(0x6E7E9E, 0xF4F8FF, appear);
        float glow = 6f + 14f * appear;
        String line = "Добро пожаловать в Aquamarine! :3";
        String fitted = Fonts.DISPLAY.trim(line, 17f, w * 0.62f);
        c.pushAlpha(appear);
        c.textSoft(Fonts.DISPLAY, fitted, w * 0.5f - Fonts.DISPLAY.width(fitted, 17f) * 0.5f,
                textY, 17f, Colors.withAlpha(ink, (int) (70 + 165 * appear)), glow);
        c.text(Fonts.DISPLAY, fitted, w * 0.5f - Fonts.DISPLAY.width(fitted, 17f) * 0.5f, textY, 17f,
                Colors.withAlpha(ink, (int) (150 + 105 * appear)));
        // a small aquamarine stitch under the words
        float lw = Fonts.DISPLAY.width(fitted, 17f) * 0.34f;
        float ly = textY + h * 0.028f;
        c.fadeLine(Shape.rect(w * 0.5f - lw * 0.5f, ly, lw, 1.6f, 0.8f), Colors.withAlpha(Theme.accent, (int) (150 * appear)));
        c.shadow(Shape.circle(w * 0.5f, ly + 0.8f, 2f), 9f, Colors.withAlpha(Theme.accent, (int) (60 * appear)), false);
        c.popAlpha();
    }

    static float clock() {
        return clock;
    }
}
