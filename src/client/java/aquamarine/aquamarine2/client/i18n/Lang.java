package aquamarine.aquamarine2.client.i18n;

import aquamarine.aquamarine2.client.fxutil.Resources;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Client translations.
 * <p>
 * Keys are the English strings themselves: module, setting and mode names stay English in the code and in the
 * config file (so configs survive a language switch), and are translated only when drawn. Missing keys fall back
 * to English, so an incomplete table never shows a raw key.
 * <p>
 * Tables live in {@code assets/aquamarine2/lang/<code>.json}.
 */
public final class Lang {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/Lang");

    public enum Language {
        EN("en", "English"),
        RU("ru", "Русский"),
        UA("ua", "Українська");

        public final String code;
        public final String nativeName;

        Language(String code, String nativeName) {
            this.code = code;
            this.nativeName = nativeName;
        }

        public static Language of(String code) {
            for (Language language : values()) {
                if (language.code.equalsIgnoreCase(code) || language.name().equalsIgnoreCase(code)) {
                    return language;
                }
            }
            return EN;
        }
    }

    private static Language current = Language.EN;
    private static Map<String, String> table = Map.of();
    /** Bumped on every switch so cached layouts (chip widths etc.) know they are stale. */
    private static int version;

    private Lang() {
    }

    public static Language current() {
        return current;
    }

    public static int version() {
        return version;
    }

    public static void set(Language language) {
        if (language == null) {
            language = Language.EN;
        }
        if (language == current && (language == Language.EN || !table.isEmpty())) {
            return;
        }
        current = language;
        table = language == Language.EN ? Map.of() : load(language.code);
        version++;
    }

    private static Map<String, String> load(String code) {
        Map<String, String> map = new HashMap<>();
        try {
            JsonElement root = JsonParser.parseString(Resources.readString("assets/aquamarine2/lang/" + code + ".json"));
            if (root.isJsonObject()) {
                JsonObject object = root.getAsJsonObject();
                for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                    if (entry.getValue().isJsonPrimitive()) {
                        map.put(entry.getKey(), entry.getValue().getAsString());
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.error("Could not load language table {}", code, e);
        }
        return map;
    }

    /** Translation of an English UI string (the string itself if there is none). */
    public static String t(String english) {
        if (english == null || english.isEmpty() || table.isEmpty()) {
            return english;
        }
        String value = table.get(english);
        return value == null ? english : value;
    }

    /** Translated {@link String#format} pattern, e.g. {@code f("%d results", n)}. */
    public static String f(String englishPattern, Object... args) {
        return String.format(Locale.ROOT, t(englishPattern), args);
    }

    /**
     * Plural-aware count label. Russian and Ukrainian have three forms; the table holds them as
     * {@code "one|few|many"} under the English key {@code "<one>|<many>"}.
     */
    public static String plural(int n, String englishOne, String englishMany) {
        String key = englishOne + "|" + englishMany;
        String forms = table.get(key);
        if (forms == null) {
            return n + " " + (n == 1 ? englishOne : englishMany);
        }
        String[] parts = forms.split("\\|");
        int mod10 = Math.abs(n) % 10;
        int mod100 = Math.abs(n) % 100;
        int index;
        if (mod10 == 1 && mod100 != 11) {
            index = 0;
        } else if (mod10 >= 2 && mod10 <= 4 && (mod100 < 12 || mod100 > 14)) {
            index = 1;
        } else {
            index = 2;
        }
        return n + " " + parts[Math.min(index, parts.length - 1)];
    }
}
