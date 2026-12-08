package aquamarine.aquamarine2.client.social;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Friends by player name (case-insensitive, the spelling of the first add is kept for display), saved in
 * {@code config/aquamarine2/friends.json}. Combat modules skip them, the visuals colour them.
 */
public final class FriendList {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/friends");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Map<String, String> NAMES = new LinkedHashMap<>();
    private static boolean loaded;

    private FriendList() {
    }

    private static String key(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }

    public static boolean is(String name) {
        load();
        return name != null && NAMES.containsKey(key(name));
    }

    public static boolean is(Entity entity) {
        return entity instanceof PlayerEntity p && is(p.getName().getString());
    }

    /** Adds; returns false when already a friend or the name is not valid. */
    public static boolean add(String name) {
        load();
        String n = name.trim();
        if (!valid(n) || NAMES.containsKey(key(n))) {
            return false;
        }
        NAMES.put(key(n), n);
        save();
        return true;
    }

    public static boolean remove(String name) {
        load();
        boolean removed = NAMES.remove(key(name)) != null;
        if (removed) {
            save();
        }
        return removed;
    }

    /** Adds or removes; returns the new state. */
    public static boolean toggle(String name) {
        if (is(name)) {
            remove(name);
            return false;
        }
        add(name);
        return true;
    }

    public static int clear() {
        load();
        int n = NAMES.size();
        NAMES.clear();
        save();
        return n;
    }

    public static List<String> all() {
        load();
        return Collections.unmodifiableList(new ArrayList<>(NAMES.values()));
    }

    public static int size() {
        load();
        return NAMES.size();
    }

    /** Minecraft names: 1..16 of letters, digits and underscores (some servers allow a bit more: up to 20). */
    public static boolean valid(String name) {
        if (name.isEmpty() || name.length() > 20) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!(Character.isLetterOrDigit(c) || c == '_' || c == '.' || c == '-')) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ file

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("friends.json");
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        Path path = file();
        if (!Files.exists(path)) {
            return;
        }
        try {
            JsonElement root = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8));
            JsonArray array = root.isJsonArray() ? root.getAsJsonArray()
                    : root.getAsJsonObject().getAsJsonArray("friends");
            for (JsonElement e : array) {
                String n = e.getAsString().trim();
                if (valid(n)) {
                    NAMES.putIfAbsent(key(n), n);
                }
            }
        } catch (RuntimeException | IOException e) {
            LOG.warn("Could not read {}", path, e);
        }
    }

    private static void save() {
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            JsonArray array = new JsonArray();
            for (String n : NAMES.values()) {
                array.add(n);
            }
            Files.writeString(path, GSON.toJson(array), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.warn("Could not save {}", path, e);
        }
    }
}
