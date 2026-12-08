package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

/**
 * Glint Customizer: the colour, speed and pattern of the enchantment shimmer on items and armour.
 * <p>
 * The vanilla glint texture is a single purple hue at varying brightness, so dividing the wanted colour by that
 * purple in the colour modulator gives a clean glint of any colour from the same texture.
 */
public final class Glint extends VisualModule {
    private final ModeSetting pattern = add(new ModeSetting("Pattern", "Classic", "Classic", "Diagonal", "Fine",
            "Wide", "Shimmer").describe("Classic: vanilla stripes. Diagonal: steeper. Fine: denser. Wide: broad "
            + "sweeps. Shimmer: vertical bands running across"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 100, 0, 400, 5).suffix("%"));
    private final NumberSetting brightness = add(new NumberSetting("Brightness", 100, 20, 250, 5).suffix("%"));

    /** Max-normalised colour of the vanilla glint texture (167, 85, 255). */
    private static final float PR = 167f / 255f;
    private static final float PG = 85f / 255f;
    private static final float PB = 1f;

    private static Glint instance;
    private static Matrix4f lastMatrix;

    public Glint() {
        super("Glint", "Colour, speed and pattern of the enchantment glint");
        instance = this;
    }

    @Override
    public String getSuffix() {
        return pattern.get();
    }

    private static Glint on() {
        Glint g = instance;
        return g != null && g.isEnabled() ? g : null;
    }

    /** Replaces the vanilla glint texture transform (scale 0.16 items, 0.5 armour, 8 entities); null = vanilla. */
    public static Matrix4f transform(float scale) {
        Glint g = on();
        if (g == null) {
            return null;
        }
        double vanilla = MinecraftClient.getInstance().options.getGlintSpeed().getValue();
        long l = (long) (Util.getMeasuringTimeMs() * vanilla * 8.0 * g.speed.getFloat() / 100.0);
        float f = (l % 110000L) / 110000f;
        float h = (l % 30000L) / 30000f;
        Matrix4f m;
        switch (g.pattern.get()) {
            case "Diagonal" -> m = new Matrix4f().translation(-f, h, 0f).rotateZ(0.7854f).scale(scale);
            case "Fine" -> m = new Matrix4f().translation(-f, h, 0f).rotateZ(0.17453292f).scale(scale * 2.2f);
            case "Wide" -> m = new Matrix4f().translation(-f * 0.6f, h * 0.6f, 0f).rotateZ(0.3f).scale(scale * 0.45f);
            case "Shimmer" -> m = new Matrix4f().translation(-(l % 40000L) / 40000f, 0f, 0f).rotateZ(1.5708f)
                    .scale(scale * 0.8f);
            default -> m = new Matrix4f().translation(-f, h, 0f).rotateZ(0.17453292f).scale(scale);
        }
        lastMatrix = m;
        return m;
    }

    /** The colour modulator for a draw whose texture matrix is {@code textureMatrix}; null when not a glint. */
    public static Vector4f modulator(Matrix4fc textureMatrix) {
        Matrix4f last = lastMatrix;
        if (last == null || textureMatrix != last) {
            return null;
        }
        Glint g = on();
        if (g == null) {
            return null;
        }
        int c = g.colorA();
        float r = ((c >> 16) & 0xFF) / 255f;
        float gr = ((c >> 8) & 0xFF) / 255f;
        float b = (c & 0xFF) / 255f;
        float max = Math.max(1.0e-3f, Math.max(r, Math.max(gr, b)));
        float k = g.brightness.getFloat() / 100f / max;
        return new Vector4f(r * k / PR, gr * k / PG, b * k / PB, 1f);
    }
}
