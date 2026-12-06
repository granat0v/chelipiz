package aquamarine.aquamarine2.client.media;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Linux and BSD: MPRIS players on the session bus, through {@code playerctl} (packaged by every
 * distribution, and it already knows which player is the active one). It is polled once a second
 * on a daemon thread; between polls the position is walked forward by the game.
 */
final class MprisBackend implements MediaBackend {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");
    private static final char SEP = '\u001f';
    private static final String FORMAT = String.join(String.valueOf(SEP), "{{playerName}}", "{{status}}",
            "{{position}}", "{{mpris:length}}", "{{xesam:title}}", "{{xesam:artist}}", "{{xesam:album}}", "{{mpris:artUrl}}");

    private final LinkedBlockingQueue<String[]> commands = new LinkedBlockingQueue<>();
    private volatile boolean running;
    private Thread thread;
    private String player = "";
    private String lastArtKey = "";

    @Override
    public String name() {
        return "MPRIS (playerctl)";
    }

    @Override
    public void start() {
        running = true;
        thread = new Thread(this::loop, "Aquamarine media (MPRIS)");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public void stop() {
        running = false;
        if (thread != null) {
            thread.interrupt();
        }
        MediaSession.clear();
    }

    @Override
    public void command(Command command, long arg) {
        String[] args = switch (command) {
            case TOGGLE -> new String[]{"play-pause"};
            case PLAY -> new String[]{"play"};
            case PAUSE -> new String[]{"pause"};
            case NEXT -> new String[]{"next"};
            case PREVIOUS -> new String[]{"previous"};
            case SEEK -> new String[]{"position", String.format(java.util.Locale.ROOT, "%.3f", arg / 1000.0)};
        };
        commands.offer(args);
    }

    private void loop() {
        long backoff = 0L;
        while (running) {
            try {
                String[] cmd = commands.poll(backoff > 0L ? backoff : 1000L, TimeUnit.MILLISECONDS);
                if (!running) {
                    break;
                }
                if (cmd != null) {
                    run(cmd);
                    // let the player apply it before the next sample
                    Thread.sleep(150L);
                }
                poll();
                backoff = 0L;
            } catch (InterruptedException e) {
                break;
            } catch (IOException e) {
                // playerctl is not installed: say so and look again now and then
                MediaSession.reportProblem("Нужен playerctl (MPRIS)");
                MediaSession.clear();
                if (backoff == 0L) {
                    LOG.info("playerctl not available: {}", e.getMessage());
                }
                backoff = 30_000L;
            }
        }
    }

    private void poll() throws IOException, InterruptedException {
        String out = exec(List.of("playerctl", "metadata", "--format", FORMAT));
        if (out == null || out.isBlank()) {
            player = "";
            MediaSession.clear();
            return;
        }
        String line = out.lines().findFirst().orElse("");
        String[] f = line.split(String.valueOf(SEP), -1);
        if (f.length < 8 || f[1].equalsIgnoreCase("Stopped") || f[4].isBlank()) {
            MediaSession.clear();
            return;
        }
        player = f[0];
        long pos = parseMicros(f[2]);
        long len = parseMicros(f[3]);
        MediaState state = new MediaState(f[0], f[4].trim(), f[5].trim(), f[6].trim(), len, pos, System.nanoTime(),
                f[1].equalsIgnoreCase("Playing"), 1.0);
        MediaSession.publish(state);
        String artKey = state.trackKey() + SEP + f[7];
        if (!artKey.equals(lastArtKey)) {
            lastArtKey = artKey;
            loadArt(state.trackKey(), f[7].trim());
        }
    }

    private static long parseMicros(String s) {
        try {
            return s.isBlank() ? 0L : Math.max(0L, Long.parseLong(s.trim()) / 1000L);
        } catch (NumberFormatException e) {
            try {
                return (long) (Double.parseDouble(s.trim()) / 1000.0);
            } catch (NumberFormatException e2) {
                return 0L;
            }
        }
    }

    private void loadArt(String key, String url) {
        if (url.isEmpty()) {
            MediaSession.publishArtwork(key, null);
            return;
        }
        try {
            if (url.startsWith("file://")) {
                Path path = Path.of(URI.create(url));
                if (Files.size(path) < 12L << 20) {
                    MediaSession.publishArtwork(key, Files.readAllBytes(path));
                }
            } else if (url.startsWith("http://") || url.startsWith("https://")) {
                Net.getBytes(url).thenAccept(bytes -> MediaSession.publishArtwork(key, bytes))
                        .exceptionally(t -> {
                            MediaSession.publishArtwork(key, null);
                            return null;
                        });
            } else if (url.startsWith("data:") && url.contains(";base64,")) {
                MediaSession.publishArtwork(key, java.util.Base64.getDecoder().decode(url.substring(url.indexOf(";base64,") + 8)));
            }
        } catch (RuntimeException | IOException e) {
            MediaSession.publishArtwork(key, null);
        }
    }

    private void run(String[] args) throws IOException, InterruptedException {
        List<String> cmd = new ArrayList<>();
        cmd.add("playerctl");
        if (!player.isEmpty()) {
            cmd.add("--player=" + player);
        }
        cmd.addAll(List.of(args));
        exec(cmd);
    }

    /** Runs a command and returns its stdout, or null when it failed (no players and the like). */
    private static String exec(List<String> cmd) throws IOException, InterruptedException {
        Process p = new ProcessBuilder(cmd).redirectError(ProcessBuilder.Redirect.DISCARD).start();
        byte[] out;
        try (InputStream in = p.getInputStream()) {
            out = in.readNBytes(64 << 10);
        }
        if (!p.waitFor(3, TimeUnit.SECONDS)) {
            p.destroyForcibly();
            return null;
        }
        return p.exitValue() == 0 ? new String(out, StandardCharsets.UTF_8) : null;
    }
}
