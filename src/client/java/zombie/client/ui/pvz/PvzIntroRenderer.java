package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Easing;

/**
 * Lag-free cinematic entrance sequence played once after the loading splash clears (replayable via {@code R}):
 * <ol>
 *   <li><b>ASCII</b> (0.00–1.40s): 22 batched lines (NOT 924 per-char calls!) materialize the 3D zombie head under calm falling ash.</li>
 *   <li><b>Spin</b> (1.40–3.20s): Crossfades into the solid 3D zombie head medallion spinning rapidly around Y.</li>
 *   <li><b>Hand lunge</b> (3.20–4.00s): The outstretched zombie arm sweeps in clearly from the right toward the logo.</li>
 *   <li><b>Grab hold</b> (4.00–4.75s): Fist clamps onto the side of the 3D head (keeping the skull clearly visible beside the fingers!) with impact shake.</li>
 *   <li><b>Pull out</b> (4.75–5.60s): The arm pulls the logo off-screen as the curtain fades to reveal the lawn buttons sprouting out of the dirt.</li>
 * </ol>
 */
public final class PvzIntroRenderer {
    public static final float T_ASCII_END = 1.40f;
    public static final float T_SPIN_END = 3.20f;
    public static final float T_GRAB_SNAP = 4.00f;
    public static final float T_HOLD_END = 4.75f;
    public static final float T_PULL_END = 5.60f;
    public static final float T_BUTTONS_START = 5.05f;
    public static final float T_ZOMBIE_ARRIVED = T_PULL_END + 0.90f;
    public static final float TOTAL_DURATION = T_ZOMBIE_ARRIVED;

    // Sampled directly from art/window_icon_source.png (22 rows, drawn as 22 single strings = 42x faster than 924 glyphs!)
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
            ASH_SPEED[i] = 0.08f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.20f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_SIZE[i] = 1.6f + (((seed >>> 33) & 0xFFFF) / 65535f) * 2.8f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_DRIFT[i] = 12f + (((seed >>> 33) & 0xFFFF) / 65535f) * 24f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_PHASE[i] = (((seed >>> 33) & 0xFFFF) / 65535f) * 6.28318f;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            ASH_ALPHA[i] = 0.24f + (((seed >>> 33) & 0xFFFF) / 65535f) * 0.48f;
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

    /** Prevents an accidental stray click on initial window focus from killing the hand animation immediately. */
    public boolean canSkip() {
        return t > 0.70f;
    }

    public void skip() {
        t = TOTAL_DURATION + 1f;
        finished = true;
    }

    public boolean isOverlayVisible() {
        return !finished && t < T_PULL_END;
    }

    public float elapsed() {
        return t;
    }

    /** Staggered 0..1 sprout progress for each in-ground menu button after the curtain clears. */
    public float buttonGrow(int index) {
        if (finished) {
            return 1f;
        }
        float start = T_BUTTONS_START + index * 0.08f;
        float u = (t - start) / 0.36f;
        if (u <= 0f) return 0f;
        if (u >= 1f) return 1f;
        return Easing.outBack(u);
    }

    /** Normalized 0..1 progress of the zombie walking smoothly onto the lawn from the right. */
    public float zombieWalkProgress() {
        if (finished) {
            return 1f;
        }
        return Math.max(0f, Math.min(1f, (t - (T_HOLD_END + 0.12f)) / 1.10f));
    }

    public void update(float dt) {
        if (finished) {
            return;
        }
        // Strict clamp keeps a single startup hitch from skipping the whole hand-grab scene!
        float clamped = Math.min(Math.max(0f, dt), 0.055f);
        t += clamped;
        if (t >= T_ASCII_END && t < T_GRAB_SNAP) {
            float u = (t - T_ASCII_END) / Math.max(0.01f, T_SPIN_END - T_ASCII_END);
            float revPerSec = 0.90f + 3.00f * Math.min(1f, u * u);
            spinAngle += clamped * revPerSec * (float) (Math.PI * 2.0);
        } else if (t >= T_GRAB_SNAP) {
            float rem = spinAngle % (float) (Math.PI * 2.0);
            if (rem > Math.PI) rem -= (float) (Math.PI * 2.0);
            spinAngle -= rem * Math.min(1f, clamped * 16f);
        }
        if (t >= TOTAL_DURATION) {
            finished = true;
        }
    }

    public void render(Canvas c, float w, float h) {
        if (finished || t >= T_PULL_END) {
            return;
        }

        float veilAlpha = 1f;
        if (t >= T_HOLD_END) {
            float pull = (t - T_HOLD_END) / (T_PULL_END - T_HOLD_END);
            veilAlpha = 1f - Easing.inOutCubic(Math.min(1f, pull));
        }
        if (veilAlpha > 0.005f) {
            c.pushAlpha(veilAlpha);
            c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0xFF0E1410, 0xFF18221B);
            c.popAlpha();
        }

        float shakeX = 0f, shakeY = 0f;
        if (t >= T_GRAB_SNAP && t < T_GRAB_SNAP + 0.18f) {
            float k = 1f - (t - T_GRAB_SNAP) / 0.18f;
            shakeX = (float) Math.sin(t * 140f) * 6.0f * k;
            shakeY = (float) Math.cos(t * 110f) * 4.0f * k;
        }
        c.pushTranslate(shakeX, shakeY);

        drawFallingAsh(c, w, h, t, Math.min(1f, veilAlpha * 1.1f), t >= T_GRAB_SNAP ? 1.4f : 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.46f;
        float logoSize = Math.min(204f, Math.min(w, h) * 0.36f);

        float pullX = 0f;
        if (t >= T_HOLD_END) {
            float u = Math.min(1f, (t - T_HOLD_END) / (T_PULL_END - T_HOLD_END));
            pullX = (u * u * u) * (w * 0.90f);
        }

        // 1. Ultra-fast 22-line ASCII head reveal (0.00 -> 1.72s)
        if (t < T_ASCII_END + 0.32f) {
            float reveal = Math.min(1f, t / (T_ASCII_END * 0.78f));
            float fadeOut = t < T_ASCII_END ? 1f : 1f - (t - T_ASCII_END) / 0.32f;
            float scale = 0.92f + 0.08f * Easing.outCubic(Math.min(1f, t / 0.9f));
            c.pushAlpha(fadeOut);
            drawAsciiHead(c, cx, cy, logoSize * 1.24f * scale, reveal, t);
            c.popAlpha();
        }

        // 2. Crisp hand lunge & grab (arm enters from right, fingers clamp onto the right side of the 3D head)
        boolean showHand = t >= T_SPIN_END;
        boolean grabbed = t >= T_GRAB_SNAP;
        float logoShiftX = pullX + (grabbed ? 0f : 0f);

        // Draw the 3D head BEFORE the open hand while lunging, and shift slightly left of the closed fist
        // so the iconic green zombie skull stays unmistakably visible in the zombie's grip!
        if (t >= T_ASCII_END - 0.16f) {
            float enter = Math.min(1f, (t - (T_ASCII_END - 0.16f)) / 0.30f);
            float pop = grabbed && t < T_HOLD_END ? 0.94f : 1.0f;
            float bob = !grabbed ? (float) Math.sin(t * 4.0f) * 4.5f : 0f;
            float drawSize = logoSize * (0.94f + 0.06f * Easing.outBack(enter)) * pop;
            GpuTextureView spin = PvzTextures.introSpin();
            if (spin != null) {
                int frames = PvzTextures.INTRO_SPIN_FRAMES;
                float norm = (spinAngle / (float) (Math.PI * 2.0)) % 1f;
                if (norm < 0f) norm += 1f;
                int frame = grabbed ? 0 : ((int) (norm * frames) % frames);
                float u0 = frame / (float) frames;
                float u1 = (frame + 1) / (float) frames;
                float drawCx = cx + logoShiftX - (grabbed ? 34f : 0f);
                c.pushAlpha(enter);
                c.image(Shape.rect(drawCx - drawSize * 0.5f, cy + bob - drawSize * 0.5f, drawSize, drawSize, 0f),
                        spin, u0, 0f, u1, 1f, 0xFFFFFFFF, false);
                c.popAlpha();
            }
        }

        // Clean subtitle beneath the spinning head before pull-out
        if (t > 0.20f && t < T_HOLD_END + 0.15f) {
            float textIn = Math.min(1f, (t - 0.20f) / 0.35f);
            float textOut = t < T_HOLD_END ? 1f : 1f - Math.min(1f, (t - T_HOLD_END) / 0.15f);
            c.pushAlpha(textIn * textOut);
            float ty = cy + logoSize * 0.66f;
            c.textCentered(Fonts.PVZ_UI, "ZOMBIE CLIENT", cx + 1.2f, ty + 1.2f, 16f, PvzTheme.OUTLINE);
            c.textCentered(Fonts.PVZ_UI, "ZOMBIE CLIENT", cx, ty, 16f, 0xFFD9E6D2);
            c.popAlpha();
        }

        // Hand enters clearly right -> clasps the right side of the head (keeping skull visible on the left!)
        if (showHand) {
            GpuTextureView hand = grabbed ? PvzTextures.handGrab() : PvzTextures.handOpen();
            if (hand != null) {
                float reachU = Math.min(1f, (t - T_SPIN_END) / Math.max(0.01f, T_GRAB_SNAP - T_SPIN_END));
                float handW = Math.max(w * 0.66f, logoSize * 2.85f);
                float handH = handW / PvzTextures.handAspect();
                // Align fist just to the right of the head center so both the fist AND the grabbed 3D skull read clearly!
                float targetLeftX = cx - handW * 0.06f;
                float startLeftX = w + 36f;
                float hx = !grabbed
                        ? startLeftX + (targetLeftX - startLeftX) * Easing.outCubic(reachU)
                        : targetLeftX + pullX;
                float hy = cy - handH * 0.44f;
                c.image(Shape.rect(hx, hy, handW, handH, 0f), hand, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            }
        }

        c.popTransform();
    }

    public static void drawFallingAsh(Canvas c, float w, float h, float time, float alpha, float speedMul) {
        if (alpha <= 0.01f) {
            return;
        }
        for (int i = 0; i < ASH_COUNT; i++) {
            float fy = (ASH_Y[i] + time * ASH_SPEED[i] * speedMul) % 1.08f - 0.04f;
            float fx = ASH_X[i] * w + (float) Math.sin(time * 1.15f + ASH_PHASE[i]) * ASH_DRIFT[i];
            float y = fy * h;
            float s = ASH_SIZE[i];
            c.rect(fx, y, s * 1.3f, s * 0.85f, s * 0.35f, Colors.alpha(0xFFD0D9CD, ASH_ALPHA[i] * alpha));
        }
    }

    /**
     * Batched 22-line ASCII renderer (uses {@link Fonts#MC_TAG} monospace grid = crisp alignment,
     * 42x fewer draw calls than per-character text, zero GC allocations per frame).
     */
    public static void drawAsciiHead(Canvas c, float cx, float cy, float boxHeight, float reveal, float time) {
        int rows = ASCII_HEAD.length;
        float cellH = boxHeight / rows;
        float startY = cy - (rows * cellH) * 0.5f;
        float fontS = Math.max(5.8f, cellH * 0.62f);

        int shownRows = (int) Math.ceil(reveal * rows);
        for (int r = 0; r < Math.min(rows, shownRows); r++) {
            String line = ASCII_HEAD[r];
            float ry = startY + (r + 0.5f) * cellH;
            boolean edge = (r == shownRows - 1 && reveal < 0.99f);
            float pulse = 0.88f + 0.12f * (float) Math.sin(time * 4.4f + r * 0.45f);
            int col = edge ? 0xFFE6F4DE : ((r >= 4 && r <= 12) ? 0xFFD2E6CB : 0xFF8AA882);
            c.textCentered(Fonts.MC_TAG, line, cx, ry, fontS, Colors.alpha(col, pulse));
        }
    }
}
