package zombie.client.media.lyrics;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import zombie.client.media.Net;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Open Genius client (no API key): searches {@code genius.com/api/search/multi} and scrapes the
 * {@code data-lyrics-container="true"} blocks with balanced div depth tracking. Works for mainstream
 * tracks, underground rap, SoundCloud reuploads (even with a completely wrong uploader name), and
 * Russian/non-Latin artists that synced catalogs miss.
 */
final class GeniusApi {
    private static final long TIMEOUT_S = 8L;
    private static final String[] HEADERS = {
            "User-Agent", LyricsSources.BROWSER[1],
            "Accept", "application/json,text/html;q=0.9,*/*;q=0.8",
            "Referer", "https://genius.com/",
    };

    private static final Pattern CONTAINER_START = Pattern.compile(
            "<div\\b[^>]*\\bdata-lyrics-container\\s*=\\s*\"true\"[^>]*>",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern DIV_TAG = Pattern.compile("<(/?)div\\b[^>]*>", Pattern.CASE_INSENSITIVE);
    private static final Pattern EXCLUDE_ATTR = Pattern.compile("data-exclude-from-selection\\s*=\\s*\"true\"", Pattern.CASE_INSENSITIVE);
    private static final Pattern BR_TAG = Pattern.compile("<br\\s*/?>", Pattern.CASE_INSENSITIVE);
    private static final Pattern SCRIPT_STYLE = Pattern.compile("<(script|style)\\b[^>]*>.*?</\\1>", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern ANY_TAG = Pattern.compile("<[^>]+>");
    private static final Pattern SECTION_HEADER = Pattern.compile("^\\[[^\\]]{1,60}\\]$");
    private static final Pattern NUMERIC_ENTITY = Pattern.compile("&#(x?[0-9a-fA-F]+);");

    private GeniusApi() {
    }

    /** One Genius song search hit. */
    record Song(String title, String artist, String artistNames, String fullTitle, String path, String url, boolean instrumental) {
    }

    /** Raw multi-search against Genius; returns song hits in relevance order. */
    static List<Song> search(String query) throws Exception {
        if (query == null || query.isBlank()) {
            return List.of();
        }
        String url = "https://genius.com/api/search/multi?per_page=10&q=" + Net.encode(query.trim());
        String body = Net.getString(url, HEADERS).get(TIMEOUT_S, TimeUnit.SECONDS);
        if (body == null || body.isBlank()) {
            return List.of();
        }
        JsonObject root = JsonParser.parseString(body).getAsJsonObject();
        JsonObject resp = root.has("response") && root.get("response").isJsonObject() ? root.getAsJsonObject("response") : null;
        if (resp == null || !resp.has("sections") || !resp.get("sections").isJsonArray()) {
            return List.of();
        }
        List<Song> out = new ArrayList<>();
        for (JsonElement secEl : resp.getAsJsonArray("sections")) {
            if (!secEl.isJsonObject()) {
                continue;
            }
            JsonObject sec = secEl.getAsJsonObject();
            String type = str(sec, "type");
            if (!"song".equals(type) && !"top_hit".equals(type)) {
                continue;
            }
            JsonElement hitsEl = sec.get("hits");
            if (hitsEl == null || !hitsEl.isJsonArray()) {
                continue;
            }
            for (JsonElement hitEl : hitsEl.getAsJsonArray()) {
                if (!hitEl.isJsonObject()) {
                    continue;
                }
                JsonObject hit = hitEl.getAsJsonObject();
                if (!"song".equals(str(hit, "type"))) {
                    continue;
                }
                JsonObject r = hit.has("result") && hit.get("result").isJsonObject() ? hit.getAsJsonObject("result") : null;
                if (r == null) {
                    continue;
                }
                String title = str(r, "title");
                String path = str(r, "path");
                if (title.isBlank() || path.isBlank()) {
                    continue;
                }
                JsonObject primary = r.has("primary_artist") && r.get("primary_artist").isJsonObject()
                        ? r.getAsJsonObject("primary_artist") : null;
                String artist = str(primary, "name");
                String artistNames = str(r, "artist_names");
                if (artist.isBlank()) {
                    artist = artistNames;
                }
                String fullTitle = str(r, "full_title");
                String songUrl = str(r, "url");
                if (songUrl.isBlank()) {
                    songUrl = "https://genius.com" + (path.startsWith("/") ? path : "/" + path);
                }
                boolean instr = r.has("instrumental") && !r.get("instrumental").isJsonNull() && r.get("instrumental").getAsBoolean();
                out.add(new Song(title, artist, artistNames.isBlank() ? artist : artistNames, fullTitle, path, songUrl, instr));
            }
        }
        // Deduplicate by path preserving search order
        Map<String, Song> dedup = new LinkedHashMap<>();
        for (Song s : out) {
            dedup.putIfAbsent(s.path, s);
        }
        return new ArrayList<>(dedup.values());
    }

    /**
     * Searches Genius for the playing track, handling clean metadata, browser/YouTube titles,
     * and SoundCloud reuploads where the uploader name is completely unrelated to the true artist.
     */
    static List<Song> findBest(TrackQuery q, String rawTitle, String rawArtist, boolean allowArtistMismatch) throws Exception {
        List<String> queries = new ArrayList<>();
        String cleanT = TrackMatcher.stripEdit(q.title());
        if (cleanT.isBlank()) {
            cleanT = TrackMatcher.cleanTitle(q.title());
        }
        String rawCleanT = TrackMatcher.cleanTitle(rawTitle);
        boolean badArtist = q.artist().isBlank() || TrackMatcher.isReuploadArtist(q.artist())
                || TrackMatcher.editChannel(q.artist());

        if (!badArtist && !cleanT.isBlank()) {
            queries.add(TrackMatcher.primaryArtist(q.artist()) + " " + cleanT);
        }
        if (!cleanT.isBlank()) {
            queries.add(cleanT);
        }
        if (!rawCleanT.isBlank() && !TrackMatcher.fold(rawCleanT).equals(TrackMatcher.fold(cleanT))) {
            queries.add(rawCleanT);
        }
        String coreT = TrackMatcher.core(cleanT);
        if (!coreT.isBlank() && !TrackMatcher.fold(coreT).equals(TrackMatcher.fold(cleanT))) {
            queries.add(coreT);
        }
        if (!rawArtist.isBlank() && !badArtist && !TrackMatcher.fold(rawArtist).equals(TrackMatcher.fold(q.artist()))) {
            queries.add(TrackMatcher.primaryArtist(rawArtist) + " " + cleanT);
        }

        // Deduplicate queries
        Map<String, Song> seen = new LinkedHashMap<>();
        List<Scored> scored = new ArrayList<>();
        String foldedRawAll = " " + TrackMatcher.fold(rawTitle + " " + rawArtist) + " ";
        String translitRawAll = " " + TrackMatcher.translit(TrackMatcher.fold(rawTitle + " " + rawArtist)) + " ";

        int maxQueries = Math.min(4, queries.size());
        for (int qi = 0; qi < maxQueries; qi++) {
            String term = queries.get(qi);
            List<Song> hits;
            try {
                hits = search(term);
            } catch (Exception e) {
                if (qi == maxQueries - 1 && scored.isEmpty()) {
                    throw e;
                }
                continue;
            }
            for (int hi = 0; hi < hits.size(); hi++) {
                Song s = hits.get(hi);
                if (seen.putIfAbsent(s.path, s) != null) {
                    continue;
                }
                int sc = score(q, rawTitle, rawArtist, foldedRawAll, translitRawAll, s, hi, allowArtistMismatch);
                if (sc > 0) {
                    scored.add(new Scored(s, sc, hi));
                }
            }
            // Stop early if we already found a strong artist + title match
            if (scored.stream().anyMatch(x -> x.score >= 130)) {
                break;
            }
        }
        scored.sort(Comparator.comparingInt(Scored::score).reversed().thenComparingInt(Scored::pos));
        List<Song> out = new ArrayList<>();
        for (Scored x : scored) {
            out.add(x.song);
            if (out.size() >= 5) {
                break;
            }
        }
        return out;
    }

    private record Scored(Song song, int score, int pos) {
    }

    private static int score(TrackQuery q, String rawTitle, String rawArtist, String foldedRawAll, String translitRawAll,
                             Song s, int pos, boolean allowArtistMismatch) {
        String lowArtist = s.artist.toLowerCase(Locale.ROOT);
        String lowTitle = s.title.toLowerCase(Locale.ROOT);
        // Never pick a community translation page unless the playing track itself asks for a translation.
        String rawLow = (rawTitle + " " + q.title()).toLowerCase(Locale.ROOT);
        if (!rawLow.contains("translation") && !rawLow.contains("translation")
                && (lowArtist.contains("translations") || lowTitle.contains("translation)") || lowTitle.contains("translation)"))) {
            return 0;
        }
        if (!TrackMatcher.markers(s.title).equals(TrackMatcher.markers(q.title()))) {
            return 0;
        }
        String qc = TrackMatcher.core(q.title());
        String sc = TrackMatcher.core(s.title);
        if (qc.isEmpty() || sc.isEmpty()) {
            return 0;
        }
        String tqc = TrackMatcher.translit(TrackMatcher.stylizedFold(qc));
        String tsc = TrackMatcher.translit(TrackMatcher.stylizedFold(sc));
        boolean exactTitle = qc.equals(sc) || tqc.equals(tsc);
        boolean titleOk = exactTitle || TrackMatcher.titleMatches(q.title(), s.title);
        if (!titleOk) {
            // Also check raw title split fallback when caller stripped too much or vice versa
            String rc = TrackMatcher.core(rawTitle);
            if (!rc.isEmpty() && (rc.equals(sc) || TrackMatcher.translit(TrackMatcher.stylizedFold(rc)).equals(tsc))) {
                exactTitle = true;
                titleOk = true;
            }
        }
        if (!titleOk) {
            return 0;
        }

        boolean artistHit = !q.artist().isBlank() && (TrackMatcher.artistMatches(q.artist(), s.artist)
                || TrackMatcher.artistMatches(q.artist(), s.artistNames));
        boolean rawArtistHit = !rawArtist.isBlank() && (TrackMatcher.artistMatches(rawArtist, s.artist)
                || TrackMatcher.artistMatches(rawArtist, s.artistNames));
        boolean artistInTitle = containsArtist(foldedRawAll, translitRawAll, s.artist)
                || containsArtist(foldedRawAll, translitRawAll, s.artistNames);

        if (artistHit || rawArtistHit) {
            return (exactTitle ? 140 : 115) + Math.max(0, 10 - pos);
        }
        if (artistInTitle) {
            // Upload title literally contains Genius's true artist (classic "Artist - Title" / SoundCloud reupload!)
            return (exactTitle ? 125 : 100) + Math.max(0, 10 - pos);
        }
        if (!allowArtistMismatch) {
            return 0;
        }
        // Reupload / wrong-uploader fallback: require an exact title match AND avoid ultra-short generic single words
        // unless Genius ranks it right at the very top.
        if (!exactTitle) {
            return 0;
        }
        boolean multiWord = qc.indexOf(' ') > 0;
        int len = tqc.length();
        if (multiWord || len >= 6) {
            // Prefer top hit strongly; reject far-down coincidences
            return pos <= 3 ? (65 + Math.max(0, 12 - pos * 3)) : 0;
        }
        if (len >= 4 && pos == 0 && (q.artist().isBlank() || TrackMatcher.isReuploadArtist(q.artist()))) {
            return 45;
        }
        return 0;
    }

    private static boolean containsArtist(String foldedAll, String translitAll, String artist) {
        for (String a : TrackMatcher.artists(artist)) {
            if (a.length() >= 3 && foldedAll.contains(" " + a + " ")) {
                return true;
            }
            String ta = TrackMatcher.translit(a);
            if (ta.length() >= 4 && translitAll.contains(" " + ta + " ")) {
                return true;
            }
        }
        return false;
    }

    /** Downloads a Genius song page and extracts clean lyrics text from all lyrics containers. */
    static String fetchLyrics(String url) throws Exception {
        if (url == null || url.isBlank()) {
            return null;
        }
        String html = Net.getString(url, LyricsSources.BROWSER).get(TIMEOUT_S, TimeUnit.SECONDS);
        if (html == null || html.isBlank()) {
            return null;
        }
        return parseHtml(html);
    }

    /** Extracts text from {@code data-lyrics-container="true"} elements using balanced div depth tracking. */
    static String parseHtml(String html) {
        StringBuilder raw = new StringBuilder();
        Matcher start = CONTAINER_START.matcher(html);
        int cursor = 0;
        while (start.find(cursor)) {
            int contentStart = start.end();
            int end = findMatchingDivEnd(html, contentStart);
            if (end < 0) {
                break;
            }
            String block = html.substring(contentStart, end);
            cursor = end + 6;
            block = stripExcludedDivs(block);
            block = SCRIPT_STYLE.matcher(block).replaceAll("");
            block = BR_TAG.matcher(block).replaceAll("\n");
            // Block breaks before nested paragraphs/divs that aren't inline spans
            block = block.replaceAll("(?i)</(?:div|p)>", "\n");
            block = ANY_TAG.matcher(block).replaceAll("");
            block = decodeEntities(block);
            if (!raw.isEmpty()) {
                raw.append('\n');
            }
            raw.append(block);
        }
        if (raw.isEmpty()) {
            return null;
        }
        return cleanLyrics(raw.toString());
    }

    private static int findMatchingDivEnd(String html, int from) {
        int depth = 1;
        Matcher m = DIV_TAG.matcher(html);
        m.region(from, html.length());
        while (m.find()) {
            if ("/".equals(m.group(1))) {
                depth--;
                if (depth == 0) {
                    return m.start();
                }
            } else {
                depth++;
            }
        }
        return -1;
    }

    private static String stripExcludedDivs(String html) {
        StringBuilder out = new StringBuilder(html.length());
        Matcher m = DIV_TAG.matcher(html);
        int last = 0;
        while (m.find(last)) {
            String tag = m.group();
            if (!"/".equals(m.group(1)) && EXCLUDE_ATTR.matcher(tag).find()) {
                out.append(html, last, m.start());
                int end = findMatchingDivEnd(html, m.end());
                if (end < 0) {
                    return out.toString();
                }
                last = end + 6;
            } else {
                out.append(html, last, m.end());
                last = m.end();
            }
        }
        out.append(html, last, html.length());
        return out.toString();
    }

    private static String cleanLyrics(String text) {
        List<String> out = new ArrayList<>();
        boolean prevBlank = true;
        for (String line : text.replace("\r\n", "\n").replace('\r', '\n').split("\n")) {
            String t = line.replace('\u00A0', ' ').replaceAll("\\s+", " ").trim();
            if (t.isEmpty()) {
                if (!prevBlank) {
                    out.add("");
                    prevBlank = true;
                }
                continue;
            }
            // Drop Genius UI residue and section headers like [Verse 1], [Chorus], [Припев]
            if (SECTION_HEADER.matcher(t).matches()) {
                if (!prevBlank) {
                    out.add("");
                    prevBlank = true;
                }
                continue;
            }
            String low = t.toLowerCase(Locale.ROOT);
            if (low.equals("embed") || low.endsWith("embed") && low.length() <= 16
                    || low.contains("you might also like") || low.startsWith("see ") && low.contains("live")) {
                continue;
            }
            out.add(t);
            prevBlank = false;
        }
        while (!out.isEmpty() && out.get(out.size() - 1).isEmpty()) {
            out.remove(out.size() - 1);
        }
        if (out.isEmpty()) {
            return null;
        }
        // Require at least 2 real lyric lines so junk pages never pass
        long nonEmpty = out.stream().filter(l -> !l.isEmpty()).count();
        return nonEmpty >= 2 ? String.join("\n", out) : null;
    }

    private static String decodeEntities(String s) {
        if (s.indexOf('&') < 0) {
            return s;
        }
        Matcher m = NUMERIC_ENTITY.matcher(s);
        StringBuilder b = new StringBuilder(s.length());
        while (m.find()) {
            String num = m.group(1);
            int cp;
            try {
                cp = num.startsWith("x") || num.startsWith("X") ? Integer.parseInt(num.substring(1), 16) : Integer.parseInt(num, 10);
            } catch (NumberFormatException e) {
                continue;
            }
            if (Character.isValidCodePoint(cp)) {
                m.appendReplacement(b, Matcher.quoteReplacement(new String(Character.toChars(cp))));
            }
        }
        m.appendTail(b);
        return b.toString()
                .replace("&apos;", "'")
                .replace("&quot;", "\"")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&nbsp;", " ")
                .replace("&amp;", "&");
    }

    private static String str(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        return e == null || e.isJsonNull() || !e.isJsonPrimitive() ? "" : e.getAsString();
    }
}
