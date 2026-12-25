package zombie.client.render.fx;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Tiny crash breadcrumb for diagnosing native (driver) crashes: render passes mark
 * their entry phases into a small ring buffer, which is flushed to
 * {@code run/zombie-phase.txt} at most every ~16 ms (and immediately for urgent
 * events like incomplete framebuffers or framebuffer resizes). If the JVM dies in
 * native code the file survives and its tail shows exactly which pass was running.
 */
public final class CrashBreadcrumb {
    private static final int RING = 64;
    private static final String[] ENTRIES = new String[RING];
    private static int head;
    private static long lastFlushNs;
    private static Path file;
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/Phase");
    private static String lastLoggedPhase;
    private static long lastLogNs;

    private CrashBreadcrumb() {
    }

    public static void mark(String phase) {
        long now = System.nanoTime();
        ENTRIES[head & (RING - 1)] = phase + "@" + (now / 1_000_000L % 100_000L);
        head++;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!phase.equals(lastLoggedPhase) && now - lastLogNs > 1_000_000_000L
                && mc != null && mc.world != null) {
            lastLoggedPhase = phase;
            lastLogNs = now;
            LOGGER.info("[phase] {}", phase);
        }
        boolean urgent = phase.contains("incomplete") || phase.contains("resize");
        if (urgent || now - lastFlushNs > 100_000_000L) {
            flush(now);
        }
    }

    private static void flush(long now) {
        lastFlushNs = now;
        try {
            if (file == null) {
                file = FabricLoader.getInstance().getGameDir().resolve("zombie-phase.txt");
            }
            StringBuilder sb = new StringBuilder(1024);
            int n = Math.min(head, RING);
            for (int i = head - n; i < head; i++) {
                String e = ENTRIES[i & (RING - 1)];
                if (e != null) {
                    sb.append(e).append('\n');
                }
            }
            Files.writeString(file, sb.toString(),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        } catch (Throwable ignored) {
            // Diagnostics must never disturb rendering
        }
    }
}
