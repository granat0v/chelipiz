package aquamarine.aquamarine2.client.config;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.settings.Setting;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** JSON persistence for modules, themes, style knobs and GUI geometry. */
public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
        .getConfigDir().resolve("aquamarine2.json");

    public static int guiX = Integer.MIN_VALUE;
    public static int guiY = Integer.MIN_VALUE;
    public static int guiW = 580;
    public static int guiH = 420;

    private Config() {
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            JsonObject root = GSON.fromJson(Files.readString(FILE), JsonObject.class);
            if (root == null) return;

            if (root.has("theme")) ThemeManager.select(root.get("theme").getAsInt());

            if (root.has("accentOverride")) {
                JsonObject o = root.getAsJsonObject("accentOverride");
                ThemeManager.setAccentOverride(
                    o.has("enabled") && o.get("enabled").getAsBoolean(),
                    o.has("color") ? o.get("color").getAsInt() : 0xFF22E6D2);
            }

            if (root.has("themeSettings")) {
                JsonObject s = root.getAsJsonObject("themeSettings");
                for (var setting : ThemeManager.SETTINGS) {
                    JsonElement e = s.get(setting.getName());
                    if (e != null) setting.fromJson(e);
                }
            }

            if (root.has("modules")) {
                JsonObject mods = root.getAsJsonObject("modules");
                for (Module module : ModuleManager.all()) {
                    JsonObject m = mods.getAsJsonObject(module.getId());
                    if (m == null) continue;
                    if (m.has("enabled")) module.setEnabled(m.get("enabled").getAsBoolean());
                    if (m.has("settings")) {
                        JsonObject values = m.getAsJsonObject("settings");
                        for (Setting<?> setting : module.getSettings()) {
                            JsonElement e = values.get(setting.getName());
                            if (e != null) setting.fromJson(e);
                        }
                    }
                }
            }

            if (root.has("gui")) {
                JsonObject g = root.getAsJsonObject("gui");
                if (g.has("x")) guiX = g.get("x").getAsInt();
                if (g.has("y")) guiY = g.get("y").getAsInt();
                if (g.has("w")) guiW = Math.max(420, g.get("w").getAsInt());
                if (g.has("h")) guiH = Math.max(300, g.get("h").getAsInt());
            }
        } catch (Exception e) {
            System.err.println("[Aquamarine] Failed to load config: " + e.getMessage());
        }
    }

    public static void save() {
        try {
            JsonObject root = new JsonObject();

            root.addProperty("theme", ThemeManager.selectedIndex());
            JsonObject override = new JsonObject();
            override.addProperty("enabled", ThemeManager.isAccentOverride());
            override.addProperty("color", ThemeManager.getAccentOverride());
            root.add("accentOverride", override);

            JsonObject settings = new JsonObject();
            for (var setting : ThemeManager.SETTINGS) {
                settings.add(setting.getName(), GSON.toJsonTree(setting.toJson()));
            }
            root.add("themeSettings", settings);

            JsonObject mods = new JsonObject();
            for (Module module : ModuleManager.all()) {
                JsonObject m = new JsonObject();
                m.addProperty("enabled", module.isEnabled());
                JsonObject values = new JsonObject();
                for (Setting<?> setting : module.getSettings()) {
                    values.add(setting.getName(), GSON.toJsonTree(setting.toJson()));
                }
                m.add("settings", values);
                mods.add(module.getId(), m);
            }
            root.add("modules", mods);

            JsonObject gui = new JsonObject();
            gui.addProperty("x", guiX);
            gui.addProperty("y", guiY);
            gui.addProperty("w", guiW);
            gui.addProperty("h", guiH);
            root.add("gui", gui);

            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(root));
        } catch (IOException e) {
            System.err.println("[Aquamarine] Failed to save config: " + e.getMessage());
        }
    }
}
