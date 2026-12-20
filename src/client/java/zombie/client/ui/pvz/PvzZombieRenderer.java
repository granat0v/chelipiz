package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.Colors;

/**
 * Displays the razor-clean metallic 3D zombie skull ({@code pvz_skull_hero.png}) floating smoothly
 * with pointer parallax, counter-rotating hairline orbital arcs, orbiting emerald motes,
 * dynamic levitation shadow, dual-stage backlight halo, and click ripple pulse. No player nametag.
 */
public final class PvzZombieRenderer {
    private static final int ORBIT_COUNT = 8;

    private float time;
    private float hover;
    private float pulse;
    private float ripple;
    private float parX;
    private float parY;
    private float hitX, hitY, hitW, hitH;

    public void nextDance() {
        triggerRipple();
    }

    public void triggerJump() {
        triggerRipple();
    }

    public void celebrateAccountSwitch() {
        triggerRipple();
    }

    private void triggerRipple() {
        pulse = 1f;
        ripple = 1f;
    }

    public boolean hitTest(float mx, float my) {
        return PvzTheme.inside(mx, my, hitX, hitY, hitW, hitH);
    }

    public boolean onClick(float mx, float my) {
        if (hitTest(mx, my)) {
            triggerRipple();
            return true;
        }
        return false;
    }

    /** Renders the clean floating 3D skull centered vertically above {@code footY}. */
    public void render(Canvas c, float centerX, float footY, float scale, float mouseX, float mouseY, float dt) {
        float cdt = Math.min(Math.max(0f, dt), 0.055f);
        time += cdt;
        pulse = Math.max(0f, pulse - cdt * 2.1f);
        ripple = Math.max(0f, ripple - cdt * 1.45f);

        int acc = PvzTheme.accent();
        int acc2 = PvzTheme.accent2();

        float size = 252f * scale;
        float baseCy = footY - size * 0.50f;
        float floatWave = (float) Math.sin(time * 1.40f);
        float floatY = floatWave * 5.5f * scale;

        // Smooth damped pointer parallax so the floating 3D emblem feels suspended in space
        float targetPx = 0f;
        float targetPy = 0f;
        if (mouseX > -200f && mouseY > -200f) {
            targetPx = Math.max(-1f, Math.min(1f, (mouseX - centerX) / 420f)) * 10f * scale;
            targetPy = Math.max(-1f, Math.min(1f, (mouseY - baseCy) / 360f)) * 7f * scale;
        }
        float lerpK = Math.min(1f, cdt * 5.5f);
        parX += (targetPx - parX) * lerpK;
        parY += (targetPy - parY) * lerpK;

        float cx = centerX + parX;
        float cy = baseCy + floatY + parY;

        hitW = size * 0.76f;
        hitH = size * 0.76f;
        hitX = cx - hitW * 0.5f;
        hitY = cy - hitH * 0.5f;
        hover += ((hitTest(mouseX, mouseY) ? 1f : 0f) - hover) * Math.min(1f, cdt * 8.5f);

        float drawSize = size * (1f + hover * 0.032f + (float) Math.sin(pulse * Math.PI) * 0.052f);

        // 1. Subtle architectural counter-rotating orbital rings behind the emblem
        float ringCx = centerX + parX * 0.45f;
        float ringCy = baseCy + parY * 0.45f;
        float rOuter = size * 0.58f * (1f + hover * 0.025f);
        float rInner = size * 0.47f;
        float rotA = time * 0.24f;
        float rotB = -time * 0.34f;

        c.circle(ringCx, ringCy, rOuter + 14f * scale, Colors.alpha(acc, 0.020f + hover * 0.015f));
        c.arc(ringCx, ringCy, rOuter, rotA, rotA + 1.95f, 1.0f, Colors.alpha(acc, 0.20f + hover * 0.14f));
        c.arc(ringCx, ringCy, rOuter, rotA + 3.14f, rotA + 4.55f, 0.9f, Colors.alpha(acc2, 0.14f + hover * 0.10f));
        c.arc(ringCx, ringCy, rInner, rotB, rotB + 1.35f, 0.85f, Colors.alpha(0xFFD4FFF0, 0.12f + hover * 0.10f));
        c.arc(ringCx, ringCy, rInner, rotB + 2.85f, rotB + 3.95f, 0.85f, Colors.alpha(acc, 0.14f + hover * 0.08f));

        // 2. Dynamic ground shadow anchor responding physically to float height
        float shadowY = baseCy + size * 0.53f;
        float lift = (1f - floatWave) * 0.5f; // 0 when highest, 1 when lowest
        float shW = size * (0.42f + lift * 0.10f);
        float shH = 12f * scale;
        c.shadow(Shape.rect(cx - shW * 0.5f, shadowY - shH * 0.5f, shW, shH, shH * 0.5f),
                18f, Colors.alpha(0xFF010403, 0.42f + lift * 0.14f), false);
        c.fadeLine(Shape.rect(cx - shW * 0.52f, shadowY, shW * 1.04f, 1.0f, 0f),
                Colors.alpha(acc, 0.14f + hover * 0.12f + lift * 0.08f));

        // 3. Back-side orbiting micro motes (behind skull)
        drawOrbitMotes(c, ringCx, ringCy, rOuter * 0.96f, scale, acc, false);

        // 4. Dual-stage emerald rim-light halo behind the clean 3D cutout
        float haloWide = drawSize * 0.46f;
        float haloTight = drawSize * 0.30f;
        float breath = 0.92f + 0.08f * (float) Math.sin(time * 1.9f);
        c.shadow(Shape.rect(cx - haloWide, cy - haloWide, haloWide * 2f, haloWide * 2f, haloWide), 64f,
                Colors.alpha(acc, (0.14f + hover * 0.08f + pulse * 0.10f) * breath), false);
        c.shadow(Shape.rect(cx - haloTight, cy - haloTight, haloTight * 2f, haloTight * 2f, haloTight), 28f,
                Colors.alpha(0xFFB5FFEA, (0.07f + hover * 0.06f + pulse * 0.12f) * breath), false);

        // 5. Razor-clean 3D skull emblem (zero source fog, zero black halo, zero nametag)
        GpuTextureView hero = PvzTextures.skullHero();
        if (hero != null) {
            c.image(Shape.rect(cx - drawSize * 0.5f, cy - drawSize * 0.5f, drawSize, drawSize, 0f),
                    hero, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        }

        // 6. Front-side orbiting micro motes (in front of skull for true depth)
        drawOrbitMotes(c, ringCx, ringCy, rOuter * 0.96f, scale, acc, true);

        // 7. Smooth expanding click ripple ring
        if (ripple > 0.01f) {
            float prog = 1f - ripple;
            float rr = size * (0.36f + prog * 0.42f);
            float rw = Math.max(0.8f, 2.2f * ripple);
            c.arc(cx, cy, rr, 0f, (float) (Math.PI * 2.0), rw, Colors.alpha(acc, 0.55f * ripple));
        }
    }

    private void drawOrbitMotes(Canvas c, float cx, float cy, float rx, float scale, int acc, boolean frontPass) {
        float ry = rx * 0.28f;
        float tilt = -0.22f;
        float ct = (float) Math.cos(tilt);
        float st = (float) Math.sin(tilt);
        for (int i = 0; i < ORBIT_COUNT; i++) {
            float ang = time * (0.38f + (i % 3) * 0.08f) + i * ((float) (Math.PI * 2.0) / ORBIT_COUNT);
            float sinA = (float) Math.sin(ang);
            boolean isFront = sinA >= 0f;
            if (isFront != frontPass) continue;
            float lx = (float) Math.cos(ang) * rx;
            float ly = sinA * ry;
            float px = cx + lx * ct - ly * st;
            float py = cy + lx * st + ly * ct;
            float depth = 0.5f + 0.5f * sinA;
            float sz = (1.6f + depth * 2.0f) * Math.max(0.8f, Math.min(1.2f, scale));
            int col = (i % 2 == 0) ? acc : 0xFFD9FFF1;
            c.circle(px, py, sz * 0.5f, Colors.alpha(col, 0.16f + depth * 0.40f));
        }
    }
}
