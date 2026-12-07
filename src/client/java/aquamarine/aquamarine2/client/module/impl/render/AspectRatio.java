package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import org.joml.Matrix4f;

/**
 * "Stretched resolution" without changing the window: the world is projected as if the screen had another aspect
 * ratio and then fills the real screen, so with 4:3 on a wide monitor players and blocks look wider (bigger targets),
 * like stretched setups in shooters. Strength blends between the real ratio and the chosen one; the HUD is untouched.
 */
public final class AspectRatio extends Module {
    private static AspectRatio instance;

    private final ModeSetting preset = add(new ModeSetting("Ratio", "4:3", "4:3", "5:4", "3:2", "16:10", "16:9",
            "21:9", "1:1", "Custom")
            .describe("The ratio the world is drawn for; it is then stretched over the whole screen"));
    private final NumberSetting custom = add(new NumberSetting("Custom ratio", 1.33, 0.8, 2.6, 0.01).suffix(":1")
            .visibleWhen(() -> preset.is("Custom")));
    private final NumberSetting strength = add(new NumberSetting("Strength", 100, 0, 100, 1).suffix("%")
            .describe("0% is the normal picture, 100% the full stretch"));

    private float fade;
    private long lastNanos;

    public AspectRatio() {
        super("AspectRatio", "Stretch the world to 4:3, 16:10 or any other ratio, like a stretched resolution",
                Category.VISUALS);
        instance = this;
    }

    @Override
    public String getSuffix() {
        return preset.is("Custom") ? String.format(java.util.Locale.ROOT, "%.2f", custom.getFloat()) : preset.get();
    }

    private float ratio() {
        return switch (preset.get()) {
            case "4:3" -> 4f / 3f;
            case "5:4" -> 1.25f;
            case "3:2" -> 1.5f;
            case "16:10" -> 1.6f;
            case "16:9" -> 16f / 9f;
            case "21:9" -> 21f / 9f;
            case "1:1" -> 1f;
            default -> custom.getFloat();
        };
    }

    /** Called with the world's projection; stretches it horizontally (smoothly when toggled). */
    public static void apply(Matrix4f projection, float screenAspect) {
        AspectRatio self = instance;
        if (self == null) {
            return;
        }
        long now = System.nanoTime();
        float dt = self.lastNanos == 0L ? 0f : Math.min(0.1f, (now - self.lastNanos) / 1.0e9f);
        self.lastNanos = now;
        float want = self.isEnabled() ? self.strength.getFloat() / 100f : 0f;
        self.fade += (want - self.fade) * (1f - (float) Math.exp(-dt * 8f));
        if (Math.abs(want - self.fade) < 0.001f) {
            self.fade = want;
        }
        if (self.fade <= 0f || screenAspect <= 0f) {
            return;
        }
        float target = screenAspect + (self.ratio() - screenAspect) * self.fade;
        projection.m00(projection.m00() * screenAspect / target);
    }
}
