package aquamarine.aquamarine2.client.media.lyrics;

import aquamarine.aquamarine2.client.media.Net;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The lyric and catalog sources. Every method blocks, so they only run on the lyrics worker
 * thread; each request has its own timeout and any failure simply means "not found here".
 * <ul>
 *   <li><b>LRCLIB</b>: open database of synced (sometimes word-synced) lyrics, exact signature first.</li>
 *   <li><b>NetEase</b>: large catalog with word-timed YRC lyrics; unofficial, may refuse anonymous calls.</li>
 *   <li><b>iTunes, Deezer, MusicBrainz</b>: no lyrics, but canonical titles, artists and lengths,
 *       used to look LRCLIB up again when the player's names differ from the catalog's.</li>
 *   <li><b>Genius</b>: plain (unsynced) lyrics as a last resort, off by default.</li>
 * </ul>
 */
final class LyricsSources {
    static final String LRCLIB = "LRCLIB";
    static final String NETEASE = "NetEase";
    static final String ITUNES = "iTunes";
    static final String DEEZER = "Deezer";
    static final String MUSICBRAINZ = "MusicBrainz";
    static final String GENIUS = "Genius";

    private static final long TIMEOUT_S = 10L;

    private LyricsSources() {
    }

    /** Raw lyrics as delivered, kept in the cache and parsed with the track length when used. */
    record Found(String source, String format, String text) {
        static final String LRC = "lrc";
        static final String YRC = "yrc";
        static final String PLAIN = "plain";
        static final String INSTRUMENTAL = "instrumental";

        Lyrics parse(long durationMs) {
            return switch (format) {
                case YRC -> LrcParser.parseYrc(text, source);
                case LRC -> LrcParser.parseLrc(text, durationMs, source);
                case PLAIN -> LrcParser.parsePlain(text, source);
                default -> null;
            };
        }

        boolean synced() {
            return format.equals(LRC) || format.equals(YRC);
        }
    }

    private static String get(String url, String... headers) throws Exception {
        return Net.getString(url, headers).get(TIMEOUT_S, TimeUnit.SECONDS);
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
        return parsed != null && LrcParser.lastStart(parsed) <= durationMs + 3000L;
    }

    // ------------------------------------------------------------------ LRCLIB

    private record LrclibEntry(String title, String artist, long durationMs, boolean instrumental, String synced, String plain) {
        static LrclibEntry of(JsonObject o) {
            return new LrclibEntry(str(o, "trackName"), str(o, "artistName"), millis(o, "duration", 1000.0),
                    o.has("instrumental") && !o.get("instrumental").isJsonNull() && o.get("instrumental").getAsBoolean(),
                    str(o, "syncedLyrics"), str(o, "plainLyrics"));
        }

        Found found() {
            if (instrumental) {
                return new Found(LRCLIB, Found.INSTRUMENTAL, "");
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

    // ------------------------------------------------------------------ catalogs

    /**
     * Canonical names for the track from the enabled catalogs: entries whose length agrees with
     * the player's and whose names loosely agree with it. Used to ask LRCLIB again.
     */
    static List<TrackQuery> canonical(TrackQuery q, boolean itunes, boolean deezer, boolean musicbrainz) {
        List<TrackQuery> out = new ArrayList<>();
        String term = q.artist() + " " + searchTitle(q.title());
        if (itunes) {
            try {
                String body = get("https://itunes.apple.com/search?media=music&entity=song&limit=10&term=" + Net.encode(term));
                if (body != null) {
                    for (JsonElement el : JsonParser.parseString(body).getAsJsonObject().getAsJsonArray("results")) {
                        JsonObject o = el.getAsJsonObject();
                        consider(out, q, str(o, "trackName"), str(o, "artistName"), str(o, "collectionName"), millis(o, "trackTimeMillis", 1.0));
                    }
                }
            } catch (Exception ignored) {
            }
        }
        if (deezer) {
            try {
                String body = get("https://api.deezer.com/search?limit=10&q=" + Net.encode(term));
                if (body != null) {
                    JsonObject root = JsonParser.parseString(body).getAsJsonObject();
                    if (root.has("data")) {
                        for (JsonElement el : root.getAsJsonArray("data")) {
                            JsonObject o = el.getAsJsonObject();
                            String artist = o.has("artist") ? str(o.getAsJsonObject("artist"), "name") : "";
                            String album = o.has("album") ? str(o.getAsJsonObject("album"), "title") : "";
                            consider(out, q, str(o, "title"), artist, album, millis(o, "duration", 1000.0));
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        }
        if (musicbrainz) {
            try {
                String lucene = "recording:\"" + TrackMatcher.core(q.title()).replace("\"", "") + "\" AND artist:\"" + q.artist().replace("\"", "") + "\"";
                String body = get("https://musicbrainz.org/ws/2/recording?fmt=json&limit=10&query=" + Net.encode(lucene),
                        "Accept", "application/json");
                if (body != null) {
                    JsonObject root = JsonParser.parseString(body).getAsJsonObject();
                    if (root.has("recordings")) {
                        for (JsonElement el : root.getAsJsonArray("recordings")) {
                            JsonObject o = el.getAsJsonObject();
                            StringBuilder artist = new StringBuilder();
                            if (o.has("artist-credit")) {
                                for (JsonElement c : o.getAsJsonArray("artist-credit")) {
                                    JsonObject co = c.getAsJsonObject();
                                    artist.append(str(co, "name")).append(str(co, "joinphrase"));
                                }
                            }
                            String album = "";
                            if (o.has("releases") && o.getAsJsonArray("releases").size() > 0) {
                                album = str(o.getAsJsonArray("releases").get(0).getAsJsonObject(), "title");
                            }
                            consider(out, q, str(o, "title"), artist.toString(), album, millis(o, "length", 1.0));
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return out;
    }

    private static void consider(List<TrackQuery> out, TrackQuery q, String title, String artist, String album, long durationMs) {
        if (title.isEmpty() || artist.isEmpty() || q.durationMs() <= 0L || durationMs <= 0L
                || Math.abs(durationMs - q.durationMs()) > TrackMatcher.DURATION_TOLERANCE_MS) {
            return;
        }
        if (!TrackMatcher.markers(title).equals(TrackMatcher.markers(q.title()))) {
            return;
        }
        String ct = TrackMatcher.core(title).replace(" ", "");
        String qt = TrackMatcher.core(q.title()).replace(" ", "");
        boolean titleOk = !ct.isEmpty() && (ct.equals(qt) || (qt.contains(ct) && ct.length() * 10 >= qt.length() * 6));
        boolean artistOk = TrackMatcher.artistMatches(q.artist(), artist)
                || TrackMatcher.fold(q.title()).contains(TrackMatcher.fold(artist));
        if (!titleOk || !artistOk) {
            return;
        }
        TrackQuery candidate = new TrackQuery(title, artist, album, q.durationMs());
        for (TrackQuery existing : out) {
            if (existing.cacheKey().equals(candidate.cacheKey())) {
                return;
            }
        }
        out.add(candidate);
    }

    // ------------------------------------------------------------------ Genius

    private static final Pattern CONTAINER = Pattern.compile("<div[^>]*data-lyrics-container=\"true\"[^>]*>");

    /** Genius: plain text, only for an exact title and artist match. */
    static Found genius(TrackQuery q) throws Exception {
        String body = get("https://genius.com/api/search/song?per_page=5&q=" + Net.encode(q.artist() + " " + searchTitle(q.title())));
        if (body == null) {
            return null;
        }
        JsonObject response = JsonParser.parseString(body).getAsJsonObject().getAsJsonObject("response");
        if (response == null || !response.has("sections")) {
            return null;
        }
        String url = null;
        for (JsonElement section : response.getAsJsonArray("sections")) {
            for (JsonElement hit : section.getAsJsonObject().getAsJsonArray("hits")) {
                JsonObject r = hit.getAsJsonObject().getAsJsonObject("result");
                String artist = r.has("primary_artist") ? str(r.getAsJsonObject("primary_artist"), "name") : str(r, "artist_names");
                String names = str(r, "artist_names");
                if (TrackMatcher.titleMatches(q.title(), str(r, "title"))
                        && (TrackMatcher.artistMatches(q.artist(), artist) || TrackMatcher.artistMatches(q.artist(), names))) {
                    if (r.has("instrumental") && !r.get("instrumental").isJsonNull() && r.get("instrumental").getAsBoolean()) {
                        return new Found(GENIUS, Found.INSTRUMENTAL, "");
                    }
                    url = str(r, "url");
                    break;
                }
            }
            if (url != null) {
                break;
            }
        }
        if (url == null || !url.startsWith("https://genius.com/")) {
            return null;
        }
        String html = get(url, "Accept", "text/html");
        if (html == null) {
            return null;
        }
        String text = extractGenius(html);
        return text.isBlank() ? null : new Found(GENIUS, Found.PLAIN, text);
    }

    /** Text of every lyrics container, nested divs included; section labels like [Chorus] dropped. */
    static String extractGenius(String html) {
        StringBuilder out = new StringBuilder();
        Matcher m = CONTAINER.matcher(html);
        int from = 0;
        while (m.find(from)) {
            int depth = 1;
            int i = m.end();
            int start = i;
            while (i < html.length() && depth > 0) {
                int open = html.indexOf("<div", i);
                int close = html.indexOf("</div>", i);
                if (close < 0) {
                    i = html.length();
                    break;
                }
                if (open >= 0 && open < close) {
                    depth++;
                    i = open + 4;
                } else {
                    depth--;
                    i = close + 6;
                }
            }
            String chunk = html.substring(start, Math.max(start, i - 6));
            // the header block Genius puts inside the first container
            chunk = chunk.replaceAll("(?s)<div[^>]*data-exclude-from-selection=\"true\"[^>]*>.*?</div>", "");
            chunk = chunk.replaceAll("(?i)<br\\s*/?>", "\n").replaceAll("(?s)<[^>]+>", "");
            out.append(unescape(chunk)).append('\n');
            from = i;
        }
        StringBuilder clean = new StringBuilder();
        for (String line : out.toString().split("\n")) {
            String t = line.trim();
            if (t.startsWith("[") && t.endsWith("]")) {
                clean.append('\n');
                continue;
            }
            clean.append(t).append('\n');
        }
        return clean.toString().replaceAll("\n{3,}", "\n\n").trim();
    }

    private static String unescape(String s) {
        Matcher m = Pattern.compile("&(#x?[0-9a-fA-F]+|amp|lt|gt|quot|apos|nbsp);").matcher(s);
        StringBuilder b = new StringBuilder();
        while (m.find()) {
            String e = m.group(1);
            String r = switch (e) {
                case "amp" -> "&";
                case "lt" -> "<";
                case "gt" -> ">";
                case "quot" -> "\"";
                case "apos" -> "'";
                case "nbsp" -> " ";
                default -> {
                    try {
                        int cp = e.startsWith("#x") || e.startsWith("#X") ? Integer.parseInt(e.substring(2), 16) : Integer.parseInt(e.substring(1));
                        yield new String(Character.toChars(cp));
                    } catch (RuntimeException ex) {
                        yield m.group();
                    }
                }
            };
            m.appendReplacement(b, Matcher.quoteReplacement(r));
        }
        m.appendTail(b);
        return b.toString();
    }
}
