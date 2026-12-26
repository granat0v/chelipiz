package zombie.client.media.lyrics;

import zombie.client.media.MediaState;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;

/**
 * Finds the lyrics of the playing track in the background.
 * <p>
 * A lookup starts once the track has been stable for a moment (players often send the title before
 * the artist). All {@link LyricsSources sources} are asked at the same time, each on its own thread,
 * for every reading of the metadata. The first synced answer is shown the moment it arrives and is
 * replaced only by a clearly better one (word timing over line timing); the lookup ends once word
 * timing is in and better-ranked sources had {@link #WORD_GRACE_MS} to answer, or after {@link #DEADLINE_MS}.
 * Answers rank word-timed over line-timed over plain, then by source. Newer tracks cancel older
 * lookups, and the result is cached in memory and on disk, so a song heard again shows its lyrics at
 * once. Every candidate is checked against the track; when nothing passes, nothing is shown.
 */
public final class LyricsService {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/lyrics");
    private static final long SETTLE_MS = 450L;
    private static final long DEADLINE_MS = 22000L;
    /** How long a word-timed answer waits for better-ranked sources that are still working. */
    private static final long WORD_GRACE_MS = 1200L;
    private static final long MISS_TTL_MS = 15L * 60 * 1000; // retry misses after 15 minutes

    public enum Status { IDLE, LOADING, FOUND, NOT_FOUND, INSTRUMENTAL, FAILED }

    /** The lookup state of one track. {@code lyrics} is set only for FOUND. */
    public record Result(String key, Status status, Lyrics lyrics) {
    }

    private static final Result IDLE = new Result("", Status.IDLE, null);
    private static final AtomicInteger THREADS = new AtomicInteger();
    private static final ExecutorService WORKER = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "Zombie lyrics " + THREADS.incrementAndGet());
        t.setDaemon(true);
        return t;
    });
    private static final ExecutorService FETCH = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "Zombie lyrics fetch " + THREADS.incrementAndGet());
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
    private static volatile boolean configured;
    private static volatile boolean plainAllowed;
    private static String pendingKey = "";
    private static long pendingSince;
    private static String startedKey = "";
    /** Misses cached before the sources last changed are asked again. */
    private static volatile long missesValidFrom;

    private LyricsService() {
    }

    /** Settings from the player block; allowing plain text again retries tracks that were not found. */
    public static synchronized void configure(boolean on, boolean plain) {
        boolean changed = configured && plain != plainAllowed;
        enabled = on;
        configured = true;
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
        if (!enabled || !configured || !s.present()) {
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
        boolean plain = plainAllowed;
        WORKER.execute(() -> lookup(generation, key, s, plain));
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

    /** One source asked for one track; rank orders sources of equal quality (lower is better). */
    private record Provider(String name, int rank, Fetch fetch) {
    }

    @FunctionalInterface
    private interface Fetch {
        LyricsSources.Found get(TrackQuery q, String rawTitle, String rawArtist, BooleanSupplier cancelled) throws Exception;
    }

    private static final List<Provider> PROVIDERS = List.of(
            new Provider(LyricsSources.BETTER_LYRICS, 0, (q, rt, ra, c) -> LyricsSources.betterLyrics(q)),
            new Provider(LyricsSources.LYRICS_PLUS, 1, (q, rt, ra, c) -> LyricsSources.lyricsPlus(q, c)),
            new Provider(LyricsSources.MUSIXMATCH, 2, (q, rt, ra, c) -> LyricsSources.musixmatch(q)),
            new Provider(LyricsSources.LRC_RED, 3, (q, rt, ra, c) -> LyricsSources.lrcRed(q)),
            new Provider(LyricsSources.LRCLIB, 4, (q, rt, ra, c) -> LyricsSources.lrclib(q)),
            new Provider(LyricsSources.NETEASE, 5, (q, rt, ra, c) -> LyricsSources.netease(q)),
            new Provider(LyricsSources.KUGOU, 6, (q, rt, ra, c) -> LyricsSources.kugou(q)),
            new Provider(LyricsSources.QQ, 7, (q, rt, ra, c) -> LyricsSources.qq(q)),
            new Provider(LyricsSources.UNISON, 8, (q, rt, ra, c) -> LyricsSources.unison(q)),
            new Provider(LyricsSources.MEGALOBIZ, 9, (q, rt, ra, c) -> LyricsSources.megalobiz(q)),
            new Provider(LyricsSources.GENIUS, 10, (q, rt, ra, c) -> LyricsSources.genius(q, rt, ra)),
            new Provider(LyricsSources.LYRICS_OVH, 11, (q, rt, ra, c) -> LyricsSources.lyricsOvh(q)));

    private record Answer(Provider provider, LyricsSources.Found found, int quality, boolean failed) {
    }

    private static void lookup(int generation, String key, MediaState s, boolean plain) {
        if (stale(generation)) {
            return;
        }
        List<TrackQuery> readings = TrackMatcher.readings(s.title(), s.artist(), s.album(), s.durationMs());
        if (readings.isEmpty()) {
            finish(generation, key, new Result(key, Status.NOT_FOUND, null));
            return;
        }
        Path cache = cacheFile(readings.get(0));
        // Local user-supplied files (config/zombie/lyrics_local/*.lrc|.txt) always win instantly offline.
        LyricsSources.Found local = BuiltInCatalog.readLocal(readings, s.title(), s.artist());
        if (local != null) {
            finish(generation, key, toResult(key, local, s, true, System.currentTimeMillis(), false));
            return;
        }
        LyricsSources.Found found = readCache(cache);
        boolean failedAny = false;
        if (found == null && cachedMiss(cache)) {
            finish(generation, key, new Result(key, Status.NOT_FOUND, null));
            return;
        }
        long started = System.currentTimeMillis();
        if (found == null) {
            long deadline = started + DEADLINE_MS;
            BooleanSupplier cancelled = () -> stale(generation) || System.currentTimeMillis() > deadline;
            // how the catalogs & Genius name the song (including SoundCloud/reupload artist resolution)
            CompletableFuture<List<TrackQuery>> canonical = CompletableFuture.supplyAsync(
                    () -> Catalog.resolve(readings, s.title(), s.artist(), cancelled), FETCH);
            ExecutorCompletionService<Answer> done = new ExecutorCompletionService<>(FETCH);
            List<Future<Answer>> futures = new ArrayList<>();
            for (Provider p : PROVIDERS) {
                futures.add(done.submit(() -> ask(p, readings, canonical, s.title(), s.artist(), s.durationMs(), cancelled)));
            }
            boolean[] finished = new boolean[PROVIDERS.size()];
            Answer best = null;
            Answer shown = null;
            long bestAt = 0L;
            int remaining = PROVIDERS.size();
            try {
                while (remaining > 0 && !stale(generation)) {
                    long now = System.currentTimeMillis();
                    long wait = deadline - now;
                    // a word-timed answer only waits a short while for better-ranked sources
                    if (best != null && best.quality == 3) {
                        wait = Math.min(wait, bestAt + WORD_GRACE_MS - now);
                    }
                    Future<Answer> f = wait > 0L ? done.poll(wait, TimeUnit.MILLISECONDS) : null;
                    if (f == null) {
                        break;
                    }
                    remaining--;
                    Answer a;
                    try {
                        a = f.get();
                    } catch (ExecutionException e) {
                        failedAny = true;
                        continue;
                    }
                    finished[a.provider.rank] = true;
                    failedAny |= a.failed;
                    if (a.found != null && a.quality > 0 && (best == null || better(a, best))) {
                        best = a;
                        bestAt = System.currentTimeMillis();
                    }
                    if (best != null && best.quality == 3 && allBetterFinished(finished, best.provider.rank)) {
                        break;
                    }
                    // show synced lyrics the moment they exist; a better answer replaces them later
                    if (best != null && best != shown && best.quality >= 2
                            && (shown == null || best.quality > shown.quality)) {
                        Result interim = toResult(key, best.found, s, plain, started, true);
                        if (interim.status == Status.FOUND && !stale(generation)) {
                            shown = best;
                            finish(generation, key, interim);
                        }
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                for (Future<Answer> f : futures) {
                    f.cancel(true);
                }
            }
            if (stale(generation)) {
                return;
            }
            if (best != null && (best.quality >= 2 || plain)) {
                found = best.found;
            } else if (best != null) {
                failedAny = false; // plain text exists but is not wanted: a real miss
            }
            if (remaining > 0 && found == null) {
                failedAny = true; // ran out of time: not a miss worth remembering
            }
            if (found != null || !failedAny) {
                writeCache(cache, found);
            }
        }
        if (found == null) {
            finish(generation, key, new Result(key, failedAny ? Status.FAILED : Status.NOT_FOUND, null));
            return;
        }
        Result r = result;
        if (r.key.equals(key) && r.status == Status.FOUND && r.lyrics != null
                && found.source().equals(r.lyrics.source())) {
            finish(generation, key, r); // the interim answer was already the best one
            return;
        }
        finish(generation, key, toResult(key, found, s, plain, started, false));
    }

    private static Result toResult(String key, LyricsSources.Found found, MediaState s, boolean plain,
                                   long started, boolean interim) {
        if (found.format().equals(LyricsSources.Found.INSTRUMENTAL)) {
            return new Result(key, Status.INSTRUMENTAL, null);
        }
        Lyrics lyrics;
        try {
            lyrics = found.parse(s.durationMs());
        } catch (RuntimeException e) {
            LOG.debug("Lyrics from {} could not be parsed: {}", found.source(), e.toString());
            lyrics = null;
        }
        if (lyrics != null && !lyrics.synced() && !plain) {
            lyrics = null;
        }
        LOG.info("Lyrics for \"{}\" from {} ({}, {} ms{})", s.title(), found.source(),
                lyrics == null ? "unusable" : lyrics.wordTimed() ? "word-synced" : lyrics.synced() ? "line-synced" : "plain",
                System.currentTimeMillis() - started, interim ? ", first" : "");
        return lyrics == null ? new Result(key, Status.NOT_FOUND, null) : new Result(key, Status.FOUND, lyrics);
    }

    /**
     * Asks one source for each reading of the metadata until one gives a usable answer: the strict
     * readings first, then the catalog's names for the song once they are known, then the loose
     * last resorts. The original's lyrics found for an edited upload are re-timed to it.
     */
    private static Answer ask(Provider p, List<TrackQuery> readings, CompletableFuture<List<TrackQuery>> canonical,
                              String rawTitle, String rawArtist, long durationMs, BooleanSupplier cancelled) {
        boolean[] failed = {false};
        LyricsSources.Found[] plainOnly = {null};
        java.util.Set<String> tried = new java.util.HashSet<>();
        List<TrackQuery> loose = new ArrayList<>();
        boolean isGenius = p.name.equals(LyricsSources.GENIUS);
        boolean suspicious = TrackMatcher.isReuploadArtist(rawArtist);
        // On reuploads / SoundCloud uploader channels, let synced providers wait for Genius+Deezer+iTunes canonical names first
        // instead of wasting requests on the wrong uploader name (Genius itself searches immediately!).
        for (TrackQuery q : readings) {
            if (q.loose()) {
                loose.add(q);
                continue;
            }
            if (suspicious && !isGenius && TrackMatcher.artistMatches(q.artist(), rawArtist)) {
                loose.add(q);
                continue;
            }
            Answer a = tryReading(p, q, rawTitle, rawArtist, durationMs, cancelled, tried, failed, plainOnly);
            if (a != null) {
                return a;
            }
        }
        List<TrackQuery> extra = List.of();
        while (!cancelled.getAsBoolean()) {
            try {
                extra = canonical.get(150L, TimeUnit.MILLISECONDS);
                break;
            } catch (java.util.concurrent.TimeoutException e) {
                // keep waiting while the lookup lives
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                break;
            }
        }
        for (TrackQuery q : extra) {
            Answer a = tryReading(p, q, rawTitle, rawArtist, durationMs, cancelled, tried, failed, plainOnly);
            if (a != null) {
                return a;
            }
        }
        for (TrackQuery q : loose) {
            Answer a = tryReading(p, q, rawTitle, rawArtist, durationMs, cancelled, tried, failed, plainOnly);
            if (a != null) {
                return a;
            }
        }
        return new Answer(p, plainOnly[0], plainOnly[0] == null ? 0 : 1, failed[0] && plainOnly[0] == null);
    }

    private static Answer tryReading(Provider p, TrackQuery q, String rawTitle, String rawArtist, long durationMs,
                                     BooleanSupplier cancelled, java.util.Set<String> tried, boolean[] failed,
                                     LyricsSources.Found[] plainOnly) {
        if (cancelled.getAsBoolean() || Thread.currentThread().isInterrupted()) {
            return null;
        }
        String id = TrackMatcher.fold(q.title()) + '|' + TrackMatcher.fold(q.artist()) + '|' + q.durationMs() + '|' + q.edited();
        if (!tried.add(id)) {
            return null;
        }
        try {
            LyricsSources.Found f = p.fetch.get(q, rawTitle, rawArtist, cancelled);
            if (f == null) {
                return null;
            }
            f = f.retimed(q);
            int quality = f.quality(durationMs);
            if (quality >= 2) {
                return new Answer(p, f, quality, false);
            }
            if (quality == 1 && plainOnly[0] == null) {
                plainOnly[0] = f;
            }
        } catch (Exception e) {
            failed[0] = true;
            LOG.debug("{} lookup failed: {}", p.name, e.toString());
        }
        return null;
    }

    private static boolean better(Answer a, Answer b) {
        return a.quality != b.quality ? a.quality > b.quality : a.provider.rank < b.provider.rank;
    }

    private static boolean allBetterFinished(boolean[] finished, int rank) {
        for (int i = 0; i < rank; i++) {
            if (!finished[i]) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ disk cache

    private static Path cacheFile(TrackQuery q) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-1").digest(q.cacheKey().getBytes(StandardCharsets.UTF_8));
            return FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("lyrics7")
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
            long length = o.has("length") ? o.get("length").getAsLong() : 0L;
            Retime retime = null;
            if (o.has("retime") && o.get("retime").isJsonObject()) {
                JsonObject r = o.getAsJsonObject("retime");
                retime = new Retime(r.get("playing").getAsLong(), r.get("original").getAsLong(), r.get("exact").getAsBoolean(),
                        r.get("speed").getAsDouble(), r.get("reversed").getAsBoolean());
            }
            return new LyricsSources.Found(o.get("source").getAsString(), format, o.has("text") ? o.get("text").getAsString() : "",
                    length, retime);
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
            o.addProperty("v", 3);
            o.addProperty("at", System.currentTimeMillis());
            o.addProperty("format", found == null ? "none" : found.format());
            if (found != null) {
                o.addProperty("source", found.source());
                o.addProperty("text", found.text());
                o.addProperty("length", found.lengthMs());
                Retime r = found.retime();
                if (r != null) {
                    JsonObject ro = new JsonObject();
                    ro.addProperty("playing", r.playingMs());
                    ro.addProperty("original", r.originalMs());
                    ro.addProperty("exact", r.exact());
                    ro.addProperty("speed", r.speed());
                    ro.addProperty("reversed", r.reversed());
                    o.add("retime", ro);
                }
            }
            Files.writeString(file, o.toString(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            LOG.debug("Could not cache lyrics", e);
        }
    }
}
