package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Easing;

/**
 * Clean, sleek, zero-cartoon opening sequence (replayable anytime via {@code R}):
 * <ol>
 *   <li><b>ASCII</b> (0.00–1.25s): 22 batched monospace rows materialize the skull under calm ambient ash.</li>
 *   <li><b>3D Skull Spin</b> (1.25–2.85s): Crossfades into the metallic emerald-lit 3D skull ({@code image-3}) spinning around Y and easing straight forward.</li>
 *   <li><b>Reveal</b> (2.85–3.45s): Dark veil smoothly dissolves to reveal the glass ClickGui-style title menu.</li>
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

    private static final int ASH_COUNT = 24;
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
            ASH_SPEED[i] = 0.06f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.16f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SIZE[i] = 1.4f + (((seed >>> 33) & 0xFFFF) / 65535f) * 2.2f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_DRIFT[i] = 10f + (((seed >>> 33) & 0xFFFF) / 65535f) * 18f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_ALPHA[i] = 0.18f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.36f;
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
        return t > 0.50f;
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
            // Smooth fast launch decelerating straight onto front face (0 mod 2pi)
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

        float fade = 1f;
        if (t >= T_SPIN_END) {
            fade = 1f - Easing.inOutCubic(revealProgress());
        }

        c.pushAlpha(fade);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), PvzTheme.BG_TOP, PvzTheme.BG_BOT);
        drawFallingAsh(c, w, h, t, 0.90f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.46f;
        float logoSize = Math.min(220f, Math.min(w, h) * 0.40f);
        // Full-viewport haze avoids any circular seam behind the ASCII/3D skull
        c.haze(Shape.rect(0f, 0f, w, h, 0f),
                Colors.alpha(PvzTheme.accent(), 0.14f), Colors.alpha(PvzTheme.accent2(), 0.09f), t * 0.8f);

        // 1. Fast 22-line ASCII skull materializing
        if (t < T_ASCII_END + 0.28f) {
            float reveal = Math.min(1f, t / (T_ASCII_END * 0.78f));
            float out = t < T_ASCII_END ? 1f : 1f - (t - T_ASCII_END) / 0.28f;
            float sc = 0.94f + 0.06f * Easing.outCubic(Math.min(1f, t / 0.85f));
            c.pushAlpha(out);
            drawAsciiHead(c, cx, cy, logoSize * 1.16f * sc, reveal, t);
            c.popAlpha();
        }

        // 2. Spinning 3D metallic skull (image-3) settling cleanly on front face
        if (t >= T_ASCII_END - 0.14f) {
            float enter = Math.min(1f, (t - (T_ASCII_END - 0.14f)) / 0.28f);
            float scale = (0.92f + 0.08f * Easing.outCubic(enter)) * (t >= T_SPIN_END ? 1f + revealProgress() * 0.06f : 1f);
            float sz = logoSize * scale;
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

        // Minimal brand caption in Unbounded Medium
        float textIn = Math.min(1f, Math.max(0f, (t - 0.18f) / 0.30f));
        c.pushAlpha(textIn);
        c.textCentered(Fonts.BRAND, "Zombie", cx, cy + logoSize * 0.62f, 16f, PvzTheme.BONE_TEXT);
        c.popAlpha();

        c.popAlpha();
    }

    public static void drawFallingAsh(Canvas c, float w, float h, float time, float alpha, float speedMul) {
        if (alpha <= 0.01f) return;
        for (int i = 0; i < ASH_COUNT; i++) {
            float fy = (ASH_Y[i] + time * ASH_SPEED[i] * speedMul) % 1.08f - 0.04f;
            float fx = ASH_X[i] * w + (float) Math.sin(time * 1.05f + ASH_PHASE[i]) * ASH_DRIFT[i];
            float s = ASH_SIZE[i];
            c.rect(fx, fy * h, s, s, s * 0.5f, Colors.alpha(0xFFB8DDD0, ASH_ALPHA[i] * alpha));
        }
    }

    public static void drawAsciiHead(Canvas c, float cx, float cy, float boxHeight, float reveal, float time) {
        int rows = ASCII_HEAD.length;
        float cellH = boxHeight / rows;
        float startY = cy - (rows * cellH) * 0.5f;
        float fontS = Math.max(5.8f, cellH * 0.62f);

        int shownRows = (int) Math.ceil(reveal * rows);
        for (int r = 0; r < Math.min(rows, shownRows); r++) {
            float ry = startY + (r + 0.5f) * cellH;
            boolean edge = (r == shownRows - 1 && reveal < 0.99f);
            float pulse = 0.88f + 0.12f * (float) Math.sin(time * 4.2f + r * 0.45f);
            int col = edge ? 0xFFE6FFF4 : ((r >= 4 && r <= 12) ? 0xFFC2E8DA : 0xFF6B8F83);
            c.textCentered(Fonts.MC_TAG, ASCII_HEAD[r], cx, ry, fontS, Colors.alpha(col, pulse));
        }
    }
}
