package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The opening of the game, at the very first entry (and whenever "Intro every time" is on): a rainbow ASCII
 * flower crosses a white page and sheds its petals, one petal lands on the screen; black ink splats eat the
 * white until the night is left; a large pixel-glitched flower sweeps low across the frame and the trampled
 * path appears behind it; the meadow of glowing flowers grows in, and the welcome line and the emblem light
 * up over the crest. After that the garden simply lives (see {@link Garden}).
 */
final class Intro {
    // timeline, seconds
    private static final float WHITE_END = 2.75f;
    private static final float INK_START = 2.45f;
    private static final float INK_END = 4.05f;
    private static final float PIXEL_A = 4.0f;
    private static final float PIXEL_B = 5.9f;
    private static final float PATH_A = 4.9f;
    private static final float BLOOM_A = 5.3f;
    private static final float DECOR_A = 6.7f;
    /** Hold here while the game is still loading, so nobody misses the show. */
    private static final float HOLD = 2.3f;

    static final float DONE_AT = 9.2f;

    private static float t;
    private static boolean played;
    private static long lastNanos;

    private static final List<Petal> PETALS = new ArrayList<>();
    private static final Ink[] INKS = new Ink[16];
    private static boolean built;

    private Intro() {
    }

    /** Starts the cinematic (or the quiet entrance). */
    static void start(boolean full) {
        t = full ? 0f : DONE_AT - 1.4f;
        played = full;
        built = false;
        PETALS.clear();
        lastNanos = 0L;
        Garden.reset(full);
    }

    static boolean running() {
        return t < DONE_AT;
    }

    static float time() {
        return t;
    }

    /** The garden grows in during the bloom; 1 once the intro is over. */
    static float gardenGrow() {
        return Easing.clamp01((t - BLOOM_A) / (DONE_AT - 2.2f - BLOOM_A));
    }

    /** How far the menu interface has come up. */
    static float uiShown() {
        return Easing.clamp01((t - DONE_AT + 1.5f) / 1.1f);
    }

    static void skip() {
        if (running()) {
            t = Math.min(DONE_AT, t + 1.2f);
        }
    }

    /** Fast-forwards the whole thing on a click or a key. */
    static void hurry(float dt) {
        if (running()) {
            t += dt * 2.6f;
        }
    }

    static void paint(Canvas c, float w, float h, float dt, boolean allow, boolean interactive, float alpha) {
        long now = System.nanoTime();
        float step = lastNanos == 0L ? 0f : Math.min(0.05f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        if (dt <= 0f) {
            dt = step;
        }
        if (running()) {
            // the white page holds while the game loads
            if (!allow && t > HOLD) {
                t += (HOLD - t) * (1f - (float) Math.exp(-dt * 6f));
            } else {
                t += dt;
            }
        }
        if (!built) {
            build();
        }
        c.pushAlpha(alpha);
        if (t < INK_END + 0.35f) {
            paper(c, w, h, dt);
        }
        if (t >= PIXEL_A - 0.45f && t < PIXEL_B + 0.55f) {
            pixelFlower(c, w, h);
        }
        if (t >= PATH_A - 0.6f) {
            float night = Easing.clamp01((t - BLOOM_A + 0.4f) / 1.1f);
            if (night > 0f) {
                c.pushAlpha(night);
                Garden.paint(c, w, h, dt, gardenGrow(), interactive);
                c.popAlpha();
            }
            // the black of the ink stays behind the night while it fades up
            if (night < 0.999f) {
                c.pushAlpha(1f - night);
                c.fill(Shape.rect(0f, 0f, w, h), 0xFF04070E);
                c.popAlpha();
            }
        }
        if (t >= DECOR_A) {
            float a = Easing.inOutCubic(Easing.clamp01((t - DECOR_A) / 1.3f));
            Garden.decor(c, w, h, a);
        }
        c.popAlpha();
    }

    // ------------------------------------------------------------------ the white page

    private static void paper(Canvas c, float w, float h, float dt) {
        // white until the ink has eaten it
        float eaten = Easing.clamp01((t - INK_START) / (INK_END - INK_START));
        c.fill(Shape.rect(0f, 0f, w, h), 0xFFF7F8FA);
        asciiFlower(c, w, h, dt);
        for (Petal p : PETALS) {
            p.update(dt);
            p.paint(c);
        }
        if (eaten > 0f) {
            for (Ink ink : INKS) {
                ink.paint(c, w, h, eaten);
            }
        }
    }

    private static void build() {
        built = true;
        Random r = new Random(41L);
        for (int i = 0; i < INKS.length; i++) {
            INKS[i] = new Ink(r, i / (float) INKS.length);
        }
        for (int i = 0; i < 7; i++) {
            PETALS.add(new Petal(r, i));
        }
    }

    // ------------------------------------------------------------------ the ASCII flower

    /** Every glyph of the flower is painted in its own rainbow colour. */
    private static final String[] ASCII = {
            "                                           :+***;",
            "                                           i****r",
            "                                           tfff*+,",
            "                                          ,*fffff:",
            "                          ..              ,fLLLLf;               .",
            "                         ,:;;:            :LLLLLLr            ,:::,",
            "                         ,it+ti,          i000000t          ,;rtri,",
            "                         ,i****+i         i000000+         :t++++i,",
            "                          i***ffft,       r888888*        i***+++i.",
            "                          :+*fffLL*:      t888888*      .tff***++:",
            "                           rfffLL00L:     t###888f     ,*LLff**+r.",
            "                           :*fLL0008L:    r######*    ,*00LLff*+:",
            "                            ifL0008880:   r######*   .f8000LLffr",
            "                             t000888##0,  i######+   *888000LL+,",
            "                             ,f0888####L, ;######t  +8888800Lf:",
            "                              :L88######* :8##888r r88888800L;",
            "                               :08#######t;0####8ii888888880i",
            "                                ;0######88t08###8tL88888880i",
            "                                 :0####888LL888#8088888880i",
            "                                  :L##8800LLL008###880880;",
            "                                   ,f880LfffffL0###8800L:",
            "                                    ,+LLff***ffL8###80*:",
            "                      .:;rt+*fffff+trr+ffffffffL0###0*rir+******+ti;,.",
            "                   .:it*fLL00888###880fffLL0Lfff0###0LL08888000LLf**+r;:.",
            "                  ,;t***fLL00888###880LLL08##0fL8###8LL00888000LLf**+ttr;,",
            "                 ,;r+***fLL00888##880LLL08####L8###80LL00888000LLf**+ttti:,",
            "                 ,:r+***fLL008888#880LL08###0f8###80LLL00888000LLf*++ttti:.",
            "                  ,;r+**ffL0088888880000###8LfL8880LffL00880000Lff*++tti:,",
            "                    ,:rt*fL0088888880Lf0###8LffLLLLf**fL080000LLff*+ri:,",
            "                       .,:;irttttri;:;*0###8Lf*ffffff*i::;irrrrri;:,",
            "                                    :f088##80Lff**ffLLf;",
            "                                   ;08008###80LffffLL000r",
            "                                  i0888088#8#800LLL000000t",
            "                                 r88888888L0#8880*00000000t",
            "                                r08888888Lr088880rf00000000t",
            "                               i088888880i:088888i:L0000000Lt",
            "                              ;L00088888r :088000i ;000000LLfi",
            "                             :fL0000888+  ;880000t  i0000LLLf*;",
            "                            .+fLL00000*   ;880000t   r00LLLff*+,",
            "                            i*ffLLL00*.   i000000+    tLLLff**+r",
            "                           :+**ffLLL*.    r000000+     rfff**++t;",
            "                          .r++**fff+.     r000000+      i***++ttr,",
            "                          :t+++***r       r000LLL+       ;+++tttr:",
            "                          ;tt++++;        iLLLLLL+        :rtttrr;.",
            "                         ,;ttttr,         ;fffffft         .;rrrr;,",
            "                         ,:iii:           :ffffffr           ,;;;:,",
            "                          ,,,.            :******;             ,,,",
            "                                          ,++++++:",
            "                                           r++++t,",
            "                                           ittttr",
            "                                           :tttt;",
            "                                           ,irtr:",
            "                                            :rr;.",
            "                                            ,;r,",
            "                                             :t,",
            "                                             ,t:",
            "                                             .t;",
            "                                              ti",
            "                                              rr",
            "                                              it",
            "                                              ;+.",
            "                                              :+,",
            "                                              ,+:",
            "                                              .+;",
            "                                               ti",
            "                                               rr",
            "                                               ir",
            "                                               ;t",
            "                                               :t.",
            "                                               ,r,",
            "                                               .r,",
            "                                                i:",
            "                                                i:",
            "                                                ;;iiiiii;:",
            "                                                iiiiirrrrrr;",
            "                                               ;rrrrrrrrttttr,",
            "                                               ;ttttttttttt+++:",
            "                                                t++++++++++++++:",
    };

    private static void asciiFlower(Canvas c, float w, float h, float dt) {
        // flies in from the right, grows a little as if coming closer, sheds petals along the way
        float fly = Easing.outCubic(Easing.clamp01(t / 2.15f));
        float x = Easing.lerp(w * 1.16f, w * 0.30f, fly);
        float y = Easing.lerp(h * 0.30f, h * 0.42f, fly) + (float) Math.sin(t * 1.7f) * h * 0.012f;
        float scale = Easing.lerp(1f, 1.24f, fly) * (h / 540f);
        float cell = 7.2f * scale;
        float fade = 1f - Easing.clamp01((t - WHITE_END + 0.25f) / 0.5f);
        if (fade <= 0f) {
            return;
        }
        c.pushAlpha(fade);
        float cx = x;
        float cy = y;
        int rows = ASCII.length;
        for (int row = 0; row < rows; row++) {
            String line = ASCII[row];
            for (int col = 0; col < line.length(); col++) {
                char ch = line.charAt(col);
                if (ch == ' ') {
                    continue;
                }
                float gx = cx + (col - line.length() * 0.5f) * cell * 0.72f;
                float gy = cy + (row - rows * 0.5f) * cell;
                // the hue walks around the flower and along it: every element its own rainbow slot
                float hue = (col / (float) line.length() + row / (float) rows * 0.55f + t * 0.03f) % 1f;
                int colr = Colors.hsv(hue, 0.62f, 0.96f);
                String s = String.valueOf(ch);
                c.text(Fonts.TEXT_BOLD, s, gx, gy, cell * 1.12f, colr);
            }
        }
        c.popAlpha();
    }

    /** A shed petal of the ASCII flower: a little rainbow glyph that flutters down. */
    private static final class Petal {
        float x;
        float y;
        float vx;
        float vy;
        float rot;
        float spin;
        float hue;
        float delay;
        char glyph;
        boolean landed;

        Petal(Random r, int index) {
            delay = 0.75f + index * 0.19f + r.nextFloat() * 0.12f;
            hue = r.nextFloat();
            spin = (r.nextFloat() - 0.5f) * 3f;
            glyph = "|/\\~*".charAt(r.nextInt(5));
        }

        void update(float dt) {
            if (landed) {
                return;
            }
            if (t < delay) {
                return;
            }
            if (vy == 0f) {
                float fly = Easing.outCubic(Easing.clamp01(delay / 2.15f));
                x = Easing.lerp(960f * 1.16f, 960f * 0.30f, fly);
                y = Easing.lerp(540f * 0.30f, 540f * 0.42f, fly);
                vx = 18f + spin * 6f;
                vy = 26f;
            }
            vy += 150f * dt;
            vx += (float) Math.sin((t - delay) * 2.6f + hue * 9f) * 90f * dt;
            x += vx * dt;
            y += vy * dt;
            rot += spin * dt;
            if (y > 540f * 0.82f && hue > 0.55f) {
                landed = y > 540f * 0.86f;
                if (landed) {
                    y = 540f * 0.86f;
                }
            }
        }

        void paint(Canvas c) {
            if (t < delay) {
                return;
            }
            float a = landed ? 0.85f : 0.9f;
            int colr = (int) (a * 255f) << 24 | Colors.hsv(hue, 0.6f, 0.95f);
            String s = String.valueOf(glyph);
            c.pushTranslate(x, y);
            c.text(Fonts.TEXT_BOLD, s, -6f, 0f, 26f, colr);
            c.popTransform();
        }
    }

    // ------------------------------------------------------------------ the ink

    /**
     * One splat of black ink: irregular lobes with a drip or two and a close spray, like wet
     * watercolour - smooth body, ragged edge.
     */
    private static final class Ink {
        float x;
        float y;
        float r;
        float start;
        final float[] lobes;
        final float[] drips;
        final float[] spray;

        Ink(Random rnd, float order) {
            x = rnd.nextFloat();
            y = rnd.nextFloat();
            r = 0.10f + 0.13f * rnd.nextFloat();
            start = order * 0.72f;
            int n = 5 + rnd.nextInt(4);
            lobes = new float[n * 3];
            for (int i = 0; i < n; i++) {
                lobes[i * 3] = (0.15f + 0.70f * rnd.nextFloat()) * r;
                lobes[i * 3 + 1] = rnd.nextFloat() * 6.2831853f;
                lobes[i * 3 + 2] = (0.30f + 0.65f * rnd.nextFloat()) * r;
            }
            int dn = 1 + rnd.nextInt(2);
            drips = new float[dn * 2];
            for (int i = 0; i < dn; i++) {
                drips[i * 2] = rnd.nextFloat() * 6.2831853f;
                drips[i * 2 + 1] = 0.9f + 0.5f * rnd.nextFloat();
            }
            spray = new float[9];
            for (int i = 0; i < 3; i++) {
                spray[i * 3] = rnd.nextFloat() * 6.2831853f;
                spray[i * 3 + 1] = (1.0f + 0.45f * rnd.nextFloat()) * r;
                spray[i * 3 + 2] = (0.03f + 0.06f * rnd.nextFloat()) * r;
            }
        }

        void paint(Canvas c, float w, float h, float global) {
            float local = Easing.clamp01((global * 1.45f - start) / 0.42f);
            if (local <= 0f) {
                return;
            }
            float ease = Easing.outCubic(local);
            float cx = x * w;
            float cy = y * h;
            float rad = r * Math.min(w, h) * 1.35f * ease;
            // the body: irregular lobes, ragged like wet ink
            for (int i = 0; i + 2 < lobes.length; i += 3) {
                float d = lobes[i] * Math.min(w, h) * 1.35f * ease;
                float a = lobes[i + 1];
                c.circle(cx + (float) Math.cos(a) * d, cy + (float) Math.sin(a) * d * 0.85f,
                        lobes[i + 2] * Math.min(w, h) * 1.35f * ease, 0xE805070C);
            }
            c.circle(cx, cy, rad * 0.55f, 0xFF05070C);
            // drips: little chains of shrinking drops
            float dd = Easing.clamp01((local - 0.3f) / 0.55f);
            if (dd > 0f) {
                for (int i = 0; i + 1 < drips.length; i += 2) {
                    float a = drips[i];
                    float len = drips[i + 1] * rad * dd;
                    for (int j = 0; j < 3; j++) {
                        float d = rad * 0.9f + len * (0.35f + 0.22f * j);
                        float dr = rad * (0.16f - 0.045f * j);
                        if (dr > 1.5f) {
                            c.circle(cx + (float) Math.cos(a) * d, cy + (float) Math.sin(a) * d + j * rad * 0.12f,
                                    dr, 0xC405070C);
                        }
                    }
                }
                for (int i = 0; i + 2 < spray.length; i += 3) {
                    float a = spray[i];
                    c.circle(cx + (float) Math.cos(a) * spray[i + 1] * Math.min(w, h) * 1.35f * ease,
                            cy + (float) Math.sin(a) * spray[i + 1] * Math.min(w, h) * 1.35f * ease,
                            spray[i + 2] * Math.min(w, h) * 1.35f, 0xC405070C);
                }
            }
        }
    }

    // ------------------------------------------------------------------ the pixel flower

    /** Warm pixel flower of the second reference: white-hot core, orange body, red edge, glitch slices. */
    private static final String[] PIX = {
            "....................ywww..",
            ".................y.ywwww..",
            "..............y.yyywwwwr..",
            "...........y.yyyywwwwrrr..",
            ".........yyyyyywwwwwrrrr..",
            "....w..yyyyyywwwwwrrrrrr..",
            "...wwwyyyyyywwwwwrrrrrrr..",
            "..wwwwyyyyywwwwwrrrrrrrd..",
            ".wwwwwyyyywwwwwrrrrrrrdd..",
            ".wwwwwwyywwwwwrrrrrrrddd..",
            ".wwwwwwwwwwwwrrrrrrrdddd..",
            "..wwwwwwwwwwrrrrrrrdddd...",
            "...wwwwwwwwrrrrrrdddd.....",
            "....wwwwwwwrrrrdddd.......",
            ".....wwwwwrrrddd..........",
            "......wwwrrdd.............",
            ".......wrd................",
    };

    private static void pixelFlower(Canvas c, float w, float h) {
        float p = Easing.clamp01((t - PIXEL_A) / (PIXEL_B - PIXEL_A));
        if (p <= 0f || p >= 1f) {
            return;
        }
        float ease = p * p * (3f - 2f * p);
        // a low arc: in at the bottom right, out at the bottom left, close to the lens
        float x = Easing.lerp(w * 1.18f, -w * 0.22f, ease);
        float y = h * 1.02f - (float) Math.sin(p * Math.PI) * h * 0.42f;
        float scale = (h / 540f) * (3.2f + 1.1f * (float) Math.sin(p * Math.PI));
        float cell = 6.2f * scale;
        float alpha = Math.min(1f, Easing.clamp01(p / 0.1f) + Easing.clamp01((1f - p) / 0.12f));
        c.pushAlpha(alpha);
        Random glitch = new Random((long) (t * 24) * 7919L);
        for (int row = 0; row < PIX.length; row++) {
            String line = PIX[row];
            // whole rows jump sideways now and then
            float rowShift = glitch.nextFloat() < 0.18f ? (glitch.nextFloat() - 0.5f) * cell * 3.2f : 0f;
            for (int col = 0; col < line.length(); col++) {
                char ch = line.charAt(col);
                if (ch == '.') {
                    continue;
                }
                int rgb = switch (ch) {
                    case 'w' -> 0xFFF6ECD8;
                    case 'y' -> 0xFFFFD98A;
                    case 'o' -> 0xFFE98A3D;
                    case 'r' -> 0xFFC23B22;
                    default -> 0xFF321428;
                };
                float gx = x + (col - line.length() * 0.5f) * cell + rowShift;
                float gy = y + (row - PIX.length * 0.5f) * cell;
                c.rect(gx, gy, cell * 1.04f, cell * 1.04f, 0f, 0xFF000000 | rgb);
            }
            // a bright glitch seam across the body
            if (row == 6 && glitch.nextFloat() < 0.5f) {
                c.fill(Shape.rect(x - line.length() * cell * 0.5f, y + (row - PIX.length * 0.5f) * cell,
                        line.length() * cell, cell * 0.28f), 0x66FFE9C4);
            }
        }
        // the glow it drags along
        c.shadow(Shape.circle(x, y, cell * 4f), cell * 7f, 0x3FFFA14E, false);
        c.popAlpha();
    }
}
