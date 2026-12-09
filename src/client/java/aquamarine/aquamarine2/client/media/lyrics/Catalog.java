package aquamarine.aquamarine2.client.media.lyrics;

import aquamarine.aquamarine2.client.media.Net;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;

/**
 * Finds how the music catalogs name the playing song, so the lyric sources are asked with the exact
 * title, artist and length they know it by. Two open catalogs are searched (Deezer and the iTunes
 * Search API, neither needs a key).
 * <p>
 * This is what makes edited uploads work: for "Song (sped up)" it finds the original recording and
 * its real length, so the lyrics are found by an exact lookup and re-timed by the true speed ratio
 * instead of a guess. It also turns a YouTube upload's loose naming into the catalog's.
 */
final class Catalog {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/lyrics");
    private static final long TIMEOUT_MS = 5000L;

    private Catalog() {
    }

    /** One catalog entry. */
    private record Entry(String title, String artist, String album, long durationMs) {
    }

    /**
     * Canonical readings for the given ones: at most three, best first. Edited readings get the
     * original's length; plain ones keep the player's length and only take the catalog's names.
     */
    static List<TrackQuery> resolve(List<TrackQuery> readings, BooleanSupplier cancelled) {
        List<TrackQuery> seeds = new ArrayList<>();
        boolean edited = readings.stream().anyMatch(TrackQuery::edited);
        for (TrackQuery q : readings) {
            if (seeds.size() >= 2) {
                break;
            }
            // edited tracks: only the readings of the original; others: the strict ones first
            if (edited != q.edited() || q.loose() && !seeds.isEmpty()) {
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
        Map<String, TrackQuery> out = new LinkedHashMap<>();
        for (TrackQuery seed : seeds) {
            if (cancelled.getAsBoolean()) {
                break;
            }
            CompletableFuture<List<Entry>> deezer = CompletableFuture.supplyAsync(() -> deezer(seed), Net.pool());
            CompletableFuture<List<Entry>> itunes = CompletableFuture.supplyAsync(() -> itunes(seed), Net.pool());
            List<Entry> all = new ArrayList<>();
            all.addAll(join(deezer));
            all.addAll(join(itunes));
            List<Entry> fit = new ArrayList<>();
            for (Entry e : all) {
                if (fits(seed, e)) {
                    fit.add(e);
                }
            }
            fit.sort(Comparator.comparingLong(e -> distance(seed, e.durationMs)));
            for (Entry e : fit) {
                long len = seed.edited() ? e.durationMs : seed.durationMs();
                TrackQuery c = new TrackQuery(e.title, e.artist, e.album, len, seed.variant(), seed.playingMs(), false);
                String key = TrackMatcher.fold(e.title) + '|' + TrackMatcher.fold(e.artist) + '|' + Math.round(len / 2000.0);
                out.putIfAbsent(key, c);
                if (out.size() >= 3) {
                    break;
                }
            }
            if (out.size() >= 3) {
                break;
            }
        }
        if (!out.isEmpty()) {
            TrackQuery first = out.values().iterator().next();
            LOG.debug("Catalog reading: {} - {} ({} ms)", first.artist(), first.title(), first.durationMs());
        }
        return new ArrayList<>(out.values());
    }

    private static List<Entry> join(CompletableFuture<List<Entry>> f) {
        try {
            return f.get(TIMEOUT_MS + 500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            f.cancel(true);
            return List.of();
        }
    }

    private static long distance(TrackQuery q, long ms) {
        long want = q.expectedOriginalMs();
        return want > 0L && ms > 0L ? Math.abs(ms - want) : 0L;
    }

    /** Whether a catalog entry is the song the reading means (for edited ones: its unedited original). */
    private static boolean fits(TrackQuery q, Entry e) {
        if (e.title.isBlank() || e.durationMs <= 0L) {
            return false;
        }
        // the original carries no edit marker of its own, and its other markers must agree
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

    /** Deezer's open search: a fielded query first, free text when the fields find nothing. */
    private static List<Entry> deezer(TrackQuery q) {
        List<Entry> out = new ArrayList<>();
        String title = TrackMatcher.cleanTitle(q.title());
        try {
            String fielded = q.artist().isBlank() ? "track:\"" + title + "\"" : "artist:\"" + q.artist() + "\" track:\"" + title + "\"";
            deezerSearch(fielded, out);
            if (out.isEmpty()) {
                deezerSearch((q.artist() + " " + title).trim(), out);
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
    private static List<Entry> itunes(TrackQuery q) {
        List<Entry> out = new ArrayList<>();
        try {
            String term = (q.artist() + " " + TrackMatcher.cleanTitle(q.title())).trim();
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
