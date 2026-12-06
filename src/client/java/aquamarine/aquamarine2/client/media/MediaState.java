package aquamarine.aquamarine2.client.media;

/**
 * One sample of the system's current media session. The position was read at {@link #sampledAt}
 * ({@link System#nanoTime()}); while playing it is walked forward locally, so the backends only
 * have to report changes and the occasional drift correction.
 *
 * @param app        player as the system names it (process, AUMID or MPRIS bus name)
 * @param durationMs 0 when the player does not report a length (live streams, some browsers)
 * @param rate       playback speed, 1 = normal
 */
public record MediaState(String app, String title, String artist, String album, long durationMs,
                         long positionMs, long sampledAt, boolean playing, double rate) {

    public static final MediaState NONE = new MediaState("", "", "", "", 0L, 0L, 0L, false, 1.0);

    public boolean present() {
        return !title.isEmpty();
    }

    /** Position right now, walked forward from the sample while playing and kept inside the track. */
    public long positionNow() {
        long pos = positionMs;
        if (playing) {
            pos += (long) ((System.nanoTime() - sampledAt) / 1.0e6 * rate);
        }
        if (durationMs > 0L) {
            pos = Math.min(pos, durationMs);
        }
        return Math.max(0L, pos);
    }

    /** Identity of the track: changes start a new lyrics lookup and a new artwork. */
    public String trackKey() {
        return app + '\u001f' + title + '\u001f' + artist + '\u001f' + album;
    }

    public MediaState withPosition(long ms, long at) {
        return new MediaState(app, title, artist, album, durationMs, ms, at, playing, rate);
    }

    public MediaState withPlaying(boolean value, long at) {
        return new MediaState(app, title, artist, album, durationMs, positionNow(), at, value, rate);
    }

    /** Readable player name for the header: "Spotify", "Chrome", "Яндекс Музыка" and so on. */
    public String appName() {
        return appName(app);
    }

    public static String appName(String app) {
        if (app == null || app.isEmpty()) {
            return "";
        }
        String a = app.toLowerCase(java.util.Locale.ROOT);
        if (a.contains("spotify")) return "Spotify";
        if (a.contains("yandex")) return "Яндекс Музыка";
        if (a.contains("chrome")) return "Chrome";
        if (a.contains("msedge") || a.contains("microsoftedge")) return "Edge";
        if (a.contains("firefox") || a.equals("308046b0af4a39cb")) return "Firefox";
        if (a.contains("opera")) return "Opera";
        if (a.contains("brave")) return "Brave";
        if (a.contains("vivaldi")) return "Vivaldi";
        if (a.contains("zunemusic") || a.contains("media.player")) return "Медиаплеер";
        if (a.contains("applemusic") || a.contains("itunes")) return "Apple Music";
        if (a.contains("deezer")) return "Deezer";
        if (a.contains("tidal")) return "TIDAL";
        if (a.contains("soundcloud")) return "SoundCloud";
        if (a.contains("aimp")) return "AIMP";
        if (a.contains("foobar")) return "foobar2000";
        if (a.contains("vlc")) return "VLC";
        if (a.contains("telegram")) return "Telegram";
        if (a.contains("discord")) return "Discord";
        if (a.contains("youtube")) return "YouTube";
        if (a.contains("vk")) return "VK Музыка";
        // "org.mpris.MediaPlayer2.foo.instance123" / "Foo.exe" / "Company.Foo_hash!App"
        String name = app;
        int bang = name.indexOf('!');
        if (bang > 0) {
            name = name.substring(bang + 1);
        }
        if (name.endsWith(".exe")) {
            name = name.substring(0, name.length() - 4);
        }
        int dot = name.lastIndexOf('.');
        if (dot >= 0 && dot < name.length() - 1) {
            name = name.substring(dot + 1);
        }
        name = name.replaceAll("instance\\d+$", "");
        return name.isEmpty() ? app : Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
