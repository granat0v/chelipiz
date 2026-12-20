package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.account.AccountManager;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;

/**
 * Calm, faithful original Plants vs. Zombies 1 Browncoat Zombie standing on the grass beside the menu.
 * No frantic dancing or flickering mirror flips — just our razor-sharp inked {@code pvz_zombie_idle.png}
 * with subtle idle breathing, a gentle hop on click, a soft contact shadow, and an authentic
 * Minecraft-style overhead nametag (translucent black plate + crisp white pixel font).
 */
public final class PvzZombieRenderer {
    private float time;
    private float hover;
    private float hopTimer = -1f;
    private float namePop;
    private String lastShownName = "";
    private float hitX, hitY, hitW, hitH;

    /** Kept as a no-op/gentle nod so existing screens stay API-compatible. */
    public void nextDance() {
        triggerJump();
    }

    public void triggerJump() {
        hopTimer = 0f;
    }

    public void celebrateAccountSwitch() {
        namePop = 1f;
        hopTimer = 0f;
    }

    public boolean hitTest(float mx, float my) {
        return PvzTheme.inside(mx, my, hitX, hitY, hitW, hitH);
    }

    public boolean onClick(float mx, float my) {
        if (hitTest(mx, my)) {
            triggerJump();
            return true;
        }
        return false;
    }

    public void render(Canvas c, float footX, float footY, float scale, float mouseX, float mouseY, float dt) {
        time += dt;

        String activeName = AccountManager.INSTANCE.currentName();
        if (!activeName.equals(lastShownName)) {
            if (!lastShownName.isEmpty()) {
                namePop = 1f;
                hopTimer = 0f;
            }
            lastShownName = activeName;
        }
        namePop = Math.max(0f, namePop - dt * 2.2f);

        hitW = 140f * scale;
        hitH = 205f * scale;
        hitX = footX - hitW * 0.5f;
        hitY = footY - hitH + 8f * scale;
        boolean hovered = hitTest(mouseX, mouseY);
        hover += ((hovered ? 1f : 0f) - hover) * Math.min(1f, dt * 10f);

        // Gentle, natural idle hop on click / account change (no frantic dancing!)
        float hopH = 0f;
        if (hopTimer >= 0f) {
            hopTimer += dt;
            float dur = 0.36f;
            if (hopTimer >= dur) {
                hopTimer = -1f;
            } else {
                hopH = (float) Math.sin((hopTimer / dur) * Math.PI) * 14f;
            }
        }

        // Calm, subtle breathing cycle (matches original PvZ 1 standing idle rhythm)
        float breath = (float) Math.sin(time * 2.0f);
        float bobY = breath * 1.8f;
        float squashY = 1f + breath * 0.014f + hover * 0.015f;
        float squashX = 1f / squashY;

        float spriteSize = 216f * scale;
        float drawW = spriteSize * squashX;
        float drawH = spriteSize * squashY;
        float drawX = footX - drawW * 0.5f;
        float drawY = footY + 6f * scale - hopH * scale + bobY * scale - drawH;

        // Fast, clean ground contact shadow ellipse centered under both shoes (zero shader blur!)
        float shScale = 1f - Math.min(0.30f, hopH / 45f);
        float shW = 98f * scale * shScale;
        float shH = 14f * scale * shScale;
        c.rect(footX + 8f * scale - shW * 0.5f, footY - shH * 0.34f, shW, shH, shH * 0.5f,
                Colors.alpha(0xFF102A0C, 0.42f * shScale));

        GpuTextureView sprite = PvzTextures.zombieIdle();
        if (sprite != null) {
            c.image(Shape.rect(drawX, drawY, drawW, drawH, 0f), sprite, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        }

        // Authentic Minecraft overhead nametag (translucent black bar + crisp white pixel font)
        float tagY = footY - (226f + hopH * 0.45f) * scale + bobY * 0.4f * scale;
        drawMinecraftNametag(c, footX, tagY, scale, activeName, namePop);
    }

    private void drawMinecraftNametag(Canvas c, float cx, float cy, float scale, String name, float pop) {
        float fontS = Math.max(7.2f, 8.2f * scale);
        float tw = Fonts.MC_TAG.width(name, fontS);
        float padX = 5.5f * scale;
        float padY = 3.5f * scale;
        float bw = tw + padX * 2f;
        float bh = fontS + padY * 2f;
        float popMul = 1f + (float) Math.sin(pop * Math.PI) * 0.14f;

        c.pushScale(cx, cy, popMul);
        // Classic Minecraft translucent black nametag background (no stone frame, no rounded slop!)
        c.rect(cx - bw * 0.5f, cy - bh * 0.5f, bw, bh, 0f, 0x66000000);
        // Crisp 1px Minecraft shadow + white (or brief green flash on account switch) pixel text
        int textCol = pop > 0.08f ? 0xFF55FF55 : 0xFFFFFFFF;
        c.textCentered(Fonts.MC_TAG, name, cx + 1.0f, cy + 1.0f, fontS, 0xAA3F3F3F);
        c.textCentered(Fonts.MC_TAG, name, cx, cy, fontS, textCol);
        c.popTransform();
    }
}
