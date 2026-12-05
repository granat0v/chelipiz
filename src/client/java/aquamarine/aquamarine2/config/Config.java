package aquamarine.aquamarine2.config;

import aquamarine.aquamarine2.theme.Theme;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** JSON config persisted to <config>/aquamarine2.json (gson ships with MC). */
public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    // theme
    public int themeIndex = 0;
    public Theme customTheme;

    // hud elements: enabled + position (scaled-screen fractions)
    public boolean hudWatermark = true;
    public boolean hudFps = true;
    public boolean hudIsland = true;
    public boolean hudInfo = true;
    public boolean hudScoreboard = true;
    public boolean hudNotifications = true;
    public boolean hudClock = true;
    public boolean hudSession = true;

    public float watermarkX = 0.02f, watermarkY = 0.03f;
    public float fpsX = 0.02f, fpsY = 0.10f;
    public float islandX = 0.5f, islandY = 0.03f;
    public float infoX = 0.98f, infoY = 0.03f;
    public float scoreboardX = 0.98f, scoreboardY = 0.18f;
    public float notifX = 0.98f, notifY = 0.30f;
    public float clockX = 0.98f, clockY = 0.88f;
    public float sessionX = 0.02f, sessionY = 0.88f;

    // misc
    public int clickGuiKey = 344;   // GLFW_KEY_RIGHT_SHIFT
    public boolean hudEditMode = false;
    public float blurRadius = 10f;
    public float hudScale = 1.0f;
    public boolean customScoreboard = true;
    public String clientName = "aquamarine2";

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2.json");
    }

    public static Config load() {
        try {
            Path p = path();
            if (Files.exists(p)) {
                Config c = GSON.fromJson(Files.readString(p), Config.class);
                if (c != null) return c;
            }
        } catch (Exception ignored) {
        }
        return new Config();
    }

    public void save() {
        try {
            Path p = path();
            Files.createDirectories(p.getParent());
            Files.writeString(p, GSON.toJson(this));
        } catch (Exception ignored) {
        }
    }
}
