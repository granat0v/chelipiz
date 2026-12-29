package zombie.client.config;

import zombie.client.module.ModuleManager;
import zombie.client.ui.theme.ThemeData;
import zombie.client.ui.theme.ThemeManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Named snapshots of the whole client: modules with binds and settings, the HUD layout and the
 * theme. Stored as JSON in {@code .minecraft/Zombie/configs/<name>.ac}; a custom theme travels
 * inside the file, so a config can be shared as a single file.
 */
public final class ConfigManager {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/configs");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final String EXTENSION = ".ac";
    private static final int VERSION = 1;

    private static List<Entry> cache = List.of();
    private static long scannedAt;
    private static String active = "";

    /** One config file. */
    public record Entry(String name, Path path, long modified) {
    }

    private ConfigManager() {
    }

    public static Path directory() {
        return FabricLoader.getInstance().getGameDir().resolve("Zombie").resolve("configs");
    }

    /** Name of the config loaded or saved last in this session, or an empty string. */
    public static String active() {
        return active;
    }

    /** Drops the active name (after a factory reset the saved snapshot no longer matches). */
    public static void forgetActive() {
        active = "";
    }

    /** Files in the folder, newest first. Rescanned at most twice a second, also picks up files dropped in by hand. */
    public static List<Entry> list() {
        long now = System.currentTimeMillis();
        if (now - scannedAt > 500L) {
            scannedAt = now;
            cache = scan();
        }
        return cache;
    }

    private static List<Entry> scan() {
        Path dir = directory();
        List<Entry> entries = new ArrayList<>();
        if (!Files.isDirectory(dir)) {
            return entries;
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*" + EXTENSION)) {
            for (Path path : stream) {
                String file = path.getFileName().toString();
                FileTime time = Files.getLastModifiedTime(path);
                entries.add(new Entry(file.substring(0, file.length() - EXTENSION.length()), path, time.toMillis()));
            }
        } catch (IOException e) {
            LOG.warn("Could not list configs in {}", dir, e);
        }
        entries.sort(Comparator.comparingLong(Entry::modified).reversed());
        return entries;
    }

    private static void invalidate() {
        scannedAt = 0L;
    }

    /** Replaces characters that file systems reject and trims the name. */
    public static String clean(String name) {
        String n = name.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "").trim();
        if (n.length() > 32) {
            n = n.substring(0, 32).trim();
        }
        return n;
    }

    public static boolean exists(String name) {
        String n = clean(name);
        for (Entry entry : list()) {
            if (entry.name.equalsIgnoreCase(n)) {
                return true;
            }
        }
        return false;
    }

    /** A free name like "Конфиг 3" ("config 3" where the file system cannot store Cyrillic names). */
    public static String suggestName() {
        String base = representable("Конфиг") ? "Конфиг " : "config ";
        for (int i = 1; ; i++) {
            String name = base + i;
            if (!exists(name)) {
                return name;
            }
        }
    }

    /** Whether the name can become a file name on this system (the JVM path encoding may be ASCII only). */
    public static boolean representable(String name) {
        return file(name) != null;
    }

    private static Path file(String name) {
        try {
            return directory().resolve(clean(name) + EXTENSION);
        } catch (RuntimeException e) {
            return null;
        }
    }

    /** Writes the current state under the name, overwriting a file with the same name. */
    public static boolean save(String name) {
        String n = clean(name);
        Path target = file(n);
        if (n.isEmpty() || target == null) {
            return false;
        }
        JsonObject root = new JsonObject();
        root.addProperty("format", "zombie-config");
        root.addProperty("version", VERSION);
        root.add("modules", ModuleManager.toJson());
        ThemeData theme = ThemeManager.current();
        root.addProperty("theme", theme.name);
        if (!theme.builtin) {
            root.add("themeData", theme.toJson());
        }
        try {
            Files.createDirectories(directory());
            Files.writeString(target, GSON.toJson(root), StandardCharsets.UTF_8);
            active = n;
            invalidate();
            return true;
        } catch (IOException e) {
            LOG.warn("Could not save config {}", n, e);
            return false;
        }
    }

    /** Applies a config and stores the result as the current state. */
    public static boolean load(String name) {
        Path path = file(name);
        if (path == null) {
            return false;
        }
        try {
            JsonObject root = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            if (root.has("modules")) {
                ModuleManager.apply(root.getAsJsonObject("modules"));
                ModuleManager.save();
            }
            if (root.has("theme")) {
                String theme = root.get("theme").getAsString();
                if (!ThemeManager.selectByName(theme) && root.has("themeData")) {
                    ThemeManager.importJson(GSON.toJson(root.get("themeData")));
                }
            }
            active = clean(name);
            return true;
        } catch (RuntimeException | IOException e) {
            LOG.warn("Could not load config {}", path, e);
            return false;
        }
    }

    public static boolean rename(String from, String to) {
        String a = clean(from);
        String b = clean(to);
        if (b.isEmpty() || a.equals(b)) {
            return a.equals(b);
        }
        if (!a.equalsIgnoreCase(b) && exists(b)) {
            return false;
        }
        Path source = file(a);
        Path target = file(b);
        if (source == null || target == null) {
            return false;
        }
        try {
            Files.move(source, target);
            if (active.equals(a)) {
                active = b;
            }
            invalidate();
            return true;
        } catch (IOException e) {
            LOG.warn("Could not rename config {} to {}", a, b, e);
            return false;
        }
    }

    public static void delete(String name) {
        String n = clean(name);
        Path path = file(n);
        if (path == null) {
            return;
        }
        try {
            Files.deleteIfExists(path);
            if (active.equals(n)) {
                active = "";
            }
        } catch (IOException e) {
            LOG.warn("Could not delete config {}", n, e);
        }
        invalidate();
    }

    /** Opens the configs folder in the system file manager, creating it first. */
    public static void openFolder() {
        Path dir = directory();
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            LOG.warn("Could not create {}", dir, e);
        }
        Util.getOperatingSystem().open(dir);
    }

    /** Why a name is refused, for the status line, or null when the name can be used. */
    public static String refusal(String name) {
        String n = clean(name);
        if (n.isEmpty()) {
            return "Имя не может быть пустым";
        }
        return representable(n) ? null : "Система не принимает такое имя файла, используйте латиницу";
    }

    /** Why a name could not be written, for the status line when the save itself failed. */
    public static String writeRefusal(String name) {
        String reason = refusal(name);
        return reason != null ? reason : "Не удалось записать " + clean(name);
    }

    /** "сегодня, 17:05", "вчера, 09:12" or "4 дек, 11:30". */
    public static String describeTime(long millis) {
        java.time.LocalDateTime t = java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(millis),
                java.time.ZoneId.systemDefault());
        java.time.LocalDate today = java.time.LocalDate.now();
        String clock = String.format(Locale.ROOT, "%02d:%02d", t.getHour(), t.getMinute());
        if (t.toLocalDate().equals(today)) {
            return "сегодня, " + clock;
        }
        if (t.toLocalDate().equals(today.minusDays(1))) {
            return "вчера, " + clock;
        }
        String[] months = {"янв", "фев", "мар", "апр", "мая", "июн", "июл", "авг", "сен", "окт", "ноя", "дек"};
        return t.getDayOfMonth() + " " + months[t.getMonthValue() - 1] + ", " + clock;
    }
}
