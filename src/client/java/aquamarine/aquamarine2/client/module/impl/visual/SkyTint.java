package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.fx.Render2D;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * Tint the sky and the high part of the frame with a colour of your choosing, and in Aurora mode lay a few slow
 * bands of light across it that drift and shift hue. It only touches the upper region, so the world and the HUD
 * below stay untouched - a way to set the mood of the sky without touching the game's own lighting.
 */
public final class SkyTint extends VisualModule {
    private final ModeSetting mode = add(new ModeSetting("Mode", "Tint", "Tint", "Aurora", "Glow")
            .describe("Tint: a flat colour in the sky. Aurora: drifting bands of light. Glow: a soft glow behind "
                    + "the horizon"));
    private final aquamarine.aquamarine2.client.module.setting.ColorSetting colour =
            add(new aquamarine.aquamarine2.client.module.setting.ColorSetting("Colour", 0xFF4FE3C1, false));
    private final BoolSetting aboveHorizon = add(new BoolSetting("Above the horizon", true)
            .describe("Only the sky above the horizon is tinted"));
    private final NumberSetting strength = add(new NumberSetting("Strength", 50, 0, 100, 5).suffix("%"));

    private float shown;

    public SkyTint() {
        super("SkyTint", "A coloured sky and, in Aurora mode, drifting bands of light");
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    @Override
    protected void onEnable() {
        shown = 0f;
    }

    @Override
    public boolean fxActive() {
        return false;
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && mc.world != null && strength.getFloat() > 0f;
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        float target = Easing.clamp01(strength.getFloat() / 100f);
        shown += (target - shown) * (float) (1f - Math.exp(-tickDelta * 5f));
        if (shown <= 0.001f) {
            return;
        }
        Canvas c = Render2D.canvas();
        int col = colour.getArgb();
        float a = ((col >>> 24) & 0xFF) / 255f * shown;
        float top = aboveHorizon.isEnabled() ? height * 0.45f : height;
        switch (mode.get()) {
            case "Aurora" -> {
                // a tint over the sky, then a few translucent bands that drift and shift hue
                c.gradientV(Shape.rect(0f, 0f, width, top, 0f),
                        ((int) (a * 255f + 0.5f) << 24) | (col & 0xFFFFFF), 0x00000000);
                float t = (float) (System.nanoTime() / 1.0e9f);
                for (int i = 0; i < 4; i++) {
                    float y = top * (0.18f + i * 0.16f) + 20f * (float) Math.sin(t * 0.3f + i);
                    float bw = width * (0.4f + 0.3f * (float) Math.sin(t * 0.21f + i * 1.7f));
                    float bx = width * 0.5f - bw * 0.5f + 60f * (float) Math.sin(t * 0.13f + i * 2.1f);
                    int bandCol = gradient(i / 4f);
                    int bandA = ((int) (a * 0.5f * 255f + 0.5f)) << 24;
                    c.fill(Shape.rect(bx, y, bw, 6f + 3f * (float) Math.sin(t * 0.7f + i), 3f),
                            bandA | (bandCol & 0xFFFFFF));
                }
            }
            case "Glow" -> {
                // a soft glow hugging the horizon, fading up into the sky
                c.gradientV(Shape.rect(0f, top * 0.55f, width, top, 0f),
                        ((int) (a * 255f + 0.5f) << 24) | (col & 0xFFFFFF), 0x00000000);
                c.gradientV(Shape.rect(0f, 0f, width, top, 0f),
                        0x00000000, ((int) (a * 0.6f * 255f + 0.5f) << 24) | (col & 0xFFFFFF));
            }
            default -> c.gradientV(Shape.rect(0f, 0f, width, top, 0f),
                    ((int) (a * 255f + 0.5f) << 24) | (col & 0xFFFFFF), 0x00000000);
        }
    }
}
