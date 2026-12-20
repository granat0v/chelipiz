package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Clean obsidian loading screen over the live GPU neon waves: ASCII skull, wordmark, and glowing progress bar.
 */
public final class PvzSplashRenderer {
    private static volatile boolean active;
    private static volatile float progress;
    private static volatile float alpha = 1f;
    private static float shownProgress;
    private static float elapsed;
    private static boolean warmedUp;

    private PvzSplashRenderer() {
    }

    public static void update(float targetProgress, float fadeAlpha) {
        active = fadeAlpha > 0.004f;
        progress = Math.max(0f, Math.min(1f, targetProgress));
        alpha = Math.max(0f, Math.min(1f, fadeAlpha));
    }

    public static void hide() {
        active = false;
        alpha = 0f;
    }

    public static boolean isActive() {
        return active && alpha > 0.004f;
    }

    public static void render(Canvas c, float w, float h, float dt) {
        if (!isActive()) {
            return;
        }
        if (!warmedUp && progress > 0.85f) {
            warmedUp = true;
            PvzTextures.warmUp();
        }
        float cdt = Math.min(Math.max(0f, dt), 0.055f);
        elapsed += cdt;
        shownProgress += (progress - shownProgress) * Math.min(1f, cdt * 9f);
        float p = Math.max(0f, Math.min(1f, shownProgress));
        int acc = PvzTheme.accent();

        c.pushAlpha(alpha);
        PvzTheme.drawBackdrop(c, w, h, elapsed, -1000f, -1000f, 0f);

        float cx = w * 0.5f;
        float cy = h * 0.44f;
        float asciiH = Math.min(242f, Math.min(w, h) * 0.42f);

        c.shadow(Shape.rect(cx - asciiH * 0.42f, cy - asciiH * 0.42f, asciiH * 0.84f, asciiH * 0.84f, asciiH * 0.42f),
                74f, Colors.alpha(acc, 0.18f), false);

        float reveal = Math.max(0.32f, Math.min(1f, 0.32f + p * 0.68f + elapsed * 0.22f));
        PvzIntroRenderer.drawAsciiHead(c, cx, cy, asciiH, reveal, elapsed);

        float titleY = cy + asciiH * 0.56f;
        c.textCentered(Fonts.BRAND, "Zombie", cx, titleY, 18f, PvzTheme.BONE_TEXT);

        float barW = Math.min(220f, w * 0.30f);
        float barH = 3f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 22f;
        Shape track = Shape.rect(bx, by, barW, barH, 1.5f);
        c.fill(track, Colors.alpha(0xFFFFFFFF, 0.09f));
        if (p > 0.01f) {
            Shape fill = Shape.rect(bx, by, Math.max(barH, barW * p), barH, 1.5f);
            c.shadow(fill, 10f, Colors.alpha(acc, 0.45f), false);
            c.fill(fill, acc);
        }

        c.textCentered(Fonts.TEXT, p < 0.99f ? Math.round(p * 100f) + "%" : "Готово",
                cx, by + 16f, 9.4f, Colors.alpha(PvzTheme.MUTED_TEXT, 0.85f));
        c.popAlpha();
    }
}
