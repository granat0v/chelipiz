package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.Modules;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class ModuleManager {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/modules");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<Module> MODULES = new ArrayList<>();

    private ModuleManager() {
    }

    public static void init() {
        if (MODULES.isEmpty()) {
            MODULES.addAll(Modules.create());
            load();
        }
    }

    public static List<Module> all() {
        return Collections.unmodifiableList(MODULES);
    }

    public static List<Module> byCategory(Category category) {
        List<Module> list = new ArrayList<>();
        for (Module module : MODULES) {
            if (module.category() == category) {
                list.add(module);
            }
        }
        return list;
    }

    public static <T extends Module> T get(Class<T> type) {
        for (Module module : MODULES) {
            if (type.isInstance(module)) {
                return type.cast(module);
            }
        }
        throw new IllegalArgumentException("Unknown module " + type.getSimpleName());
    }

    public static void tick() {
        for (Module module : MODULES) {
            if (module.isEnabled()) {
                module.onTick();
            }
        }
    }

    /** Called for key releases while no screen is open (the Zoom key). */
    public static void onKeyRelease(int key) {
        for (Module module : MODULES) {
            if (module.isEnabled()) {
                module.onKeyReleased(key);
            }
        }
    }

    /** Called for key presses while no screen is open. */
    public static void onKey(int key) {
        aquamarine.aquamarine2.client.module.impl.Sounds.userInput();
        for (Module module : MODULES) {
            if (module.isEnabled()) {
                module.onKeyPressed(key);
            }
        }
        for (Module module : MODULES) {
            if (module.bind().key() != key) {
                continue;
            }
            if (module instanceof ClickGuiModule gui) {
                gui.open();
            } else {
                module.toggle();
            }
        }
    }

    // ------------------------------------------------------------------ persistence

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("modules.json");
    }

    private static void load() {
        Path path = file();
        if (!Files.exists(path)) {
            return;
        }
        try {
            apply(JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject());
        } catch (RuntimeException | IOException e) {
            LOG.warn("Could not read module config {}", path, e);
        }
    }

    /** Applies a saved state: binds, settings and on/off of every module present in it. */
    public static void apply(JsonObject root) {
        // renamed modules keep their saved binds and settings
        if (root.has("KillAura") && !root.has("AttackAura")) {
            root.add("AttackAura", root.get("KillAura"));
        }
        {
            for (Module module : MODULES) {
                if (!root.has(module.name())) {
                    continue;
                }
                JsonObject o = root.getAsJsonObject(module.name());
                if (o.has("bind")) {
                    module.bind().set(o.get("bind").getAsInt());
                }
                if (o.has("settings")) {
                    JsonObject settings = o.getAsJsonObject("settings");
                    if (module.name().equals("BetterMinecraft")) {
                        // Earlier releases reused each toggle's label for its numeric amount, so JSON overwrote the
                        // boolean with the slider. Preserve the saved amount under its now-unique key.
                        migrateNumericSetting(settings, "Saturation", "Saturation amount");
                        migrateNumericSetting(settings, "Contrast", "Contrast amount");
                        migrateNumericSetting(settings, "Sharpen", "Sharpen amount");
                    }
                    for (Setting<?> setting : module.settings()) {
                        if (settings.has(setting.name())) {
                            read(setting, settings.get(setting.name()));
                        }
                    }
                }
                if (o.has("enabled") && !(module instanceof ClickGuiModule)) {
                    module.setEnabled(o.get("enabled").getAsBoolean());
                }
            }
        }
    }

    private static void migrateNumericSetting(JsonObject settings, String oldName, String newName) {
        JsonElement old = settings.get(oldName);
        if (old != null && old.isJsonPrimitive() && old.getAsJsonPrimitive().isNumber()) {
            if (!settings.has(newName)) {
                settings.add(newName, old);
            }
            // The collided old key is numeric, so it cannot be a valid toggle value. Removing it avoids a
            // spurious invalid-value warning when the BoolSetting is read below.
            settings.remove(oldName);
        }
    }

    /** Reads one saved setting value; bad or unknown values are ignored. */
    public static void read(Setting<?> setting, JsonElement value) {
        try {
            if (setting instanceof BoolSetting s) {
                s.set(value.getAsBoolean());
            } else if (setting instanceof NumberSetting s) {
                s.set(value.getAsDouble());
            } else if (setting instanceof ModeSetting s) {
                String mode = value.getAsString();
                if (s.modes().contains(mode)) {
                    s.set(mode);
                }
            } else if (setting instanceof MultiSetting s) {
                Set<String> set = new LinkedHashSet<>();
                for (JsonElement e : value.getAsJsonArray()) {
                    if (s.options().contains(e.getAsString())) {
                        set.add(e.getAsString());
                    }
                }
                s.set(set);
            } else if (setting instanceof ColorSetting s) {
                s.set((int) Long.parseLong(value.getAsString(), 16));
            } else if (setting instanceof aquamarine.aquamarine2.client.module.setting.StringSetting s) {
                s.set(value.getAsString());
            }
        } catch (RuntimeException e) {
            LOG.warn("Ignoring bad value for {}", setting.name());
        }
    }

    public static void save() {
        if (MODULES.isEmpty()) {
            return;
        }
        JsonObject root = toJson();
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.warn("Could not save module config {}", path, e);
        }
    }

    /** The full state of all modules. */
    public static JsonObject toJson() {
        JsonObject root = new JsonObject();
        for (Module module : MODULES) {
            JsonObject o = new JsonObject();
            o.addProperty("enabled", module.isEnabled() && !module.isMomentary());
            o.addProperty("bind", module.bind().key());
            JsonObject settings = new JsonObject();
            for (Setting<?> setting : module.settings()) {
                write(settings, setting);
            }
            o.add("settings", settings);
            root.add(module.name(), o);
        }
        return root;
    }

    /** Writes one setting value under its name. */
    public static void write(JsonObject settings, Setting<?> setting) {
        if (setting instanceof BoolSetting s) {
            settings.addProperty(s.name(), s.enabled());
        } else if (setting instanceof NumberSetting s) {
            settings.addProperty(s.name(), s.get());
        } else if (setting instanceof ModeSetting s) {
            settings.addProperty(s.name(), s.get());
        } else if (setting instanceof MultiSetting s) {
            JsonArray array = new JsonArray();
            s.get().forEach(array::add);
            settings.add(s.name(), array);
        } else if (setting instanceof ColorSetting s) {
            settings.addProperty(s.name(), String.format("%08X", s.argb()));
        } else if (setting instanceof aquamarine.aquamarine2.client.module.setting.StringSetting s) {
            settings.addProperty(s.name(), s.get());
        }
    }
}
