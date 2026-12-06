package aquamarine.aquamarine2.client.media.lyrics;

import aquamarine.aquamarine2.client.media.Net;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * The lyric sources. Every method blocks, so they run on the lyrics fetch threads, all at once
 * (see {@link LyricsService}); each request has its own timeout and any failure simply means
 * "not found here". Ordered by how good their timing usually is:
 * <ul>
 *   <li><b>Better Lyrics</b> ({@code api.betterlyrics.org}): Apple Music TTML with word and syllable
 *       timing, the source of the Better Lyrics browser extension;</li>
 *   <li><b>LyricsPlus</b> (KPoe's open backend, several public mirrors): Apple / Musixmatch / Spotify
 *       lyrics as JSON with syllables;</li>
 *   <li><b>lrc.red</b>: a search over a large TTML archive keyed by ISRC, word or line timing;</li>
 *   <li><b>LRCLIB</b>: open database; its new Lyricsfile carries word timing, else synced LRC;</li>
 *   <li><b>NetEase</b>: large catalog with word-timed YRC, strong for Asian and Russian music;</li>
 *   <li><b>Unison</b> ({@code unison.betterlyrics.org}): community submitted word-synced TTML, used
 *       last and credited to its submitter, as the service asks.</li>
 * </ul>
 */
final class LyricsSources {
    static final String BETTER_LYRICS = "Better Lyrics";
    static final String LYRICS_PLUS = "LyricsPlus";
    static final String LRC_RED = "lrc.red";
    static final String LRCLIB = "LRCLIB";
    static final String NETEASE = "NetEase";
    static final String UNISON = "Unison";

    private static final long TIMEOUT_S = 8L;
    /** Public LyricsPlus backends; the first that answers is used. */
    private static final String[] LYRICS_PLUS_MIRRORS = {
            "https://lyricsplus.binimum.org",
            "https://lyricsplus.prjktla.workers.dev",
            "https://lyricsplus-seven.vercel.app",
            "https://lyrics-plus-backend.vercel.app",
    };

    private LyricsSources() {
    }

    /** Raw lyrics as delivered, kept in the cache and parsed with the track length when used. */
    record Found(String source, String format, String text) {
        static final String LRC = "lrc";
        static final String YRC = "yrc";
        static final String TTML = "ttml";
        static final String LYRICS_PLUS = "lyricsplus";
        static final String LYRICSFILE = "lyricsfile";
        static final String PLAIN = "plain";
        static final String INSTRUMENTAL = "instrumental";

        Lyrics parse(long durationMs) {
            try {
                return switch (format) {
                    case YRC -> LrcParser.parseYrc(text, source);
                    case LRC -> LrcParser.parseLrc(text, durationMs, source);
                    case TTML -> {
                        RichParsers.Parsed p = RichParsers.ttml(text, source);
                        yield p == null ? null : p.lyrics();
                    }
                    case LYRICS_PLUS -> {
                        RichParsers.Parsed p = RichParsers.lyricsPlus(text, source, null);
                        yield p == null ? null : p.lyrics();
                    }
                    case LYRICSFILE -> RichParsers.lyricsfile(text, source);
                    case PLAIN -> LrcParser.parsePlain(text, source);
                    default -> null;
                };
            } catch (RuntimeException e) {
                return null;
            }
        }

        /** Whether the format carries times at all (the parsed lyrics tell whether they really do). */
        boolean synced() {
            return !format.equals(PLAIN) && !format.equals(INSTRUMENTAL);
        }

        /** 3 word-timed, 2 line-timed, 1 plain, 0 unusable; an instrumental mark counts as 2. */
        int quality(long durationMs) {
            if (format.equals(INSTRUMENTAL)) {
                return 2;
            }
            Lyrics l = parse(durationMs);
            if (l == null || l.empty()) {
                return 0;
            }
            return l.synced() ? (l.wordTimed() ? 3 : 2) : 1;
        }
    }

    private static String get(String url, String... headers) throws Exception {
        return Net.getString(url, headers).get(TIMEOUT_S, TimeUnit.SECONDS);
    }

    /** Like {@link #get}, but any 4xx (Better Lyrics answers 401 for "no lyrics") is a plain miss. */
    private static String getOrMiss(String url, String... headers) throws Exception {
        try {
            return get(url, headers);
        } catch (ExecutionException e) {
            String m = String.valueOf(e.getCause() == null ? e.getMessage() : e.getCause().getMessage());
            if (m.startsWith("HTTP 4")) {
                return null;
            }
            throw e;
        }
    }

    private static String str(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        return e == null || e.isJsonNull() ? "" : e.getAsString();
    }

    private static long millis(JsonObject o, String key, double unit) {
        JsonElement e = o == null ? null : o.get(key);
        if (e == null || e.isJsonNull()) {
            return 0L;
        }
        try {
            return Math.round(e.getAsDouble() * unit);
        } catch (RuntimeException ex) {
            return 0L;
        }
    }

    /** Synced text checked against the track: lines must not run past its end. */
    private static boolean plausible(Found found, long durationMs) {
        if (!found.synced() || durationMs <= 0L) {
            return true;
        }
        Lyrics parsed = found.parse(durationMs);
        if (parsed == null) {
            return false;
        }
        if (!parsed.synced()) {
            return true;
        }
        // all-zero stamps are unsynced uploads dressed as synced
        return LrcParser.lastStart(parsed) > 0L && LrcParser.lastStart(parsed) <= durationMs + 3000L;
    }

    /** Whether the length a source states for its recording fits the playing one. */
    private static boolean lengthFits(long ourMs, long theirMs, long tolerance) {
        return ourMs <= 0L || theirMs <= 0L || Math.abs(ourMs - theirMs) <= tolerance;
    }

    // ------------------------------------------------------------------ LRCLIB

    private record LrclibEntry(String title, String artist, long durationMs, boolean instrumental, String synced, String plain,
                               String lyricsfile) {
        static LrclibEntry of(JsonObject o) {
            return new LrclibEntry(str(o, "trackName"), str(o, "artistName"), millis(o, "duration", 1000.0),
                    o.has("instrumental") && !o.get("instrumental").isJsonNull() && o.get("instrumental").getAsBoolean(),
                    str(o, "syncedLyrics"), str(o, "plainLyrics"), str(o, "lyricsfile"));
        }

        Found found() {
            if (instrumental) {
                return new Found(LRCLIB, Found.INSTRUMENTAL, "");
            }
            if (!lyricsfile.isBlank()) {
                Found f = new Found(LRCLIB, Found.LYRICSFILE, lyricsfile);
                Lyrics l = f.parse(durationMs);
                if (l != null && l.wordTimed()) {
                    return f;
                }
            }
            if (!synced.isBlank()) {
                return new Found(LRCLIB, Found.LRC, synced);
            }
            if (!plain.isBlank()) {
                return new Found(LRCLIB, Found.PLAIN, plain);
            }
            return null;
        }
    }

    /**
     * LRCLIB: the exact signature first; when that has no synced text (or misses), a search whose
     * results go through the matcher. Returns plain text only when nothing synced exists.
     */
    static Found lrclib(TrackQuery q) throws Exception {
        Found plainFallback = null;
        if (q.durationMs() > 0L) {
            String url = "https://lrclib.net/api/get?track_name=" + Net.encode(q.title()) + "&artist_name=" + Net.encode(q.artist())
                    + (q.album().isEmpty() ? "" : "&album_name=" + Net.encode(q.album()))
                    + "&duration=" + Math.round(q.durationMs() / 1000.0);
            String body = get(url);
            if (body != null) {
                LrclibEntry e = LrclibEntry.of(JsonParser.parseString(body).getAsJsonObject());
                if (TrackMatcher.matches(q, e.title, e.artist, e.durationMs)) {
                    Found f = e.found();
                    if (f != null && (f.synced() || f.format().equals(Found.INSTRUMENTAL)) && plausible(f, q.durationMs())) {
                        return f;
                    }
                    if (f != null && f.format().equals(Found.PLAIN)) {
                        plainFallback = f;
                    }
                }
            }
        }
        String url = "https://lrclib.net/api/search?track_name=" + Net.encode(searchTitle(q.title()))
                + "&artist_name=" + Net.encode(q.artist());
        String body = get(url);
        if (body == null) {
            return plainFallback;
        }
        List<LrclibEntry> matching = new ArrayList<>();
        for (JsonElement el : JsonParser.parseString(body).getAsJsonArray()) {
            LrclibEntry e = LrclibEntry.of(el.getAsJsonObject());
            if (TrackMatcher.matches(q, e.title, e.artist, e.durationMs)) {
                matching.add(e);
            }
        }
        if (matching.isEmpty()) {
            return plainFallback;
        }
        if (q.durationMs() <= 0L && !unambiguous(matching.stream().map(LrclibEntry::durationMs).toList())) {
            // no length to tell versions apart and the catalog has several: not sure, show nothing
            return null;
        }
        matching.sort(Comparator.comparingLong(e -> q.durationMs() > 0L ? Math.abs(e.durationMs - q.durationMs()) : 0L));
        for (LrclibEntry e : matching) {
            Found f = e.found();
            if (f != null && f.synced() && plausible(f, q.durationMs())) {
                return f;
            }
        }
        for (LrclibEntry e : matching) {
            Found f = e.found();
            if (f != null && f.format().equals(Found.INSTRUMENTAL)) {
                return f;
            }
        }
        if (plainFallback != null) {
            return plainFallback;
        }
        for (LrclibEntry e : matching) {
            Found f = e.found();
            if (f != null) {
                return f;
            }
        }
        return null;
    }

    /** The title as a search term: its core plus the version markers, without "(Official Video)" and such. */
    static String searchTitle(String title) {
        String core = TrackMatcher.core(title);
        StringBuilder b = new StringBuilder(core);
        for (String m : TrackMatcher.markers(title)) {
            if (!(" " + core + " ").contains(" " + m + " ")) {
                b.append(' ').append(m);
            }
        }
        return b.toString();
    }

    private static boolean unambiguous(List<Long> durations) {
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        for (long d : durations) {
            if (d <= 0L) {
                continue;
            }
            min = Math.min(min, d);
            max = Math.max(max, d);
        }
        return min == Long.MAX_VALUE || max - min <= 3000L;
    }

    // ------------------------------------------------------------------ NetEase

    private static final String[] NETEASE_HEADERS = {
            "Referer", "https://music.163.com/",
            "Cookie", "appver=2.0.2; os=pc",
    };

    /** NetEase Cloud Music: word-timed YRC when present, otherwise its LRC. */
    static Found netease(TrackQuery q) throws Exception {
        String form = "s=" + Net.encode(q.artist() + " " + searchTitle(q.title())) + "&type=1&limit=10&offset=0";
        String body = Net.post("https://music.163.com/api/cloudsearch/pc", form,
                        "Referer", NETEASE_HEADERS[1], "Cookie", NETEASE_HEADERS[3],
                        "Content-Type", "application/x-www-form-urlencoded")
                .get(TIMEOUT_S, TimeUnit.SECONDS);
        if (body == null) {
            return null;
        }
        JsonObject root = JsonParser.parseString(body).getAsJsonObject();
        JsonObject result = root.has("result") && root.get("result").isJsonObject() ? root.getAsJsonObject("result") : null;
        if (result == null || !result.has("songs") || !result.get("songs").isJsonArray()) {
            return null;
        }
        long bestId = -1L;
        long bestDiff = Long.MAX_VALUE;
        for (JsonElement el : result.getAsJsonArray("songs")) {
            JsonObject song = el.getAsJsonObject();
            StringBuilder artists = new StringBuilder();
            JsonArray ar = song.has("ar") && song.get("ar").isJsonArray() ? song.getAsJsonArray("ar") : new JsonArray();
            for (JsonElement a : ar) {
                if (!artists.isEmpty()) {
                    artists.append(", ");
                }
                artists.append(str(a.getAsJsonObject(), "name"));
            }
            long dur = millis(song, "dt", 1.0);
            if (TrackMatcher.matches(q, str(song, "name"), artists.toString(), dur)) {
                long diff = q.durationMs() > 0L ? Math.abs(dur - q.durationMs()) : 0L;
                if (diff < bestDiff) {
                    bestDiff = diff;
                    bestId = song.get("id").getAsLong();
                }
            }
        }
        if (bestId < 0L) {
            return null;
        }
        String lyric = get("https://music.163.com/api/song/lyric/v1?id=" + bestId + "&lv=-1&tv=-1&yv=-1&rv=-1&kv=-1",
                "Referer", NETEASE_HEADERS[1], "Cookie", NETEASE_HEADERS[3]);
        if (lyric == null) {
            return null;
        }
        JsonObject lr = JsonParser.parseString(lyric).getAsJsonObject();
        if (lr.has("pureMusic") && !lr.get("pureMusic").isJsonNull() && lr.get("pureMusic").getAsBoolean()) {
            return new Found(NETEASE, Found.INSTRUMENTAL, "");
        }
        String yrc = lr.has("yrc") && lr.get("yrc").isJsonObject() ? str(lr.getAsJsonObject("yrc"), "lyric") : "";
        if (!yrc.isBlank()) {
            Found f = new Found(NETEASE, Found.YRC, yrc);
            if (f.parse(q.durationMs()) != null && plausible(f, q.durationMs())) {
                return f;
            }
        }
        String lrc = lr.has("lrc") && lr.get("lrc").isJsonObject() ? str(lr.getAsJsonObject("lrc"), "lyric") : "";
        if (!lrc.isBlank()) {
            Found f = new Found(NETEASE, Found.LRC, lrc);
            // NetEase marks unsynced uploads with all-zero stamps
            Lyrics parsed = f.parse(q.durationMs());
            if (parsed != null && LrcParser.lastStart(parsed) > 0L && plausible(f, q.durationMs())) {
                return f;
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ Better Lyrics

    /** Better Lyrics' own API: Apple Music TTML for the exact title/artist/album/length. */
    static Found betterLyrics(TrackQuery q) throws Exception {
        String url = "https://api.betterlyrics.org/getLyrics?s=" + Net.encode(q.title()) + "&a=" + Net.encode(q.artist())
                + (q.album().isEmpty() ? "" : "&al=" + Net.encode(q.album()))
                + (q.durationMs() > 0L ? "&d=" + Math.round(q.durationMs() / 1000.0) : "");
        String body = getOrMiss(url);
        if (body == null || body.isBlank()) {
            return null;
        }
        JsonObject o = JsonParser.parseString(body).getAsJsonObject();
        String ttml = str(o, "ttml");
        if (ttml.isBlank()) {
            return null;
        }
        return checkedTtml(BETTER_LYRICS, ttml, q);
    }

    /** TTML whose stated length fits the track and whose lines stay inside it. */
    private static Found checkedTtml(String source, String ttml, TrackQuery q) {
        RichParsers.Parsed p = RichParsers.ttml(ttml, source);
        if (p == null || !lengthFits(q.durationMs(), p.durationMs(), 10_000L)) {
            return null;
        }
        Found f = new Found(source, Found.TTML, ttml);
        return plausible(f, q.durationMs()) ? f : null;
    }

    // ------------------------------------------------------------------ LyricsPlus

    /** LyricsPlus: the first mirror that answers; its metadata must name the same song. */
    static Found lyricsPlus(TrackQuery q, java.util.function.BooleanSupplier cancelled) throws Exception {
        String query = "/v2/lyrics/get?title=" + Net.encode(q.title()) + "&artist=" + Net.encode(q.artist())
                + (q.album().isEmpty() ? "" : "&album=" + Net.encode(q.album()))
                + (q.durationMs() > 0L ? "&duration=" + Math.round(q.durationMs() / 1000.0) : "");
        Exception last = null;
        for (String mirror : LYRICS_PLUS_MIRRORS) {
            if (cancelled.getAsBoolean()) {
                return null;
            }
            String body;
            try {
                body = getOrMiss(mirror + query);
            } catch (Exception e) {
                last = e; // down or rate limited: next mirror
                continue;
            }
            if (body == null || body.isBlank()) {
                return null; // a working mirror without this song: the others share its data
            }
            String[] meta = new String[2];
            RichParsers.Parsed p = RichParsers.lyricsPlus(body, LYRICS_PLUS, meta);
            if (p == null) {
                return null;
            }
            if (!meta[0].isEmpty() && !TrackMatcher.looselyMatches(q, meta[0], meta[1])) {
                return null;
            }
            Found f = new Found(LYRICS_PLUS, Found.LYRICS_PLUS, body);
            return plausible(f, q.durationMs()) ? f : null;
        }
        if (last != null) {
            throw last;
        }
        return null;
    }

    // ------------------------------------------------------------------ lrc.red

    private static final String[] LRC_RED_HEADERS = {"User-Agent", "BetterLyrics/1.0"};

    /** lrc.red: search, keep entries with the same names and length, fetch the best one's TTML. */
    static Found lrcRed(TrackQuery q) throws Exception {
        String body = getOrMiss("https://lrc.red/api/v1?q=" + Net.encode(q.artist() + " " + searchTitle(q.title())), LRC_RED_HEADERS);
        if (body == null || body.isBlank()) {
            return null;
        }
        JsonObject root = JsonParser.parseString(body).getAsJsonObject();
        if (!root.has("results") || !root.get("results").isJsonArray()) {
            return null;
        }
        record Hit(String url, int rank, long diff) {
        }
        List<Hit> hits = new ArrayList<>();
        for (JsonElement el : root.getAsJsonArray("results")) {
            JsonObject r = el.getAsJsonObject();
            long dur = millis(r, "duration", 1000.0);
            String url = str(r, "lyricsUrl");
            if (url.isEmpty() || !lengthFits(q.durationMs(), dur, 8000L)
                    || !TrackMatcher.looselyMatches(q, str(r, "track_name"), str(r, "artist_name"))) {
                continue;
            }
            String timing = str(r, "timing_type");
            int rank = timing.equalsIgnoreCase("word") ? 0 : timing.equalsIgnoreCase("line") ? 1 : 2;
            hits.add(new Hit(url, rank, q.durationMs() > 0L && dur > 0L ? Math.abs(dur - q.durationMs()) : 0L));
        }
        hits.sort(Comparator.comparingInt(Hit::rank).thenComparingLong(Hit::diff));
        for (int i = 0; i < Math.min(3, hits.size()); i++) {
            String ttml = getOrMiss(hits.get(i).url(), LRC_RED_HEADERS);
            if (ttml != null && !ttml.isBlank()) {
                Found f = checkedTtml(LRC_RED, ttml, q);
                if (f != null) {
                    return f;
                }
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ Unison

    /** Unison: community TTML; the submitter is credited in the source line. */
    static Found unison(TrackQuery q) throws Exception {
        String url = "https://unison.betterlyrics.org/lyrics?song=" + Net.encode(q.title()) + "&artist=" + Net.encode(q.artist())
                + (q.album().isEmpty() ? "" : "&album=" + Net.encode(q.album()))
                + (q.durationMs() > 0L ? "&duration=" + Math.round(q.durationMs() / 1000.0) : "");
        String body = getOrMiss(url);
        if (body == null || body.isBlank()) {
            return null;
        }
        JsonObject root = JsonParser.parseString(body).getAsJsonObject();
        if (root.has("success") && !root.get("success").getAsBoolean() || !root.has("data") || !root.get("data").isJsonObject()) {
            return null;
        }
        JsonObject d = root.getAsJsonObject("data");
        if (!TrackMatcher.looselyMatches(q, str(d, "song"), str(d, "artist"))) {
            return null;
        }
        String lyrics = str(d, "lyrics");
        String format = str(d, "format").toLowerCase(java.util.Locale.ROOT);
        String by = d.has("submitter") && d.get("submitter").isJsonObject() ? str(d.getAsJsonObject("submitter"), "displayName") : "";
        String source = by.isBlank() ? UNISON : UNISON + " · " + by;
        Found f;
        if (format.contains("ttml") || lyrics.stripLeading().startsWith("<")) {
            f = checkedTtml(source, lyrics, q);
        } else if (format.contains("lrc") || lyrics.contains("[")) {
            f = new Found(source, Found.LRC, lyrics);
            f = plausible(f, q.durationMs()) ? f : null;
        } else {
            f = null;
        }
        return f;
    }
}
