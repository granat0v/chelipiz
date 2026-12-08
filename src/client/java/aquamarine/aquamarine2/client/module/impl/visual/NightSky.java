package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.world.World;

/**
 * Night Sky: twinkling stars in three depths, a faint nebula band and meteors, drawn on the sky pixels only (see
 * {@link aquamarine.aquamarine2.client.render.fx.NightSkyPass}). Fades in at dusk, out at dawn, hides in rain and in
 * thick fog (blindness, water, CustomFog's own distance stays respected because only far-plane pixels are touched).
 */
public final class NightSky extends VisualModule {
    private final NumberSetting stars = add(new NumberSetting("Stars", 100, 0, 250, 5).suffix("%")
            .describe("Brightness of the stars"));
    private final NumberSetting density = add(new NumberSetting("Density", 60, 10, 100, 5).suffix("%"));
    private final BoolSetting twinkle = add(new BoolSetting("Twinkle", true));
    private final NumberSetting nebula = add(new NumberSetting("Nebula", 60, 0, 150, 5).suffix("%")
            .describe("A soft band of coloured haze across the sky; 0 turns it off"));
    private final NumberSetting meteors = add(new NumberSetting("Meteors", 4, 0, 20, 1).suffix("/min")
            .describe("Shooting stars per minute; 0 turns them off"));
    private final ModeSetting when = add(new ModeSetting("When", "Night", "Night", "Always")
            .describe("Always: also in the day sky (faint against the light)"));

    private static NightSky instance;

    public NightSky() {
        super("Night Sky", "Stars, a nebula and meteors in the night sky");
        instance = this;
    }

    public static NightSky active() {
        NightSky n = instance;
        return n != null && n.isEnabled() && mc.world != null && mc.world.getRegistryKey() == World.OVERWORLD ? n : null;
    }

    /** 0 in the day, 1 at night (smooth at dusk and dawn), lowered by rain and thick fog. */
    public float night(float tickDelta, float environmentalFogEnd) {
        float k;
        long tod = Math.floorMod(mc.world.getTimeOfDay(), 24000L);
        k = smooth(12300f, 13600f, tod) * (1f - smooth(22300f, 23600f, tod));
        if (when.is("Always")) {
            // against the bright day sky only a faint hint, like the moon in the afternoon
            k = Math.max(k, 0.3f);
        }
        k *= 1f - mc.world.getRainGradient(tickDelta);
        k *= smooth(12f, 80f, environmentalFogEnd);
        return k;
    }

    private static float smooth(float a, float b, float x) {
        float t = Math.max(0f, Math.min(1f, (x - a) / (b - a)));
        return t * t * (3f - 2f * t);
    }

    /** The sky's rotation with the time of day (radians). */
    public float rotation() {
        return (float) (Math.floorMod(mc.world.getTimeOfDay(), 24000L) / 24000.0 * Math.PI * 2.0);
    }

    public float stars() {
        return stars.getFloat() / 100f;
    }

    public float density() {
        return density.getFloat() / 100f;
    }

    public float twinkle() {
        return twinkle.isEnabled() ? 1f : 0f;
    }

    public float nebula() {
        return nebula.getFloat() / 100f;
    }

    public float meteors() {
        return meteors.getFloat();
    }

    @Override
    public boolean fxActive() {
        return false;
    }
}
