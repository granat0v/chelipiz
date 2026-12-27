package zombie.client.ui.theme;

import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;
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
import java.util.List;

/**
 * Selected theme, user themes and the color transition between themes. Every frame the blended
 * palette is published to {@link Theme}, which is the only place the interface reads colors from.
 */
public final class ThemeManager {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/themes");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final float TRANSITION = 0.55f;

    private static final List<ThemeData> CUSTOM = new ArrayList<>();
    private static ThemeData current = Presets.fallback();
    private static final int[] fromColors = new int[ThemeColor.values().length];
    private static final float[] fromParams = new float[ThemeParam.values().length];
    private static float progress = 1f;
    private static boolean loaded;

    private ThemeManager() {
    }

    public static ThemeData current() {
        return current;
    }

    public static List<ThemeData> custom() {
        return Collections.unmodifiableList(CUSTOM);
    }

    /** Switches to the theme; colors cross-fade from what is on screen now. */
    public static void select(ThemeData theme) {
        if (theme == current) {
            return;
        }
        snapshot();
        current = theme;
        progress = 0f;
        save();
    }

    private static void snapshot() {
        for (ThemeColor role : ThemeColor.values()) {
            fromColors[role.ordinal()] = shownColor(role);
        }
        for (ThemeParam param : ThemeParam.values()) {
            fromParams[param.ordinal()] = shownParam(param);
        }
    }

    private static int shownColor(ThemeColor role) {
        float t = Easing.inOutCubic(Easing.clamp01(progress));
        return t >= 1f ? current.color(role) : Colors.lerp(fromColors[role.ordinal()], current.color(role), t);
    }

    private static float shownParam(ThemeParam param) {
        float t = Easing.inOutCubic(Easing.clamp01(progress));
        float to = current.param(param);
        return t >= 1f ? to : fromParams[param.ordinal()] + (to - fromParams[param.ordinal()]) * t;
    }

    /** Advances the transition and publishes the visible palette. Called once per rendered frame. */
    public static void frame(float dt) {
        if (!loaded) {
            load();
        }
        if (progress < 1f) {
            progress = Math.min(1f, progress + dt / TRANSITION);
        }
        cover(dt);
        if (coverMix <= 0.001f) {
            Theme.publish(ThemeManager::shownColor, ThemeManager::shownParam, current.dark);
        } else {
            float k = Easing.inOutCubic(coverMix) * coverStrength;
            Theme.publish(role -> {
                int base = shownColor(role);
                if (role == ThemeColor.ACCENT) {
                    return Colors.lerp(base, coverA, k);
                }
                if (role == ThemeColor.ACCENT_2) {
                    return Colors.lerp(base, coverB, k);
                }
                return base;
            }, ThemeManager::shownParam, current.dark);
        }
    }

    // ------------------------------------------------------------------ accent from the cover art

    private static zombie.client.module.impl.InterfaceModule ui;
    private static int coverA;
    private static int coverB;
    private static float coverMix;
    private static float coverStrength = 1f;
    private static boolean coverSeeded;

    /**
     * While a track with a cover is playing, the accent pair follows the cover: its strongest hue and a second
     * one, at the brightness of the theme's own accent (so text on the accent stays readable). Both the switch
     * in and the change between covers are smooth.
     */
    private static void cover(float dt) {
        if (ui == null) {
            try {
                ui = zombie.client.module.ModuleManager.get(
                        zombie.client.module.impl.InterfaceModule.class);
            } catch (RuntimeException e) {
                return;
            }
        }
        boolean active = false;
        int[] palette = null;
        if (ui.coverAccent.enabled()) {
            zombie.client.media.MediaSession.want();
            zombie.client.media.MediaState st = zombie.client.media.MediaSession.state();
            palette = zombie.client.media.MediaArtwork.palette();
            active = st.present() && palette != null
                    && zombie.client.media.MediaArtwork.has(st.trackKey())
                    && (st.playing() || !ui.coverOnlyPlaying.enabled());
        }
        coverStrength = ui.coverStrength.getFloat() / 100f;
        if (active) {
            int ta = fitAccent(palette[0], current.color(ThemeColor.ACCENT));
            int tb = fitAccent(palette[1], current.color(ThemeColor.ACCENT_2));
            if (!coverSeeded || coverMix <= 0.001f) {
                coverA = ta;
                coverB = tb;
                coverSeeded = true;
            } else {
                float k = 1f - (float) Math.exp(-dt * 2.4f);
                coverA = Colors.lerp(coverA, ta, k);
                coverB = Colors.lerp(coverB, tb, k);
            }
        }
        float target = active ? 1f : 0f;
        float step = dt / 0.9f;
        coverMix = coverMix < target ? Math.min(target, coverMix + step) : Math.max(target, coverMix - step);
    }

    /** Hue and (clamped) saturation of the cover colour, brightness of the theme colour it replaces. */
    private static int fitAccent(int cover, int theme) {
        float[] c = java.awt.Color.RGBtoHSB((cover >> 16) & 0xFF, (cover >> 8) & 0xFF, cover & 0xFF, null);
        float[] t = java.awt.Color.RGBtoHSB((theme >> 16) & 0xFF, (theme >> 8) & 0xFF, theme & 0xFF, null);
        float sat = Math.max(0.42f, Math.min(0.82f, c[1]));
        float val = Math.max(0.72f, Math.min(1f, t[2]));
        return (theme & 0xFF000000) | (java.awt.Color.HSBtoRGB(c[0], sat, val) & 0xFFFFFF);
    }

    // ------------------------------------------------------------------ user themes

    /** Copies the theme into a new user theme with a free name and selects it. */
    public static ThemeData duplicate(ThemeData source) {
        return duplicate(source, freeName(source.name));
    }

    /** Copies the theme into a new user theme with the requested custom name; returns null if empty or taken. */
    public static ThemeData duplicate(ThemeData source, String customName) {
        String n = customName == null ? "" : customName.trim();
        if (n.isEmpty() || exists(n)) {
            return null;
        }
        ThemeData copy = source.copy(n);
        copy.builtin = false;
        CUSTOM.add(copy);
        select(copy);
        save();
        return copy;
    }

    public static void delete(ThemeData theme) {
        if (theme.builtin || !CUSTOM.remove(theme)) {
            return;
        }
        if (theme == current) {
            select(Presets.fallback());
        }
        save();
    }

    /** Renames a user theme; returns false when the name is taken or empty. */
    public static boolean rename(ThemeData theme, String name) {
        String n = name.trim();
        if (theme.builtin || n.isEmpty() || (!n.equals(theme.name) && exists(n))) {
            return false;
        }
        theme.name = n;
        save();
        return true;
    }

    /** Parses a theme exported with {@link #export}; returns null when the text is not a theme. */
    public static ThemeData importJson(String text) {
        try {
            JsonElement element = JsonParser.parseString(text.trim());
            if (!element.isJsonObject() || !element.getAsJsonObject().has("colors")) {
                return null;
            }
            ThemeData base = current.copy(current.name);
            ThemeData theme = ThemeData.fromJson(element.getAsJsonObject(), base);
            theme.name = freeName(theme.name);
            theme.builtin = false;
            CUSTOM.add(theme);
            select(theme);
            save();
            return theme;
        } catch (RuntimeException e) {
            return null;
        }
    }

    public static String export(ThemeData theme) {
        return GSON.toJson(theme.toJson());
    }

    private static boolean exists(String name) {
        if (Presets.byName(name) != null) {
            return true;
        }
        for (ThemeData theme : CUSTOM) {
            if (theme.name.equals(name)) {
                return true;
            }
        }
        return false;
    }

    private static String freeName(String base) {
        String root = base.replaceAll(" \\d+$", "");
        for (int i = 2; ; i++) {
            String candidate = root + " " + i;
            if (!exists(candidate)) {
                return candidate;
            }
        }
    }

    // ------------------------------------------------------------------ persistence

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("themes.json");
    }

    public static void load() {
        loaded = true;
        Path path = file();
        if (!Files.exists(path)) {
            return;
        }
        try {
            JsonObject root = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            CUSTOM.clear();
            if (root.has("custom")) {
                for (JsonElement element : root.getAsJsonArray("custom")) {
                    ThemeData theme = ThemeData.fromJson(element.getAsJsonObject(), Presets.fallback());
                    theme.builtin = false;
                    CUSTOM.add(theme);
                }
            }
            String selected = root.has("selected") ? root.get("selected").getAsString() : "";
            ThemeData found = Presets.byName(selected);
            for (ThemeData theme : CUSTOM) {
                if (theme.name.equals(selected)) {
                    found = theme;
                }
            }
            current = found != null ? found : Presets.fallback();
            progress = 1f;
        } catch (RuntimeException | IOException e) {
            LOG.warn("Could not read themes {}", path, e);
        }
    }

    public static void save() {
        JsonObject root = new JsonObject();
        root.addProperty("selected", current.name);
        JsonArray list = new JsonArray();
        for (ThemeData theme : CUSTOM) {
            list.add(theme.toJson());
        }
        root.add("custom", list);
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.warn("Could not save themes {}", path, e);
        }
    }

    /** Selects a theme by name, preset or custom. Returns false when there is none with that name. */
    public static boolean selectByName(String name) {
        ThemeData found = Presets.byName(name);
        for (ThemeData theme : CUSTOM) {
            if (theme.name.equals(name)) {
                found = theme;
            }
        }
        if (found == null) {
            return false;
        }
        select(found);
        return true;
    }

    /** Writes the theme to config/zombie/themes/<name>.json and returns the path. */
    public static Path exportFile(ThemeData theme) throws IOException {
        Path dir = file().getParent().resolve("themes");
        Files.createDirectories(dir);
        String safe = theme.name.replaceAll("[\\\\/:*?\"<>|]", "_");
        Path path = dir.resolve(safe + ".json");
        Files.writeString(path, export(theme), StandardCharsets.UTF_8);
        return path;
    }
}
