package aquamarine.aquamarine2.client.font;

import org.lwjgl.BufferUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads bundled Inter (primary) and JetBrains Mono (secondary) fonts and
 * lazily builds glyph atlases for the two size buckets used by the UI.
 */
public final class FontManagerAq {
    public enum Family { INTER, MONO }

    public enum Weight { REGULAR, MEDIUM, SEMIBOLD, BOLD }

    private static final Map<String, ByteBuffer> SOURCES = new HashMap<>();
    private static final Map<String, FontAq> CACHE = new HashMap<>();

    private static boolean initialized;

    private FontManagerAq() {
    }

    public static void init() {
        if (initialized) return;
        initialized = true;

        load("inter-regular", "Inter-Regular.ttf");
        load("inter-medium", "Inter-Medium.ttf");
        load("inter-semibold", "Inter-SemiBold.ttf");
        load("inter-bold", "Inter-Bold.ttf");
        load("inter-cyr-regular", "Inter-Cyrillic-Regular.ttf");
        load("inter-cyr-semibold", "Inter-Cyrillic-SemiBold.ttf");

        load("mono-regular", "JetBrainsMono-Regular.ttf");
        load("mono-medium", "JetBrainsMono-Medium.ttf");
        load("mono-bold", "JetBrainsMono-Bold.ttf");
    }

    private static void load(String key, String file) {
        try (InputStream in = FontManagerAq.class.getResourceAsStream("/assets/aquamarine2/fonts/" + file)) {
            if (in == null) throw new IOException("Missing font resource: " + file);
            byte[] bytes = in.readAllBytes();
            ByteBuffer buffer = BufferUtils.createByteBuffer(bytes.length);
            buffer.put(bytes).flip();
            SOURCES.put(key, buffer);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load font " + file, e);
        }
    }

    /** Returns a glyph atlas for the given family/weight, picking the closest size bucket. */
    public static FontAq get(Family family, Weight weight, int size) {
        init();
        int bucket = size <= 16 ? 16 : 32;
        String key = family.name() + "-" + weight.name() + "-" + bucket;
        FontAq cached = CACHE.get(key);
        if (cached != null) return cached;

        FontAq font = new FontAq(sourceFor(family, weight), bucket, bucket);
        CACHE.put(key, font);
        return font;
    }

    /** Fallback atlas carrying Cyrillic glyphs for Inter subsets. */
    public static FontAq fallback(Family family, Weight weight, int size) {
        if (family == Family.MONO) return null; // JetBrains Mono ships full Cyrillic coverage
        init();
        int bucket = size <= 16 ? 16 : 32;
        String key = "fallback-" + weight.name() + "-" + bucket;
        FontAq cached = CACHE.get(key);
        if (cached != null) return cached;

        String sourceKey = switch (weight) {
            case SEMIBOLD, BOLD -> "inter-cyr-semibold";
            default -> "inter-cyr-regular";
        };
        FontAq font = new FontAq(SOURCES.get(sourceKey), bucket, bucket);
        CACHE.put(key, font);
        return font;
    }

    private static ByteBuffer sourceFor(Family family, Weight weight) {
        if (family == Family.MONO) {
            return switch (weight) {
                case REGULAR -> SOURCES.get("mono-regular");
                case MEDIUM -> SOURCES.get("mono-medium");
                default -> SOURCES.get("mono-bold");
            };
        }
        return switch (weight) {
            case REGULAR -> SOURCES.get("inter-regular");
            case MEDIUM -> SOURCES.get("inter-medium");
            case SEMIBOLD -> SOURCES.get("inter-semibold");
            case BOLD -> SOURCES.get("inter-bold");
        };
    }
}
