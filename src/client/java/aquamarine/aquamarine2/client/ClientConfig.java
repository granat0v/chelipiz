package aquamarine.aquamarine2.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.Reader;
import java.io.Writer;

/** User-facing settings. All values are clamped after loading an edited config. */
public final class ClientConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aquamarine.json");
    public static ClientConfig INSTANCE = new ClientConfig();
    public int theme = 0;
    public float scale = 1f, opacity = .86f, shadow = .45f, waves = .35f;
    public boolean blur = true, watermark = true, fps = true, coordinates = true, speed = false, ping = false, clock = false;
    public float hudX = 8, hudY = 8;

    public static void load() {
        if (!Files.isRegularFile(FILE)) return;
        try (Reader reader = Files.newBufferedReader(FILE)) {
            ClientConfig value = GSON.fromJson(reader, ClientConfig.class);
            if (value != null) INSTANCE = value;
        } catch (Exception e) { System.err.println("Aquamarine: could not read config: " + e.getMessage()); }
        INSTANCE.theme = Math.max(0, Math.min(49, INSTANCE.theme));
        INSTANCE.scale = clamp(INSTANCE.scale, .7f, 1.4f, 1f);
        INSTANCE.opacity = clamp(INSTANCE.opacity, .5f, 1f, .86f);
        INSTANCE.shadow = clamp(INSTANCE.shadow, 0, 1, .45f);
        INSTANCE.waves = clamp(INSTANCE.waves, 0, 1, .35f);
        INSTANCE.hudX = clamp(INSTANCE.hudX, 0, 10000, 8);
        INSTANCE.hudY = clamp(INSTANCE.hudY, 0, 10000, 8);
    }
    private static float clamp(float v, float min, float max, float fallback) {
        return Float.isFinite(v) ? Math.max(min, Math.min(max, v)) : fallback;
    }
    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) { GSON.toJson(this, writer); }
        } catch (Exception e) { System.err.println("Aquamarine: could not save config: " + e.getMessage()); }
    }
}
