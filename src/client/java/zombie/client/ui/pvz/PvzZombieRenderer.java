package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.account.AccountManager;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Displays the smoothly feathered metallic 3D zombie skull ({@code pvz_skull_hero.png}, derived from {@code image-3})
 * gently floating beside the glass navigation column, paired with a clean Minecraft-style overhead nametag.
 */
public final class PvzZombieRenderer {
    private float time;
    private float hover;
    private float pulse;
    private String lastShownName = "";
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

    /** Renders the floating 3D skull centered vertically above {@code footY} with an authentic Minecraft nametag. */
    public void render(Canvas c, float centerX, float footY, float scale, float mouseX, float mouseY, float dt) {
        time += dt;
        pulse = Math.max(0f, pulse - dt * 2.2f);

        String activeName = AccountManager.INSTANCE.currentName();
        if (!activeName.equals(lastShownName)) {
            if (!lastShownName.isEmpty()) pulse = 1f;
            lastShownName = activeName;
        }

        float size = 250f * scale;
        float floatY = (float) Math.sin(time * 1.45f) * 5.0f * scale;
        float cx = centerX;
        float cy = footY - size * 0.50f + floatY;

        hitW = size * 0.72f;
        hitH = size * 0.72f;
        hitX = cx - hitW * 0.5f;
        hitY = cy - hitH * 0.5f;
        hover += ((hitTest(mouseX, mouseY) ? 1f : 0f) - hover) * Math.min(1f, dt * 8f);

        float drawSize = size * (1f + hover * 0.025f + (float) Math.sin(pulse * Math.PI) * 0.045f);
        // Native soft radial glow halo behind the floating 3D skull (matches ClickGui light language)
        float rad = drawSize * 0.44f;
        c.shadow(Shape.rect(cx - rad, cy - rad, rad * 2f, rad * 2f, rad), 54f,
                Colors.alpha(PvzTheme.accent(), 0.14f + hover * 0.06f + pulse * 0.10f), false);

        GpuTextureView hero = PvzTextures.skullHero();
        if (hero != null) {
            c.image(Shape.rect(cx - drawSize * 0.5f, cy - drawSize * 0.5f, drawSize, drawSize, 0f),
                    hero, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        }

        // Authentic Minecraft-style translucent black nametag floating neatly below/above the skull
        float tagY = cy + drawSize * 0.45f;
        drawMinecraftNametag(c, cx, tagY, Math.max(0.85f, Math.min(1.1f, scale)), activeName, pulse);
    }

    private void drawMinecraftNametag(Canvas c, float cx, float cy, float scale, String name, float pop) {
        float fontS = 8.0f * scale;
        float tw = Fonts.MC_TAG.width(name, fontS);
        float padX = 6.0f * scale;
        float padY = 4.0f * scale;
        float bw = tw + padX * 2f;
        float bh = fontS + padY * 2f;
        c.rect(cx - bw * 0.5f, cy - bh * 0.5f, bw, bh, 2f, 0x66000000);
        int textCol = pop > 0.10f ? 0xFF55FF55 : 0xFFFFFFFF;
        c.textCentered(Fonts.MC_TAG, name, cx + 1.0f, cy + 1.0f, fontS, 0xAA3F3F3F);
        c.textCentered(Fonts.MC_TAG, name, cx, cy, fontS, textCol);
    }
}
