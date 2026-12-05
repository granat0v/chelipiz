package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.Setting;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Persists module states, HUD free positions, active theme, custom user themes, and shader settings
 * to {@code <run>/config/aquamarine2.json}.
 */
public final class ConfigManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private Path path;
    private long lastSave = 0L;
    private boolean dirty = false;

    private Path resolvePath() {
        if (path == null) {
            File dir = new File(MinecraftClient.getInstance().runDirectory, "config");
            //noinspection ResultOfMethodCallIgnored
            dir.mkdirs();
            path = dir.toPath().resolve("aquamarine2.json");
        }
        return path;
    }

    public void markDirty() {
        dirty = true;
    }

    public void tickSave() {
        if (dirty && System.currentTimeMillis() - lastSave > 3500L) {
            save();
        }
    }

    public void load() {
        try {
            Path p = resolvePath();
            if (!Files.exists(p)) return;
            JsonObject root = GSON.fromJson(Files.readString(p), JsonObject.class);
            if (root == null) return;

            ThemeManager tm = Aquamarine.get().themes();

            if (root.has("customThemes") && root.get("customThemes").isJsonArray()) {
                JsonArray arr = root.getAsJsonArray("customThemes");
                for (JsonElement el : arr) {
                    if (!el.isJsonObject()) continue;
                    JsonObject o = el.getAsJsonObject();
                    Theme custom = new Theme(
                            o.get("id").getAsString(),
                            o.get("name").getAsString(),
                            "Custom",
                            o.get("bg").getAsInt(),
                            o.get("bg2").getAsInt(),
                            o.get("surface").getAsInt(),
                            o.get("border").getAsInt(),
                            o.get("text").getAsInt(),
                            o.get("text2").getAsInt(),
                            o.get("accent").getAsInt(),
                            o.get("accent2").getAsInt(),
                            o.get("waveA").getAsInt(),
                            o.get("waveB").getAsInt(),
                            o.get("dark").getAsBoolean(),
                            true
                    );
                    tm.addLoadedCustomTheme(custom);
                }
            }

            if (root.has("theme") && root.get("theme").isJsonObject()) {
                JsonObject t = root.getAsJsonObject("theme");
                if (t.has("id")) tm.setById(t.get("id").getAsString());
                if (t.has("settings") && t.get("settings").isJsonObject()) {
                    ThemeSettings loaded = GSON.fromJson(t.get("settings"), ThemeSettings.class);
                    if (loaded != null) copyFields(loaded, tm.settings());
                }
            }

            if (root.has("modules") && root.get("modules").isJsonObject()) {
                JsonObject mods = root.getAsJsonObject("modules");
                for (var entry : mods.entrySet()) {
                    Module m = Aquamarine.get().modules().get(entry.getKey());
                    if (m == null || !entry.getValue().isJsonObject()) continue;
                    JsonObject mo = entry.getValue().getAsJsonObject();
                    if (mo.has("enabled") && !(m instanceof aquamarine.aquamarine2.client.module.ClickGuiModule)) {
                        m.setEnabled(mo.get("enabled").getAsBoolean());
                    }
                    if (m instanceof HudElement he) {
                        if (mo.has("freeX")) he.freeX = mo.get("freeX").getAsFloat();
                        if (mo.has("freeY")) he.freeY = mo.get("freeY").getAsFloat();
                    }
                    if (mo.has("settings") && mo.get("settings").isJsonObject()) {
                        JsonObject ss = mo.getAsJsonObject("settings");
                        for (Setting s : m.getSettings()) {
                            JsonElement se = ss.get(s.name);
                            if (se != null) s.read(se);
                        }
                    }
                }
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    public void save() {
        try {
            Path p = resolvePath();
            JsonObject root = new JsonObject();
            ThemeManager tm = Aquamarine.get().themes();

            JsonArray customArr = new JsonArray();
            for (Theme c : tm.customThemes()) {
                JsonObject o = new JsonObject();
                o.addProperty("id", c.id);
                o.addProperty("name", c.name);
                o.addProperty("bg", c.bg);
                o.addProperty("bg2", c.bg2);
                o.addProperty("surface", c.surface);
                o.addProperty("border", c.border);
                o.addProperty("text", c.text);
                o.addProperty("text2", c.text2);
                o.addProperty("accent", c.accent);
                o.addProperty("accent2", c.accent2);
                o.addProperty("waveA", c.waveA);
                o.addProperty("waveB", c.waveB);
                o.addProperty("dark", c.dark);
                customArr.add(o);
            }
            root.add("customThemes", customArr);

            JsonObject t = new JsonObject();
            t.addProperty("id", tm.current().id);
            t.add("settings", GSON.toJsonTree(tm.settings()));
            root.add("theme", t);

            JsonObject mods = new JsonObject();
            for (Module m : Aquamarine.get().modules().all()) {
                JsonObject mo = new JsonObject();
                mo.addProperty("enabled", m.enabled);
                if (m instanceof HudElement he) {
                    mo.addProperty("freeX", he.freeX);
                    mo.addProperty("freeY", he.freeY);
                }
                JsonObject ss = new JsonObject();
                for (Setting s : m.getSettings()) {
                    ss.add(s.name, s.write());
                }
                mo.add("settings", ss);
                mods.add(m.name, mo);
            }
            root.add("modules", mods);

            Files.writeString(p, GSON.toJson(root));
            lastSave = System.currentTimeMillis();
            dirty = false;
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    private static void copyFields(ThemeSettings from, ThemeSettings to) {
        for (Field f : ThemeSettings.class.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers())) continue;
            try {
                f.set(to, f.get(from));
            } catch (IllegalAccessException ignored) {}
        }
    }
}
