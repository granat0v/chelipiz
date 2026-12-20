package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Easing;

/**
 * Sleek cinematic opening sequence (replayable anytime via {@code R}):
 * <ol>
 *   <li><b>ASCII</b> (0.00–1.25s): 22 batched monospace rows materialize under a sweeping emerald scanline and calm ash.</li>
 *   <li><b>3D Skull Spin</b> (1.25–2.85s): Shockwave ring transitions into the razor-clean emerald 3D skull coin spinning smoothly around Y.</li>
 *   <li><b>Reveal</b> (2.85–3.45s): Seamless dissolve hands off straight to the glass ClickGui menu.</li>
 * </ol>
 */
public final class PvzIntroRenderer {
    public static final float T_ASCII_END = 1.25f;
    public static final float T_SPIN_END = 2.85f;
    public static final float T_REVEAL_END = 3.45f;
    public static final float TOTAL_DURATION = T_REVEAL_END;

    static final String[] ASCII_HEAD = {
            "                                          ",
            "              :::::::::::::. :            ",
            "         :.:::::::::::::::::::.           ",
            "        .:::::::::---=------::::::        ",
            "      .:::----=*##%%@@@@%%%%#*+-:::.      ",
            "    ::::::=*#@@@@@@@@@@@%%%%%###+-:::::   ",
            "   .::::=#%@@@@@@@@%%%%@%%%%%#####*=::::  ",
            "  .:::-*%%%%%%%%###%@@@%%######****%*-::: ",
            "=::::=%%%%%%@@%%%@@@@@#+++++==+*****#*-:: ",
            " :::-*#*+=+*%%%%@%%%%*+%@@%%%#==*+++*%+::.",
            " ::::-+*#%%*=#%%%%%%#=%@%%###*+:=====##::.",
            " :::-*#*++*#*-%%%%%%*=%####+*=-:-----=*:: ",
            " :::-*######=-#**+-*#:=++*+==-:.--:-:-+   ",
            "  :::-=+++=--**-**=+**--::::..:--:::::-   ",
            "   ::-#*+=++**********+++-----:::::       ",
            "   -::-===-=-=+-----:-==+==-::=           ",
            "     :::::.:-*+-..=-..:..---::=           ",
            "       ::::::-:......:=-.--               ",
            "     -   ::=+==--::::-=-:=-               ",
            "          :===++++*+++==-                 ",
            "      =      -::::                        ",
            "                                          "
    };

    private static final int ASH_COUNT = 28;
    private static final float[] ASH_X = new float[ASH_COUNT];
    private static final float[] ASH_Y = new float[ASH_COUNT];
    private static final float[] ASH_SPEED = new float[ASH_COUNT];
    private static final float[] ASH_SIZE = new float[ASH_COUNT];
    private static final float[] ASH_DRIFT = new float[ASH_COUNT];
    private static final float[] ASH_PHASE = new float[ASH_COUNT];
    private static final float[] ASH_ALPHA = new float[ASH_COUNT];

    static {
        long seed = 0x5A0B1E2026L;
        for (int i = 0; i < ASH_COUNT; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_X[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_Y[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SPEED[i] = 0.05f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.14f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SIZE[i] = 1.3f + (((seed >>> 33) & 0xFFFF) / 65535f) * 2.2f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_DRIFT[i] = 10f + (((seed >>> 33) & 0xFFFF) / 65535f) * 18f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_ALPHA[i] = 0.16f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.32f;
        }
    }

    private float t;
    private float spinAngle;
    private boolean finished;
    private static boolean playedThisSession;

    public void beginIfFirstTime() {
        if (!playedThisSession) {
            playedThisSession = true;
            restart();
        } else {
            t = TOTAL_DURATION + 1f;
            finished = true;
        }
    }

    public void restart() {
        t = 0f;
        spinAngle = 0f;
        finished = false;
    }

    public boolean canSkip() {
        return t > 0.45f;
    }

    public void skip() {
        t = TOTAL_DURATION + 1f;
        finished = true;
    }

    public boolean isOverlayVisible() {
        return !finished && t < T_REVEAL_END;
    }

    public float revealProgress() {
        if (finished) return 1f;
        if (t < T_SPIN_END) return 0f;
        return Math.min(1f, (t - T_SPIN_END) / (T_REVEAL_END - T_SPIN_END));
    }

    public void update(float dt) {
        if (finished) return;
        float clamped = Math.min(Math.max(0f, dt), 0.055f);
        t += clamped;
        if (t >= T_ASCII_END && t < T_SPIN_END) {
            float u = (t - T_ASCII_END) / (T_SPIN_END - T_ASCII_END);
            spinAngle = Easing.outCubic(u) * (float) (Math.PI * 4.0);
        } else if (t >= T_SPIN_END) {
            spinAngle = 0f;
        }
        if (t >= TOTAL_DURATION) {
            finished = true;
        }
    }

    public void render(Canvas c, float w, float h) {
        if (finished || t >= T_REVEAL_END) {
            return;
        }

        int acc = PvzTheme.accent();
        int acc2 = PvzTheme.accent2();
        float fade = 1f;
        if (t >= T_SPIN_END) {
            fade = 1f - Easing.inOutCubic(revealProgress());
        }

        c.pushAlpha(fade);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), PvzTheme.BG_TOP, PvzTheme.BG_BOT);
        // Full-viewport GPU haze (zero circular seam)
        c.haze(Shape.rect(0f, 0f, w, h, 0f), Colors.alpha(acc, 0.16f), Colors.alpha(acc2, 0.10f), t * 0.78f);
        drawFallingAsh(c, w, h, t, 0.92f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.455f;
        float logoSize = Math.min(224f, Math.min(w, h) * 0.41f);

        // Sleek cinematic hairline bars expanding smoothly from center
        float barSpread = Easing.outCubic(Math.min(1f, t / 0.55f));
        float lineW = w * 0.62f * barSpread;
        c.fadeLine(Shape.rect(cx - lineW * 0.5f, 26f, lineW, 1.1f, 0f), Colors.alpha(acc, 0.28f));
        c.fadeLine(Shape.rect(cx - lineW * 0.5f, h - 26f, lineW, 1.1f, 0f), Colors.alpha(acc, 0.24f));

        // Counter-rotating ultra-thin tech rings framing the centerpiece
        float ringIn = Easing.outCubic(Math.min(1f, t / 0.70f));
        float r1 = logoSize * (0.64f + 0.04f * (1f - ringIn));
        float r2 = logoSize * 0.54f;
        float a1 = t * 0.55f;
        float a2 = -t * 0.72f;
        c.arc(cx, cy, r1, a1, a1 + 1.85f, 1.1f, Colors.alpha(acc, 0.24f * ringIn));
        c.arc(cx, cy, r1, a1 + 3.14f, a1 + 4.55f, 0.9f, Colors.alpha(acc2, 0.16f * ringIn));
        c.arc(cx, cy, r2, a2, a2 + 1.25f, 0.85f, Colors.alpha(0xFFD6FFF0, 0.16f * ringIn));

        // 1. Batched 22-line ASCII skull with sweeping mint scanline
        if (t < T_ASCII_END + 0.26f) {
            float reveal = Math.min(1f, t / (T_ASCII_END * 0.74f));
            float out = t < T_ASCII_END ? 1f : 1f - (t - T_ASCII_END) / 0.26f;
            float sc = 0.93f + 0.07f * Easing.outCubic(Math.min(1f, t / 0.85f));
            c.pushAlpha(out);
            drawAsciiHead(c, cx, cy, logoSize * 1.14f * sc, reveal, t);
            c.popAlpha();
        }

        // Shockwave ring on ASCII -> 3D skull handoff
        float burst = t - (T_ASCII_END - 0.10f);
        if (burst >= 0f && burst < 0.75f) {
            float u = burst / 0.75f;
            float eu = Easing.outCubic(u);
            float br = logoSize * (0.28f + eu * 0.72f);
            c.arc(cx, cy, br, 0f, (float) (Math.PI * 2.0), Math.max(0.7f, 2.6f * (1f - u)),
                    Colors.alpha(acc, 0.55f * (1f - u)));
        }

        // 2. Crystal-clean spinning 3D emerald skull medallion (zero black halo!)
        if (t >= T_ASCII_END - 0.14f) {
            float enter = Math.min(1f, (t - (T_ASCII_END - 0.14f)) / 0.28f);
            float scale = (0.90f + 0.10f * Easing.outBack(enter)) * (t >= T_SPIN_END ? 1f + revealProgress() * 0.06f : 1f);
            float sz = logoSize * scale;

            // Soft emerald backlight halo behind spinning 3D coin
            float haloR = sz * 0.42f;
            c.shadow(Shape.rect(cx - haloR, cy - haloR, haloR * 2f, haloR * 2f, haloR), 52f,
                    Colors.alpha(acc, 0.18f * enter), false);

            GpuTextureView spin = PvzTextures.introSpin();
            if (spin != null) {
                int frames = PvzTextures.INTRO_SPIN_FRAMES;
                float norm = (spinAngle / (float) (Math.PI * 2.0)) % 1f;
                if (norm < 0f) norm += 1f;
                int frame = t >= T_SPIN_END ? 0 : ((int) (norm * frames) % frames);
                float u0 = frame / (float) frames;
                float u1 = (frame + 1) / (float) frames;
                c.pushAlpha(enter);
                c.image(Shape.rect(cx - sz * 0.5f, cy - sz * 0.5f, sz, sz, 0f), spin, u0, 0f, u1, 1f, 0xFFFFFFFF, false);
                c.popAlpha();
            }
        }

        // Minimal Unbounded Medium brand mark + slender animated progress indicator
        float textIn = Easing.outCubic(Math.min(1f, Math.max(0f, (t - 0.16f) / 0.34f)));
        float labelY = cy + logoSize * 0.64f;
        c.pushAlpha(textIn);
        c.pushTranslate(0f, (1f - textIn) * 8f);
        c.textCentered(Fonts.BRAND, "Zombie", cx, labelY, 17f, PvzTheme.BONE_TEXT);

        float pBarW = 104f;
        float pBarX = cx - pBarW * 0.5f;
        float pBarY = labelY + 18f;
        float p = Math.min(1f, t / T_SPIN_END);
        c.rect(pBarX, pBarY, pBarW, 2.2f, 1.1f, Colors.alpha(0xFFFFFFFF, 0.08f));
        if (p > 0.01f) {
            c.rect(pBarX, pBarY, Math.max(3f, pBarW * p), 2.2f, 1.1f, acc);
        }
        c.popTransform();
        c.popAlpha();

        c.vignette(0f, 0f, w, h, 0x66020604);
        c.popAlpha();
    }

    public static void drawFallingAsh(Canvas c, float w, float h, float time, float alpha, float speedMul) {
        if (alpha <= 0.01f) return;
        int acc = PvzTheme.accent();
        for (int i = 0; i < ASH_COUNT; i++) {
            float fy = (ASH_Y[i] + time * ASH_SPEED[i] * speedMul) % 1.08f - 0.04f;
            float fx = ASH_X[i] * w + (float) Math.sin(time * 1.05f + ASH_PHASE[i]) * ASH_DRIFT[i];
            float s = ASH_SIZE[i];
            int col = (i % 4 == 0) ? acc : 0xFFB8DDD0;
            c.rect(fx, fy * h, s, s, s * 0.5f, Colors.alpha(col, ASH_ALPHA[i] * alpha));
        }
    }

    public static void drawAsciiHead(Canvas c, float cx, float cy, float boxHeight, float reveal, float time) {
        int rows = ASCII_HEAD.length;
        float cellH = boxHeight / rows;
        float startY = cy - (rows * cellH) * 0.5f;
        float fontS = Math.max(5.8f, cellH * 0.62f);

        int shownRows = (int) Math.ceil(reveal * rows);
        // Smooth vertical scanline crest sweeping across materialized rows
        float scanRow = ((time * 14f) % (rows + 4f)) - 2f;

        for (int r = 0; r < Math.min(rows, shownRows); r++) {
            float ry = startY + (r + 0.5f) * cellH;
            boolean edge = (r == shownRows - 1 && reveal < 0.99f);
            float scanBoost = Math.max(0f, 1f - Math.abs(r - scanRow) * 0.55f);
            float pulse = 0.86f + 0.14f * (float) Math.sin(time * 4.2f + r * 0.45f);
            int baseCol = (r >= 4 && r <= 12) ? 0xFFC2EBDC : 0xFF6A9284;
            int col = edge ? 0xFFEDFFF7 : Colors.lerp(baseCol, 0xFF9BFFDD, scanBoost * 0.72f);
            c.textCentered(Fonts.MC_TAG, ASCII_HEAD[r], cx, ry, fontS, Colors.alpha(col, Math.min(1f, pulse + scanBoost * 0.18f)));
        }

        // Delicate glowing scanline beam riding down the ASCII portrait
        if (scanRow >= 0f && scanRow <= rows - 1f && reveal > 0.35f) {
            float sy = startY + (scanRow + 0.5f) * cellH;
            c.fadeLine(Shape.rect(cx - boxHeight * 0.52f, sy, boxHeight * 1.04f, 1.0f, 0f),
                    Colors.alpha(PvzTheme.accent(), 0.28f));
        }
    }
}
