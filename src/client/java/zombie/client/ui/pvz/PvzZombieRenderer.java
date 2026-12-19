package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
import zombie.client.account.AccountManager;
import zombie.client.account.SkinFaces;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;

/**
 * Dynamic animated original Plants vs. Zombies 1 Browncoat Zombie mascot rendered on the right side of the menus.
 * Uses crisp hand-painted cutout sprites ({@code pvz_zombie_idle.png}, {@code pvz_zombie_disco1.png},
 * {@code pvz_zombie_disco2.png}) plus horizontal UV mirroring, layered with squash-and-stretch breathing,
 * beat-synced dance jumps, sway, hover pointing reaction, click jump & mode switch, grounded grass shadow,
 * floating dance notes/sparkles, and an overhead wooden nameplate displaying the player's active nickname
 * and skin face.
 */
public final class PvzZombieRenderer {
    public enum Dance {
        DISCO("Диско-танец"),
        PARTY("Вечеринка"),
        CLASSIC("Стойка PvZ");

        public final String label;

        Dance(String label) {
            this.label = label;
        }

        public Dance next() {
            Dance[] v = values();
            return v[(ordinal() + 1) % v.length];
        }
    }

    private static final int OUTLINE = 0xFF151710;

    private Dance dance = Dance.DISCO;
    private boolean autoCycle = true;
    private float cycleTimer;
    private float time;
    private float hover;
    private float jumpTimer = -1f;
    private float namePop;
    private String lastShownName = "";
    private float lastBeatPhase;
    private float posePop;

    // hit bounds updated each frame for hover / click interaction
    private float hitX, hitY, hitW, hitH;

    public Dance dance() {
        return dance;
    }

    public void nextDance() {
        dance = dance.next();
        autoCycle = false;
        cycleTimer = 0f;
        posePop = 1f;
        triggerJump();
    }

    public void triggerJump() {
        jumpTimer = 0f;
    }

    public void celebrateAccountSwitch() {
        namePop = 1f;
        posePop = 1f;
        jumpTimer = 0f;
    }

    public boolean hitTest(float mx, float my) {
        return PvzTheme.inside(mx, my, hitX, hitY, hitW, hitH);
    }

    public boolean onClick(float mx, float my) {
        if (hitTest(mx, my)) {
            dance = dance.next();
            autoCycle = false;
            cycleTimer = 0f;
            posePop = 1f;
            triggerJump();
            return true;
        }
        return false;
    }

    /**
     * @param footX  horizontal center of the zombie's shoes on the lawn
     * @param footY  ground baseline where the zombie's shoes rest
     * @param scale  scale factor (~1.0 at 540p, ~1.35 at 720p)
     */
    public void render(Canvas c, float footX, float footY, float scale, float mouseX, float mouseY, float dt) {
        time += dt;
        cycleTimer += dt;
        if (autoCycle && cycleTimer > 12f) {
            cycleTimer = 0f;
            dance = dance.next();
            posePop = 0.8f;
        }

        // detect account switches made externally so the nameplate bounces
        String activeName = AccountManager.INSTANCE.currentName();
        if (!activeName.equals(lastShownName)) {
            if (!lastShownName.isEmpty()) {
                namePop = 1f;
                jumpTimer = 0f;
            }
            lastShownName = activeName;
        }
        namePop = Math.max(0f, namePop - dt * 2.2f);
        posePop = Math.max(0f, posePop - dt * 4.5f);

        // interaction hit box covering full sprite + nameplate
        hitW = 148f * scale;
        hitH = 210f * scale;
        hitX = footX - hitW * 0.5f;
        hitY = footY - hitH + 8f * scale;
        boolean hovered = hitTest(mouseX, mouseY);
        hover += ((hovered ? 1f : 0f) - hover) * Math.min(1f, dt * 10f);

        // jump arc triggered on click / account change
        float jumpH = 0f;
        if (jumpTimer >= 0f) {
            jumpTimer += dt;
            float dur = 0.54f;
            if (jumpTimer >= dur) {
                jumpTimer = -1f;
            } else {
                float u = jumpTimer / dur;
                jumpH = (float) Math.sin(u * Math.PI) * 34f;
            }
        }

        // select authentic PvZ 1 sprite pose + beat-driven bounce/sway/squash-stretch
        GpuTextureView sprite;
        boolean flip = false;
        float swayX = 0f;
        float beatHop = 0f;
        float squash = 1f;
        float beatFreq;

        if (dance == Dance.DISCO) {
            beatFreq = 1.95f;
            float b = time * beatFreq;
            int step = ((int) Math.floor(b)) & 3;
            float sub = b - (float) Math.floor(b);
            if (sub < lastBeatPhase) {
                posePop = Math.max(posePop, 0.55f);
            }
            lastBeatPhase = sub;

            switch (step) {
                case 0 -> {
                    sprite = PvzTextures.zombieDisco1();
                    flip = false;
                }
                case 1 -> {
                    sprite = PvzTextures.zombieDisco2();
                    flip = false;
                }
                case 2 -> {
                    sprite = PvzTextures.zombieDisco1();
                    flip = true;
                }
                default -> {
                    sprite = PvzTextures.zombieDisco2();
                    flip = true;
                }
            }
            beatHop = Math.abs((float) Math.sin(b * Math.PI)) * 11f;
            swayX = (float) Math.sin(b * Math.PI * 0.5f) * 9f;
            // crisp cartoon squash on landing and stretch near peak of jump
            squash = 1f + (float) Math.cos(b * Math.PI * 2.0f) * 0.045f;
        } else if (dance == Dance.PARTY) {
            beatFreq = 2.65f;
            float b = time * beatFreq;
            int step = ((int) Math.floor(b)) % 6;
            float sub = b - (float) Math.floor(b);
            if (sub < lastBeatPhase) {
                posePop = Math.max(posePop, 0.72f);
            }
            lastBeatPhase = sub;

            switch (step) {
                case 0 -> {
                    sprite = PvzTextures.zombieDisco1();
                    flip = false;
                }
                case 1 -> {
                    sprite = PvzTextures.zombieIdle();
                    flip = false;
                }
                case 2 -> {
                    sprite = PvzTextures.zombieDisco2();
                    flip = false;
                }
                case 3 -> {
                    sprite = PvzTextures.zombieDisco1();
                    flip = true;
                }
                case 4 -> {
                    sprite = PvzTextures.zombieIdle();
                    flip = true;
                }
                default -> {
                    sprite = PvzTextures.zombieDisco2();
                    flip = true;
                }
            }
            beatHop = Math.abs((float) Math.sin(b * Math.PI)) * 16f;
            swayX = (float) Math.sin(b * Math.PI * 0.5f) * 14f;
            squash = 1f + (float) Math.cos(b * Math.PI * 2.0f) * 0.06f;
        } else {
            // CLASSIC idle shamble (points happily on mouse hover!)
            beatFreq = 1.0f;
            float b = time * 1.3f;
            sprite = hovered ? PvzTextures.zombieDisco1() : PvzTextures.zombieIdle();
            flip = false;
            beatHop = Math.max(0f, (float) Math.sin(b * 1.6f)) * 3.5f;
            swayX = (float) Math.sin(b * 0.85f) * 4.5f;
            squash = 1f + (float) Math.sin(b * 2.0f) * 0.025f;
        }

        if (sprite == null) {
            sprite = PvzTextures.zombieIdle();
        }

        float totalJump = jumpH + beatHop;
        float spriteSize = 212f * scale;
        float popMul = 1f + posePop * 0.055f + hover * 0.035f;
        float drawW = spriteSize * (1f / squash) * popMul;
        float drawH = spriteSize * squash * popMul;
        float drawX = footX + swayX * scale - drawW * 0.5f;
        // sprite canvas has shoes grounded tightly near the bottom (south-gravity extent)
        float drawY = footY + 6f * scale - totalJump * scale - drawH;

        // 1. Soft feathered aura behind the zombie (gentle on sunny daytime lawn, brighter on dance/hover)
        if (dance != Dance.CLASSIC || hover > 0.08f) {
            float auraR = (dance == Dance.PARTY ? 68f : 56f) * scale * (0.94f + 0.06f * (float) Math.sin(time * 5.0f));
            float auraAlpha = (dance == Dance.PARTY ? 0.20f : 0.14f) + hover * 0.12f;
            c.shadow(Shape.circle(footX + swayX * 0.5f * scale, footY - 94f * scale, auraR * 0.65f),
                    auraR * 0.9f, Colors.alpha(PvzTheme.LIME_GLOW, auraAlpha), false);
        }

        // 2. Grounded soft contact shadow right on the green grass under both shoes
        float shScale = 1f - Math.min(0.45f, totalJump / 75f);
        float shW = 104f * scale * shScale;
        float shH = 18f * scale * shScale;
        c.shadow(Shape.rect(footX - shW * 0.5f + swayX * 0.45f * scale, footY - shH * 0.42f, shW, shH, shH * 0.5f),
                11f * scale, Colors.alpha(0xFF0A1D08, 0.56f * shScale + 0.14f), false);

        // 3. Crisp hand-painted original PvZ 1 zombie sprite
        if (sprite != null) {
            float u0 = flip ? 1f : 0f;
            float u1 = flip ? 0f : 1f;
            c.image(Shape.rect(drawX, drawY, drawW, drawH, 0f), sprite, u0, 0f, u1, 1f, 0xFFFFFFFF, false);
        }

        // 4. Musical notes and golden/lime sparks while dancing or jumping
        if (dance != Dance.CLASSIC || jumpTimer >= 0f || hover > 0.15f) {
            drawDanceParticles(c, footX + swayX * 0.4f * scale, footY - 118f * scale, scale,
                    dance == Dance.PARTY || jumpTimer >= 0f);
        }

        // 5. Overhead wooden nameplate with player's active nickname & skin face (clearly above wispy hairs)
        float plateAnchorY = footY - (238f + totalJump * 0.55f) * scale;
        drawNameplate(c, footX + swayX * 0.35f * scale, plateAnchorY, scale, activeName, namePop, hover);
    }

    private void drawDanceParticles(Canvas c, float cx, float cy, float scale, boolean burst) {
        int count = burst ? 8 : 4;
        for (int i = 0; i < count; i++) {
            float phase = (time * (burst ? 2.2f : 1.15f) + i * (1f / count)) % 1f;
            float side = (i % 2 == 0) ? -1f : 1f;
            float px = cx + side * (50f + phase * (burst ? 62f : 36f) + (float) Math.sin(time * 3f + i) * 8f) * scale;
            float py = cy - phase * (burst ? 74f : 56f) * scale;
            float alpha = (float) Math.sin(phase * Math.PI);
            int col = (i % 3 == 0) ? PvzTheme.GOLD : PvzTheme.LIME_GLOW;
            c.circle(px, py, 7f * scale * alpha, Colors.alpha(col, 0.25f * alpha));
            c.icon(i % 2 == 0 ? Icons.MUSIC : Icons.SPARKLES, px, py, (11.5f + 3f * alpha) * scale,
                    Colors.alpha(OUTLINE, 0.55f * alpha));
            c.icon(i % 2 == 0 ? Icons.MUSIC : Icons.SPARKLES, px, py, (10.5f + 3f * alpha) * scale,
                    Colors.alpha(col, 0.96f * alpha));
        }
    }

    private void drawNameplate(Canvas c, float cx, float cy, float scale, String name, float pop, float hover) {
        float fontS = Math.max(9.0f, 10.2f * scale);
        float faceS = 15f * scale;
        float tw = Fonts.DISPLAY.width(name, fontS);
        float pw = Math.max(92f * scale, faceS + tw + 28f * scale);
        float ph = 24f * scale;
        float popScale = 1f + (float) Math.sin(pop * Math.PI) * 0.16f + hover * 0.04f;

        c.pushScale(cx, cy, popScale);
        // subtle wood support shadow so the badge reads cleanly over bright blue sky
        Shape board = Shape.rect(cx - pw * 0.5f, cy - ph * 0.5f, pw, ph, 7f * scale);
        c.shadow(board, 12f, Colors.alpha(0xFF000000, 0.55f), true);
        c.fill(board.expand(1.6f), OUTLINE);
        c.gradientV(board, PvzTheme.WOOD_LIGHT, PvzTheme.WOOD_DARK);
        c.stroke(board.expand(-1.6f), 1.1f, Colors.alpha(pop > 0.05f ? PvzTheme.LIME_GLOW : PvzTheme.GOLD, 0.72f));

        // 8x8 skin face of active nickname
        float fx = cx - pw * 0.5f + 6f * scale;
        float fy = cy - faceS * 0.5f;
        Shape faceFrame = Shape.rect(fx - 1f, fy - 1f, faceS + 2f, faceS + 2f, 3.5f);
        c.fill(faceFrame, OUTLINE);
        if (!SkinFaces.draw(c, name, fx, fy, faceS)) {
            c.rect(fx, fy, faceS, faceS, 2.5f, PvzTheme.GRASS_MID);
        }

        // player active nickname
        float tx = fx + faceS + 7f * scale;
        c.text(Fonts.DISPLAY, name, tx + 0.9f, cy + 0.9f, fontS, OUTLINE);
        c.text(Fonts.DISPLAY, name, tx, cy, fontS,
                AccountManager.INSTANCE.originalActive() ? PvzTheme.GOLD : PvzTheme.LIME_GLOW);

        // tiny dance mode pill cleanly above the nameplate
        String tag = hover > 0.3f ? "Нажми: " + dance.next().label : dance.label;
        float pillY = cy - ph * 0.5f - 10f * scale;
        PvzTheme.drawBadge(c, cx, pillY, tag, hover > 0.3f ? PvzTheme.LIME_GLOW : PvzTheme.BONE_TEXT, false);
        c.popTransform();
    }
}
