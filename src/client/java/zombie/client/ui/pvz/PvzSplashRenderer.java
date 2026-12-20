package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Minimalist dark-graphite loading splash pairing the 22-line ASCII skull with a sleek mint progress line.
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
        elapsed += dt;
        shownProgress += (progress - shownProgress) * Math.min(1f, dt * 8f);
        float p = Math.max(0f, Math.min(1f, shownProgress));

        c.pushAlpha(alpha);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), PvzTheme.BG_TOP, PvzTheme.BG_BOT);
        PvzIntroRenderer.drawFallingAsh(c, w, h, elapsed, 0.85f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.43f;
        float asciiH = Math.min(242f, Math.min(w, h) * 0.42f);
        float reveal = Math.max(0.32f, Math.min(1f, 0.32f + p * 0.68f + elapsed * 0.22f));
        PvzIntroRenderer.drawAsciiHead(c, cx, cy, asciiH, reveal, elapsed);

        float titleY = cy + asciiH * 0.54f;
        c.textCentered(Fonts.BRAND, "Zombie", cx, titleY, 16f, PvzTheme.BONE_TEXT);

        float barW = Math.min(220f, w * 0.32f);
        float barH = 3f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 20f;
        c.rect(bx, by, barW, barH, 1.5f, Colors.alpha(0xFFFFFFFF, 0.08f));
        if (p > 0.01f) {
            c.rect(bx, by, Math.max(barH, barW * p), barH, 1.5f, PvzTheme.accent());
        }

        c.textCentered(Fonts.TEXT, p < 0.99f ? Math.round(p * 100f) + "%" : "Готово",
                cx, by + 16f, 9.4f, Colors.alpha(PvzTheme.MUTED_TEXT, 0.85f));
        c.popAlpha();
    }
}
