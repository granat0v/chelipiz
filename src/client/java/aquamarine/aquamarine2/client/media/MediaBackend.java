package aquamarine.aquamarine2.client.media;

/**
 * Bridge to the operating system's media sessions. A backend runs on its own daemon thread (or a
 * helper process) and pushes what it learns into {@link MediaSession}; nothing here may block the
 * caller, commands are queued and carried out in the background.
 */
public interface MediaBackend {
    enum Command { TOGGLE, PLAY, PAUSE, NEXT, PREVIOUS, SEEK }

    /** Short name for logs and the settings hint. */
    String name();

    void start();

    void stop();

    /** Queues a transport command; {@code arg} is the target position in ms for {@link Command#SEEK}. */
    void command(Command command, long arg);

    /** Whether {@link Command#SEEK} does anything; players hide seeking otherwise. */
    default boolean canSeek() {
        return true;
    }

    /** Picks the backend for this system, or null when media sessions are not supported here. */
    static MediaBackend forSystem() {
        String os = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT);
        if (os.contains("win")) {
            return new WindowsSmtcBackend();
        }
        if (os.contains("linux") || os.contains("bsd")) {
            return new MprisBackend();
        }
        return null;
    }
}
