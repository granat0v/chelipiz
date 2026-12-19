package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Fully reworked Plants vs. Zombies 1 style splash loading screen: daytime lawn, hand-painted 2D
 * {@code ZOMBIE CLIENT} wordmark (no 3D emblem box), and the iconic dirt-trough loading strip with grass turf
 * unrolling left-to-right behind a spinning spiral sod roll cap ({@code SodRollCap}).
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
        PvzTheme.drawBackdrop(c, w, h, elapsed, w * 0.5f, h * 0.45f, 0.06f);

        float cx = w * 0.5f;

        // 2D hand-painted ZOMBIE CLIENT logo floating over the sunny sky (zero 3D icon box)
        float logoW = Math.min(430f, w * 0.46f);
        float logoH = logoW / Math.max(0.1f, PvzTextures.logoAspect());
        float logoY = Math.max(24f, h * 0.14f);
        PvzTheme.drawPvzLogo(c, cx, logoY, logoW, elapsed);

        // iconic PvZ 1 dirt trough + unrolling grass turf + spinning spiral sod roll cap
        float barW = Math.min(480f, w * 0.56f);
        float dirtH = barW / Math.max(0.1f, PvzTextures.loadbarDirtAspect());
        float grassH = barW / Math.max(0.1f, PvzTextures.loadbarGrassAspect());
        float bx = cx - barW * 0.5f;
        float by = Math.min(h - dirtH - 64f, Math.max(logoY + logoH + 54f, h * 0.67f));

        // soft grounded shadow beneath the dirt strip
        c.shadow(Shape.rect(bx + 6f, by + dirtH * 0.35f, barW - 12f, dirtH * 0.55f, 12f),
                16f, Colors.alpha(0xFF0A160B, 0.45f), true);

        GpuTextureView dirt = PvzTextures.loadbarDirt();
        if (dirt != null) {
            c.image(Shape.rect(bx, by, barW, dirtH, 0f), dirt, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.gradientV(Shape.rect(bx, by + dirtH * 0.2f, barW, dirtH * 0.6f, 8f), 0xFF5A371E, 0xFF331D0F);
        }

        // keep a tiny sliver visible under the roll even at 0% so the sod roll looks seated on the turf edge
        float visualP = Math.max(0.03f, p);
        float rollX = bx + 18f + (barW - 36f) * visualP;

        // unrolled green lawn grass clipped cleanly at the leading edge of the rolling sod cap
        GpuTextureView grass = PvzTextures.loadbarGrass();
        float grassY = by - grassH * 0.22f;
        c.pushClip(bx, grassY - 6f, Math.max(0f, rollX - bx), grassH + 16f);
        if (grass != null) {
            c.image(Shape.rect(bx, grassY, barW, grassH, 0f), grass, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.gradientV(Shape.rect(bx, by + dirtH * 0.1f, barW, dirtH * 0.5f, 6f),
                    PvzTheme.GRASS_BRIGHT, PvzTheme.GRASS_MID);
        }
        c.popClip();

        // spinning spiral SodRollCap shrinking slightly as the turf unrolls (classic PvZ 1 physics)
        GpuTextureView roll = PvzTextures.sodRollSpin();
        if (roll != null && p < 0.995f) {
            float shrink = 1.0f - visualP * 0.42f;
            float rollSize = dirtH * 1.16f * shrink;
            float rollCy = by + dirtH * 0.48f - rollSize * 0.14f;
            int frames = PvzTextures.SOD_ROLL_FRAMES;
            int frame = ((int) Math.floor(visualP * 20f + elapsed * 2.2f)) % frames;
            float u0 = frame / (float) frames;
            float u1 = (frame + 1) / (float) frames;
            c.shadow(Shape.circle(rollX, rollCy + rollSize * 0.34f, rollSize * 0.38f),
                    10f, Colors.alpha(0xFF0A140B, 0.42f), true);
            c.image(Shape.rect(rollX - rollSize * 0.5f, rollCy - rollSize * 0.5f, rollSize, rollSize, 0f),
                    roll, u0, 0f, u1, 1f, 0xFFFFFFFF, false);
        }

        // clean hand-lettered status label directly below the soil strip
        int pct = Math.round(p * 100f);
        String msg = p < 0.99f ? "ЗАГРУЗКА…  " + pct + "%" : "ГОТОВО";
        float ty = by + dirtH + 22f;
        c.textCentered(Fonts.BRAND, msg, cx + 1.5f, ty + 1.6f, 13.5f, PvzTheme.OUTLINE);
        c.textCentered(Fonts.BRAND, msg, cx, ty, 13.5f, PvzTheme.PVZ_YELLOW);

        c.popAlpha();
    }
}
