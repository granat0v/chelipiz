package aquamarine.aquamarine2.client.config;

import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** JSON config: global settings + per-module setting values (as strings). */
public final class Config {
    private Config() {
    }

    public static String theme = "Aqua";
    public static List<Theme> customThemes;
    public static boolean hudEnabled = true;
    public static int clickGuiKey = org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT;
    public static double guiX = -1;
    public static double guiY = -1;
    public static double guiW = 660;
    public static double guiH = 440;

    /** moduleId -> settingName -> serialized value */
    public static Map<String, Map<String, String>> moduleSettings = new HashMap<>();
    public static Map<String, Boolean> moduleEnabled = new HashMap<>();

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static boolean dirty;
    private static long lastSave;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2/config.json");
    }

    public static void markDirty() {
        dirty = true;
    }

    public static void load() {
        try {
            Path f = file();
            if (!Files.exists(f)) {
                saveNow();
                return;
            }
            String json = Files.readString(f);
            Data data = GSON.fromJson(json, Data.class);
            if (data == null) return;
            theme = data.theme != null ? data.theme : "Aqua";
            customThemes = data.customThemes;
            hudEnabled = data.hudEnabled;
            clickGuiKey = data.clickGuiKey;
            guiX = data.guiX;
            guiY = data.guiY;
            guiW = data.guiW;
            guiH = data.guiH;
            if (data.moduleSettings != null) moduleSettings = data.moduleSettings;
            if (data.moduleEnabled != null) moduleEnabled = data.moduleEnabled;
        } catch (Exception e) {
            System.err.println("[Aquamarine] config load failed: " + e);
        }
        ThemeManager.loadCustoms(customThemes);
        ThemeManager.apply(theme);
    }

    /** Called every client tick; saves at most every 600ms when dirty. */
    public static void tick() {
        if (dirty && System.currentTimeMillis() - lastSave > 600) saveNow();
    }

    public static void saveNow() {
        try {
            Data data = new Data();
            data.theme = ThemeManager.current().name;
            data.customThemes = ThemeManager.customs();
            data.hudEnabled = hudEnabled;
            data.clickGuiKey = clickGuiKey;
            data.guiX = guiX;
            data.guiY = guiY;
            data.guiW = guiW;
            data.guiH = guiH;
            data.moduleSettings = moduleSettings;
            data.moduleEnabled = moduleEnabled;
            Path f = file();
            Files.createDirectories(f.getParent());
            Files.writeString(f, GSON.toJson(data));
            dirty = false;
            lastSave = System.currentTimeMillis();
        } catch (IOException e) {
            System.err.println("[Aquamarine] config save failed: " + e);
        }
    }

    public static void reset() {
        moduleSettings.clear();
        moduleEnabled.clear();
        customThemes = null;
        ThemeManager.loadCustoms(null);
        ThemeManager.apply("Aqua");
        hudEnabled = true;
        clickGuiKey = org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT;
        markDirty();
        saveNow();
    }

    private static final class Data {
        String theme;
        List<Theme> customThemes;
        boolean hudEnabled = true;
        int clickGuiKey = org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT;
        double guiX = -1;
        double guiY = -1;
        double guiW = 660;
        double guiH = 440;
        Map<String, Map<String, String>> moduleSettings = new HashMap<>();
        Map<String, Boolean> moduleEnabled = new HashMap<>();
    }
}
