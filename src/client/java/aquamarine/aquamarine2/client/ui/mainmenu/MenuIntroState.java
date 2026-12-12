package aquamarine.aquamarine2.client.ui.mainmenu;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Persists the first-entry welcome sequence so a normal restart does not replay it. */
final class MenuIntroState {
    private static final Logger LOG = LoggerFactory.getLogger("Aquamarine/MenuIntro");
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
            .resolve("aquamarine2").resolve("menu-intro.seen");

    private static boolean loaded;
    private static boolean seen;
    private static boolean claimedThisRun;

    private MenuIntroState() {
    }

    /** Claims the first-run intro, or always returns true when the user explicitly asks to replay it. */
    static boolean claim(boolean replayEveryTime) {
        load();
        if (replayEveryTime) {
            persistSeen();
            return true;
        }
        if (seen || claimedThisRun) {
            return false;
        }
        persistSeen();
        return true;
    }

    private static void persistSeen() {
        claimedThisRun = true;
        seen = true;
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, "seen\n", StandardCharsets.UTF_8);
        } catch (IOException e) {
            // Keep the in-memory guard even if a read-only install cannot persist the preference.
            LOG.warn("Could not persist the one-time menu intro state", e);
        }
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            seen = Files.isRegularFile(FILE) && Files.readString(FILE, StandardCharsets.UTF_8).strip().equals("seen");
        } catch (IOException e) {
            LOG.debug("Could not read the one-time menu intro state", e);
            seen = false;
        }
    }
}
