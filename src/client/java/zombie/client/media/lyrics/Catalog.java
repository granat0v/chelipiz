package zombie.client.media.lyrics;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.media.Net;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;

/**
 * Finds how the music catalogs and Genius name the playing song, so all lyric sources are asked
 * with the exact canonical title, artist and length. Searches Deezer, iTunes, and Genius (all open,
 * no API keys).
 * <p>
 * Handles both clean metadata and SoundCloud/YouTube reuploads where the reported artist is a
 * random uploader channel or the title is formatted loosely ("Artist // Title (reupload)").
 * When the strict catalog pass misses or the uploader looks like a reupload, a second pass resolves
 * the real artist via Genius and title+duration matching on Deezer/iTunes (verifying uniqueness so
 * generic short titles never return a random song).
 */
final class Catalog {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/lyrics");
    private static final long TIMEOUT_MS = 5500L;

    private Catalog() {
    }

    /** One catalog entry. */
    private record Entry(String title, String artist, String album, long durationMs) {
    }

    static List<TrackQuery> resolve(List<TrackQuery> readings, BooleanSupplier cancelled) {
        return resolve(readings, "", "", cancelled);
    }

    /**
     * Canonical readings for the given ones: at most four, best first. Edited readings get the
     * original's length; plain ones keep the player's length and only take the catalog's names.
     */
    static List<TrackQuery> resolve(List<TrackQuery> readings, String rawTitle, String rawArtist, BooleanSupplier cancelled) {
        List<TrackQuery> seeds = new ArrayList<>();
        boolean edited = readings.stream().anyMatch(TrackQuery::edited);
        for (TrackQuery q : readings) {
            if (seeds.size() >= 2) {
                break;
            }
            if (edited != q.edited() || (q.loose() && !seeds.isEmpty())) {
                continue;
            }
            seeds.add(q);
        }
        if (seeds.isEmpty()) {
            for (TrackQuery q : readings) {
                if (q.edited() == edited) {
                    seeds.add(q);
                    break;
                }
            }
        }
        if (seeds.isEmpty() && !readings.isEmpty()) {
            seeds.add(readings.get(0));
        }

        Map<String, TrackQuery> out = new LinkedHashMap<>();
        // Stage 0: verified built-in catalog entries (exact title/artist/album/duration for underground & recent releases)
        for (TrackQuery seed : seeds) {
            for (TrackQuery bi : BuiltInCatalog.canonicalQueries(seed, rawTitle, rawArtist)) {
                String key = TrackMatcher.fold(bi.title()) + '|' + TrackMatcher.fold(bi.artist()) + '|' + Math.round(bi.durationMs() / 2000.0);
                out.putIfAbsent(key, bi);
            }
        }
        boolean suspiciousArtist = TrackMatcher.isReuploadArtist(rawArtist);

        // Stage 1: strict Deezer + iTunes lookup with both title and artist
        if (!suspiciousArtist) {
            for (TrackQuery seed : seeds) {
                if (cancelled.getAsBoolean()) {
                    break;
                }
                List<Entry> all = fetchCatalog(seed, false);
                List<Entry> fit = new ArrayList<>();
                for (Entry e : all) {
                    if (fits(seed, e)) {
                        fit.add(e);
                    }
                }
                fit.sort(Comparator.comparingLong(e -> distance(seed, e.durationMs)));
                addEntries(out, seed, fit, 3);
                if (out.size() >= 3) {
                    break;
                }
            }
        }

        // Stage 2: Genius + title-only Deezer/iTunes resolver (reuploads, SoundCloud, wrong/missing artist, underground)
        if ((out.isEmpty() || suspiciousArtist) && !seeds.isEmpty() && !cancelled.getAsBoolean()) {
            TrackQuery primary = pickBestTitleSeed(seeds, rawTitle);
            String rt = rawTitle == null || rawTitle.isBlank() ? primary.title() : rawTitle;
            String ra = rawArtist == null ? primary.artist() : rawArtist;

            CompletableFuture<List<GeniusApi.Song>> geniusF = CompletableFuture.supplyAsync(() -> {
                try {
                    return GeniusApi.findBest(primary, rt, ra, true);
                } catch (Exception e) {
                    LOG.debug("Genius resolve failed: {}", e.toString());
                    return List.of();
                }
            }, Net.pool());
            TrackQuery titleOnly = new TrackQuery(TrackMatcher.stripEdit(primary.title()), "", "",
                    primary.durationMs(), primary.variant(), primary.playingMs(), true);
            CompletableFuture<List<Entry>> catTitleF = CompletableFuture.supplyAsync(
                    () -> fetchCatalog(titleOnly, true), Net.pool());

            List<GeniusApi.Song> geniusSongs = joinList(geniusF);
            List<Entry> catTitle = joinList(catTitleF);

            // 2a. Check title-only Deezer/iTunes matches with a tight duration match and unambiguous artist
            List<Entry> durFit = new ArrayList<>();
            for (Entry e : catTitle) {
                if (fitsByTitleAndDuration(primary, rt, ra, e)) {
                    durFit.add(e);
                }
            }
            if (isUnambiguousArtist(durFit, rt, ra)) {
                durFit.sort(Comparator.comparingLong(e -> distance(primary, e.durationMs)));
                addEntries(out, primary, durFit, 4);
            }

            // 2b. Verify top Genius songs against Deezer/iTunes to recover exact duration (for synced sources!),
            // and keep Genius canonical names even if Deezer/iTunes don't have the underground/SoundCloud release.
            for (int i = 0; i < Math.min(2, geniusSongs.size()) && !cancelled.getAsBoolean() && out.size() < 4; i++) {
                GeniusApi.Song g = geniusSongs.get(i);
                TrackQuery gq = new TrackQuery(g.title(), g.artist(), "", primary.durationMs(),
                        primary.variant(), primary.playingMs(), false);
                List<Entry> verified = new ArrayList<>();
                for (Entry e : fetchCatalog(gq, false)) {
                    if (fits(gq, e)) {
                        verified.add(e);
                    }
                }
                if (!verified.isEmpty()) {
                    verified.sort(Comparator.comparingLong(e -> distance(gq, e.durationMs)));
                    addEntries(out, gq, verified, 4);
                } else {
                    long len = primary.edited() ? 0L : primary.durationMs();
                    TrackQuery c = new TrackQuery(g.title(), g.artist(), "", len,
                            primary.variant(), primary.playingMs(), false);
                    String key = TrackMatcher.fold(g.title()) + '|' + TrackMatcher.fold(g.artist()) + '|' + Math.round(len / 2000.0);
                    out.putIfAbsent(key, c);
                }
            }
        }

        if (!out.isEmpty()) {
            TrackQuery first = out.values().iterator().next();
            LOG.debug("Catalog reading: {} - {} ({} ms)", first.artist(), first.title(), first.durationMs());
        }
        return new ArrayList<>(out.values());
    }

    private static TrackQuery pickBestTitleSeed(List<TrackQuery> seeds, String rawTitle) {
        // Prefer the cleaned split reading over the raw full "Artist - Title" when a dash split succeeded
        for (TrackQuery s : seeds) {
            if (!s.loose() && !s.artist().isBlank() && !TrackMatcher.isReuploadArtist(s.artist())) {
                return s;
            }
        }
        TrackQuery best = seeds.get(0);
        if (rawTitle != null && !rawTitle.isBlank() && best.title().isBlank()) {
            return new TrackQuery(TrackMatcher.cleanTitle(rawTitle), "", "", best.durationMs(), best.variant(), best.playingMs(), true);
        }
        return best;
    }

    private static List<Entry> fetchCatalog(TrackQuery seed, boolean titleOnly) {
        CompletableFuture<List<Entry>> deezer = CompletableFuture.supplyAsync(() -> deezer(seed, titleOnly), Net.pool());
        CompletableFuture<List<Entry>> itunes = CompletableFuture.supplyAsync(() -> itunes(seed, titleOnly), Net.pool());
        List<Entry> all = new ArrayList<>();
        all.addAll(joinList(deezer));
        all.addAll(joinList(itunes));
        return all;
    }

    private static void addEntries(Map<String, TrackQuery> out, TrackQuery seed, List<Entry> fit, int limit) {
        for (Entry e : fit) {
            long len = seed.edited() ? e.durationMs : (seed.durationMs() > 0L ? seed.durationMs() : e.durationMs);
            TrackQuery c = new TrackQuery(e.title, e.artist, e.album, len, seed.variant(), seed.playingMs(), false);
            String key = TrackMatcher.fold(e.title) + '|' + TrackMatcher.fold(e.artist()) + '|' + Math.round(len / 2000.0);
            out.putIfAbsent(key, c);
            if (out.size() >= limit) {
                break;
            }
        }
    }

    private static <T> List<T> joinList(CompletableFuture<List<T>> f) {
        try {
            return f.get(TIMEOUT_MS + 700L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            f.cancel(true);
            return List.of();
        }
    }

    private static long distance(TrackQuery q, long ms) {
        long want = q.expectedOriginalMs();
        return want > 0L && ms > 0L ? Math.abs(ms - want) : 0L;
    }

    /** Strict check: title, markers, artist, and duration all agree. */
    private static boolean fits(TrackQuery q, Entry e) {
        if (e.title.isBlank() || e.durationMs <= 0L) {
            return false;
        }
        if (!TrackMatcher.markers(e.title).equals(TrackMatcher.markers(q.title()))) {
            return false;
        }
        if (q.artist().isBlank()) {
            if (!TrackMatcher.sameCore(q.title(), e.title)) {
                return false;
            }
        } else if (!TrackMatcher.titleMatches(q.title(), e.title) || !TrackMatcher.artistMatches(q.artist(), e.artist)) {
            return false;
        }
        if (q.edited()) {
            return q.lengthFits(e.durationMs, 3000L);
        }
        return q.durationMs() <= 0L || Math.abs(q.durationMs() - e.durationMs) <= 3000L;
    }

    /**
     * Reupload check without requiring the reported uploader to match: requires exact core title,
     * matching version markers, AND either a tight duration match (<= 2.8s) or the true artist
     * explicitly appearing in the raw upload title.
     */
    private static boolean fitsByTitleAndDuration(TrackQuery q, String rawTitle, String rawArtist, Entry e) {
        if (e.title.isBlank() || e.artist.isBlank() || e.durationMs <= 0L) {
            return false;
        }
        if (!TrackMatcher.markers(e.title).equals(TrackMatcher.markers(q.title()))) {
            return false;
        }
        if (!TrackMatcher.sameCore(q.title(), e.title)) {
            return false;
        }
        boolean artistMentioned = artistInText(e.artist, rawTitle) || TrackMatcher.artistMatches(rawArtist, e.artist);
        if (q.edited()) {
            return q.lengthFits(e.durationMs, artistMentioned ? 3500L : 2200L);
        }
        if (q.durationMs() <= 0L) {
            return artistMentioned;
        }
        return Math.abs(q.durationMs() - e.durationMs) <= (artistMentioned ? 3500L : 2800L);
    }

    private static boolean isUnambiguousArtist(List<Entry> entries, String rawTitle, String rawArtist) {
        if (entries.isEmpty()) {
            return false;
        }
        // If one candidate's artist is literally mentioned in the upload title/artist, keep only matching ones
        List<Entry> mentioned = new ArrayList<>();
        for (Entry e : entries) {
            if (artistInText(e.artist, rawTitle) || TrackMatcher.artistMatches(rawArtist, e.artist)) {
                mentioned.add(e);
            }
        }
        if (!mentioned.isEmpty()) {
            entries.clear();
            entries.addAll(mentioned);
            return true;
        }
        // Otherwise only trust if all duration-matching entries share the same artist
        String first = entries.get(0).artist;
        for (int i = 1; i < entries.size(); i++) {
            if (!TrackMatcher.artistMatches(first, entries.get(i).artist)) {
                return false;
            }
        }
        return true;
    }

    private static boolean artistInText(String artist, String text) {
        if (artist == null || text == null || text.isBlank()) {
            return false;
        }
        String f = " " + TrackMatcher.fold(text) + " ";
        String tf = " " + TrackMatcher.translit(TrackMatcher.fold(text)) + " ";
        for (String a : TrackMatcher.artists(artist)) {
            if (a.length() >= 3 && f.contains(" " + a + " ")) {
                return true;
            }
            String ta = TrackMatcher.translit(a);
            if (ta.length() >= 4 && tf.contains(" " + ta + " ")) {
                return true;
            }
        }
        return false;
    }

    private static String get(String url) throws Exception {
        return Net.getString(url).get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }

    private static String str(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        return e == null || e.isJsonNull() || !e.isJsonPrimitive() ? "" : e.getAsString();
    }

    private static long num(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        try {
            return e == null || e.isJsonNull() ? 0L : e.getAsLong();
        } catch (RuntimeException ex) {
            return 0L;
        }
    }

    /** Deezer's open search: fielded query first, free text fallback. */
    private static List<Entry> deezer(TrackQuery q, boolean titleOnly) {
        List<Entry> out = new ArrayList<>();
        String title = TrackMatcher.cleanTitle(q.title());
        if (title.isBlank()) {
            return out;
        }
        try {
            if (titleOnly || q.artist().isBlank()) {
                deezerSearch("track:\"" + title + "\"", out);
                if (out.isEmpty()) {
                    deezerSearch(title, out);
                }
            } else {
                deezerSearch("artist:\"" + q.artist() + "\" track:\"" + title + "\"", out);
                if (out.isEmpty()) {
                    deezerSearch((q.artist() + " " + title).trim(), out);
                }
            }
        } catch (Exception e) {
            LOG.debug("Deezer search failed: {}", e.toString());
        }
        return out;
    }

    private static void deezerSearch(String query, List<Entry> into) throws Exception {
        String body = get("https://api.deezer.com/search?limit=15&q=" + Net.encode(query));
        if (body == null || body.isBlank()) {
            return;
        }
        JsonElement root = JsonParser.parseString(body);
        JsonElement data = root.isJsonObject() ? root.getAsJsonObject().get("data") : null;
        if (data == null || !data.isJsonArray()) {
            return;
        }
        for (JsonElement el : data.getAsJsonArray()) {
            if (!el.isJsonObject()) {
                continue;
            }
            JsonObject t = el.getAsJsonObject();
            JsonObject artist = t.has("artist") && t.get("artist").isJsonObject() ? t.getAsJsonObject("artist") : null;
            JsonObject album = t.has("album") && t.get("album").isJsonObject() ? t.getAsJsonObject("album") : null;
            into.add(new Entry(str(t, "title"), str(artist, "name"), str(album, "title"), num(t, "duration") * 1000L));
        }
    }

    /** The iTunes Search API: Apple Music's catalog, strong where Deezer is thin. */
    private static List<Entry> itunes(TrackQuery q, boolean titleOnly) {
        List<Entry> out = new ArrayList<>();
        String title = TrackMatcher.cleanTitle(q.title());
        if (title.isBlank()) {
            return out;
        }
        try {
            String term = titleOnly || q.artist().isBlank() ? title : (q.artist() + " " + title).trim();
            String body = get("https://itunes.apple.com/search?media=music&entity=song&limit=15&term=" + Net.encode(term));
            if (body == null || body.isBlank()) {
                return out;
            }
            JsonElement root = JsonParser.parseString(body);
            JsonElement results = root.isJsonObject() ? root.getAsJsonObject().get("results") : null;
            if (results == null || !results.isJsonArray()) {
                return out;
            }
            for (JsonElement el : results.getAsJsonArray()) {
                if (!el.isJsonObject()) {
                    continue;
                }
                JsonObject t = el.getAsJsonObject();
                out.add(new Entry(str(t, "trackName"), str(t, "artistName"), str(t, "collectionName"), num(t, "trackTimeMillis")));
            }
        } catch (Exception e) {
            LOG.debug("iTunes search failed: {}", e.toString());
        }
        return out;
    }
}
