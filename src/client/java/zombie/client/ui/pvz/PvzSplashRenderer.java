package zombie.client.ui.pvz;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Minimalist dark-graphite loading splash pairing the GPU haze backdrop, scanline ASCII skull,
 * subtle spinning ring indicator, and sleek mint progress bar with a sweeping specular highlight.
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
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), PvzTheme.BG_TOP, PvzTheme.BG_BOT);
        c.haze(Shape.rect(0f, 0f, w, h, 0f), Colors.alpha(acc, 0.14f), Colors.alpha(PvzTheme.accent2(), 0.09f), elapsed * 0.55f);
        PvzIntroRenderer.drawFallingAsh(c, w, h, elapsed, 0.85f, 1.0f);

        float cx = w * 0.5f;
        float cy = h * 0.43f;
        float asciiH = Math.min(242f, Math.min(w, h) * 0.42f);

        float ringR = asciiH * 0.58f;
        float a = elapsed * 0.7f;
        c.arc(cx, cy, ringR, a, a + 1.55f, 1.0f, Colors.alpha(acc, 0.22f));
        c.arc(cx, cy, ringR, a + 3.14f, a + 4.25f, 0.9f, Colors.alpha(0xFFD6FFF0, 0.12f));

        float reveal = Math.max(0.32f, Math.min(1f, 0.32f + p * 0.68f + elapsed * 0.22f));
        PvzIntroRenderer.drawAsciiHead(c, cx, cy, asciiH, reveal, elapsed);

        float titleY = cy + asciiH * 0.56f;
        c.textCentered(Fonts.BRAND, "Zombie", cx, titleY, 17f, PvzTheme.BONE_TEXT);

        float barW = Math.min(232f, w * 0.32f);
        float barH = 3.2f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 21f;
        Shape track = Shape.rect(bx, by, barW, barH, 1.6f);
        c.fill(track, Colors.alpha(0xFFFFFFFF, 0.08f));
        if (p > 0.01f) {
            Shape fill = Shape.rect(bx, by, Math.max(barH, barW * p), barH, 1.6f);
            c.fill(fill, acc);
            c.sweep(fill, Colors.alpha(0xFFFFFFFF, 0.55f), (elapsed * 1.15f) % 1.8f - 0.35f);
        }

        c.textCentered(Fonts.TEXT, p < 0.99f ? Math.round(p * 100f) + "%" : "Готово",
                cx, by + 16f, 9.4f, Colors.alpha(PvzTheme.MUTED_TEXT, 0.85f));
        c.vignette(0f, 0f, w, h, 0x62020604);
        c.popAlpha();
    }
}
