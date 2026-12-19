package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/**
 * Camera motion blur: every pixel is smeared along the path it moved on screen since the last frame (worked out from
 * the depth and the previous camera), so quick turns feel fluid like on film while a still picture stays perfectly
 * sharp. The hand and the HUD are not blurred.
 */
public final class MotionBlur extends Module {
    private static MotionBlur instance;

    private final NumberSetting strength = add(new NumberSetting("Strength", 50, 5, 100, 1).suffix("%")
            .describe("How long the smear is, like the shutter of a camera"));
    private final NumberSetting smoothing = add(new NumberSetting("Speed", 60, 0, 100, 1).suffix("%")
            .describe("How quickly the blur follows a change of turning speed: low values keep the motion soft and "
                    + "flowing, high ones react at once"));
    private final ModeSetting quality = add(new ModeSetting("Quality", "Normal", "Fast", "Normal", "High")
            .describe("Samples per pixel: more is smoother but slower"));
    private final NumberSetting maxLength = add(new NumberSetting("Max length", 6, 1, 15, 0.5).suffix("%")
            .describe("Longest smear, in percent of the screen width"));

    public MotionBlur() {
        super("MotionBlur", "Smooth film-like blur of camera turns, with strength and speed", Category.VISUALS);
        instance = this;
    }

    @Override
    protected void onEnable() {
        aquamarine.aquamarine2.client.render.fx.MotionBlurPass.reset();
    }

    @Override
    protected void onDisable() {
        aquamarine.aquamarine2.client.render.fx.MotionBlurPass.reset();
    }

    public static MotionBlur active() {
        MotionBlur self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    public float strength() {
        return strength.getFloat() / 100f;
    }

    /** Follow rate of the smoothed camera motion, per second. */
    public float response() {
        float s = smoothing.getFloat() / 100f;
        return 4f + 56f * s * s;
    }

    public int samples() {
        return switch (quality.get()) {
            case "Fast" -> 6;
            case "High" -> 18;
            default -> 11;
        };
    }

    public float maxLength() {
        return maxLength.getFloat() / 100f;
    }
}
