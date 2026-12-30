package zombie.client.media;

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
 * browsers, the Media Player, Yandex Music and so on).
 * <p>
 * Two readers work together. A small PowerShell helper talks to WinRT and reports title, play state
 * and a millisecond position (lyrics need that precision) and carries out commands including seeking;
 * it reports changes plus a heartbeat, the game walks the position in between, and it is restarted
 * with a growing delay if it dies. {@link MediaPlayerInfoBridge MediaPlayerInfo}, a native library,
 * reads the cover art for every new track, which is far more reliable than streaming it through
 * PowerShell. When PowerShell cannot run at all (blocked by policy, missing), MediaPlayerInfo takes
 * over completely, with whole-second positions and no seeking.
 */
final class WindowsSmtcBackend implements MediaBackend {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/media");

    /** Cover lookups after a track change, in ms: players often fill in the cover late (browsers much later). */
    private static final long[] ART_TRIES = {0L, 400L, 1000L, 2000L, 3500L, 6000L, 10_000L, 18_000L, 30_000L, 60_000L};
    /** PowerShell failures in a row before MediaPlayerInfo takes over everything. */
    private static final int HELPER_FAILURES_TO_FALL_BACK = 2;

    private final LinkedBlockingQueue<String> commands = new LinkedBlockingQueue<>();
    private volatile boolean running;
    private volatile Process process;
    private Thread supervisor;
    private Thread artThread;
    /** Track whose cover the art thread is after; written by the reader thread. */
    private volatile MediaState artWanted = MediaState.NONE;
    private volatile long artWantedAt;
    /** Set when the helper delivered a non-empty cover for this key, so the art thread can stop early. */
    private volatile String helperArtKey = "";
    private volatile boolean nativeMode;
    private volatile List<MediaPlayerInfoBridge.Session> nativeSessions = List.of();
    private int helperFailures;

    @Override
    public String name() {
        return nativeMode ? "Windows MediaPlayerInfo" : "Windows SMTC";
    }

    @Override
    public void start() {
        running = true;
        supervisor = new Thread(this::supervise, "Zombie media (SMTC)");
        supervisor.setDaemon(true);
        supervisor.start();
        artThread = new Thread(this::artLoop, "Zombie media (cover art)");
        artThread.setDaemon(true);
        artThread.start();
    }

    @Override
    public boolean canSeek() {
        return !nativeMode;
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
        if (artThread != null) {
            artThread.interrupt();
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
        if (nativeMode) {
            nativeCommand(command);
            return;
        }
        commands.offer(line);
    }

    private void supervise() {
        long delay = 2000L;
        while (running) {
            long started = System.currentTimeMillis();
            boolean healthy = false;
            try {
                healthy = runOnce();
            } catch (IOException e) {
                LOG.warn("Media helper failed: {}", e.toString());
                MediaSession.reportProblem("Could not start PowerShell");
            } catch (InterruptedException e) {
                break;
            }
            MediaSession.clear();
            helperFailures = healthy ? 0 : helperFailures + 1;
            if (running && helperFailures >= HELPER_FAILURES_TO_FALL_BACK && MediaPlayerInfoBridge.available()) {
                LOG.info("PowerShell helper keeps failing, reading media through MediaPlayerInfo instead");
                nativeMode = true;
                try {
                    runNative();
                } catch (InterruptedException e) {
                    break;
                }
                return;
            }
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

    /** Runs the helper until it exits; true when it delivered at least one session report. */
    private boolean runOnce() throws IOException, InterruptedException {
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
        Thread writer = new Thread(() -> pumpCommands(p), "Zombie media commands");
        writer.setDaemon(true);
        writer.start();
        boolean healthy = false;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8), 1 << 16)) {
            String line;
            while (running && (line = reader.readLine()) != null) {
                healthy |= handle(line);
            }
            return healthy;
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

    /** Handles one helper line; true for lines that prove the helper reads sessions. */
    private boolean handle(String line) {
        int start = line.indexOf('{');
        if (start < 0) {
            return false;
        }
        JsonObject o;
        try {
            o = JsonParser.parseString(line.substring(start)).getAsJsonObject();
        } catch (RuntimeException e) {
            return false;
        }
        String type = str(o, "t");
        switch (type) {
            case "state" -> {
                MediaState state = new MediaState(str(o, "app"), str(o, "title"), str(o, "artist"),
                        str(o, "album"), num(o, "dur"), num(o, "pos"), System.nanoTime(), o.has("playing") && o.get("playing").getAsBoolean(),
                        Math.max(0.1, num(o, "rate") / 1000.0));
                MediaSession.publish(state);
                wantArt(state);
                return true;
            }
            case "none" -> {
                MediaSession.clear();
                return true;
            }
            case "art" -> {
                String key = new MediaState(str(o, "app"), str(o, "title"), str(o, "artist"), str(o, "album"),
                        0L, 0L, 0L, false, 1.0).trackKey();
                byte[] data;
                try {
                    data = Base64.getMimeDecoder().decode(str(o, "data"));
                } catch (IllegalArgumentException e) {
                    data = new byte[0];
                }
                if (data.length > 0) {
                    helperArtKey = key;
                    MediaSession.publishArtwork(key, data);
                } else if (!MediaPlayerInfoBridge.available()) {
                    MediaSession.publishArtwork(key, data);
                }
                return true;
            }
            case "error" -> {
                LOG.warn("Media helper: {}", str(o, "msg"));
                MediaSession.reportProblem("Windows media sessions are unavailable");
            }
            default -> {
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ cover art through MediaPlayerInfo

    private void wantArt(MediaState state) {
        if (!state.trackKey().equals(artWanted.trackKey())) {
            artWanted = state;
            artWantedAt = System.currentTimeMillis();
            if (artThread != null) {
                artThread.interrupt();
            }
        }
    }

    /**
     * Looks the cover of each new track up through MediaPlayerInfo on a schedule, publishing it
     * whenever the bytes change (some players first show the previous cover for a moment).
     */
    private void artLoop() {
        if (!MediaPlayerInfoBridge.available()) {
            return; // the helper's own covers are all there is
        }
        String key = "";
        int tries = 0;
        int lastHash = 0;
        while (running) {
            MediaState want = artWanted;
            if (!want.trackKey().equals(key)) {
                key = want.trackKey();
                tries = 0;
                lastHash = 0;
            }
            long wait;
            if (!want.present() || tries >= ART_TRIES.length) {
                wait = 60_000L;
            } else {
                wait = artWantedAt + ART_TRIES[tries] - System.currentTimeMillis();
            }
            if (wait > 0L) {
                try {
                    Thread.sleep(wait);
                } catch (InterruptedException e) {
                    if (!running) {
                        return;
                    }
                    Thread.interrupted();
                }
                continue;
            }
            tries++;
            MediaPlayerInfoBridge.Session s = MediaPlayerInfoBridge.find(MediaPlayerInfoBridge.sessions(), want.app(), want.title());
            if (s != null && s.artwork().length > 0) {
                int hash = Arrays.hashCode(s.artwork());
                if (hash != lastHash) {
                    lastHash = hash;
                    MediaSession.publishArtwork(key, s.artwork());
                }
            }
            if (tries >= ART_TRIES.length && lastHash == 0 && !key.equals(helperArtKey)) {
                MediaSession.publishArtwork(key, new byte[0]);
            }
        }
    }

    // ------------------------------------------------------------------ MediaPlayerInfo only

    /** Polls MediaPlayerInfo for everything when PowerShell is not usable. */
    private void runNative() throws InterruptedException {
        MediaSession.reportProblem("");
        String lastKey = "";
        int lastArtHash = 0;
        long lastPos = -1L;
        long lastSec = -1L;
        long lastAt = 0L;
        boolean lastPlaying = false;
        while (running) {
            List<MediaPlayerInfoBridge.Session> sessions = MediaPlayerInfoBridge.sessions();
            nativeSessions = sessions;
            MediaPlayerInfoBridge.Session pick = pick(sessions);
            if (pick == null) {
                if (!lastKey.isEmpty()) {
                    MediaSession.clear();
                    lastKey = "";
                    lastSec = -1L;
                }
                Thread.sleep(600L);
                continue;
            }
            long now = System.nanoTime();
            MediaState state = new MediaState(pick.owner(), pick.title(), pick.artist(), "", pick.durationS() * 1000L,
                    pick.positionS() * 1000L, now, pick.playing(), 1.0);
            boolean changed = !state.trackKey().equals(lastKey);
            // Whole seconds from SMTC: lock onto the exact second edge as it ticks up (+120ms midpoint of 250ms poll)
            // instead of letting the walked clock drift by up to 1.6s or adding a blind +500ms jump.
            long sec = pick.positionS();
            long expected = lastPos + (lastPlaying ? (now - lastAt) / 1_000_000L : 0L);
            boolean ticked = !changed && pick.playing() && lastPlaying && sec == lastSec + 1L;
            boolean drifted = !changed && Math.abs(state.positionMs() - expected) > 950L;
            if (changed || pick.playing() != lastPlaying || ticked || drifted) {
                long syncedPos = ticked ? sec * 1000L + 120L : (changed ? state.positionMs() : state.positionMs() + (pick.playing() ? 250L : 0L));
                MediaSession.publish(state.withPosition(syncedPos, now));
                lastPos = syncedPos;
                lastAt = now;
                lastPlaying = pick.playing();
            }
            lastSec = sec;
            if (changed) {
                lastKey = state.trackKey();
                lastArtHash = 0;
            }
            int hash = pick.artwork().length == 0 ? 0 : Arrays.hashCode(pick.artwork());
            if (hash != lastArtHash || changed) {
                lastArtHash = hash;
                MediaSession.publishArtwork(state.trackKey(), pick.artwork());
            }
            Thread.sleep(pick.artwork().length > 400_000 ? 500L : 250L);
        }
    }

    private static MediaPlayerInfoBridge.Session pick(List<MediaPlayerInfoBridge.Session> sessions) {
        MediaPlayerInfoBridge.Session first = null;
        for (MediaPlayerInfoBridge.Session s : sessions) {
            if (s.title().isBlank()) {
                continue;
            }
            if (s.playing()) {
                return s;
            }
            if (first == null) {
                first = s;
            }
        }
        return first;
    }

    private void nativeCommand(Command command) {
        String method = switch (command) {
            case TOGGLE -> "playPause";
            case PLAY -> "play";
            case PAUSE -> "pause";
            case NEXT -> "next";
            case PREVIOUS -> "previous";
            case SEEK -> null;
        };
        MediaPlayerInfoBridge.Session target = pick(nativeSessions);
        if (method == null || target == null) {
            return;
        }
        Thread t = new Thread(() -> MediaPlayerInfoBridge.command(target, method), "Zombie media command");
        t.setDaemon(true);
        t.start();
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
        Path dir = FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("media");
        Files.createDirectories(dir);
        Path target = dir.resolve("smtc.ps1");
        byte[] bundled;
        try (InputStream in = WindowsSmtcBackend.class.getResourceAsStream("/assets/zombie/media/smtc.ps1")) {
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
