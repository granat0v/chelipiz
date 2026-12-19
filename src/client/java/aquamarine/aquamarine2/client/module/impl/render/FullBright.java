package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/**
 * Bright world at any light level. Gamma pushes the brightness curve of the light map past vanilla's 100% (the
 * shader extrapolates it, so dark corners lift while bright areas stay clean); Night vision feeds the light map the
 * night-vision strength without a real effect, so there is no icon, no particles and no flashing as it "runs out".
 * Both fade in and out smoothly.
 */
public final class FullBright extends Module {
    private static FullBright instance;

    private final ModeSetting mode = add(new ModeSetting("Mode", "Gamma", "Gamma", "Night vision")
            .describe("Gamma: lifts the brightness curve, colours stay natural. Night vision: the effect's even "
                    + "full light, forever, without the effect itself"));
    private final NumberSetting strength = add(new NumberSetting("Strength", 100, 10, 100, 1).suffix("%"));

    private float fade;
    private long lastNanos;

    public FullBright() {
        super("FullBright", "See in the dark: high gamma or endless night vision", Category.VISUALS);
        instance = this;
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    private static float fade() {
        FullBright self = instance;
        if (self == null) {
            return 0f;
        }
        long now = System.nanoTime();
        float dt = self.lastNanos == 0L ? 0f : Math.min(0.1f, (now - self.lastNanos) / 1.0e9f);
        self.lastNanos = now;
        float want = self.isEnabled() ? 1f : 0f;
        self.fade += (want - self.fade) * (1f - (float) Math.exp(-dt * 6f));
        if (Math.abs(want - self.fade) < 0.002f) {
            self.fade = want;
        }
        return self.fade;
    }

    /** Gamma handed to the light map (vanilla's slider value comes in). */
    public static float gamma(float vanilla) {
        FullBright self = instance;
        float f = fade();
        if (self == null || f <= 0f || !self.mode.is("Gamma")) {
            return vanilla;
        }
        float target = 1f + 11f * self.strength.getFloat() / 100f;
        return vanilla + (Math.max(vanilla, target) - vanilla) * f;
    }

    /** Night-vision strength handed to the light map. */
    public static float nightVision(float vanilla) {
        FullBright self = instance;
        if (self == null) {
            return vanilla;
        }
        float f = self.mode.is("Night vision") ? fade() : self.fade;
        if (f <= 0f || !self.mode.is("Night vision")) {
            return vanilla;
        }
        return Math.max(vanilla, f * self.strength.getFloat() / 100f);
    }
}
