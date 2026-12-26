package zombie.client.dev;

import net.fabricmc.loader.api.FabricLoader;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * TEMP diagnostic kill-switches (native crash on world entry, Windows/NVIDIA).
 * Reads {@code run/zombie-debug.properties} once; a key set to {@code off} skips
 * that slice of our render hooks for the whole session:
 * <ul>
 *   <li>{@code head=off} — Optimazer.onFrame body (render HEAD)</li>
 *   <li>{@code worldrender=off} — all FxWorldRendererMixin handlers (camera capture, chams/ESP hooks)</li>
 *   <li>{@code afterent=off} — only the after-entities subsystem calls</li>
 *   <li>{@code passes=off} — the worldFx pass block (on top of the settled gate)</li>
 * </ul>
 * Missing file (the normal case) = everything on. Remove once the crash is pinned.
 */
public final class DebugSwitches {
    private static Properties props;
    private static boolean loaded;

    private DebugSwitches() {
    }

    private static synchronized boolean off(String key) {
        if (!loaded) {
            loaded = true;
            try {
                Path p = FabricLoader.getInstance().getGameDir().resolve("zombie-debug.properties");
                if (Files.exists(p)) {
                    props = new Properties();
                    try (InputStream in = Files.newInputStream(p)) {
                        props.load(in);
                    }
                }
            } catch (Throwable ignored) {
                props = null;
            }
        }
        return props != null && "off".equalsIgnoreCase(String.valueOf(props.getProperty(key, "")).trim());
    }

    public static boolean headOff() {
        return off("head");
    }

    public static boolean worldOff() {
        return off("worldrender");
    }

    public static boolean afterOff() {
        return off("afterent");
    }

    public static boolean passesOff() {
        return off("passes");
    }

    public static boolean queriesOff() {
        return off("queries");
    }

    public static boolean skyOff() {
        return off("sky");
    }

    public static boolean mbOff() {
        return off("mb");
    }
}
