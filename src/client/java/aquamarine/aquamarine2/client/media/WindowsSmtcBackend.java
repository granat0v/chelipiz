package aquamarine.aquamarine2.client.media;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Windows: the System Media Transport Controls session (what the volume flyout shows: Spotify,
 * browsers, the Media Player, Yandex Music and so on), read by a small PowerShell helper that talks
 * to WinRT. PowerShell 5.1 ships with every Windows 10/11, so nothing native has to be bundled.
 * <p>
 * The helper reports changes (title, play state, a position that drifted) and a heartbeat; the
 * position in between is walked forward by the game. It exits by itself when the game closes its
 * stdin, and is restarted with a growing delay if it dies.
 */
final class WindowsSmtcBackend implements MediaBackend {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");

    private final LinkedBlockingQueue<String> commands = new LinkedBlockingQueue<>();
    private volatile boolean running;
    private volatile Process process;
    private Thread supervisor;

    @Override
    public String name() {
        return "Windows SMTC";
    }

    @Override
    public void start() {
        running = true;
        supervisor = new Thread(this::supervise, "Aquamarine media (SMTC)");
        supervisor.setDaemon(true);
        supervisor.start();
    }

    @Override
    public void stop() {
        running = false;
        Process p = process;
        if (p != null) {
            try {
                p.getOutputStream().close();
            } catch (IOException ignored) {
            }
            p.destroy();
        }
        if (supervisor != null) {
            supervisor.interrupt();
        }
        MediaSession.clear();
    }

    @Override
    public void command(Command command, long arg) {
        String line = switch (command) {
            case TOGGLE -> "toggle";
            case PLAY -> "play";
            case PAUSE -> "pause";
            case NEXT -> "next";
            case PREVIOUS -> "prev";
            case SEEK -> "seek " + arg;
        };
        commands.offer(line);
    }

    private void supervise() {
        long delay = 2000L;
        while (running) {
            long started = System.currentTimeMillis();
            try {
                runOnce();
            } catch (IOException e) {
                LOG.warn("Media helper failed: {}", e.toString());
                MediaSession.reportProblem("Не удалось запустить PowerShell");
            } catch (InterruptedException e) {
                break;
            }
            MediaSession.clear();
            if (!running) {
                break;
            }
            // a helper that ran for a while gets restarted quickly, a crashing one less and less often
            delay = System.currentTimeMillis() - started > 60_000L ? 2000L : Math.min(delay * 2L, 60_000L);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private void runOnce() throws IOException, InterruptedException {
        Path script = extractScript();
        String root = System.getenv().getOrDefault("SystemRoot", "C:\\Windows");
        Path exe = Path.of(root, "System32", "WindowsPowerShell", "v1.0", "powershell.exe");
        List<String> cmd = Arrays.asList(Files.exists(exe) ? exe.toString() : "powershell.exe",
                "-NoLogo", "-NoProfile", "-NonInteractive", "-WindowStyle", "Hidden",
                "-ExecutionPolicy", "Bypass", "-File", script.toString());
        ProcessBuilder builder = new ProcessBuilder(cmd);
        builder.redirectError(ProcessBuilder.Redirect.DISCARD);
        Process p = builder.start();
        process = p;
        Thread writer = new Thread(() -> pumpCommands(p), "Aquamarine media commands");
        writer.setDaemon(true);
        writer.start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while (running && (line = reader.readLine()) != null) {
                handle(line);
            }
        } finally {
            writer.interrupt();
            p.destroy();
            if (!p.waitFor(2, TimeUnit.SECONDS)) {
                p.destroyForcibly();
            }
            process = null;
        }
    }

    private void pumpCommands(Process p) {
        try (Writer w = new OutputStreamWriter(p.getOutputStream(), StandardCharsets.UTF_8)) {
            while (p.isAlive()) {
                String line = commands.poll(1, TimeUnit.SECONDS);
                if (line != null) {
                    w.write(line);
                    w.write('\n');
                    w.flush();
                }
            }
        } catch (IOException | InterruptedException ignored) {
        }
    }

    private void handle(String line) {
        int start = line.indexOf('{');
        if (start < 0) {
            return;
        }
        JsonObject o;
        try {
            o = JsonParser.parseString(line.substring(start)).getAsJsonObject();
        } catch (RuntimeException e) {
            return;
        }
        String type = str(o, "t");
        switch (type) {
            case "state" -> MediaSession.publish(new MediaState(str(o, "app"), str(o, "title"), str(o, "artist"),
                    str(o, "album"), num(o, "dur"), num(o, "pos"), System.nanoTime(), o.has("playing") && o.get("playing").getAsBoolean(),
                    Math.max(0.1, num(o, "rate") / 1000.0)));
            case "none" -> MediaSession.clear();
            case "art" -> {
                String key = new MediaState(str(o, "app"), str(o, "title"), str(o, "artist"), str(o, "album"),
                        0L, 0L, 0L, false, 1.0).trackKey();
                byte[] data;
                try {
                    data = Base64.getDecoder().decode(str(o, "data"));
                } catch (IllegalArgumentException e) {
                    data = new byte[0];
                }
                MediaSession.publishArtwork(key, data);
            }
            case "error" -> {
                LOG.warn("Media helper: {}", str(o, "msg"));
                MediaSession.reportProblem("Медиасессии Windows недоступны");
            }
            default -> {
            }
        }
    }

    private static String str(JsonObject o, String key) {
        return o.has(key) && !o.get(key).isJsonNull() ? o.get(key).getAsString() : "";
    }

    private static long num(JsonObject o, String key) {
        try {
            return o.has(key) ? o.get(key).getAsLong() : 0L;
        } catch (RuntimeException e) {
            return 0L;
        }
    }

    /** Copies the helper next to the config, rewriting it only when the bundled one changed. */
    private static Path extractScript() throws IOException {
        Path dir = FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("media");
        Files.createDirectories(dir);
        Path target = dir.resolve("smtc.ps1");
        byte[] bundled;
        try (InputStream in = WindowsSmtcBackend.class.getResourceAsStream("/assets/aquamarine2/media/smtc.ps1")) {
            if (in == null) {
                throw new IOException("smtc.ps1 missing from the mod jar");
            }
            bundled = in.readAllBytes();
        }
        // PowerShell 5.1 reads scripts without a BOM in the ANSI code page; the BOM keeps UTF-8 intact
        byte[] withBom = new byte[bundled.length + 3];
        withBom[0] = (byte) 0xEF;
        withBom[1] = (byte) 0xBB;
        withBom[2] = (byte) 0xBF;
        System.arraycopy(bundled, 0, withBom, 3, bundled.length);
        if (!Files.exists(target) || !Arrays.equals(Files.readAllBytes(target), withBom)) {
            Files.write(target, withBom);
        }
        return target;
    }
}
