package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Easing;

/**
 * Full cinematic entrance sequence played once on entering the main menu:
 * <ol>
 *   <li><b>ASCII</b> (0.00–1.55s): Falling ash over dark slate while the 3D zombie head materializes in ASCII art.</li>
 *   <li><b>Spin</b> (1.55–3.45s): ASCII dissolves into the true 3D zombie head medallion spinning rapidly around Y.</li>
 *   <li><b>Grab</b> (3.45–4.08s): The PvZ 1 zombie hand lunges in from the right and snaps shut onto the logo.</li>
 *   <li><b>Pull out</b> (4.08–4.85s): The hand yanks the logo off-screen while ash clears to reveal the stone tombstone
 *       already standing on the lawn; the zombie then walks in from the right to stand beside it.</li>
 * </ol>
 */
public final class PvzIntroRenderer {
    public static final float T_ASCII_END = 1.55f;
    public static final float T_SPIN_END = 3.45f;
    public static final float T_GRAB_SNAP = 3.92f;
    public static final float T_HOLD_END = 4.10f;
    public static final float T_PULL_END = 4.88f;
    public static final float T_ZOMBIE_ARRIVED = T_GRAB_SNAP + 0.25f + 1.15f;
    public static final float TOTAL_DURATION = T_ZOMBIE_ARRIVED;

    // Sampled directly from art/window_icon_source.png (42x22)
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

    private static final int ASH_COUNT = 54;
    private static final float[] ASH_X = new float[ASH_COUNT];
    private static final float[] ASH_Y = new float[ASH_COUNT];
    private static final float[] ASH_SPEED = new float[ASH_COUNT];
    private static final float[] ASH_SIZE = new float[ASH_COUNT];
    private static final float[] ASH_DRIFT = new float[ASH_COUNT];
    private static final float[] ASH_PHASE = new float[ASH_COUNT];
    private static final float[] ASH_ALPHA = new float[ASH_COUNT];

    static {
        // deterministic ash seeds so frames stay crisp and reproducible
        long seed = 0x5A0B1E2026L;
        for (int i = 0; i < ASH_COUNT; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_X[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_Y[i] = ((seed >>> 33) & 0xFFFF) / 65535f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SPEED[i] = 0.08f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.22f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SIZE[i] = 1.4f + (((seed >>> 33) & 0xFFFF) / 65535f) * 3.1f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_DRIFT[i] = 14f + (((seed >>> 33) & 0xFFFF) / 65535f) * 28f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_ALPHA[i] = 0.22f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.56f;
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

    public void skip() {
        t = TOTAL_DURATION + 1f;
        finished = true;
    }

    public boolean isPlaying() {
        return !finished;
    }

    /** True only while the dark ash curtain / logo / hand still covers the menu. */
    public boolean isOverlayVisible() {
        return !finished && t < T_PULL_END;
    }

    public float elapsed() {
        return t;
    }

    /** Normalized 0..1 progress of the zombie walking out toward the tombstone after the intro clears. */
    public float zombieWalkProgress() {
        if (finished) {
            return 1f;
        }
        return Math.max(0f, Math.min(1f, (t - (T_GRAB_SNAP + 0.25f)) / 1.15f));
    }

    public void update(float dt) {
        if (finished) {
            return;
        }
        float clamped = Math.min(dt, 0.14f);
        t += clamped;
        if (t >= T_ASCII_END && t < T_GRAB_SNAP) {
            // accelerate spin smoothly up to ~4.1 rev/s right before the zombie hand grabs it
            float u = (t - T_ASCII_END) / Math.max(0.01f, T_SPIN_END - T_ASCII_END);
            float revPerSec = 0.85f + 3.25f * Math.min(1f, u * u);
            spinAngle += clamped * revPerSec * (float) (Math.PI * 2.0);
        } else if (t >= T_GRAB_SNAP) {
            // snap cleanly toward the front face when grabbed so the silhouette reads clearly
            spinAngle += (0f - (spinAngle % (float) (Math.PI * 2.0))) * Math.min(1f, clamped * 14f);
        }
        if (t >= TOTAL_DURATION) {
            finished = true;
        }
    }

    /** Renders the falling ash curtain + ASCII materialization + 3D spinning head + grabbing hand. */
    public void render(Canvas c, float w, float h) {
        if (finished || t >= T_PULL_END) {
            return;
        }

        // backdrop veil clears smoothly while the zombie hand pulls the 3D logo off-screen
        float veilAlpha = 1f;
        if (t >= T_HOLD_END) {
            float pull = (t - T_HOLD_END) / (T_PULL_END - T_HOLD_END);
            veilAlpha = 1f - Easing.inOutCubic(Math.min(1f, pull));
        }
        if (veilAlpha > 0.005f) {
            c.pushAlpha(veilAlpha);
            c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0xFF0E1310, 0xFF19201B);
            c.vignette(0f, 0f, w, h, Colors.alpha(0xFF000000, 0.55f));
            c.popAlpha();
        }

        // crisp impact shake on the exact frame the hand clamps shut
        float shakeX = 0f, shakeY = 0f;
        if (t >= T_GRAB_SNAP && t < T_GRAB_SNAP + 0.16f) {
            float k = 1f - (t - T_GRAB_SNAP) / 0.16f;
            shakeX = (float) Math.sin(t * 140f) * 6.5f * k;
            shakeY = (float) Math.cos(t * 110f) * 4.5f * k;
        }
        c.pushTranslate(shakeX, shakeY);

        // falling ash across the whole screen (lingers slightly after veil clears)
        drawFallingAsh(c, w, h, t, Math.min(1f, veilAlpha * 1.15f), t >= T_GRAB_SNAP ? 1.5f : 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.48f;
        float logoSize = Math.min(206f, Math.min(w, h) * 0.36f);

        // compute horizontal pull-out offset once grabbed
        float pullX = 0f;
        if (t >= T_HOLD_END) {
            float u = Math.min(1f, (t - T_HOLD_END) / (T_PULL_END - T_HOLD_END));
            pullX = Easing.inCubic(u) * (w * 0.92f);
        }

        // 1. ASCII head emergence (0.0 -> 1.95s, crossfades smoothly into the real 3D spinning medallion)
        if (t < T_ASCII_END + 0.38f) {
            float reveal = Math.min(1f, t / (T_ASCII_END * 0.80f));
            float fadeOut = t < T_ASCII_END ? 1f : 1f - (t - T_ASCII_END) / 0.38f;
            float scale = 0.90f + 0.10f * Easing.outCubic(Math.min(1f, t / 1.1f));
            c.pushAlpha(fadeOut);
            drawAsciiHead(c, cx, cy, logoSize * 1.32f * scale, reveal, t);
            c.popAlpha();
        }

        // 2. Real 3D spinning head medallion (1.35s -> pulled off-screen)
        if (t >= T_ASCII_END - 0.18f) {
            float enter = Math.min(1f, (t - (T_ASCII_END - 0.18f)) / 0.34f);
            float pop = t >= T_GRAB_SNAP && t < T_HOLD_END ? 0.92f : 1.0f;
            float bob = t < T_GRAB_SNAP ? (float) Math.sin(t * 4.2f) * 5f : 0f;
            float drawSize = logoSize * (0.94f + 0.06f * Easing.outBack(enter)) * pop;
            GpuTextureView spin = PvzTextures.introSpin();
            if (spin != null) {
                int frames = PvzTextures.INTRO_SPIN_FRAMES;
                float norm = (spinAngle / (float) (Math.PI * 2.0)) % 1f;
                if (norm < 0f) norm += 1f;
                int frame = (t >= T_GRAB_SNAP) ? 0 : ((int) (norm * frames) % frames);
                float u0 = frame / (float) frames;
                float u1 = (frame + 1) / (float) frames;
                c.pushAlpha(enter);
                c.image(Shape.rect(cx + pullX - drawSize * 0.5f, cy + bob - drawSize * 0.5f, drawSize, drawSize, 0f),
                        spin, u0, 0f, u1, 1f, 0xFFFFFFFF, false);
                c.popAlpha();
            }
        }

        // subtle title text beneath the ASCII/3D logo (fades out once the hand grabs it)
        if (t < T_GRAB_SNAP + 0.25f) {
            float textIn = Math.min(1f, Math.max(0f, (t - 0.25f) / 0.5f));
            float textOut = t < T_GRAB_SNAP - 0.1f ? 1f : Math.max(0f, 1f - (t - (T_GRAB_SNAP - 0.1f)) / 0.35f);
            c.pushAlpha(textIn * textOut);
            float ty = cy + logoSize * 0.72f;
            c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", cx + 1.5f, ty + 1.5f, 18f, PvzTheme.OUTLINE);
            c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", cx, ty, 18f, 0xFFD9E6D2);
            c.popAlpha();
        }

        // 3. Hand-painted PvZ 1 zombie arm lunging in from the right, snapping shut, and yanking the logo out
        if (t >= T_SPIN_END) {
            boolean grabbed = t >= T_GRAB_SNAP;
            GpuTextureView hand = grabbed ? PvzTextures.handGrab() : PvzTextures.handOpen();
            if (hand != null) {
                float reachU = Math.min(1f, (t - T_SPIN_END) / Math.max(0.01f, T_GRAB_SNAP - T_SPIN_END));
                float handH = Math.min(340f, h * 0.62f);
                float handW = handH * PvzTextures.handAspect();
                // align wrist/palm center squarely onto the 3D head center when grabbing
                float targetLeftX = cx - handW * 0.24f;
                float startLeftX = w + 40f;
                float hx;
                if (!grabbed) {
                    hx = startLeftX + (targetLeftX - startLeftX) * Easing.outCubic(reachU);
                } else {
                    hx = targetLeftX + pullX;
                }
                float hy = cy - handH * 0.45f;
                // extend forearm cleanly off the right edge if on ultrawide monitors
                c.image(Shape.rect(hx, hy, handW, handH, 0f), hand, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
                if (hx + handW < w + 4f) {
                    c.rect(hx + handW - 4f, hy + handH * 0.36f, (w - (hx + handW)) + 10f, handH * 0.16f, 0f, 0xFF6B4323);
                }
            }
        }

        c.popTransform();
    }

    /** Shared falling ash particles used by both the loading splash and the entrance animation. */
    public static void drawFallingAsh(Canvas c, float w, float h, float time, float alpha, float speedMul) {
        if (alpha <= 0.01f) {
            return;
        }
        for (int i = 0; i < ASH_COUNT; i++) {
            float yFrac = (ASH_Y[i] + time * ASH_SPEED[i] * speedMul) % 1.08f - 0.04f;
            float x = ASH_X[i] * w + (float) Math.sin(time * 0.9f + ASH_PHASE[i]) * ASH_DRIFT[i];
            float y = yFrac * h;
            float s = ASH_SIZE[i];
            int col = Colors.alpha(i % 4 == 0 ? 0xFFE6ECE2 : 0xFFB5BDB4, ASH_ALPHA[i] * alpha);
            c.rect(x, y, s * 1.35f, s * 0.85f, s * 0.35f, col);
        }
    }

    /** Draws the zombie head ASCII art matrix row-by-row with crisp monospace-grid spacing. */
    public static void drawAsciiHead(Canvas c, float cx, float cy, float boxHeight, float reveal, float time) {
        int rows = ASCII_HEAD.length;
        int cols = ASCII_HEAD[0].length();
        float cellH = boxHeight / rows;
        float cellW = cellH * 0.56f;
        float startX = cx - (cols * cellW) * 0.5f;
        float startY = cy - (rows * cellH) * 0.5f;
        float fontS = Math.max(6.2f, cellH * 0.92f);

        int shownRows = (int) Math.ceil(reveal * rows);
        for (int r = 0; r < Math.min(rows, shownRows); r++) {
            String line = ASCII_HEAD[r];
            float ry = startY + (r + 0.5f) * cellH;
            boolean edge = (r == shownRows - 1 && reveal < 0.99f);
            float rowWave = 0.85f + 0.15f * (float) Math.sin(time * 5.2f + r * 0.5f);
            for (int k = 0; k < line.length(); k++) {
                char ch = line.charAt(k);
                if (ch == ' ') {
                    continue;
                }
                int col = edge
                        ? PvzTheme.PVZ_GREEN
                        : (ch == '@' || ch == '%' ? 0xFFD9EBD2 : (ch == '#' || ch == '*' ? 0xFF9AC28B : 0xFF5D7656));
                c.textCentered(Fonts.PVZ_UI, String.valueOf(ch), startX + (k + 0.5f) * cellW, ry, fontS,
                        Colors.alpha(col, rowWave));
            }
        }
    }
}
