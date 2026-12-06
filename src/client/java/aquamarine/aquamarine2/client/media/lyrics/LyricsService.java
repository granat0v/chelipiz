package aquamarine.aquamarine2.client.media.lyrics;

import aquamarine.aquamarine2.client.media.MediaState;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Finds the lyrics of the playing track in the background.
 * <p>
 * A lookup starts once the track has been stable for a moment (players often send the title before
 * the artist). It runs on one worker thread, newer tracks cancel older lookups, and the result is
 * cached in memory and on disk, so a song heard again shows its lyrics at once without a request.
 * The order is: cache, then NetEase and LRCLIB for every reading of the metadata (word timing
 * wins), then LRCLIB again with canonical names from iTunes / Deezer / MusicBrainz, then plain
 * text if that is allowed. Every candidate goes through {@link TrackMatcher}; when nothing
 * passes, the answer is "not found" and nothing is shown.
 */
public final class LyricsService {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/lyrics");
    private static final long SETTLE_MS = 700L;
    private static final long MISS_TTL_MS = 2L * 24 * 3600 * 1000;

    public enum Status { IDLE, LOADING, FOUND, NOT_FOUND, INSTRUMENTAL, FAILED }

    /** The lookup state of one track. {@code lyrics} is set only for FOUND. */
    public record Result(String key, Status status, Lyrics lyrics) {
    }

    private static final Result IDLE = new Result("", Status.IDLE, null);
    private static final AtomicInteger THREADS = new AtomicInteger();
    private static final ExecutorService WORKER = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "Aquamarine lyrics " + THREADS.incrementAndGet());
        t.setDaemon(true);
        return t;
    });
    private static final AtomicInteger GENERATION = new AtomicInteger();
    private static final Map<String, Result> MEMORY = new LinkedHashMap<>(32, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Result> eldest) {
            return size() > 48;
        }
    };

    private static volatile Result result = IDLE;
    private static volatile boolean enabled;
    /** Null until the player block first passes its settings. */
    private static volatile Set<String> sources;
    private static volatile boolean plainAllowed;
    private static String pendingKey = "";
    private static long pendingSince;
    private static String startedKey = "";
    /** Misses cached before the sources last changed are asked again. */
    private static volatile long missesValidFrom;

    private LyricsService() {
    }

    /** Source names for the settings, in lookup order. */
    public static List<String> sourceNames() {
        return List.of(LyricsSources.LRCLIB, LyricsSources.NETEASE, LyricsSources.ITUNES, LyricsSources.DEEZER,
                LyricsSources.MUSICBRAINZ, LyricsSources.GENIUS);
    }

    public static String[] defaultSources() {
        return new String[]{LyricsSources.LRCLIB, LyricsSources.NETEASE, LyricsSources.ITUNES, LyricsSources.DEEZER, LyricsSources.MUSICBRAINZ};
    }

    /** Settings from the player block; a change retries tracks that were not found. */
    public static synchronized void configure(boolean on, Set<String> enabledSources, boolean plain) {
        boolean changed = sources != null && (!enabledSources.equals(sources) || plain != plainAllowed);
        enabled = on;
        sources = Set.copyOf(enabledSources);
        plainAllowed = plain;
        if (changed) {
            missesValidFrom = System.currentTimeMillis();
            MEMORY.values().removeIf(r -> r.status != Status.FOUND && r.status != Status.INSTRUMENTAL);
            if (result.status == Status.NOT_FOUND || result.status == Status.FAILED) {
                startedKey = "";
            }
        }
    }

    /** Lookup identity of a state: the track plus its length, which some players fill in late. */
    private static String key(MediaState s) {
        return s.trackKey() + '\u001f' + Math.round(s.durationMs() / 1000.0);
    }

    /** Client tick: starts a lookup when the track changed and has settled. */
    public static synchronized void tick(MediaState s) {
        if (!enabled || sources == null || !s.present()) {
            pendingKey = "";
            return;
        }
        String key = key(s);
        long now = System.currentTimeMillis();
        if (!key.equals(pendingKey)) {
            pendingKey = key;
            pendingSince = now;
            return;
        }
        if (key.equals(startedKey) || now - pendingSince < SETTLE_MS) {
            return;
        }
        startedKey = key;
        Result cached = MEMORY.get(key);
        if (cached != null) {
            result = cached;
            return;
        }
        int generation = GENERATION.incrementAndGet();
        result = new Result(key, Status.LOADING, null);
        Set<String> src = sources;
        boolean plain = plainAllowed;
        WORKER.execute(() -> lookup(generation, key, s, src, plain));
    }

    /** The lookup state for this track (LOADING while it has not finished). */
    public static Result current(MediaState s) {
        if (!s.present()) {
            return IDLE;
        }
        Result r = result;
        if (r.key.equals(key(s))) {
            return r;
        }
        return new Result(key(s), enabled ? Status.LOADING : Status.IDLE, null);
    }

    private static boolean stale(int generation) {
        return GENERATION.get() != generation;
    }

    private static void finish(int generation, String key, Result r) {
        synchronized (LyricsService.class) {
            if (r.status != Status.FAILED) {
                MEMORY.put(key, r);
            }
            if (!stale(generation)) {
                result = r;
            }
        }
    }

    // ------------------------------------------------------------------ worker

    private static void lookup(int generation, String key, MediaState s, Set<String> src, boolean plain) {
        if (stale(generation)) {
            return;
        }
        List<TrackQuery> readings = TrackMatcher.readings(s.title(), s.artist(), s.album(), s.durationMs());
        if (readings.isEmpty()) {
            finish(generation, key, new Result(key, Status.NOT_FOUND, null));
            return;
        }
        Path cache = cacheFile(readings.get(0));
        LyricsSources.Found found = readCache(cache);
        boolean failedAny = false;
        if (found == null && cachedMiss(cache)) {
            finish(generation, key, new Result(key, Status.NOT_FOUND, null));
            return;
        }
        if (found == null) {
            LyricsSources.Found plainCandidate = null;
            LyricsSources.Found lineSynced = null;
            outer:
            for (TrackQuery q : readings) {
                for (String source : List.of(LyricsSources.NETEASE, LyricsSources.LRCLIB)) {
                    if (!src.contains(source) || stale(generation)) {
                        continue;
                    }
                    try {
                        LyricsSources.Found f = source.equals(LyricsSources.NETEASE) ? LyricsSources.netease(q) : LyricsSources.lrclib(q);
                        if (f == null) {
                            continue;
                        }
                        if (f.format().equals(LyricsSources.Found.INSTRUMENTAL)) {
                            found = f;
                            break outer;
                        }
                        Lyrics parsed = f.parse(s.durationMs());
                        if (parsed == null) {
                            continue;
                        }
                        if (parsed.synced() && parsed.wordTimed()) {
                            found = f;
                            break outer;
                        }
                        if (parsed.synced() && lineSynced == null) {
                            lineSynced = f;
                        } else if (!parsed.synced() && plainCandidate == null) {
                            plainCandidate = f;
                        }
                    } catch (Exception e) {
                        failedAny = true;
                        LOG.debug("{} lookup failed: {}", source, e.toString());
                    }
                }
                if (lineSynced != null) {
                    break;
                }
            }
            if (found == null) {
                found = lineSynced;
            }
            boolean catalogs = src.contains(LyricsSources.ITUNES) || src.contains(LyricsSources.DEEZER) || src.contains(LyricsSources.MUSICBRAINZ);
            if (found == null && catalogs && src.contains(LyricsSources.LRCLIB) && s.durationMs() > 0L && !stale(generation)) {
                for (TrackQuery q : readings) {
                    List<TrackQuery> names = LyricsSources.canonical(q, src.contains(LyricsSources.ITUNES),
                            src.contains(LyricsSources.DEEZER), src.contains(LyricsSources.MUSICBRAINZ));
                    for (TrackQuery c : names) {
                        if (stale(generation) || c.cacheKey().equals(q.cacheKey())) {
                            continue;
                        }
                        try {
                            LyricsSources.Found f = LyricsSources.lrclib(c);
                            if (f != null && (f.synced() || f.format().equals(LyricsSources.Found.INSTRUMENTAL))) {
                                found = f;
                                break;
                            }
                            if (f != null && plainCandidate == null) {
                                plainCandidate = f;
                            }
                        } catch (Exception e) {
                            failedAny = true;
                        }
                    }
                    if (found != null) {
                        break;
                    }
                }
            }
            if (found == null && plain) {
                found = plainCandidate;
                if (found == null && src.contains(LyricsSources.GENIUS) && !stale(generation)) {
                    for (TrackQuery q : readings) {
                        try {
                            found = LyricsSources.genius(q);
                        } catch (Exception e) {
                            failedAny = true;
                        }
                        if (found != null) {
                            break;
                        }
                    }
                }
            }
            if (stale(generation)) {
                return;
            }
            if (found != null || !failedAny) {
                writeCache(cache, found);
            }
        }
        if (found == null) {
            finish(generation, key, new Result(key, failedAny ? Status.FAILED : Status.NOT_FOUND, null));
            return;
        }
        if (found.format().equals(LyricsSources.Found.INSTRUMENTAL)) {
            finish(generation, key, new Result(key, Status.INSTRUMENTAL, null));
            return;
        }
        if (!found.synced() && !plain) {
            finish(generation, key, new Result(key, Status.NOT_FOUND, null));
            return;
        }
        Lyrics lyrics = found.parse(s.durationMs());
        LOG.info("Lyrics for \"{}\" from {} ({})", s.title(), found.source(),
                lyrics == null ? "unparsable" : lyrics.wordTimed() ? "word-synced" : lyrics.synced() ? "line-synced" : "plain");
        finish(generation, key, lyrics == null ? new Result(key, Status.NOT_FOUND, null) : new Result(key, Status.FOUND, lyrics));
    }

    // ------------------------------------------------------------------ disk cache

    private static Path cacheFile(TrackQuery q) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-1").digest(q.cacheKey().getBytes(StandardCharsets.UTF_8));
            return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("lyrics")
                    .resolve(HexFormat.of().formatHex(digest, 0, 10) + ".json");
        } catch (Exception e) {
            return null;
        }
    }

    /** A cached answer; a cached miss counts as "look again" once it is two days old. */
    private static LyricsSources.Found readCache(Path file) {
        if (file == null || !Files.exists(file)) {
            return null;
        }
        try {
            JsonObject o = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            String format = o.get("format").getAsString();
            if (format.equals("none")) {
                return null;
            }
            return new LyricsSources.Found(o.get("source").getAsString(), format, o.has("text") ? o.get("text").getAsString() : "");
        } catch (Exception e) {
            return null;
        }
    }

    /** Whether a fresh cached miss exists, so the network is not asked again. */
    static boolean cachedMiss(Path file) {
        if (file == null || !Files.exists(file)) {
            return false;
        }
        try {
            JsonObject o = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            long at = o.get("at").getAsLong();
            return o.get("format").getAsString().equals("none") && at >= missesValidFrom && System.currentTimeMillis() - at < MISS_TTL_MS;
        } catch (Exception e) {
            return false;
        }
    }

    private static void writeCache(Path file, LyricsSources.Found found) {
        if (file == null) {
            return;
        }
        try {
            Files.createDirectories(file.getParent());
            JsonObject o = new JsonObject();
            o.addProperty("v", 1);
            o.addProperty("at", System.currentTimeMillis());
            o.addProperty("format", found == null ? "none" : found.format());
            if (found != null) {
                o.addProperty("source", found.source());
                o.addProperty("text", found.text());
            }
            Files.writeString(file, o.toString(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            LOG.debug("Could not cache lyrics", e);
        }
    }
}
