package aquamarine.aquamarine2.client.media;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Bridge to <a href="https://github.com/Redstonecrafter0/MediaPlayerInfo">MediaPlayerInfo</a> by
 * Redstonecrafter0 ({@code dev.redstones.mediaplayerinfo:media-player-info}), a small native WinRT
 * library that reads the Windows media sessions, cover art included, without any helper process.
 * <p>
 * The library is bundled by Gradle ({@code include}); it is reached through reflection so a build
 * without it (or a platform where its DLL cannot load) simply reports {@link #available()} false and
 * the PowerShell helper does all the work. All calls block on WinRT and must stay off the render thread.
 */
final class MediaPlayerInfoBridge {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");
    private static final String PKG = "dev.redstones.mediaplayerinfo.";

    /** One media session as the library reports it. Position and duration come in whole seconds. */
    record Session(String owner, String title, String artist, byte[] artwork, long positionS, long durationS,
                   boolean playing, Object handle) {
        boolean matches(String app, String otherTitle) {
            if (!norm(title).equals(norm(otherTitle))) {
                return false;
            }
            return app == null || app.isEmpty() || owner.isEmpty() || owner.equalsIgnoreCase(app);
        }
    }

    private static final Object LOCK = new Object();
    private static volatile int state; // 0 untried, 1 ready, -1 unavailable
    private static Object instance;
    private static Method getSessions;
    private static Method owner;
    private static Method media;
    private static Method title;
    private static Method artist;
    private static Method artwork;
    private static Method position;
    private static Method duration;
    private static Method playing;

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
            Class<?> api = Class.forName(PKG + "MediaPlayerInfo");
            Class<?> session = Class.forName(PKG + "IMediaSession");
            Class<?> info = Class.forName(PKG + "MediaInfo");
            // Kotlin "companion object Instance": a static field holding the system implementation
            instance = api.getField("Instance").get(null);
            getSessions = api.getMethod("getMediaSessions");
            owner = session.getMethod("getOwner");
            media = session.getMethod("getMedia");
            title = info.getMethod("getTitle");
            artist = info.getMethod("getArtist");
            artwork = info.getMethod("getArtworkPng");
            position = info.getMethod("getPosition");
            duration = info.getMethod("getDuration");
            playing = info.getMethod("getPlaying");
            getSessions.invoke(instance); // loads the DLL; fails here rather than in the middle of a poll
            LOG.info("MediaPlayerInfo is available for media sessions and cover art");
            return true;
        } catch (ClassNotFoundException e) {
            LOG.debug("MediaPlayerInfo is not bundled");
            return false;
        } catch (Throwable t) {
            Throwable cause = t instanceof java.lang.reflect.InvocationTargetException ite && ite.getCause() != null ? ite.getCause() : t;
            LOG.warn("MediaPlayerInfo could not start: {}", cause.toString());
            return false;
        }
    }

    /** Current sessions; empty when the library is missing or the call failed. */
    static List<Session> sessions() {
        if (!available()) {
            return List.of();
        }
        try {
            List<?> raw = (List<?>) getSessions.invoke(instance);
            List<Session> out = new ArrayList<>(raw.size());
            for (Object s : raw) {
                Object m = media.invoke(s);
                byte[] art = (byte[]) artwork.invoke(m);
                out.add(new Session(str(owner.invoke(s)), str(title.invoke(m)), str(artist.invoke(m)),
                        art == null ? new byte[0] : art, (Long) position.invoke(m), (Long) duration.invoke(m),
                        (Boolean) playing.invoke(m), s));
            }
            return out;
        } catch (Throwable t) {
            LOG.debug("MediaPlayerInfo poll failed", t);
            return List.of();
        }
    }

    /** Sends a control to a session; {@code method} is one of play, pause, playPause, next, previous. */
    static void command(Session session, String method) {
        try {
            session.handle().getClass().getMethod(method).invoke(session.handle());
        } catch (Throwable t) {
            LOG.debug("MediaPlayerInfo command {} failed", method, t);
        }
    }

    private static String str(Object o) {
        return o == null ? "" : o.toString();
    }

    static String norm(String s) {
        return s == null ? "" : s.strip().toLowerCase(Locale.ROOT);
    }
}
