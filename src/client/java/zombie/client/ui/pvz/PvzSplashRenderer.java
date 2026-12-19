package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Animated Plants vs. Zombies style splash loading screen rendered through {@link Canvas} during startup and
 * resource reloads (driven by {@code SplashOverlayMixin}). Shows the twilight lawn, pulsing 3D zombie emblem,
 * dirt-and-grass progress bar with a rolling glowing zombie orb, and smooth fade-out.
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
        PvzTheme.drawBackdrop(c, w, h, elapsed, w * 0.5f, h * 0.45f, 0.24f);

        float cx = w * 0.5f;
        float cy = h * 0.43f;
        float bob = (float) Math.sin(elapsed * 2.6f) * 4f;
        float pulse = 0.85f + 0.15f * (float) Math.sin(elapsed * 3.4f);

        // big glowing Zombie emblem centerpiece
        float embSize = 112f;
        c.circle(cx, cy + bob, embSize * 0.78f * pulse, Colors.alpha(PvzTheme.LIME_GLOW, 0.14f));
        c.circle(cx, cy + bob, embSize * 0.56f, Colors.alpha(PvzTheme.GRASS_BRIGHT, 0.26f));
        Shape embShape = Shape.rect(cx - embSize * 0.5f, cy - embSize * 0.5f + bob, embSize, embSize, 22f);
        c.shadow(embShape, 20f, Colors.alpha(0xFF000000, 0.65f), true);
        GpuTextureView emb = PvzTextures.emblem();
        if (emb != null) {
            c.image(embShape, emb, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.gradientV(embShape, PvzTheme.GRASS_MID, PvzTheme.GRASS_DARK);
        }
        c.stroke(embShape, 2.8f, Colors.alpha(PvzTheme.LIME_GLOW, 0.8f));

        // title wordmark
        float titleY = cy + embSize * 0.5f + 26f;
        c.textCentered(Fonts.BRAND, "ZOMBIE CLIENT", cx + 1.5f, titleY + 1.8f, 20f, PvzTheme.OUTLINE);
        c.textCentered(Fonts.BRAND, "ZOMBIE CLIENT", cx, titleY, 20f, PvzTheme.LIME_GLOW);
        c.textCentered(Fonts.TEXT_BOLD, "Plants vs. Zombies Edition • 1.21.11", cx, titleY + 18f, 9.8f,
                Colors.alpha(PvzTheme.GOLD, 0.92f));

        // PvZ dirt-and-grass progress bar
        float barW = Math.min(360f, w * 0.56f);
        float barH = 22f;
        float bx = cx - barW * 0.5f;
        float by = titleY + 42f;
        Shape track = Shape.rect(bx, by, barW, barH, barH * 0.5f);
        c.shadow(track, 12f, Colors.alpha(0xFF000000, 0.55f), true);
        c.fill(track.expand(2.2f), PvzTheme.OUTLINE);
        c.gradientV(track, 0xFF3E2614, 0xFF23150B);

        float fillW = Math.max(barH, barW * p);
        if (p > 0.01f) {
            Shape fill = Shape.rect(bx + 2f, by + 2f, fillW - 4f, barH - 4f, (barH - 4f) * 0.5f);
            c.gradientV(fill, PvzTheme.GRASS_BRIGHT, PvzTheme.GRASS_MID);
            c.stroke(fill, 1.0f, Colors.alpha(0xFFD6FF9F, 0.5f));
        }

        // rolling zombie head orb riding the progress front
        float headX = bx + Math.max(12f, Math.min(barW - 12f, barW * p));
        float headY = by + barH * 0.5f;
        float roll = p * (float) Math.PI * 10f;
        c.circle(headX, headY, 16f, Colors.alpha(PvzTheme.LIME_GLOW, 0.30f));
        c.circle(headX, headY, 12f, PvzTheme.OUTLINE);
        c.circle(headX, headY, 10f, PvzTheme.GRASS_BRIGHT);
        if (emb != null) {
            c.image(Shape.circle(headX, headY, 9.6f), emb, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            float ex = (float) Math.cos(roll) * 3f;
            float ey = (float) Math.sin(roll) * 3f;
            c.circle(headX - 3f + ex * 0.3f, headY - 1f + ey * 0.3f, 2.2f, 0xFFFFFFFF);
            c.circle(headX + 3f + ex * 0.3f, headY - 1f + ey * 0.3f, 2.8f, 0xFFFFFFFF);
        }

        int pct = Math.round(p * 100f);
        String msg = p < 0.35f ? "Выкапываем газон…" : p < 0.72f ? "Будим зомби…" : p < 0.99f ? "Ставим надгробия…" : "Готово!";
        c.textCentered(Fonts.TEXT_BOLD, msg + "  " + pct + "%", cx, by + barH + 17f, 10.2f, PvzTheme.BONE_TEXT);

        c.popAlpha();
    }
}
