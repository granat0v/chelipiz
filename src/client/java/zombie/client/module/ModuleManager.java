package zombie.client.module;

import zombie.client.module.impl.Modules;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.ElementGroupSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;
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
    private static final Logger LOG = LoggerFactory.getLogger("zombie/modules");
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
        zombie.client.module.impl.Sounds.userInput();
        for (Module module : MODULES) {
            if (module.isEnabled()) {
                module.onKeyPressed(key);
            }
        }
        for (Module module : MODULES) {
            if (module.bind().key() != key) {
                continue;
            }
            module.toggle();
        }
    }

    // ------------------------------------------------------------------ persistence

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("modules.json");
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
                    for (Setting<?> setting : module.settings()) {
                        readSettingTree(setting, settings);
                    }
                }
                if (o.has("enabled")) {
                    module.setEnabled(o.get("enabled").getAsBoolean());
                }
            }
        }
    }

    /** Reads a setting (and, for a group, its toggle switch and children) by name. */
    private static void readSettingTree(Setting<?> setting, JsonObject settings) {
        if (setting instanceof ElementGroupSetting group) {
            readSettingTree(group.getToggleSetting(), settings);
            for (Setting<?> child : group.getSubSettings()) {
                readSettingTree(child, settings);
            }
            return;
        }
        if (settings.has(setting.name())) {
            read(setting, settings.get(setting.name()));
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
            } else if (setting instanceof BindSetting s) {
                int code = value.getAsInt();
                if (BindSetting.isValidCode(code)) {
                    s.set(code);
                }
            } else if (setting instanceof zombie.client.module.setting.StringSetting s) {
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

    /**
     * Factory reset: every setting and bind returns to its default, every module to its
     * factory on/off state, and the result is saved as the live config.
     */
    public static void resetAll() {
        for (Module module : MODULES) {
            for (Setting<?> setting : module.settings()) {
                setting.reset();
            }
            module.bind().reset();
            if (!module.isMomentary()) {
                module.setEnabled(module.isEnabledByDefault());
            }
        }
        save();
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

    /** Writes one setting value under its name (groups write their toggle and children flat). */
    public static void write(JsonObject settings, Setting<?> setting) {
        if (setting instanceof ElementGroupSetting group) {
            write(settings, group.getToggleSetting());
            for (Setting<?> child : group.getSubSettings()) {
                write(settings, child);
            }
        } else if (setting instanceof BoolSetting s) {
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
        } else if (setting instanceof BindSetting s) {
            settings.addProperty(s.name(), s.key());
        } else if (setting instanceof zombie.client.module.setting.StringSetting s) {
            settings.addProperty(s.name(), s.get());
        }
    }
}
