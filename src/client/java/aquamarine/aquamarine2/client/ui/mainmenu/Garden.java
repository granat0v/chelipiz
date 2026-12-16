package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.sound.UiSounds;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The night garden of the main menu: a moonlit meadow of white umbel flowers (like the night field of the
 * reference) beside a trampled earth path that runs over the crest of the hill. The flowers sway in a
 * wandering wind, lean away from the cursor, and ring with little musical notes when clicked. The same
 * garden is the backdrop of the vanilla menus and the field the intro stamps into existence.
 */
final class Garden {
    // palette: the deep blue night of the reference field
    static final int SKY_TOP = 0xFF030713;
    static final int SKY_HORIZON = 0xFF142448;
    static final int FIELD_FAR = 0xFF12203C;
    static final int FIELD_NEAR = 0xFF060C1E;
    static final int PATH_FAR = 0xFF223252;
    static final int PATH_NEAR = 0xFF0C1526;
    static final int FLOWER = 0xFFEAF2FF;
    static final int FLOWER_GLOW = 0xFFA8C8FF;
    static final int WARM = 0xFFFFC98A;
    static final int STEM = 0xFF22395C;

    private static final float[][] PATH = {
            {0.64f, 1.10f}, {0.60f, 0.92f}, {0.565f, 0.74f}, {0.535f, 0.58f},
            {0.515f, 0.44f}, {0.505f, 0.335f}, {0.515f, 0.27f}, {0.55f, 0.225f},
    };

    private static float clock;
    private static float growT;
    private static long lastNanos;
    private static float mouseX = -1000f;
    private static float mouseY = -1000f;
    private static float sw;
    private static float sh;

    private static final List<Flower> FLOWERS = new ArrayList<>();
    private static final List<Blade> BLADES = new ArrayList<>();
    private static final List<Note> NOTES = new ArrayList<>();
    private static final List<Firefly> FIREFLIES = new ArrayList<>();
    private static final List<Stone> STONES = new ArrayList<>();
    private static final List<float[]> TUFTS = new ArrayList<>();   // {x, y, len, lean} of grass at the path edges
    private static final List<float[]> STEPS = new ArrayList<>();   // {x, y, r} darker trampled patches
    private static final List<float[]> GRASS = new ArrayList<>();   // {u, v, size, variant} of the baked tufts

    private Garden() {
    }

    /** The cursor in logical units drives the wind of the meadow. */
    static void mouse(float mx, float my) {
        mouseX = mx;
        mouseY = my;
    }

    /** Clears the meadow; {@code full} also resets the clock so the intro can stamp the path in again. */
    static void reset(boolean full) {
        growT = 0f;
        NOTES.clear();
        if (full) {
            clock = 0f;
            lastNanos = 0L;
            FLOWERS.clear();
            BLADES.clear();
            FIREFLIES.clear();
            STONES.clear();
            TUFTS.clear();
            STEPS.clear();
        }
    }

    static float clock() {
        return clock;
    }

    // ------------------------------------------------------------------ the frame

    /**
     * Paints the garden. {@code grow} is 0..1 while the meadow is still coming up (the intro), the rest of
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
        blades(c, w, h);
        grassTufts(c, w, h);
        flowers(c, w, h);
        fireflies(c, w, h, dt);
        notes(c, w, h, dt);
        haze(c, w, h);
    }

    // ------------------------------------------------------------------ sky and ground

    private static void sky(Canvas c, float w, float h) {
        float horizon = h * 0.30f;
        c.fill(Shape.rect(0f, 0f, w, horizon + 4f), 0xFF000000);
        c.gradientV(Shape.rect(0f, 0f, w, horizon + 4f), SKY_TOP, SKY_HORIZON);
        // soft clouds: wide slow hazes just above the horizon
        for (int i = 0; i < 3; i++) {
            float cx = w * (0.22f + 0.31f * i) + (float) Math.sin(clock * (0.021f + 0.007f * i) + i * 2.1f) * w * 0.06f;
            float cy = horizon * (0.30f + 0.22f * i);
            c.haze(Shape.rect(cx - w * 0.30f, cy - horizon * 0.12f, w * 0.60f, horizon * 0.24f, horizon * 0.12f),
                    0x182B4A86, 0x0C2B4A86, clock);
        }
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
        // a wide, cold moon glow hanging over the crest, left of the emblem
        float mx = w * 0.38f;
        float my = horizon * 0.42f;
        c.shadow(Shape.circle(mx, my, h * 0.055f), h * 0.24f, 0x1E4E7FD9, false);
        c.shadow(Shape.circle(mx, my, h * 0.02f), h * 0.08f, 0x3D6E9BE8, false);
        c.circle(mx, my, h * 0.016f, 0xE9F0FF);
    }

    private static void hill(Canvas c, float w, float h) {
        // the dark treeline standing on the crest
        float crest = h * 0.30f;
        Random trees = new Random(53L);
        c.fill(Shape.rect(0f, crest - h * 0.028f, w, h * 0.05f), 0xFF04080F);
        for (int i = 0; i < 34; i++) {
            float x = trees.nextFloat() * w;
            float r = h * (0.012f + 0.020f * trees.nextFloat());
            c.circle(x, crest - r * 0.35f, r, 0xFF04080F);
        }
        // the field: a big rounded mass whose crest runs across the screen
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

    // ------------------------------------------------------------------ the path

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
            float jitter = 1f + 0.06f * (float) Math.sin(i * 2.7f) + 0.03f * (float) Math.sin(i * 7.1f);
            float width = (h * 0.155f) * (0.18f + 0.82f * near * near) * jitter;
            float x0 = SAMPLES[i][0] * w;
            float y0 = SAMPLES[i][1] * h;
            float x1 = SAMPLES[i + 1][0] * w;
            float y1 = SAMPLES[i + 1][1] * h;
            // the trampled earth, darker at the edges
            c.line(x0, y0, x1, y1, width, Colors.lerp(PATH_NEAR, PATH_FAR, near));
            // the moonlight lying in a thin wet streak
            float sheen = (float) Math.sin(i * 0.9f + 1.3f);
            c.line(x0 - width * 0.13f, y0 - width * 0.10f, x1 - width * 0.13f, y1 - width * 0.10f,
                    width * 0.30f, ((int) (14 + 20 * near + 6 * sheen) << 24) | 0x5E7CB4);
            // a whisper of light on the far rim
            c.line(x0, y0, x1, y1, 1.1f, ((int) (12 + 16 * near) << 24) | 0x8FA8D2);
        }
        // footsteps: darker trampled patches along the way
        for (float[] s : STEPS) {
            if (s[1] > reveal) {
                continue;
            }
            c.shadow(Shape.circle(s[0] * w, s[2] * h, h * 0.012f * (0.4f + 0.6f * (1f - s[1]))),
                    h * 0.02f, 0x59000208, false);
        }
        // stones and pebbles along the edges
        for (Stone st : STONES) {
            if (st.t > reveal) {
                continue;
            }
            float k = 0.35f + 0.65f * (1f - st.t);
            float x = st.x * w;
            float y = st.y * h;
            float r = st.r * h * k;
            c.circle(x, y, r, 0xFF1A2742);
            c.circle(x - r * 0.28f, y - r * 0.32f, r * 0.42f, ((int) (120 * k) << 24) | 0x6B84B4);
            c.circle(x - r * 0.34f, y - r * 0.40f, r * 0.18f, ((int) (170 * k) << 24) | 0xC6D6F2);
        }
        // grass tufts leaning over the edges of the path
        for (float[] t : TUFTS) {
            if (t[4] > reveal) {
                continue;
            }
            float x = t[0] * w;
            float y = t[1] * h;
            float len = t[2] * h;
            float lean = t[3];
            float wind = windAt(x, y, clock) * 0.5f;
            c.line(x, y, x + (lean + wind) * len, y - len, Math.max(1f, len * 0.10f),
                    ((int) (150 + 70 * (1f - t[4])) << 24) | 0x2C466E);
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
        Random r = new GridRandom(77L);
        // stones along both edges
        for (int i = 0; i < 26; i++) {
            float t = 0.04f + 0.92f * r.nextFloat();
            int si = Math.min(SAMPLES.length - 2, (int) (t * (SAMPLES.length - 1)));
            float near = 1f - t;
            float width = (0.155f) * (0.18f + 0.82f * near * near);
            float side = r.nextFloat() < 0.5f ? -1f : 1f;
            STONES.add(new Stone(
                    SAMPLES[si][0] + side * width * (0.42f + 0.18f * r.nextFloat()),
                    SAMPLES[si][1] + (r.nextFloat() - 0.5f) * 0.012f,
                    t,
                    (0.006f + 0.013f * r.nextFloat()) * (0.4f + 0.9f * near)));
        }
        // grass leaning over the edges
        for (int i = 0; i < 46; i++) {
            float t = 0.02f + 0.96f * r.nextFloat();
            int si = Math.min(SAMPLES.length - 2, (int) (t * (SAMPLES.length - 1)));
            float near = 1f - t;
            float width = (0.155f) * (0.18f + 0.82f * near * near);
            float side = r.nextFloat() < 0.5f ? -1f : 1f;
            TUFTS.add(new float[]{
                    SAMPLES[si][0] + side * width * (0.50f + 0.10f * r.nextFloat()),
                    SAMPLES[si][1],
                    (0.012f + 0.030f * r.nextFloat()) * (0.35f + 0.95f * near),
                    side * (0.25f + 0.35f * r.nextFloat()),
                    t});
        }
        // darker trampled patches
        for (int i = 0; i < 16; i++) {
            float t = 0.05f + 0.9f * r.nextFloat();
            int si = Math.min(SAMPLES.length - 2, (int) (t * (SAMPLES.length - 1)));
            STEPS.add(new float[]{SAMPLES[si][0], t, SAMPLES[si][1]});
        }
    }

    private static float catmull(float a, float b, float cc, float d, float t) {
        return 0.5f * (2f * b + (cc - a) * t + (2f * a - 5f * b + 4f * cc - d) * t * t
                + (-a + 3f * b - 3f * cc + d) * t * t * t);
    }

    private static final class Stone {
        final float x;
        final float y;
        final float t;
        final float r;

        Stone(float x, float y, float t, float r) {
            this.x = x;
            this.y = y;
            this.t = t;
            this.r = r;
        }
    }

    // ------------------------------------------------------------------ grass

    private static void blades(Canvas c, float w, float h) {
        if (BLADES.isEmpty()) {
            Random r = new GridRandom(31L);
            for (int i = 0; i < 140; i++) {
                BLADES.add(new Blade(r));
            }
        }
        for (Blade b : BLADES) {
            b.paint(c, w, h);
        }
    }

    /** The baked grass tufts scattered over the meadow. */
    private static void grassTufts(Canvas c, float w, float h) {
        if (GRASS.isEmpty()) {
            Random r = new GridRandom(517L);
            for (int i = 0; i < 64; i++) {
                float side = r.nextFloat() < 0.5f ? -1f : 1f;
                float u = side * (0.06f + 0.52f * (float) Math.pow(r.nextFloat(), 0.8f));
                float v = 0.10f + 0.88f * r.nextFloat();
                GRASS.add(new float[]{u, v, 0.7f + 0.5f * r.nextFloat(), r.nextInt(3)});
            }
            GRASS.sort((a, b) -> Float.compare(a[1], b[1]));
        }
        for (float[] g : GRASS) {
            float depth = g[1];
            float scale = (0.30f + 0.95f * depth * depth) * g[2] * (h / 540f);
            float y = h * (0.33f + 0.72f * depth);
            float x = w * 0.5f + g[0] * w * (0.28f + 0.62f * depth);
            float sw = 46f * scale * growT;
            if (sw < 1f) {
                continue;
            }
            var view = MenuArt.grass((int) g[3]);
            if (view != null) {
                c.image(Shape.rect(x - sw * 0.5f, y - sw * 0.92f, sw, sw), view, 0f, 0f, 1f, 1f, 0xE6FFFFFF, false);
            }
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
        float phase;
        float hgt;

        Blade(Random r) {
            u = r.nextFloat() * 1.3f - 0.15f;
            v = 0.32f + 0.68f * r.nextFloat();
            phase = r.nextFloat() * 6.2831853f;
            hgt = 6f + 16f * (1f - v) * (0.5f + r.nextFloat());
        }

        void paint(Canvas c, float w, float h) {
            float y = h * (0.32f + 0.74f * v);
            float x = w * u;
            float wind = windAt(x, y, clock + phase) * hgt * 0.55f;
            int col = Colors.lerp(0x244068, 0x16294E, v);
            c.line(x, y, x + wind, y - hgt, 2f, col);
        }
    }

    // ------------------------------------------------------------------ the flowers

    private static void flowers(Canvas c, float w, float h) {
        if (FLOWERS.isEmpty()) {
            Random r = new GridRandom(97L);
            for (int i = 0; i < 96; i++) {
                FLOWERS.add(new Flower(r, i));
            }
            FLOWERS.sort((a, b) -> Float.compare(a.v, b.v));
        }
        for (Flower f : FLOWERS) {
            f.paint(c, w, h);
        }
    }

    /**
     * One flower: an umbel of tiny florets on a swaying stem (the night cow-parsley of the reference
     * field). The head leans in the wind and away from the cursor; a click makes it pulse and sing.
     */
    private static final class Flower {
        float u;
        float v;
        float size;
        float phase;
        float grow;
        float lean;
        float leanV;
        float pulse;
        float sx;
        float sy;
        float scale;
        int art;
        // the florets: {dx, dy, r, lit} in head radii; painted back to front (fallback path)
        final float[][] florets;

        Flower(Random r, int index) {
            // spread over the whole meadow, keeping clear of the path
            int tries = 0;
            do {
                float side = r.nextFloat() < 0.5f ? -1f : 1f;
                u = side * (0.09f + 0.50f * (float) Math.pow(r.nextFloat(), 0.72f));
                v = 0.04f + 0.94f * (float) Math.pow(r.nextFloat(), 0.85f);
                tries++;
            } while (onPath() && tries < 6);
            size = 0.62f + 0.38f * r.nextFloat();
            phase = r.nextFloat() * 6.2831853f;
            grow = r.nextFloat() * 0.55f;
            art = r.nextInt(4);

            // the dome of florets: three rings, front-to-back
            List<float[]> fl = new ArrayList<>();
            int rings = 3;
            for (int ring = 0; ring < rings; ring++) {
                float t = ring / (float) (rings - 1);
                float ringR = 0.98f - 0.44f * t;
                float ringY = -0.16f - 0.52f * t;
                int count = 11 - ring * 3;
                for (int i = 0; i < count; i++) {
                    float a = i / (float) count * 6.2831853f + ring * 0.53f + phase * 0.1f;
                    float dx = (float) Math.cos(a) * ringR;
                    float dy = ringY + (float) Math.sin(a) * ringR * 0.40f;
                    float lit = 0.5f + 0.5f * Math.max(0f, -dx * 0.55f - dy * 0.75f);
                    fl.add(new float[]{dx, dy, 0.185f - 0.045f * t, lit});
                }
            }
            fl.sort((a, b) -> Float.compare(a[1], b[1]));   // back florets first
            florets = fl.toArray(new float[0][]);
        }

        /** True when the flower would stand on the path. */
        private boolean onPath() {
            float px = pathXAt(v);
            float depth = v;
            float x = 0.5f + u * (0.30f + 0.60f * depth);
            return Math.abs(x - px) < 0.055f + 0.05f * (1f - depth);
        }

        void paint(Canvas c, float w, float h) {
            // perspective placement along the field: v is how near the flower is
            float depth = v;
            scale = (0.32f + 0.98f * depth * depth) * size * (h / 540f);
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
            // the lean has a spring of its own (a click kicks it)
            leanV += (0f - lean) * 0.42f - leanV * 0.072f;
            lean += leanV * 0.06f;
            float leanNow = (wind * 0.34f + lean + cursor) * g;
            float headR = 10.6f * scale * g;
            float stem = 46f * scale * g;
            float swayX = leanNow * stem * 0.55f;

            // the shadow the flower lays on the grass
            c.shadow(Shape.circle(x, yGround + 1.5f * scale, 3.2f * scale * g), 7f * scale,
                    0x5902060F, false);

            // stem: two curved segments
            float x0 = x;
            float y0 = yGround;
            float x1 = x + swayX * 0.35f;
            float y1 = yGround - stem * 0.55f;
            float x2 = x + swayX;
            float y2 = yGround - stem;
            c.line(x0, y0, x1, y1, 2.3f * scale * g, (175 << 24) | (STEM & 0xFFFFFF));
            c.line(x1, y1, x2, y2, 1.9f * scale * g, (175 << 24) | (STEM & 0xFFFFFF));
            // two narrow leaves
            float la = -0.62f + leanNow * 0.25f;
            float ll = stem * 0.34f;
            c.line(x + swayX * 0.18f, y0 - stem * 0.34f,
                    x + swayX * 0.18f + (float) Math.cos(la) * ll, y0 - stem * 0.34f + (float) Math.sin(la) * ll,
                    2.4f * scale * g, (170 << 24) | (STEM & 0xFFFFFF));
            float lb = -2.52f + leanNow * 0.25f;
            c.line(x + swayX * 0.42f, y0 - stem * 0.58f,
                    x + swayX * 0.42f + (float) Math.cos(lb) * ll * 0.9f, y0 - stem * 0.58f + (float) Math.sin(lb) * ll * 0.9f,
                    2.1f * scale * g, (170 << 24) | (STEM & 0xFFFFFF));

            // head: the baked umbel sprite; drawn florets when the texture is missing
            float glow = 0.16f + pulse * 0.85f;
            c.shadow(Shape.circle(x2, y2 - headR * 0.3f, headR * 1.02f), headR * (2.2f + pulse * 2.6f),
                    Colors.withAlpha(FLOWER_GLOW, (int) (30 + 110 * glow)), false);
            var head = MenuArt.head(art);
            if (head != null) {
                float s = headR * 2.6f * (1f + 0.07f * pulse);
                float hx = x2 - swayX * 0.10f;
                float hy = y2 - headR * 0.52f;
                c.image(Shape.rect(hx - s * 0.5f, hy - s * 0.5f, s, s), head, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            } else {
                float lod = headR > 8.5f ? 1f : (headR > 4.6f ? 0.7f : 0.42f);
                for (float[] f : florets) {
                    if (f[2] < 0.12f && lod < 0.7f) {
                        continue;
                    }
                    // higher florets of the dome sway a touch more
                    float fr = f[2] * headR * (1f + 0.10f * pulse);
                    float fx = x2 + f[0] * headR + swayX * (0.35f - f[1]) * 0.45f;
                    float fy = y2 + f[1] * headR;
                    int body = Colors.lerp(0x9DB2D6, FLOWER, f[3] * (0.78f + 0.22f * pulse));
                    c.circle(fx, fy, fr, (232 << 24) | (body & 0xFFFFFF));
                    if (lod >= 1f && fr > 1.7f) {
                        c.circle(fx - fr * 0.30f, fy - fr * 0.38f, fr * 0.42f, (130 << 24) | 0xFFFFFF);
                    }
                }
                // the warm heart under the umbel
                c.circle(x2, y2 + headR * 0.06f, headR * 0.30f, 0xFFD9C9A8);
            }
            c.shadow(Shape.circle(x2, y2, headR * 0.5f), headR * 0.9f,
                    Colors.withAlpha(WARM, (int) (22 + 80 * pulse)), false);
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

    /** The x of the path at depth {@code v}, in 0..1 of the screen width. */
    private static float pathXAt(float v) {
        float y = 0.225f + v * 0.875f;
        for (int i = 0; i < PATH.length - 1; i++) {
            if (y >= PATH[i][1] && y <= PATH[i + 1][1]) {
                float t = (y - PATH[i][1]) / (PATH[i + 1][1] - PATH[i][1] + 0.0001f);
                return Easing.lerp(PATH[i][0], PATH[i + 1][0], t);
            }
        }
        return 0.55f;
    }

    // ------------------------------------------------------------------ fireflies

    private static void fireflies(Canvas c, float w, float h, float dt) {
        if (FIREFLIES.isEmpty()) {
            Random r = new GridRandom(211L);
            for (int i = 0; i < 26; i++) {
                FIREFLIES.add(new Firefly(r));
            }
        }
        for (Firefly f : FIREFLIES) {
            f.update(dt);
            f.paint(c, w, h);
        }
    }

    /** A wandering mote of light over the grass. */
    private static final class Firefly {
        float u;
        float v;
        float t;
        float speed;
        float phase;

        Firefly(Random r) {
            u = r.nextFloat();
            v = 0.35f + 0.6f * r.nextFloat();
            speed = 0.10f + 0.16f * r.nextFloat();
            phase = r.nextFloat() * 6.2831853f;
        }

        void update(float dt) {
            t += dt * speed;
        }

        void paint(Canvas c, float w, float h) {
            float x = w * (0.06f + 0.88f * (0.5f + 0.5f * (float) Math.sin(t * 0.9f + phase * 7f)))
                    + (float) Math.sin(t * 0.31f + phase) * w * 0.05f;
            float y = h * (v * 0.75f + 0.22f) + (float) Math.sin(t * 0.53f + phase * 2.2f) * h * 0.05f;
            float glow = 0.35f + 0.65f * (float) Math.pow(0.5f + 0.5f * Math.sin(t * 1.4f + phase * 3f), 2.0);
            c.shadow(Shape.circle(x, y, 1.4f), 7f, Colors.withAlpha(0xBFE8FF, (int) (60 * glow)), false);
            c.circle(x, y, 1.25f, ((int) (200 * glow) << 24) | 0xEAF6FF);
        }
    }

    // ------------------------------------------------------------------ notes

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

    private static final Random SEED = new Random(1234567L);

    private static void notes(Canvas c, float w, float h, float dt) {
        for (int i = NOTES.size() - 1; i >= 0; i--) {
            Note n = NOTES.get(i);
            n.update(dt);
            if (n.dead()) {
                NOTES.remove(i);
            } else {
                n.paint(c);
            }
        }
    }

    /** A musical note that rises and fades; every click casts its own random shape. */
    private static final class Note {
        float x;
        float y;
        float age;
        float life = 1.9f;
        float vy = -26f;
        float vx;
        float sway;
        int kind;
        float size;
        int hue;

        Note(float x, float y, Random r) {
            this.x = x;
            this.y = y;
            vx = (r.nextFloat() - 0.5f) * 14f;
            sway = r.nextFloat() * 6.2831853f;
            kind = r.nextInt(5);
            size = 5.5f + 5f * r.nextFloat();
            hue = r.nextInt(360);
        }

        void update(float dt) {
            age += dt;
            y += vy * dt;
            x += (vx + (float) Math.sin(age * 2.2f + sway) * 22f) * dt;
        }

        boolean dead() {
            return age >= life;
        }

        void paint(Canvas c) {
            float k = Easing.outCubic(Easing.clamp01(age / life));
            float a = (1f - k) * 0.92f;
            if (a <= 0.02f) {
                return;
            }
            int col = (int) (a * 255f) << 24 | Colors.hsv(hue / 360f, 0.42f, 0.98f);
            float s = size * (1f + 0.25f * k);
            c.pushTranslate(x, y);
            switch (kind) {
                case 0 -> {   // heart
                    c.circle(-s * 0.32f, -s * 0.18f, s * 0.38f, col);
                    c.circle(s * 0.32f, -s * 0.18f, s * 0.38f, col);
                    c.line(-s * 0.58f, -s * 0.02f, 0f, s * 0.74f, s * 0.30f, col);
                    c.line(s * 0.58f, -s * 0.02f, 0f, s * 0.74f, s * 0.30f, col);
                }
                case 1 -> {   // a five-point sparkle: five strokes with round tips
                    for (int i = 0; i < 5; i++) {
                        double ang = -Math.PI / 2 + i * Math.PI * 2 / 5;
                        float tx = (float) Math.cos(ang) * s * 0.82f;
                        float ty = (float) Math.sin(ang) * s * 0.82f;
                        c.line(0f, 0f, tx, ty, s * 0.18f, col);
                        c.circle(tx, ty, s * 0.17f, col);
                    }
                    c.circle(0f, 0f, s * 0.22f, col);
                }
                case 2 -> {   // note: a head with a stem and a flag
                    c.circle(0f, s * 0.32f, s * 0.36f, col);
                    c.line(s * 0.30f, s * 0.30f, s * 0.30f, -s * 0.72f, s * 0.14f, col);
                    c.line(s * 0.30f, -s * 0.72f, s * 0.72f, -s * 0.52f, s * 0.12f, col);
                }
                case 3 -> {   // ring (a bubble of sound)
                    c.ring(0f, 0f, s * 0.55f, s * 0.14f, col);
                }
                default -> {   // a slim four-ray shine
                    c.line(0f, -s * 0.78f, 0f, s * 0.78f, s * 0.14f, col);
                    c.line(-s * 0.78f, 0f, s * 0.78f, 0f, s * 0.14f, col);
                    c.circle(0f, 0f, s * 0.16f, col);
                }
            }
            c.popTransform();
        }
    }

    // ------------------------------------------------------------------ wind and air

    /** A wandering wind shared by grass and flowers: two slow waves and a faster flutter. */
    static float windAt(float x, float y, float t) {
        float wind = 0.55f * (float) Math.sin(t * 0.62f + x * 0.008f + y * 0.004f)
                + 0.30f * (float) Math.sin(t * 1.31f + x * 0.015f - y * 0.006f + 1.7f)
                + 0.15f * (float) Math.sin(t * 2.7f + x * 0.03f + 4.2f);
        // a slow gust now and then
        float gust = 0.82f + 0.36f * (float) Math.pow(0.5f + 0.5f * Math.sin(t * 0.21f), 3.0);
        return wind * gust * aquamarine.aquamarine2.client.module.impl.MainMenu.windScale();
    }

    private static void haze(Canvas c, float w, float h) {
        float horizon = h * 0.30f;
        // a band of air over the crest
        c.gradientV(Shape.rect(0f, horizon - h * 0.02f, w, h * 0.16f), 0x1E23386E, 0x0023386E);
        // a soft cold veil in the lower corners
        c.vignette(0f, 0f, w, h, 0x38000208);
    }

    // ------------------------------------------------------------------ the greeting

    /** The greeting and the emblem over the crest; painted last, on top of the night. */
    static void decor(Canvas c, float w, float h, float alpha) {
        if (alpha <= 0f) {
            return;
        }
        c.pushAlpha(alpha);
        float t = clock;
        Emblem.paint(c, w * 0.5f, h * 0.185f, h * 0.108f, alpha, t);

        float y = h * 0.415f;
        float breathe = 0.90f + 0.10f * (float) Math.sin(t * 0.8f);
        // a wide soft glow of the greeting lighting up the grass
        c.shadow(Shape.rect(w * 0.5f - w * 0.22f, y - 22f, w * 0.44f, 34f, 16f), 22f,
                Colors.withAlpha(Theme.accent, (int) (26 * breathe)), false);
        int ink = 0xFFF4F8FF;
        String msg = "Добро пожаловать в Aquamarine! :3";
        c.textSoft(aquamarine.aquamarine2.client.render.font.Fonts.TEXT_BOLD, msg,
                w * 0.5f, y, 17f, ink, 5f);
        c.textCentered(aquamarine.aquamarine2.client.render.font.Fonts.TEXT_BOLD, msg, w * 0.5f, y, 17f, ink);
        // an aquamarine stroke under the words
        float line = w * 0.125f;
        c.fadeLine(Shape.rect(w * 0.5f - line * 0.5f, y + 17f, line, 1.6f, 0.8f),
                ((int) (150 * breathe) << 24) | 0x4FE3C1);
        c.popAlpha();
    }
}
