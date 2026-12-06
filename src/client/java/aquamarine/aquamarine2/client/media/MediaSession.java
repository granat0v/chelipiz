package aquamarine.aquamarine2.client.media;

import aquamarine.aquamarine2.client.media.lyrics.LyricsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The system's current media session as the HUD sees it. The backend starts the first time a
 * player block asks for it and stops a while after nobody does, so a hidden player costs nothing.
 * <p>
 * Commands are applied optimistically: a pause or seek shows at once, and reports from the player
 * that still carry the old state are ignored for a moment instead of making the slider jump back.
 */
public final class MediaSession {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");
    private static final long IDLE_STOP_NS = 15_000_000_000L;
    private static final long GUARD_NS = 2_500_000_000L;

    private static volatile MediaState state = MediaState.NONE;
    private static volatile boolean available = true;
    private static volatile String problem = "";
    private static MediaBackend backend;
    private static long lastWanted;

    private static long seekTarget = -1L;
    private static long seekAt;
    private static int playingOverride = -1;
    private static long playingAt;

    private MediaSession() {
    }

    /** Called every frame by blocks that show the player: keeps the backend running. */
    public static synchronized void want() {
        lastWanted = System.nanoTime();
        if (backend == null && available) {
            backend = MediaBackend.forSystem();
            if (backend == null) {
                available = false;
                problem = "Медиасессии на этой системе не поддерживаются";
                return;
            }
            LOG.info("Starting media backend {}", backend.name());
            backend.start();
        }
    }

    /** Client tick: stops the backend when no block has asked for it for a while. */
    public static synchronized void tick() {
        if (backend != null && System.nanoTime() - lastWanted > IDLE_STOP_NS) {
            LOG.info("Stopping idle media backend {}", backend.name());
            backend.stop();
            backend = null;
            state = MediaState.NONE;
        }
        LyricsService.tick(state);
    }

    public static synchronized void shutdown() {
        if (backend != null) {
            backend.stop();
            backend = null;
        }
    }

    public static MediaState state() {
        return state;
    }

    /** Whether the running backend can jump to a position (clicking a lyric line, dragging the bar). */
    public static synchronized boolean canSeek() {
        return backend != null && backend.canSeek();
    }

    public static boolean supported() {
        return available;
    }

    /** Why there is no session, for the editor preview ("playerctl не найден" and so on); empty when fine. */
    public static String problem() {
        return problem;
    }

    // ------------------------------------------------------------------ backend side

    static void reportProblem(String text) {
        problem = text == null ? "" : text;
    }

    /** New sample from the backend thread. */
    static synchronized void publish(MediaState next) {
        problem = "";
        MediaState current = state;
        long now = System.nanoTime();
        if (next.present() && current.present() && next.trackKey().equals(current.trackKey())) {
            if (seekTarget >= 0L && now - seekAt < GUARD_NS) {
                long expected = seekTarget + (current.playing() ? (now - seekAt) / 1_000_000L : 0L);
                if (Math.abs(next.positionNow() - expected) > 1500L) {
                    next = next.withPosition(current.positionNow(), now);
                } else {
                    seekTarget = -1L;
                }
            }
            if (playingOverride >= 0 && now - playingAt < GUARD_NS) {
                boolean wanted = playingOverride == 1;
                if (next.playing() != wanted) {
                    next = next.withPlaying(wanted, now);
                } else {
                    playingOverride = -1;
                }
            }
        } else {
            seekTarget = -1L;
            playingOverride = -1;
        }
        state = next;
    }

    static void clear() {
        state = MediaState.NONE;
    }

    static void publishArtwork(String trackKey, byte[] data) {
        MediaArtwork.submit(trackKey, data);
    }

    // ------------------------------------------------------------------ commands

    public static synchronized void togglePlay() {
        MediaState s = state;
        if (backend == null || !s.present()) {
            return;
        }
        long now = System.nanoTime();
        playingOverride = s.playing() ? 0 : 1;
        playingAt = now;
        state = s.withPlaying(!s.playing(), now);
        backend.command(MediaBackend.Command.TOGGLE, 0L);
    }

    public static synchronized void next() {
        if (backend != null && state.present()) {
            backend.command(MediaBackend.Command.NEXT, 0L);
        }
    }

    /** Previous track; like every player, early in a track this restarts it instead. */
    public static synchronized void previous() {
        if (backend != null && state.present()) {
            backend.command(MediaBackend.Command.PREVIOUS, 0L);
        }
    }

    public static synchronized void seek(long ms) {
        MediaState s = state;
        if (backend == null || !backend.canSeek() || !s.present() || s.durationMs() <= 0L) {
            return;
        }
        long target = Math.max(0L, Math.min(s.durationMs(), ms));
        long now = System.nanoTime();
        seekTarget = target;
        seekAt = now;
        state = s.withPosition(target, now);
        backend.command(MediaBackend.Command.SEEK, target);
    }
}
