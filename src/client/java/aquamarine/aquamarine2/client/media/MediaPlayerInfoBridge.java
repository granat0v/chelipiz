package aquamarine.aquamarine2.client.media;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Uses <a href="https://github.com/Redstonecrafter0/MediaPlayerInfo">MediaPlayerInfo</a> by
 * Redstonecrafter0 ({@code dev.redstones.mediaplayerinfo:media-player-info}, bundled into the mod jar),
 * a small native WinRT library that reads the Windows media sessions, cover art included, without a
 * helper process.
 * <p>
 * Every touch of the library goes through {@link Native}, so a missing or broken native part (the DLL
 * cannot load, an old Windows, a platform that is not Windows) only makes {@link #available()} false;
 * the PowerShell helper then does all the work. All calls block on WinRT and must stay off the render
 * thread.
 */
final class MediaPlayerInfoBridge {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");

    /** One media session as the library reports it. Position and duration come in whole seconds. */
    record Session(String owner, String title, String artist, byte[] artwork, long positionS, long durationS,
                   boolean playing, Object handle) {
        /** Same player app (or unknown) and the same title once spacing, case and symbols are ignored. */
        boolean matches(String app, String otherTitle) {
            return sameApp(app) && loose(title).equals(loose(otherTitle)) && !loose(title).isEmpty();
        }

        boolean sameApp(String app) {
            return app == null || app.isEmpty() || owner.isEmpty() || owner.equalsIgnoreCase(app);
        }
    }

    private static final Object LOCK = new Object();
    private static volatile int state; // 0 untried, 1 ready, -1 unavailable
    private static long failures;

    private MediaPlayerInfoBridge() {
    }

    /** Whether the library is bundled and its native part loaded. The first call loads the DLL. */
    static boolean available() {
        if (state == 0) {
            synchronized (LOCK) {
                if (state == 0) {
                    state = load() ? 1 : -1;
                }
            }
        }
        return state == 1;
    }

    private static boolean load() {
        if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
            return false;
        }
        try {
            int n = Native.sessions().size(); // loads the DLL; fails here rather than in the middle of a poll
            LOG.info("MediaPlayerInfo is ready ({} media session{})", n, n == 1 ? "" : "s");
            return true;
        } catch (LinkageError e) {
            LOG.warn("MediaPlayerInfo is not usable: {}", e.toString());
            return false;
        } catch (Throwable t) {
            LOG.warn("MediaPlayerInfo could not start: {}", t.toString());
            return false;
        }
    }

    /** Current sessions; empty when the library is missing or the call failed. */
    static List<Session> sessions() {
        if (!available()) {
            return List.of();
        }
        try {
            List<Session> out = Native.sessions();
            failures = 0;
            return out;
        } catch (Throwable t) {
            if (failures++ % 50 == 0) {
                LOG.debug("MediaPlayerInfo poll failed", t);
            }
            return List.of();
        }
    }

    /** The session showing this track: a title match, else the only session of that app. */
    static Session find(List<Session> sessions, String app, String title) {
        Session onlyOfApp = null;
        int ofApp = 0;
        for (Session s : sessions) {
            if (s.matches(app, title)) {
                return s;
            }
            if (app != null && !app.isEmpty() && s.owner().equalsIgnoreCase(app)) {
                ofApp++;
                onlyOfApp = s;
            }
        }
        return ofApp == 1 ? onlyOfApp : null;
    }

    /** Sends a control to a session; {@code method} is one of play, pause, playPause, next, previous. */
    static void command(Session session, String method) {
        try {
            Native.command(session.handle(), method);
        } catch (Throwable t) {
            LOG.debug("MediaPlayerInfo command {} failed", method, t);
        }
    }

    /** Lower case letters and digits only, so encoding quirks (emoji, dashes, spacing) do not matter. */
    static String loose(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isSurrogate(c) && Character.isLetterOrDigit(c)) {
                b.append(Character.toLowerCase(c));
            }
        }
        return b.toString();
    }

    /** The only place that names library types; loaded on first use. */
    private static final class Native {
        static List<Session> sessions() {
            List<IMediaSession> raw = MediaPlayerInfo.Instance.getMediaSessions();
            List<Session> out = new ArrayList<>(raw.size());
            for (IMediaSession s : raw) {
                MediaInfo m = s.getMedia();
                byte[] art = m.getArtworkPng();
                out.add(new Session(str(s.getOwner()), str(m.getTitle()), str(m.getArtist()),
                        art == null ? new byte[0] : art, m.getPosition(), m.getDuration(), m.getPlaying(), s));
            }
            return out;
        }

        static void command(Object handle, String method) {
            IMediaSession s = (IMediaSession) handle;
            switch (method) {
                case "play" -> s.play();
                case "pause" -> s.pause();
                case "playPause" -> s.playPause();
                case "next" -> s.next();
                case "previous" -> s.previous();
                default -> {
                }
            }
        }

        private static String str(String s) {
            return s == null ? "" : s;
        }
    }
}
