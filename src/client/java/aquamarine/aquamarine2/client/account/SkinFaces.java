package aquamarine.aquamarine2.client.account;

import aquamarine.aquamarine2.client.render.Canvas;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Skin faces of the account manager. The skin a nickname has on the official servers is looked up through the Mojang
 * API (name, profile, skin) on a background thread and kept in {@code config/aquamarine2/skins} for a day; names
 * without a licensed owner get the default Steve. Only the 8x8 face and its hat layer are kept, and they are drawn
 * pixel by pixel, so the pixels stay perfectly sharp at any size.
 */
public final class SkinFaces {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/Skins");
    private static final long TTL_MS = 24L * 3600L * 1000L;
    private static final ExecutorService POOL = Executors.newFixedThreadPool(2, r -> {
        Thread t = new Thread(r, "Aquamarine skin loader");
        t.setDaemon(true);
        return t;
    });
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(6))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    /** 64 face pixels then 64 hat pixels, ARGB; null while loading or when there is no skin. */
    private static final class Entry {
        volatile int[] face;
        volatile boolean done;
    }

    private static final Map<String, Entry> CACHE = new ConcurrentHashMap<>();
    private static Entry steve;

    private SkinFaces() {
    }

    /**
     * Draws the face of {@code name} (with the hat layer) in a {@code size} square at (x, y). Returns false when
     * nothing is known yet (the caller draws a placeholder).
     */
    public static boolean draw(Canvas c, String name, float x, float y, float size) {
        int[] face = face(name);
        if (face == null) {
            return false;
        }
        float p = size / 8f;
        // rows of equal colour are merged into one rect: fewer quads, no hairline seams between pixels
        for (int layer = 0; layer < 2; layer++) {
            float grow = layer == 1 ? p * 0.06f : 0f;
            for (int py = 0; py < 8; py++) {
                int px = 0;
                while (px < 8) {
                    int argb = face[layer * 64 + py * 8 + px];
                    int run = 1;
                    while (px + run < 8 && face[layer * 64 + py * 8 + px + run] == argb) {
                        run++;
                    }
                    if ((argb >>> 24) > 24) {
                        c.rect(x + px * p - grow, y + py * p - grow, run * p + 0.02f + grow * 2f, p + 0.02f + grow * 2f, 0f,
                                layer == 0 ? (argb | 0xFF000000) : argb);
                    }
                    px += run;
                }
            }
        }
        return true;
    }

    /** Face pixels of {@code name} (or of Steve while the real skin loads / when there is none). */
    public static int[] face(String name) {
        Entry e = entry(name);
        if (e != null && e.done && e.face != null) {
            return e.face;
        }
        Entry s = steveEntry();
        return s.face;
    }

    /** Average colour of the face, for tinted placeholders. */
    public static int average(String name) {
        int[] f = face(name);
        if (f == null) {
            return 0xFF6B7280;
        }
        long r = 0, g = 0, b = 0;
        for (int i = 0; i < 64; i++) {
            r += (f[i] >> 16) & 0xFF;
            g += (f[i] >> 8) & 0xFF;
            b += f[i] & 0xFF;
        }
        return 0xFF000000 | (int) (r / 64) << 16 | (int) (g / 64) << 8 | (int) (b / 64);
    }

    private static String key(String name) {
        // Minecraft names are letters, digits and underscores; anything else cannot have a skin (and must not reach
        // file names or URLs)
        String k = name == null ? "" : name.toLowerCase(Locale.ROOT);
        return k.matches("[a-z0-9_]{1,16}") ? k : "";
    }

    private static Entry entry(String name) {
        String key = key(name);
        if (key.isEmpty()) {
            return null;
        }
        return CACHE.computeIfAbsent(key, k -> {
            Entry e = new Entry();
            POOL.execute(() -> {
                try {
                    e.face = decode(load(k));
                } catch (Throwable ex) {
                    LOGGER.debug("No skin for {}: {}", k, ex.toString());
                } finally {
                    e.done = true;
                }
            });
            return e;
        });
    }

    private static Entry steveEntry() {
        if (steve == null) {
            steve = new Entry();
            try {
                Optional<Resource> res = MinecraftClient.getInstance().getResourceManager()
                        .getResource(Identifier.ofVanilla("textures/entity/player/wide/steve.png"));
                if (res.isPresent()) {
                    try (InputStream in = res.get().getInputStream()) {
                        steve.face = decode(in.readAllBytes());
                    }
                }
            } catch (Throwable ex) {
                LOGGER.debug("No default skin: {}", ex.toString());
            }
            steve.done = true;
        }
        return steve;
    }

    private static int[] decode(byte[] png) throws Exception {
        if (png == null) {
            return null;
        }
        try (NativeImage image = NativeImage.read(new ByteArrayInputStream(png))) {
            if (image.getWidth() < 64 || image.getHeight() < 32) {
                return null;
            }
            int s = image.getWidth() / 64;
            int[] out = new int[128];
            for (int y = 0; y < 8; y++) {
                for (int x = 0; x < 8; x++) {
                    out[y * 8 + x] = image.getColorArgb((8 + x) * s, (8 + y) * s);
                    out[64 + y * 8 + x] = image.getColorArgb((40 + x) * s, (8 + y) * s);
                }
            }
            return out;
        }
    }

    // ------------------------------------------------------------------ network

    private static byte[] load(String name) throws Exception {
        Path dir = FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("skins");
        Path file = dir.resolve(name + ".png");
        Path none = dir.resolve(name + ".none");
        long now = System.currentTimeMillis();
        if (Files.isRegularFile(file) && now - Files.getLastModifiedTime(file).toMillis() < TTL_MS) {
            return Files.readAllBytes(file);
        }
        if (Files.isRegularFile(none) && now - Files.getLastModifiedTime(none).toMillis() < TTL_MS) {
            return null;
        }
        byte[] png;
        try {
            png = fetch(name);
        } catch (Exception e) {
            // offline: an old skin is better than none
            return Files.isRegularFile(file) ? Files.readAllBytes(file) : null;
        }
        Files.createDirectories(dir);
        if (png == null) {
            Files.writeString(none, "");
            return Files.isRegularFile(file) ? Files.readAllBytes(file) : null;
        }
        Files.write(file, png);
        Files.deleteIfExists(none);
        return png;
    }

    private static byte[] fetch(String name) throws Exception {
        String profile = get("https://api.mojang.com/users/profiles/minecraft/" + name);
        if (profile == null || profile.isBlank()) {
            return null;
        }
        String id = JsonParser.parseString(profile).getAsJsonObject().get("id").getAsString();
        String session = get("https://sessionserver.mojang.com/session/minecraft/profile/" + id);
        if (session == null) {
            return null;
        }
        JsonObject root = JsonParser.parseString(session).getAsJsonObject();
        for (var prop : root.getAsJsonArray("properties")) {
            JsonObject p = prop.getAsJsonObject();
            if (!"textures".equals(p.get("name").getAsString())) {
                continue;
            }
            String json = new String(Base64.getDecoder().decode(p.get("value").getAsString()), StandardCharsets.UTF_8);
            JsonObject textures = JsonParser.parseString(json).getAsJsonObject().getAsJsonObject("textures");
            if (textures == null || !textures.has("SKIN")) {
                return null;
            }
            String url = textures.getAsJsonObject("SKIN").get("url").getAsString().replace("http://", "https://");
            HttpResponse<byte[]> r = HTTP.send(request(url), HttpResponse.BodyHandlers.ofByteArray());
            return r.statusCode() == 200 ? r.body() : null;
        }
        return null;
    }

    private static String get(String url) throws Exception {
        HttpResponse<String> r = HTTP.send(request(url), HttpResponse.BodyHandlers.ofString());
        return r.statusCode() == 200 ? r.body() : null;
    }

    private static HttpRequest request(String url) {
        return HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(8))
                .header("User-Agent", "Aquamarine").GET().build();
    }
}
