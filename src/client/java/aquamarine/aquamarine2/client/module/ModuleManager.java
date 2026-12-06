package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.setting.BooleanSetting;
import aquamarine.aquamarine2.client.module.setting.ButtonSetting;
import aquamarine.aquamarine2.client.module.setting.KeybindSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.SliderSetting;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/** All client modules. HUD elements, visual effects and client features. */
public final class ModuleManager {
    private ModuleManager() {
    }

    private static final List<Module> MODULES = new ArrayList<>();
    private static boolean registered;

    public static final String[] ANCHORS = {"Top Left", "Top Right", "Bottom Left", "Bottom Right", "Center Top", "Center Bottom"};

    private static Module add(Module m) {
        MODULES.add(m);
        return m;
    }

    private static SliderSetting anchorX(String def, double v) {
        return new SliderSetting("X", def, v, -600, 600, 1);
    }

    private static SliderSetting anchorY(String def, double v) {
        return new SliderSetting("Y", def, v, -600, 600, 1);
    }

    private static ModeSetting anchor(int idx) {
        return new ModeSetting("Anchor", "Screen anchor", idx, ANCHORS);
    }

    private static SliderSetting scale() {
        return new SliderSetting("Scale", "Element scale", 1.0, 0.6, 1.6, 0.05);
    }

    public static synchronized void register() {
        if (registered) return;
        registered = true;

        // ---- HUD ----
        add(new Module("island", "Island", "Top-center status pill", Category.HUD, "layers", true,
                new BooleanSetting("Show FPS", "Show FPS counter", true),
                new BooleanSetting("Show Ping", "Show ping", true),
                new BooleanSetting("Show Time", "Show world time", true),
                scale()));
        add(new Module("watermark", "Watermark", "Logo + client name", Category.HUD, "sparkles", true,
                anchor(0), anchorX("Horizontal offset", 8), anchorY("Vertical offset", 8), scale(),
                new BooleanSetting("Show FPS", "Show FPS counter", true)));
        add(new Module("info", "Info", "FPS, ping, coords, time", Category.HUD, "gauge", true,
                anchor(2), anchorX("Horizontal offset", 8), anchorY("Vertical offset", -8), scale(),
                new BooleanSetting("Show FPS", "Show FPS counter", true),
                new BooleanSetting("Show Ping", "Show ping", true),
                new BooleanSetting("Show Coords", "Show coordinates", true),
                new BooleanSetting("Show Time", "Show world time", true),
                new BooleanSetting("Show Playtime", "Show session playtime", true)));
        add(new Module("scoreboard", "Scoreboard", "Server scoreboard", Category.HUD, "box", true,
                anchor(1), anchorX("Horizontal offset", -8), anchorY("Vertical offset", 8), scale(),
                new BooleanSetting("Show Title", "Show objective title", true)));
        add(new Module("notifications", "Notifications", "Event popups", Category.HUD, "bell", true,
                anchor(3), anchorX("Horizontal offset", -8), anchorY("Vertical offset", -8), scale(),
                new SliderSetting("Duration", "How long a popup stays", 4.0, 2.0, 10.0, 0.5, "s")));
        add(new Module("keystrokes", "Keystrokes", "WASD + mouse CPS", Category.HUD, "keyboard", true,
                anchor(2), anchorX("Horizontal offset", 8), anchorY("Vertical offset", -78), scale(),
                new BooleanSetting("Show CPS", "Show clicks per second", true)));
        add(new Module("armor", "Armor HUD", "Equipped armor + durability", Category.HUD, "shield", false,
                anchor(5), anchorX("Horizontal offset", 0), anchorY("Vertical offset", -44), scale(),
                new BooleanSetting("Show Durability", "Show durability bars", true)));
        add(new Module("targethud", "Target HUD", "Crosshair target info", Category.HUD, "target", true,
                anchor(5), anchorX("Horizontal offset", 0), anchorY("Vertical offset", -100), scale(),
                new BooleanSetting("Show Health", "Show health bar", true),
                new BooleanSetting("Show Distance", "Show distance", true)));

        // ---- Visual ----
        add(new Module("waves", "Neon Waves", "Animated neon wave lines", Category.VISUAL, "wind", true,
                new SliderSetting("Speed", "Wave animation speed", 1.0, 0.2, 3.0, 0.1),
                new SliderSetting("Amplitude", "Wave height", 3.0, 0.0, 8.0, 0.5)));
        add(new Module("glow", "Glow", "Accent glow on buttons", Category.VISUAL, "sparkles", true,
                new SliderSetting("Intensity", "Glow strength", 0.55, 0.0, 1.0, 0.05)));
        add(new Module("blur", "Blur", "Kawase background blur", Category.VISUAL, "eye", true,
                new SliderSetting("Strength", "Blur radius", 1.0, 0.5, 3.0, 0.1)));
        add(new Module("shadow", "Shadows", "Soft panel shadows", Category.VISUAL, "box", true,
                new SliderSetting("Softness", "Shadow softness", 0.6, 0.0, 1.0, 0.05)));

        // ---- Client ----
        add(new Module("clickgui", "ClickGUI", "Main menu", Category.CLIENT, "sliders", true,
                new KeybindSetting("Keybind", "Open the ClickGUI", GLFW.GLFW_KEY_RIGHT_SHIFT),
                new SliderSetting("Scale", "GUI size", 1.0, 0.75, 1.5, 0.05),
                new BooleanSetting("Animations", "Smooth open/close + page transitions", true),
                new SliderSetting("Anim Speed", "Animation speed", 1.0, 0.5, 2.0, 0.1),
                new BooleanSetting("Auto Center", "Center window on open", true)));
        add(new Module("session", "Session", "Playtime tracker", Category.CLIENT, "clock", true,
                new ButtonSetting("Reset Playtime", "Clear the session timer", () -> {
                    aquamarine.aquamarine2.client.Aquamarine2Client.sessionTicks = 0;
                    NotificationManager.add("Session", "Playtime reset", NotificationManager.Type.INFO);
                })));

        for (Module m : MODULES) m.load();
    }

    public static List<Module> all() {
        register();
        return MODULES;
    }

    public static Module get(String id) {
        register();
        for (Module m : MODULES) {
            if (m.id.equals(id)) return m;
        }
        return null;
    }

    public static boolean enabled(String id) {
        Module m = get(id);
        return m != null && m.enabled;
    }

    public static List<Module> byCategory(Category c) {
        register();
        List<Module> out = new ArrayList<>();
        for (Module m : MODULES) {
            if (m.category == c) out.add(m);
        }
        return out;
    }

    public static void saveAll() {
        register();
        for (Module m : MODULES) {
            Config.moduleEnabled.put(m.id, m.enabled);
            for (var s : m.settings) {
                Config.moduleSettings.computeIfAbsent(m.id, k -> new java.util.HashMap<>()).put(s.name, s.serialize());
            }
        }
        Config.markDirty();
    }
}
