package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.Colors;

/**
 * Displays the cleanly cut-out 3D zombie skull ({@code pvz_skull_hero.png}) floating freely
 * with gentle pointer parallax and a smooth multi-stage Gaussian neon glow behind it.
 * Zero rings, zero fake dots, zero shadow slabs, zero nametag.
 */
public final class PvzZombieRenderer {
    private float time;
    private float hover;
    private float pulse;
    private float parX;
    private float parY;
    private float hitX, hitY, hitW, hitH;

    public void nextDance() {
        pulse = 1f;
    }

    public void triggerJump() {
        pulse = 1f;
    }

    public void celebrateAccountSwitch() {
        pulse = 1f;
    }

    public boolean hitTest(float mx, float my) {
        return PvzTheme.inside(mx, my, hitX, hitY, hitW, hitH);
    }

    public boolean onClick(float mx, float my) {
        if (hitTest(mx, my)) {
            pulse = 1f;
            return true;
        }
        return false;
    }

    public void render(Canvas c, float centerX, float footY, float scale, float mouseX, float mouseY, float dt) {
        float cdt = Math.min(Math.max(0f, dt), 0.055f);
        time += cdt;
        pulse = Math.max(0f, pulse - cdt * 1.9f);

        int acc = PvzTheme.accent();
        int acc2 = PvzTheme.accent2();

        float size = 258f * scale;
        float baseCy = footY - size * 0.50f;
        float floatY = (float) Math.sin(time * 1.32f) * 6.5f * scale;

        float targetPx = 0f;
        float targetPy = 0f;
        if (mouseX > -200f && mouseY > -200f) {
            targetPx = Math.max(-1f, Math.min(1f, (mouseX - centerX) / 420f)) * 9f * scale;
            targetPy = Math.max(-1f, Math.min(1f, (mouseY - baseCy) / 360f)) * 6.5f * scale;
        }
        float k = Math.min(1f, cdt * 5.0f);
        parX += (targetPx - parX) * k;
        parY += (targetPy - parY) * k;

        float cx = centerX + parX;
        float cy = baseCy + floatY + parY;

        hitW = size * 0.74f;
        hitH = size * 0.74f;
        hitX = cx - hitW * 0.5f;
        hitY = cy - hitH * 0.5f;
        hover += ((hitTest(mouseX, mouseY) ? 1f : 0f) - hover) * Math.min(1f, cdt * 8f);

        float drawSize = size * (1f + hover * 0.032f + (float) Math.sin(pulse * Math.PI) * 0.050f);
        float breath = 0.88f + 0.12f * (float) Math.sin(time * 1.6f);

        // Clean 3-layer Gaussian neon bloom centered softly behind the floating 3D emblem
        float rOuter = drawSize * 0.50f;
        float rMid = drawSize * 0.34f;
        float rCore = drawSize * 0.22f;
        c.shadow(Shape.rect(cx - rOuter, cy - rOuter, rOuter * 2f, rOuter * 2f, rOuter), 82f,
                Colors.alpha(acc2, (0.20f + hover * 0.08f + pulse * 0.12f) * breath), false);
        c.shadow(Shape.rect(cx - rMid, cy - rMid, rMid * 2f, rMid * 2f, rMid), 46f,
                Colors.alpha(acc, (0.22f + hover * 0.10f + pulse * 0.14f) * breath), false);
        c.shadow(Shape.rect(cx - rCore, cy - rCore, rCore * 2f, rCore * 2f, rCore), 22f,
                Colors.alpha(0xFFB8FFEA, (0.10f + hover * 0.08f + pulse * 0.14f) * breath), false);

        GpuTextureView hero = PvzTextures.skullHero();
        if (hero != null) {
            c.image(Shape.rect(cx - drawSize * 0.5f, cy - drawSize * 0.5f, drawSize, drawSize, 0f),
                    hero, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        }
    }
}
