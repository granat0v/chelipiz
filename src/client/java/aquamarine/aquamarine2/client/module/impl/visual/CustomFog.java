package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import org.joml.Vector4f;

/** The world fog in the effect colours, and how close it starts. */
public final class CustomFog extends VisualModule {
    private static CustomFog instance;

    private final NumberSetting distance = add(new NumberSetting("Distance", 70, 10, 100, 1).suffix("%")
            .describe("Where the fog is solid, in percent of the render distance"));
    private final NumberSetting thickness = add(new NumberSetting("Softness", 60, 5, 100, 1).suffix("%")
            .describe("How gradually the fog thickens"));
    private final NumberSetting mix = add(new NumberSetting("Colour", 70, 0, 100, 1).suffix("%")
            .describe("How much of the effect colour goes into the fog and sky"));

    public CustomFog() {
        super("CustomFog", "Coloured fog that starts where you want");
        instance = this;
    }

    public static CustomFog active() {
        CustomFog self = instance;
        return self != null && self.isEnabled() && mc.world != null ? self : null;
    }

    @Override
    public boolean fxActive() {
        return false;
    }

    public void tint(Vector4f color) {
        int c = colorA();
        float k = mix.getFloat() / 100f;
        // keep the brightness of the original fog (night stays dark), take the hue of ours
        float lum = 0.2126f * color.x + 0.7152f * color.y + 0.0722f * color.z;
        float r = ((c >> 16) & 0xFF) / 255f;
        float g = ((c >> 8) & 0xFF) / 255f;
        float b = (c & 0xFF) / 255f;
        float cl = Math.max(0.05f, 0.2126f * r + 0.7152f * g + 0.0722f * b);
        float scale = Math.min(2.5f, (0.25f + lum) / cl * 0.8f);
        color.x += (Math.min(1f, r * scale) - color.x) * k;
        color.y += (Math.min(1f, g * scale) - color.y) * k;
        color.z += (Math.min(1f, b * scale) - color.z) * k;
    }

    private float far() {
        return mc.options.getClampedViewDistance() * 16f * distance.getFloat() / 100f;
    }

    public float start(float value) {
        if (value > 1.0e30f) {
            return value;
        }
        return far() * (1f - thickness.getFloat() / 100f);
    }

    public float end(float value) {
        if (value > 1.0e30f) {
            return value;
        }
        return far();
    }
}
