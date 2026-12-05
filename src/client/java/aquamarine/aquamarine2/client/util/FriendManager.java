package aquamarine.aquamarine2.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

public final class FriendManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Set<String> FRIENDS = new LinkedHashSet<>();

    private FriendManager() {
    }

    public static Path getFile() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("friends.json");
    }

    public static void load() {
        Path file = getFile();
        if (!Files.exists(file)) {
            return;
        }
        try {
            String json = Files.readString(file, StandardCharsets.UTF_8);
            Type type = new TypeToken<Set<String>>() {}.getType();
            Set<String> loaded = GSON.fromJson(json, type);
            FRIENDS.clear();
            if (loaded != null) {
                for (String s : loaded) {
                    if (s != null && !s.isBlank()) {
                        FRIENDS.add(s.trim().toLowerCase(Locale.ROOT));
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    public static void save() {
        try {
            Path file = getFile();
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(FRIENDS), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public static boolean isFriend(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        return FRIENDS.contains(name.trim().toLowerCase(Locale.ROOT));
    }

    public static boolean toggleFriend(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        String key = name.trim().toLowerCase(Locale.ROOT);
        boolean added;
        if (FRIENDS.contains(key)) {
            FRIENDS.remove(key);
            added = false;
        } else {
            FRIENDS.add(key);
            added = true;
        }
        save();
        return added;
    }

    public static void add(String name) {
        if (name == null || name.isBlank()) return;
        FRIENDS.add(name.trim().toLowerCase(Locale.ROOT));
        save();
    }

    public static void remove(String name) {
        if (name == null || name.isBlank()) return;
        FRIENDS.remove(name.trim().toLowerCase(Locale.ROOT));
        save();
    }

    public static Set<String> getFriends() {
        return Collections.unmodifiableSet(FRIENDS);
    }
}
