package zombie.client.media.lyrics;

import zombie.client.media.Net;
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
 *   <li><b>Musixmatch</b> (the desktop app's API with an anonymous token): the largest catalog,
 *       word timing (richsync) where it exists, else line-synced subtitles;</li>
 *   <li><b>Kugou</b>: huge catalog of word-timed KRC, also strong for Russian and Asian music;</li>
 *   <li><b>QQ Music</b>: line-synced LRC, another large catalog;</li>
 *   <li><b>Unison</b> ({@code unison.betterlyrics.org}): community submitted word-synced TTML, used
 *       last and credited to its submitter, as the service asks.</li>
 * </ul>
 * Several of them search by free text, so lesser-known songs are found even when the player's
 * metadata is written a little differently from the catalog's.
 */
final class LyricsSources {
    static final String BETTER_LYRICS = "Better Lyrics";
    static final String LYRICS_PLUS = "LyricsPlus";
    static final String LRC_RED = "lrc.red";
    static final String LRCLIB = "LRCLIB";
    static final String NETEASE = "NetEase";
    static final String UNISON = "Unison";
    static final String MUSIXMATCH = "Musixmatch";
    static final String KUGOU = "Kugou";
    static final String QQ = "QQ Music";
    static final String MEGALOBIZ = "Megalobiz";
    static final String GENIUS = "Genius";
    static final String LYRICS_OVH = "lyrics.ovh";
    /** Sites that serve pages to browsers only. */
    static final String[] BROWSER = {"User-Agent",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0 Safari/537.36",
            "Accept", "text/html,application/xhtml+xml,application/json;q=0.9,*/*;q=0.8"};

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
    record Found(String source, String format, String text, long lengthMs, Retime retime) {
        Found(String source, String format, String text) {
            this(source, format, text, 0L, null);
        }

        /** The same lyrics with the length of the recording they belong to, as the source states it. */
        Found withLength(long ms) {
            return new Found(source, format, text, ms, retime);
        }

        /** The original's lyrics moved onto the edited upload the reading asked for. */
        Found retimed(TrackQuery q) {
            return q.edited() ? new Found(source, format, text, lengthMs, Retime.of(q, lengthMs)) : this;
        }

        static final String LRC = "lrc";
        static final String YRC = "yrc";
        static final String TTML = "ttml";
        static final String LYRICS_PLUS = "lyricsplus";
        static final String LYRICSFILE = "lyricsfile";
        static final String PLAIN = "plain";
        static final String INSTRUMENTAL = "instrumental";
        static final String KRC = "krc";
        static final String RICHSYNC = "richsync";

        Lyrics parse(long durationMs) {
            if (retime == null) {
                return parseRaw(durationMs);
            }
            return retime.apply(parseRaw(retime.parseLengthMs()));
        }

        private Lyrics parseRaw(long durationMs) {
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
                    case KRC -> MoreParsers.krc(text, source);
                    case RICHSYNC -> MoreParsers.richsync(text, source);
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
        // all-zero stamps are unsynced uploads dressed as synced; reject truncated/wrong-length lyrics too
        long last = LrcParser.lastStart(parsed);
        if (last <= 0L || last > durationMs + 3000L) {
            return false;
        }
        return durationMs < 45_000L || last >= (long) (durationMs * 0.35);
    }

    /** How far a catalog length is from the one wanted, for picking among versions. */
    private static long distance(TrackQuery q, long theirMs) {
        long want = q.expectedOriginalMs();
        return want > 0L && theirMs > 0L ? Math.abs(theirMs - want) : 0L;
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
        if (q.durationMs() > 0L && !q.artist().isBlank()) {
            String url = "https://lrclib.net/api/get?track_name=" + Net.encode(q.title()) + "&artist_name=" + Net.encode(q.artist())
                    + (q.album().isEmpty() ? "" : "&album_name=" + Net.encode(q.album()))
                    + "&duration=" + Math.round(q.durationMs() / 1000.0);
            String body = get(url);
            if (body != null) {
                LrclibEntry e = LrclibEntry.of(JsonParser.parseString(body).getAsJsonObject());
                if (TrackMatcher.matches(q, e.title, e.artist, e.durationMs)) {
                    Found f = e.found();
                    if (f != null && (f.synced() || f.format().equals(Found.INSTRUMENTAL)) && plausible(f, q.durationMs())) {
                        return f.withLength(e.durationMs);
                    }
                    if (f != null && f.format().equals(Found.PLAIN)) {
                        plainFallback = f;
                    }
                }
            }
        }
        List<LrclibEntry> matching = new ArrayList<>();
        if (!q.artist().isBlank()) {
            lrclibSearch("https://lrclib.net/api/search?track_name=" + Net.encode(searchTitle(q.title()))
                    + "&artist_name=" + Net.encode(q.artist()), q, matching);
        }
        if (matching.isEmpty()) {
            // free text over title, artist and album: forgiving about how the names are written
            lrclibSearch("https://lrclib.net/api/search?q=" + Net.encode((q.artist() + " " + searchTitle(q.title())).trim()), q, matching);
        }
        if (matching.isEmpty() && !q.artist().isBlank()) {
            // the catalog may write the artist in another script: the title alone, the matcher decides
            lrclibSearch("https://lrclib.net/api/search?track_name=" + Net.encode(searchTitle(q.title())), q, matching);
        }
        if (matching.isEmpty()) {
            return plainFallback;
        }
        if (q.durationMs() <= 0L && !q.edited() && !unambiguous(matching)) {
            // no length to tell different songs apart: not sure, show nothing
            return null;
        }
        matching.sort(Comparator.comparingLong(e -> distance(q, e.durationMs)));
        for (LrclibEntry e : matching) {
            Found f = e.found();
            if (f != null && f.synced() && plausible(f, q.durationMs())) {
                return f.withLength(e.durationMs);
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

    private static void lrclibSearch(String url, TrackQuery q, List<LrclibEntry> into) throws Exception {
        String body = get(url);
        if (body == null || body.isBlank()) {
            return;
        }
        JsonElement root = JsonParser.parseString(body);
        if (!root.isJsonArray()) {
            return;
        }
        for (JsonElement el : root.getAsJsonArray()) {
            LrclibEntry e = LrclibEntry.of(el.getAsJsonObject());
            if (TrackMatcher.matches(q, e.title, e.artist, e.durationMs)) {
                into.add(e);
            }
        }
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

    private static boolean unambiguous(List<LrclibEntry> entries) {
        if (entries.isEmpty()) {
            return true;
        }
        String firstArtist = entries.get(0).artist;
        String firstCore = TrackMatcher.core(entries.get(0).title);
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        boolean sameSong = true;
        for (LrclibEntry e : entries) {
            if (!TrackMatcher.artistMatches(firstArtist, e.artist) || !TrackMatcher.sameCore(firstCore, e.title)) {
                sameSong = false;
            }
            if (e.durationMs <= 0L) {
                continue;
            }
            min = Math.min(min, e.durationMs);
            max = Math.max(max, e.durationMs);
        }
        // Allow multiple releases (e.g. single vs album) of the exact same artist + title, or entries within 3s.
        return sameSong || min == Long.MAX_VALUE || max - min <= 3000L;
    }

    // ------------------------------------------------------------------ NetEase

    private static final String[] NETEASE_HEADERS = {
            "Referer", "https://music.163.com/",
            "Cookie", "appver=2.0.2; os=pc",
    };

    /** NetEase Cloud Music: word-timed YRC when present, otherwise its LRC. */
    static Found netease(TrackQuery q) throws Exception {
        Found f = netease(q, (q.artist() + " " + searchTitle(q.title())).trim());
        if (f == null && !q.artist().isBlank()) {
            // catalogs often spell the artist differently (another script, a different romanization)
            f = netease(q, searchTitle(q.title()));
        }
        return f;
    }

    private static Found netease(TrackQuery q, String keyword) throws Exception {
        String form = "s=" + Net.encode(keyword) + "&type=1&limit=20&offset=0";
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
        long bestDur = 0L;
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
                long diff = distance(q, dur);
                if (diff < bestDiff) {
                    bestDiff = diff;
                    bestDur = dur;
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
            return new Found(NETEASE, Found.INSTRUMENTAL, "").withLength(bestDur);
        }
        String yrc = lr.has("yrc") && lr.get("yrc").isJsonObject() ? str(lr.getAsJsonObject("yrc"), "lyric") : "";
        if (!yrc.isBlank()) {
            Found f = new Found(NETEASE, Found.YRC, yrc).withLength(bestDur);
            if (f.parse(q.durationMs()) != null && plausible(f, q.durationMs())) {
                return f;
            }
        }
        String lrc = lr.has("lrc") && lr.get("lrc").isJsonObject() ? str(lr.getAsJsonObject("lrc"), "lyric") : "";
        if (!lrc.isBlank()) {
            Found f = new Found(NETEASE, Found.LRC, lrc).withLength(bestDur);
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
        if (p == null || !q.lengthFits(p.durationMs(), 4_000L)) {
            return null;
        }
        // If TTML omits its total duration, apply a stricter sanity check so a short wrong song cannot sneak through
        if (p.durationMs() <= 0L && q.durationMs() >= 45_000L && p.lyrics() != null && p.lyrics().synced()) {
            long last = LrcParser.lastStart(p.lyrics());
            if (p.lyrics().lines().size() < 6 || last < (long) (q.durationMs() * 0.50)) {
                return null;
            }
        }
        Found f = new Found(source, Found.TTML, ttml).withLength(p.durationMs());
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
            if (p == null || !q.lengthFits(p.durationMs(), 4_000L)) {
                return null;
            }
            if (!meta[0].isEmpty() && !TrackMatcher.looselyMatches(q, meta[0], meta[1])) {
                return null;
            }
            Found f = new Found(LYRICS_PLUS, Found.LYRICS_PLUS, body).withLength(p.durationMs());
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
            if (url.isEmpty() || !q.lengthFits(dur, 8000L)
                    || !TrackMatcher.looselyMatches(q, str(r, "track_name"), str(r, "artist_name"))) {
                continue;
            }
            String timing = str(r, "timing_type");
            int rank = timing.equalsIgnoreCase("word") ? 0 : timing.equalsIgnoreCase("line") ? 1 : 2;
            hits.add(new Hit(url, rank, distance(q, dur)));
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

    // ------------------------------------------------------------------ Musixmatch

    private static final String MXM = "https://apic-desktop.musixmatch.com/ws/1.1/";
    private static final String MXM_APP = "app_id=web-desktop-app-v1.0";
    private static final String[] MXM_HEADERS = {"Cookie", "AWSELBCORS=0; AWSELB=0", "Origin", "musixmatch.com"};
    private static final long MXM_TOKEN_TTL_MS = 6L * 3600 * 1000;
    private static volatile String mxmToken;
    private static volatile long mxmTokenAt;
    private static volatile long mxmBlockedUntil;

    /** An anonymous user token of the desktop app, fetched once and kept for a few hours. */
    private static synchronized String mxmToken(boolean renew) throws Exception {
        long now = System.currentTimeMillis();
        if (!renew && mxmToken != null && now - mxmTokenAt < MXM_TOKEN_TTL_MS) {
            return mxmToken;
        }
        if (now < mxmBlockedUntil) {
            return null;
        }
        String body = get(MXM + "token.get?" + MXM_APP + "&user_language=en&t=" + now, MXM_HEADERS);
        JsonObject message = body == null ? null : obj(JsonParser.parseString(body), "message");
        JsonObject b = obj(message, "body");
        String token = str(b, "user_token");
        if (token.isEmpty() || token.startsWith("UpgradeOnly")) {
            // rate limited or asked for a captcha: leave it alone for a while
            mxmBlockedUntil = now + 10L * 60 * 1000;
            mxmToken = null;
            return null;
        }
        mxmToken = token;
        mxmTokenAt = now;
        return token;
    }

    private static JsonObject obj(JsonElement e, String key) {
        if (e == null || !e.isJsonObject()) {
            return null;
        }
        JsonElement v = e.getAsJsonObject().get(key);
        return v != null && v.isJsonObject() ? v.getAsJsonObject() : null;
    }

    private static int mxmStatus(JsonObject message) {
        JsonObject header = obj(message, "header");
        JsonElement code = header == null ? null : header.get("status_code");
        return code == null || code.isJsonNull() ? 0 : code.getAsInt();
    }

    /** Musixmatch: the matcher picks the recording; word timing (richsync) if it has it, else synced subtitles. */
    static Found musixmatch(TrackQuery q) throws Exception {
        if (q.artist().isBlank()) {
            return null;
        }
        for (int attempt = 0; attempt < 2; attempt++) {
            String token = mxmToken(attempt > 0);
            if (token == null) {
                return null;
            }
            long sec = Math.round(q.durationMs() / 1000.0);
            String url = MXM + "macro.subtitles.get?format=json&namespace=lyrics_richsynched&subtitle_format=lrc&" + MXM_APP
                    + "&q_track=" + Net.encode(TrackMatcher.cleanTitle(q.title())) + "&q_artist=" + Net.encode(q.artist())
                    + "&q_artists=" + Net.encode(q.artist()) + "&q_album=" + Net.encode(q.album())
                    + (sec > 0 ? "&q_duration=" + sec + "&f_subtitle_length=" + sec + "&f_subtitle_length_max_deviation=4" : "")
                    + "&usertoken=" + Net.encode(token);
            String body = getOrMiss(url, MXM_HEADERS);
            if (body == null) {
                return null;
            }
            JsonObject message = obj(JsonParser.parseString(body), "message");
            if (mxmStatus(message) == 401) {
                continue; // the token expired: get a new one once
            }
            JsonObject calls = obj(obj(message, "body"), "macro_calls");
            JsonObject trackMsg = obj(obj(calls, "matcher.track.get"), "message");
            if (mxmStatus(trackMsg) == 401) {
                continue;
            }
            JsonObject track = obj(obj(trackMsg, "body"), "track");
            if (track == null) {
                return null;
            }
            long len = millis(track, "track_length", 1000.0);
            if (!TrackMatcher.looselyMatches(q, str(track, "track_name"), str(track, "artist_name"))
                    || !q.lengthFits(len, 6000L)) {
                return null;
            }
            if (track.has("instrumental") && !track.get("instrumental").isJsonNull() && track.get("instrumental").getAsInt() == 1) {
                return new Found(MUSIXMATCH, Found.INSTRUMENTAL, "").withLength(len);
            }
            boolean rich = track.has("has_richsync") && !track.get("has_richsync").isJsonNull() && track.get("has_richsync").getAsInt() == 1;
            if (rich) {
                String id = str(track, "commontrack_id");
                String rurl = MXM + "track.richsync.get?format=json&subtitle_format=mxm&" + MXM_APP + "&commontrack_id=" + Net.encode(id)
                        + (sec > 0 ? "&f_subtitle_length=" + sec + "&q_duration=" + sec : "") + "&usertoken=" + Net.encode(token);
                try {
                    String rb = getOrMiss(rurl, MXM_HEADERS);
                    JsonObject rm = rb == null ? null : obj(JsonParser.parseString(rb), "message");
                    String rich2 = str(obj(obj(rm, "body"), "richsync"), "richsync_body");
                    if (!rich2.isBlank()) {
                        Found f = new Found(MUSIXMATCH, Found.RICHSYNC, rich2).withLength(len);
                        if (f.parse(q.durationMs()) != null && plausible(f, q.durationMs())) {
                            return f;
                        }
                    }
                } catch (Exception e) {
                    // the subtitles below still do
                }
            }
            JsonObject subMsg = obj(obj(calls, "track.subtitles.get"), "message");
            JsonObject subBody = obj(subMsg, "body");
            JsonElement list = subBody == null ? null : subBody.get("subtitle_list");
            if (list != null && list.isJsonArray() && !list.getAsJsonArray().isEmpty()) {
                JsonObject sub = obj(list.getAsJsonArray().get(0), "subtitle");
                String lrc = str(sub, "subtitle_body");
                if (!lrc.isBlank()) {
                    Found f = new Found(MUSIXMATCH, Found.LRC, lrc).withLength(len);
                    if (plausible(f, q.durationMs())) {
                        return f;
                    }
                }
            }
            return null;
        }
        return null;
    }

    // ------------------------------------------------------------------ Kugou

    /** Kugou: its lyric search by keyword and length, then word-timed KRC (or its LRC). */
    static Found kugou(TrackQuery q) throws Exception {
        String keyword = q.artist().isBlank() ? TrackMatcher.cleanTitle(q.title())
                : q.artist() + " - " + TrackMatcher.cleanTitle(q.title());
        String url = "https://lyrics.kugou.com/search?ver=1&man=yes&client=pc&keyword=" + Net.encode(keyword)
                + (q.durationMs() > 0L ? "&duration=" + q.durationMs() : "") + "&hash=";
        String body = getOrMiss(url);
        if (body == null || body.isBlank()) {
            return null;
        }
        JsonElement root = JsonParser.parseString(body);
        JsonElement cand = root.isJsonObject() ? root.getAsJsonObject().get("candidates") : null;
        if (cand == null || !cand.isJsonArray()) {
            return null;
        }
        record Hit(String id, String key, long diff, long dur) {
        }
        List<Hit> hits = new ArrayList<>();
        for (JsonElement el : cand.getAsJsonArray()) {
            if (!el.isJsonObject()) {
                continue;
            }
            JsonObject c = el.getAsJsonObject();
            long dur = millis(c, "duration", 1.0);
            String song = str(c, "song");
            String singer = str(c, "singer");
            boolean named = !song.isBlank();
            boolean fits = named ? TrackMatcher.looselyMatches(q, song, singer) && q.lengthFits(dur, 5000L)
                    // an unnamed candidate is trusted only on a nearly exact length
                    : q.durationMs() > 0L && dur > 0L && Math.abs(dur - q.durationMs()) <= 1500L;
            if (fits && !str(c, "id").isEmpty()) {
                hits.add(new Hit(str(c, "id"), str(c, "accesskey"), distance(q, dur), dur));
            }
        }
        hits.sort(Comparator.comparingLong(Hit::diff));
        for (int i = 0; i < Math.min(2, hits.size()); i++) {
            Hit h = hits.get(i);
            String base = "https://lyrics.kugou.com/download?ver=1&client=pc&id=" + Net.encode(h.id) + "&accesskey=" + Net.encode(h.key)
                    + "&charset=utf8&fmt=";
            String krc = getOrMiss(base + "krc");
            if (krc != null && !krc.isBlank()) {
                String text = MoreParsers.decryptKrc(str(JsonParser.parseString(krc).getAsJsonObject(), "content"));
                if (text != null) {
                    Found f = new Found(KUGOU, Found.KRC, text).withLength(h.dur);
                    if (f.parse(q.durationMs()) != null && plausible(f, q.durationMs())) {
                        return f;
                    }
                }
            }
            String lrc = getOrMiss(base + "lrc");
            if (lrc != null && !lrc.isBlank()) {
                String content = str(JsonParser.parseString(lrc).getAsJsonObject(), "content");
                if (!content.isBlank()) {
                    String text = new String(java.util.Base64.getDecoder().decode(content.trim()), java.nio.charset.StandardCharsets.UTF_8);
                    Found f = new Found(KUGOU, Found.LRC, text.startsWith("\uFEFF") ? text.substring(1) : text).withLength(h.dur);
                    Lyrics parsed = f.parse(q.durationMs());
                    if (parsed != null && parsed.synced() && LrcParser.lastStart(parsed) > 0L && plausible(f, q.durationMs())) {
                        return f;
                    }
                }
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ QQ Music

    private static final String[] QQ_HEADERS = {"Referer", "https://y.qq.com/portal/player.html"};

    /** QQ Music: search the catalog, then the song's synced LRC. */
    static Found qq(TrackQuery q) throws Exception {
        String keyword = (q.artist() + " " + TrackMatcher.cleanTitle(q.title())).trim();
        String url = "https://c.y.qq.com/soso/fcgi-bin/client_search_cp?format=json&p=1&n=15&new_json=1&cr=1&w=" + Net.encode(keyword);
        String body = getOrMiss(url, QQ_HEADERS);
        if (body == null || body.isBlank()) {
            return null;
        }
        body = unwrapJsonp(body);
        JsonObject song = obj(obj(JsonParser.parseString(body), "data"), "song");
        JsonElement list = song == null ? null : song.get("list");
        if (list == null || !list.isJsonArray()) {
            return null;
        }
        String bestMid = null;
        long bestDur = 0L;
        long bestDiff = Long.MAX_VALUE;
        for (JsonElement el : list.getAsJsonArray()) {
            if (!el.isJsonObject()) {
                continue;
            }
            JsonObject s = el.getAsJsonObject();
            StringBuilder artists = new StringBuilder();
            JsonElement singers = s.get("singer");
            if (singers != null && singers.isJsonArray()) {
                for (JsonElement a : singers.getAsJsonArray()) {
                    if (!artists.isEmpty()) {
                        artists.append(", ");
                    }
                    artists.append(str(a.isJsonObject() ? a.getAsJsonObject() : null, "name"));
                }
            }
            String name = str(s, "name").isEmpty() ? str(s, "title") : str(s, "name");
            long dur = millis(s, "interval", 1000.0);
            if (TrackMatcher.matches(q, name, artists.toString(), dur)) {
                long diff = distance(q, dur);
                if (diff < bestDiff) {
                    bestDiff = diff;
                    bestDur = dur;
                    bestMid = str(s, "mid");
                }
            }
        }
        if (bestMid == null || bestMid.isEmpty()) {
            return null;
        }
        String lyric = getOrMiss("https://c.y.qq.com/lyric/fcgi-bin/fcg_query_lyric_new.fcg?format=json&nobase64=1&g_tk=5381&songmid="
                + Net.encode(bestMid), QQ_HEADERS);
        if (lyric == null || lyric.isBlank()) {
            return null;
        }
        String text = htmlEntities(str(JsonParser.parseString(unwrapJsonp(lyric)).getAsJsonObject(), "lyric"));
        if (text.isBlank()) {
            return null;
        }
        Found f = new Found(QQ, Found.LRC, text).withLength(bestDur);
        Lyrics parsed = f.parse(q.durationMs());
        return parsed != null && parsed.synced() && LrcParser.lastStart(parsed) > 0L && plausible(f, q.durationMs()) ? f : null;
    }

    // ------------------------------------------------------------------ Megalobiz

    private static final java.util.regex.Pattern MEGA_LINK = java.util.regex.Pattern.compile(
            "<a[^>]*href=\"(/lrc/maker/[^\"#?]+)\"[^>]*>(.*?)</a>", java.util.regex.Pattern.CASE_INSENSITIVE | java.util.regex.Pattern.DOTALL);
    private static final java.util.regex.Pattern MEGA_TITLE_ATTR = java.util.regex.Pattern.compile("title=\"([^\"]*)\"");
    private static final java.util.regex.Pattern MEGA_LENGTH = java.util.regex.Pattern.compile("\\[(\\d{1,2}):(\\d{2})(?:[.:](\\d{1,3}))?]");
    private static final java.util.regex.Pattern TAGS = java.util.regex.Pattern.compile("<[^>]+>");

    /**
     * Megalobiz: a large archive of user made LRC files, many for songs no catalog times. Its search
     * lists "Title by Artist [length]"; the names and the length must fit, then the LRC is read from
     * the page.
     */
    static Found megalobiz(TrackQuery q) throws Exception {
        String core = searchTitle(q.title());
        String term = (q.artist().isBlank() ? core : q.artist() + " " + core).trim();
        String page = getOrMiss("https://www.megalobiz.com/search/all?qry=" + Net.encode(term).replace("%20", "+")
                + "&searchButton.x=0&searchButton.y=0", BROWSER);
        if (page == null || page.isBlank()) {
            return null;
        }
        record Hit(String href, long diff, long dur) {
        }
        List<Hit> hits = new ArrayList<>();
        java.util.Set<String> seen = new java.util.HashSet<>();
        java.util.regex.Matcher m = MEGA_LINK.matcher(page);
        while (m.find() && hits.size() < 12) {
            String href = m.group(1);
            if (!seen.add(href)) {
                continue;
            }
            java.util.regex.Matcher ta = MEGA_TITLE_ATTR.matcher(m.group());
            String label = htmlEntities(TAGS.matcher(ta.find() ? ta.group(1) + " " + m.group(2) : m.group(2)).replaceAll(" ")).trim();
            long dur = 0L;
            java.util.regex.Matcher len = MEGA_LENGTH.matcher(label);
            if (len.find()) {
                dur = Long.parseLong(len.group(1)) * 60000L + Long.parseLong(len.group(2)) * 1000L;
            }
            if (!megalobizNames(q, label) || !q.lengthFits(dur, 4000L)) {
                continue;
            }
            hits.add(new Hit(href, distance(q, dur), dur));
        }
        hits.sort(Comparator.comparingLong(Hit::diff));
        for (int i = 0; i < Math.min(2, hits.size()); i++) {
            Hit h = hits.get(i);
            String lrcPage = getOrMiss("https://www.megalobiz.com" + h.href, BROWSER);
            if (lrcPage == null) {
                continue;
            }
            String id = h.href.substring(h.href.lastIndexOf('.') + 1);
            java.util.regex.Matcher d = java.util.regex.Pattern.compile(
                    "<div[^>]*id=\"lrc_" + java.util.regex.Pattern.quote(id) + "_details\"[^>]*>(.*?)</div>",
                    java.util.regex.Pattern.DOTALL | java.util.regex.Pattern.CASE_INSENSITIVE).matcher(lrcPage);
            if (!d.find()) {
                continue;
            }
            String text = htmlEntities(TAGS.matcher(d.group(1).replaceAll("(?i)<br\\s*/?>", "\n")).replaceAll(""));
            Found f = new Found(MEGALOBIZ, Found.LRC, text.trim()).withLength(h.dur);
            Lyrics parsed = f.parse(q.durationMs());
            if (parsed != null && parsed.synced() && LrcParser.lastStart(parsed) > 0L && plausible(f, q.durationMs())) {
                return f;
            }
        }
        return null;
    }

    /** Whether a Megalobiz label ("Title by Artist [03:21.00]") names the song. */
    private static boolean megalobizNames(TrackQuery q, String label) {
        String l = label.replaceAll("\\[[^]]*]", " ").replaceAll("(?i)\\(\\s*lyrics?\\s*\\)", " ").trim();
        int by = l.toLowerCase(java.util.Locale.ROOT).lastIndexOf(" by ");
        if (by > 0) {
            String title = l.substring(0, by).trim();
            String artist = l.substring(by + 4).trim();
            return TrackMatcher.titleMatches(q.title(), title) && TrackMatcher.looselyMatches(q, title, artist);
        }
        // no "by": the label must hold the whole title and the artist
        String f = " " + TrackMatcher.fold(l) + " ";
        if (!f.contains(" " + TrackMatcher.core(q.title()) + " ") || q.artist().isBlank()) {
            return false;
        }
        for (String a : TrackMatcher.artists(q.artist())) {
            if (f.contains(" " + a + " ")) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ Genius

    /**
     * Genius: massive coverage for mainstream, underground, SoundCloud, Russian and reuploaded tracks.
     * Returns plain text (no timestamps) when found, used whenever no synced source covers the song.
     */
    static Found genius(TrackQuery q, String rawTitle, String rawArtist) throws Exception {
        String directUrl = BuiltInCatalog.findGeniusUrl(q, rawTitle, rawArtist);
        if (directUrl != null) {
            try {
                String text = GeniusApi.fetchLyrics(directUrl);
                if (text != null && !text.isBlank()) {
                    return new Found(GENIUS, Found.PLAIN, text);
                }
            } catch (Exception ignored) {
                // Fall back to regular Genius search below if the direct page fails temporarily.
            }
        }
        List<GeniusApi.Song> songs = GeniusApi.findBest(q, rawTitle, rawArtist, true);
        for (int i = 0; i < Math.min(2, songs.size()); i++) {
            GeniusApi.Song s = songs.get(i);
            if (s.instrumental()) {
                return new Found(GENIUS, Found.INSTRUMENTAL, "");
            }
            String text = GeniusApi.fetchLyrics(s.url());
            if (text != null && !text.isBlank()) {
                return new Found(GENIUS, Found.PLAIN, text);
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ lyrics.ovh

    /** lyrics.ovh: plain text by artist and title, the last resort when plain lyrics are allowed. */
    static Found lyricsOvh(TrackQuery q) throws Exception {
        if (q.artist().isBlank()) {
            return null;
        }
        String body = getOrMiss("https://api.lyrics.ovh/v1/" + Net.encode(q.artist()).replace("+", "%20") + "/"
                + Net.encode(TrackMatcher.cleanTitle(q.title())).replace("+", "%20"));
        if (body == null || body.isBlank()) {
            return null;
        }
        String text = str(JsonParser.parseString(body).getAsJsonObject(), "lyrics").replace("\r\n", "\n").trim();
        // the first line is often "Paroles de la chanson X par Y"
        if (text.startsWith("Paroles de la chanson")) {
            int nl = text.indexOf('\n');
            text = nl < 0 ? "" : text.substring(nl + 1).trim();
        }
        return text.isBlank() ? null : new Found(LYRICS_OVH, Found.PLAIN, text);
    }

    private static String unwrapJsonp(String body) {
        String t = body.trim();
        int open = t.indexOf('(');
        if (!t.startsWith("{") && !t.startsWith("[") && open > 0 && t.endsWith(")")) {
            return t.substring(open + 1, t.length() - 1);
        }
        return t;
    }

    private static String htmlEntities(String s) {
        if (s.indexOf('&') < 0) {
            return s;
        }
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("&#(\\d+);").matcher(s);
        StringBuilder b = new StringBuilder();
        while (m.find()) {
            m.appendReplacement(b, java.util.regex.Matcher.quoteReplacement(new String(Character.toChars(Integer.parseInt(m.group(1))))));
        }
        m.appendTail(b);
        return b.toString().replace("&apos;", "'").replace("&quot;", "\"").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&");
    }
}
