package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Fast, minimalist loading splash matching the ASCII + falling ash opening of {@link PvzIntroRenderer},
 * pre-warming essential menu textures once so the opening hand animation runs smoothly with zero hitches.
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
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0xFF0E1410, 0xFF18221B);
        PvzIntroRenderer.drawFallingAsh(c, w, h, elapsed, 0.90f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.43f;
        float asciiH = Math.min(248f, Math.min(w, h) * 0.44f);
        float reveal = Math.max(0.32f, Math.min(1f, 0.32f + p * 0.68f + elapsed * 0.22f));
        PvzIntroRenderer.drawAsciiHead(c, cx, cy, asciiH, reveal, elapsed);

        float titleY = cy + asciiH * 0.54f;
        c.textCentered(Fonts.PVZ_UI, "ZOMBIE CLIENT", cx + 1.2f, titleY + 1.2f, 16f, PvzTheme.OUTLINE);
        c.textCentered(Fonts.PVZ_UI, "ZOMBIE CLIENT", cx, titleY, 16f, 0xFFD9E6D2);

        float barW = Math.min(260f, w * 0.36f);
        float barH = 5f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 22f;
        c.rect(bx, by, barW, barH, 2.5f, Colors.alpha(0xFF2B382D, 0.92f));
        if (p > 0.01f) {
            c.rect(bx, by, Math.max(barH, barW * p), barH, 2.5f, PvzTheme.PVZ_GREEN);
        }

        int pct = Math.round(p * 100f);
        c.textCentered(Fonts.PVZ_TEXT, p < 0.99f ? "Загрузка… " + pct + "%" : "Готово",
                cx, by + 18f, 10.2f, Colors.alpha(0xFFC7D4C2, 0.88f));

        c.popAlpha();
    }
}
