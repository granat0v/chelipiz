package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Minimalist loading splash matching the ASCII + falling ash opening of {@link PvzIntroRenderer}, keeping resource
 * reload clean with zero clutter or duplicate imagery.
 */
public final class PvzSplashRenderer {
    private static volatile boolean active;
    private static volatile float progress;
    private static volatile float alpha = 1f;
    private static float shownProgress;
    private static float elapsed;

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
        elapsed += dt;
        shownProgress += (progress - shownProgress) * Math.min(1f, dt * 8f);
        float p = Math.max(0f, Math.min(1f, shownProgress));

        c.pushAlpha(alpha);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0xFF0E1310, 0xFF19201B);
        c.vignette(0f, 0f, w, h, Colors.alpha(0xFF000000, 0.55f));
        PvzIntroRenderer.drawFallingAsh(c, w, h, elapsed, 1.0f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.44f;
        float asciiH = Math.min(260f, Math.min(w, h) * 0.46f);
        float reveal = Math.max(0.28f, Math.min(1f, 0.28f + p * 0.72f + elapsed * 0.22f));
        PvzIntroRenderer.drawAsciiHead(c, cx, cy, asciiH, reveal, elapsed);

        float titleY = cy + asciiH * 0.55f;
        c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", cx + 1.5f, titleY + 1.5f, 18f, PvzTheme.OUTLINE);
        c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", cx, titleY, 18f, 0xFFD9E6D2);

        // clean razor-thin progress bar beneath the title
        float barW = Math.min(280f, w * 0.40f);
        float barH = 6f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 24f;
        c.rect(bx, by, barW, barH, 3f, Colors.alpha(0xFF2B352D, 0.9f));
        if (p > 0.01f) {
            c.rect(bx, by, Math.max(barH, barW * p), barH, 3f, PvzTheme.PVZ_GREEN);
        }

        int pct = Math.round(p * 100f);
        c.textCentered(Fonts.PVZ_TEXT, p < 0.99f ? "Загрузка… " + pct + "%" : "Готово",
                cx, by + 20f, 10.5f, Colors.alpha(0xFFC7D4C2, 0.9f));

        c.popAlpha();
    }
}
