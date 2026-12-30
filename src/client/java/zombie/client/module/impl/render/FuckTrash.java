package zombie.client.module.impl.render;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.render.font.Icons;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Hides the parts of vanilla that only get in the way: the boss bar line (its title stays), the fire overlay, the
 * underwater / in-block textures and the thick liquid fog, sign text, the world fog and most of the particles. On top
 * of that a mixer with a fader per sound group (rain, damage, splashes, the dragon, portals, digging...) - opened as
 * the "Sound mixer" switch in the module settings.
 */
public final class FuckTrash extends Module {
    private static FuckTrash instance;

    /** One mixer channel: a name, an icon and the volume setting it drives (stored with the module config). */
    public record Channel(String name, int icon, NumberSetting volume) {
    }

    public final BoolSetting bossBar = add(new BoolSetting("Boss bar line", true)
            .describe("Hides the boss health line, the boss name stays"));
    public final BoolSetting fire = add(new BoolSetting("Fire overlay", true)
            .describe("No flames over the screen while burning"));
    public final BoolSetting particles = add(new BoolSetting("Fewer particles", false)
            .describe("Thins out vanilla particles: explosions, block breaking, potions, crits..."));
    public final NumberSetting particleAmount = add(new NumberSetting("Particle amount", 30, 0, 100, 5).suffix("%")
            .describe("How many vanilla particles are still allowed to appear")
            .visibleWhen(() -> particles.isEnabled()));
    public final BoolSetting liquid = add(new BoolSetting("Liquid overlays", true)
            .describe("Removes the underwater texture and the thick fog inside water, lava and powder snow"));
    public final BoolSetting inWall = add(new BoolSetting("In-block overlay", true)
            .describe("No block texture over the screen when the camera is inside a block"));
    public final BoolSetting signs = add(new BoolSetting("Sign text", false)
            .describe("Hides the text on signs, handy against spam boards"));
    public final BoolSetting fog = add(new BoolSetting("Vanilla fog", false)
            .describe("No distance fog and no weather or biome haze"));
    public final BoolSetting removeWeather = add(new BoolSetting("Remove weather effects", false)
            .describe("Completely removes vanilla rain, snow, lightning, flashes and their sounds"));
    public final BoolSetting mixer = add(new BoolSetting("Sound mixer", false)
            .describe("Shows a volume fader for each sound group: rain, hits, explosions, portals..."));

    private final Channel[] channels;
    private final Map<Identifier, Integer> groups = new HashMap<>();
    /** Last time (nanos) and loudness a sound of each channel played - drives the level meters in the mixer. */
    private final long[] lastPlay;
    private final float[] lastLevel;

    public FuckTrash() {
        super("FuckTrash", "Hides vanilla clutter and mixes sound groups", Category.VISUALS);
        instance = this;
        Object[][] defs = {
                {"Rain", Icons.RAIN},
                {"Thunder", Icons.BOLT},
                {"Damage", Icons.HEART},
                {"Hits", Icons.SWORD},
                {"Splashes", Icons.DROP},
                {"Explosions", Icons.WARNING},
                {"Totems", Icons.SHIELD},
                {"Digging", Icons.PICKAX},
                {"Footsteps", Icons.FOOT},
                {"Portals", Icons.TARGET},
                {"Ender dragon", Icons.SPARKLES},
                {"Wither", Icons.CLOSE_CIRCLE},
                {"Fireworks", Icons.STAR},
                {"Lava and fire", Icons.FIRE},
                {"Ambient sounds", Icons.STORM},
        };
        channels = new Channel[defs.length];
        for (int i = 0; i < defs.length; i++) {
            String n = (String) defs[i][0];
            NumberSetting v = add(new NumberSetting("Volume: " + n, 100, 0, 100, 1).suffix("%")
                    .visibleWhen(() -> mixer.isEnabled()));
            channels[i] = new Channel(n, (Integer) defs[i][1], v);
        }
        lastPlay = new long[defs.length];
        lastLevel = new float[defs.length];

    }

    public static FuckTrash active() {
        FuckTrash self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    public Channel[] channels() {
        return channels;
    }

    /** 0..1 of how recently / loudly the channel played (the meters fall off over ~0.6 s). */
    public float meter(int channel) {
        long age = System.nanoTime() - lastPlay[channel];
        float t = age / 6.0e8f;
        if (t >= 1f || lastPlay[channel] == 0L) {
            return 0f;
        }
        float k = 1f - t;
        return lastLevel[channel] * k * k;
    }

    // ---------------------------------------------------------------- hooks

    public static boolean hideBossBar() {
        FuckTrash m = active();
        return m != null && m.bossBar.isEnabled();
    }

    public static boolean hideFire() {
        FuckTrash m = active();
        return m != null && m.fire.isEnabled();
    }

    public static boolean hideUnderwater() {
        FuckTrash m = active();
        return m != null && m.liquid.isEnabled();
    }

    public static boolean hideInWall() {
        FuckTrash m = active();
        return m != null && m.inWall.isEnabled();
    }

    public static boolean hideSignText() {
        FuckTrash m = active();
        return m != null && m.signs.isEnabled();
    }

    public static boolean hideVanillaWeather() {
        FuckTrash m = active();
        return m != null && m.removeWeather.isEnabled();
    }

    /** True when a vanilla particle should not be created. */
    public static boolean dropParticle() {
        FuckTrash m = active();
        if (m == null || !m.particles.isEnabled()) {
            return false;
        }
        float keep = m.particleAmount.getFloat() / 100f;
        return keep <= 0f || ThreadLocalRandom.current().nextFloat() >= keep;
    }

    /** Pushes the environmental fog (weather/biome haze or liquid fog) out of sight when asked. */
    public static float environmentalFog(float value) {
        FuckTrash m = active();
        if (m == null || value >= 1.0e30f || mc.gameRenderer == null) {
            return value;
        }
        CameraSubmersionType type = mc.gameRenderer.getCamera().getSubmersionType();
        boolean inLiquid = type == CameraSubmersionType.WATER || type == CameraSubmersionType.LAVA
                || type == CameraSubmersionType.POWDER_SNOW;
        boolean clear = inLiquid ? m.liquid.isEnabled() : m.fog.isEnabled();
        return clear ? Math.max(value, 1.0e6f) : value;
    }

    /** Pushes the render-distance fog out of sight when vanilla fog is off. */
    public static float distanceFog(float value) {
        FuckTrash m = active();
        if (m == null || !m.fog.isEnabled() || value >= 1.0e30f) {
            return value;
        }
        return Math.max(value, 1.0e6f);
    }

    /** Volume factor for a sound (1 = untouched, 0 = muted). Also feeds the mixer meters. */
    public static float volume(Identifier id, float raw) {
        FuckTrash m = active();
        if (m == null || id == null) {
            return 1f;
        }
        int group = m.groups.computeIfAbsent(id, FuckTrash::classify);
        if (group < 0) {
            return 1f;
        }
        if (m.removeWeather.isEnabled() && (group == 0 || group == 1)) {
            return 0f;
        }
        float v = m.channels[group].volume().getFloat() / 100f;
        m.lastPlay[group] = System.nanoTime();
        m.lastLevel[group] = Math.min(1f, Math.max(0.35f, raw)) * Math.max(0.15f, v);
        return v;
    }

    private static int classify(Identifier id) {
        String p = id.getPath();
        if (p.startsWith("weather.rain")) {
            return 0;
        }
        if (p.startsWith("entity.lightning_bolt")) {
            return 1;
        }
        if (p.startsWith("entity.player.attack")) {
            return 3;
        }
        if (p.endsWith(".hurt") || p.contains(".hurt_") || p.startsWith("entity.player.big_fall")
                || p.startsWith("entity.player.small_fall")) {
            return 2;
        }
        if (p.contains("splash") || p.startsWith("entity.player.swim") || p.startsWith("entity.generic.swim")) {
            return 4;
        }
        if (p.contains("explode") || p.startsWith("entity.tnt") || p.startsWith("entity.generic.explode")) {
            return 5;
        }
        if (p.startsWith("item.totem")) {
            return 6;
        }
        if (p.startsWith("block.") && (p.endsWith(".hit") || p.endsWith(".break"))) {
            return 7;
        }
        if (p.endsWith(".step")) {
            return 8;
        }
        if (p.startsWith("block.portal") || p.startsWith("block.end_portal")) {
            return 9;
        }
        if (p.startsWith("entity.ender_dragon")) {
            return 10;
        }
        if (p.startsWith("entity.wither.") || p.startsWith("entity.wither_skull")) {
            return 11;
        }
        if (p.startsWith("entity.firework_rocket")) {
            return 12;
        }
        if (p.startsWith("block.lava") || p.startsWith("block.fire") || p.startsWith("item.firecharge")) {
            return 13;
        }
        if (p.startsWith("ambient.")) {
            return 14;
        }
        return -1;
    }
}
