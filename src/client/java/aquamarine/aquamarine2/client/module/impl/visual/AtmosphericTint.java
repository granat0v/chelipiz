package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * A gentle atmospheric tint over the whole frame - like a thin coloured haze between you and the distance. Pick a
 * mood (warm dusk, cool dawn, calm grey), set how strong it is and whether it gathers more at the horizon. It is
 * a soft, uniform wash, never a hard colour cast.
 */
public final class AtmosphericTint extends VisualModule {
    private final ModeSetting mood = add(new ModeSetting("Mood", "Warm", "Warm", "Cool", "Calm", "Custom")
            .describe("The colour of the haze: warm dusk, cool dawn, calm grey or your own colour"));
    private final aquamarine.aquamarine2.client.module.setting.ColorSetting custom =
            add(new aquamarine.aquamarine2.client.module.setting.ColorSetting("Custom colour", 0xFF7A5C3A, false)
                    .visibleWhen(() -> mood.is("Custom")));
    private final BoolSetting horizon = add(new BoolSetting("Stronger at the horizon", true)
            .describe("The haze gathers a little more near the horizon, like real distance fog"));
    private final NumberSetting strength = add(new NumberSetting("Strength", 35, 0, 100, 5).suffix("%"));

    private float shown;

    public AtmosphericTint() {
        super("AtmosphericTint", "A soft coloured haze over the frame, like distance fog you can tune");
    }

    @Override
    public String getSuffix() {
        return mood.get();
    }

    @Override
    protected void onEnable() {
        shown = 0f;
    }

    private int colour() {
        if (mood.is("Custom")) {
            return custom.getArgb();
        }
        return switch (mood.get()) {
            case "Cool" -> 0xFF6E8FB5;
            case "Calm" -> 0xFF9AA0A6;
            default -> 0xFFC98A5E;
        };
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
        shown += (target - shown) * (float) (1f - Math.exp(-tickDelta * 6f));
        if (shown <= 0.001f) {
            return;
        }
        int c = colour();
        float a = ((c >>> 24) & 0xFF) / 255f * shown * 0.5f;
        int argb = ((int) (a * 255f + 0.5f) << 24) | (c & 0xFFFFFF);
        Canvas c2 = aquamarine.aquamarine2.client.render.fx.Render2D.canvas();
        if (horizon.isEnabled()) {
            // a wash that is a little stronger in the lower half, fading to nothing at the top
            c2.gradientV(Shape.rect(0f, 0f, width, height, 0f),
                    ((int) (a * 1.4f * 255f + 0.5f) << 24) | (c & 0xFFFFFF), 0x00000000);
        } else {
            c2.fill(Shape.rect(0f, 0f, width, height, 0f), argb);
        }
    }
}
