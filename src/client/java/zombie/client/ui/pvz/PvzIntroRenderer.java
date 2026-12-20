package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Easing;

/**
 * Unslopped opening sequence over the live neon-wave backdrop (replayable via {@code R}):
 * clean batched ASCII portrait -> smooth glow burst -> spinning 3D skull medallion -> dissolve into menu.
 */
public final class PvzIntroRenderer {
    public static final float T_ASCII_END = 1.15f;
    public static final float T_SPIN_END = 2.65f;
    public static final float T_REVEAL_END = 3.25f;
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
            spinAngle = Easing.outCubic(u) * (float) (Math.PI * 2.0);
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
        PvzTheme.drawBackdrop(c, w, h, t, -1000f, -1000f, 0f);

        float cx = w * 0.5f;
        float cy = h * 0.46f;
        float logoSize = Math.min(228f, Math.min(w, h) * 0.42f);

        // Soft ambient Gaussian bloom behind centerpiece
        float glowR = logoSize * 0.46f;
        c.shadow(Shape.rect(cx - glowR, cy - glowR, glowR * 2f, glowR * 2f, glowR), 76f,
                Colors.alpha(acc2, 0.22f), false);
        c.shadow(Shape.rect(cx - glowR * 0.65f, cy - glowR * 0.65f, glowR * 1.3f, glowR * 1.3f, glowR * 0.65f), 40f,
                Colors.alpha(acc, 0.22f), false);

        if (t < T_ASCII_END + 0.24f) {
            float reveal = Math.min(1f, t / (T_ASCII_END * 0.72f));
            float out = t < T_ASCII_END ? 1f : 1f - (t - T_ASCII_END) / 0.24f;
            float sc = 0.94f + 0.06f * Easing.outCubic(Math.min(1f, t / 0.85f));
            c.pushAlpha(out);
            drawAsciiHead(c, cx, cy, logoSize * 1.14f * sc, reveal, t);
            c.popAlpha();
        }

        if (t >= T_ASCII_END - 0.14f) {
            float enter = Math.min(1f, (t - (T_ASCII_END - 0.14f)) / 0.28f);
            float scale = (0.90f + 0.10f * Easing.outCubic(enter)) * (t >= T_SPIN_END ? 1f + revealProgress() * 0.05f : 1f);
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

        float textIn = Easing.outCubic(Math.min(1f, Math.max(0f, (t - 0.16f) / 0.34f)));
        c.pushAlpha(textIn);
        c.textCentered(Fonts.BRAND, "Zombie", cx, cy + logoSize * 0.64f, 18f, PvzTheme.BONE_TEXT);
        c.popAlpha();

        c.popAlpha();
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
            float pulse = 0.88f + 0.12f * (float) Math.sin(time * 3.8f + r * 0.4f);
            int col = edge ? 0xFFF2FFFB : ((r >= 4 && r <= 12) ? 0xFFCDEEE5 : 0xFF6B8E88);
            c.textCentered(Fonts.MC_TAG, ASCII_HEAD[r], cx, ry, fontS, Colors.alpha(col, pulse));
        }
    }
}
