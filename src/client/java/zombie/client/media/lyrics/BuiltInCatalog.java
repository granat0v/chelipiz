package zombie.client.media.lyrics;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.fxutil.Resources;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Stream;

/**
 * Built-in track catalog ({@code assets/zombie/lyrics/catalog.json}) plus optional user-supplied
 * local lyric files in {@code config/zombie/lyrics_local/}.
 * <p>
 * The built-in catalog stores verified metadata (canonical title, artist, album, duration, aliases
 * for stylized spellings like Latin {@code u} in Cyrillic titles) and direct Genius page URLs so
 * both synced providers and Genius resolve accurately even on reuploads or underground releases.
 * Full copyrighted lyrics are not bundled inside the repository.
 */
final class BuiltInCatalog {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/lyrics");
    private static final String RESOURCE_PATH = "assets/zombie/lyrics/catalog.json";
    private static final String LOCAL_SOURCE = "Local";

    record Entry(String title, String artist, String album, long durationMs, String geniusUrl,
                 List<String> names, List<String> stylizedNames, List<String> artists) {
    }

    private static final List<Entry> ENTRIES = load();

    private BuiltInCatalog() {
    }

    private static List<Entry> load() {
        List<Entry> out = new ArrayList<>();
        try {
            String json = Resources.readString(RESOURCE_PATH);
            if (json == null || json.isBlank()) {
                return List.of();
            }
            JsonElement root = JsonParser.parseString(json);
            if (!root.isJsonArray()) {
                return List.of();
            }
            for (JsonElement el : root.getAsJsonArray()) {
                if (!el.isJsonObject()) {
                    continue;
                }
                JsonObject o = el.getAsJsonObject();
                String title = str(o, "title");
                String artist = str(o, "artist");
                if (title.isBlank() || artist.isBlank()) {
                    continue;
                }
                String album = str(o, "album");
                long dur = o.has("durationMs") && !o.get("durationMs").isJsonNull() ? o.get("durationMs").getAsLong() : 0L;
                String url = str(o, "geniusUrl");
                Set<String> names = new LinkedHashSet<>();
                Set<String> stylized = new LinkedHashSet<>();
                addTitleForms(title, names, stylized);
                JsonArray aliases = o.has("aliases") && o.get("aliases").isJsonArray() ? o.getAsJsonArray("aliases") : null;
                if (aliases != null) {
                    for (JsonElement a : aliases) {
                        if (a.isJsonPrimitive()) {
                            addTitleForms(a.getAsString(), names, stylized);
                        }
                    }
                }
                List<String> artists = new ArrayList<>(TrackMatcher.artists(artist));
                out.add(new Entry(title, artist, album, dur, url,
                        List.copyOf(names), List.copyOf(stylized), List.copyOf(artists)));
            }
            LOG.debug("Loaded {} built-in lyric catalog entries", out.size());
        } catch (Exception e) {
            LOG.debug("Failed to load built-in lyrics catalog: {}", e.toString());
        }
        return List.copyOf(out);
    }

    private static void addTitleForms(String raw, Set<String> names, Set<String> stylized) {
        if (raw == null || raw.isBlank()) {
            return;
        }
        String f = TrackMatcher.fold(raw);
        if (!f.isEmpty()) {
            names.add(f);
        }
        String c = TrackMatcher.core(raw);
        if (!c.isEmpty()) {
            names.add(c);
        }
        String sf = TrackMatcher.stylizedFold(raw);
        if (!sf.isEmpty()) {
            stylized.add(sf);
        }
        String sc = TrackMatcher.stylizedFold(c);
        if (!sc.isEmpty()) {
            stylized.add(sc);
        }
    }

    /** Finds canonical metadata entries matching a playing track (strict artist check, or exact title on reuploads). */
    static List<Entry> find(TrackQuery q, String rawTitle, String rawArtist) {
        if (ENTRIES.isEmpty() || q == null) {
            return List.of();
        }
        String t = q.title();
        String a = q.artist();
        boolean badArtist = a.isBlank() || TrackMatcher.isReuploadArtist(a) || TrackMatcher.editChannel(a);
        boolean badRawArtist = rawArtist == null || rawArtist.isBlank()
                || TrackMatcher.isReuploadArtist(rawArtist) || TrackMatcher.editChannel(rawArtist);

        String foldT = TrackMatcher.fold(t);
        String coreT = TrackMatcher.core(t);
        String styT = TrackMatcher.stylizedFold(coreT);
        String rawCore = rawTitle == null ? "" : TrackMatcher.core(rawTitle);
        String rawSty = TrackMatcher.stylizedFold(rawCore);

        List<Entry> exact = new ArrayList<>();
        List<Entry> titleOnly = new ArrayList<>();
        for (Entry e : ENTRIES) {
            if (!matchesTitle(e, foldT, coreT, styT) && (rawCore.isEmpty() || !matchesTitle(e, rawCore, rawCore, rawSty))) {
                continue;
            }
            if (e.durationMs > 0L && !q.lengthFits(e.durationMs, 6000L)) {
                continue;
            }
            boolean artistOk = (!a.isBlank() && TrackMatcher.artistMatches(a, e.artist))
                    || (rawArtist != null && !rawArtist.isBlank() && TrackMatcher.artistMatches(rawArtist, e.artist))
                    || (rawTitle != null && artistInText(e.artists, rawTitle));
            if (artistOk) {
                exact.add(e);
            } else if (badArtist && badRawArtist && (styT.length() >= 5 || styT.indexOf(' ') > 0)) {
                titleOnly.add(e);
            }
        }
        return !exact.isEmpty() ? exact : (titleOnly.size() == 1 ? titleOnly : List.of());
    }

    /** Returns canonical {@link TrackQuery} entries from the built-in catalog to enrich online lookups. */
    static List<TrackQuery> canonicalQueries(TrackQuery q, String rawTitle, String rawArtist) {
        List<Entry> hits = find(q, rawTitle, rawArtist);
        if (hits.isEmpty()) {
            return List.of();
        }
        List<TrackQuery> out = new ArrayList<>(hits.size());
        for (Entry e : hits) {
            long len = q.edited() ? e.durationMs : (q.durationMs() > 0L ? q.durationMs() : e.durationMs);
            out.add(new TrackQuery(e.title, TrackMatcher.primaryArtist(e.artist), e.album, len,
                    q.variant(), q.playingMs(), false));
        }
        return out;
    }

    /** Returns a verified Genius URL for the track when present in the built-in catalog. */
    static String findGeniusUrl(TrackQuery q, String rawTitle, String rawArtist) {
        for (Entry e : find(q, rawTitle, rawArtist)) {
            if (e.geniusUrl != null && !e.geniusUrl.isBlank()) {
                return e.geniusUrl;
            }
        }
        return null;
    }

    /**
     * Reads optional user-supplied local lyrics from {@code config/zombie/lyrics_local/}.
     * Supported filenames: {@code Artist - Title.lrc}, {@code Artist - Title.txt}, {@code Title.lrc}, {@code Title.txt}.
     */
    static LyricsSources.Found readLocal(List<TrackQuery> readings, String rawTitle, String rawArtist) {
        if (readings == null || readings.isEmpty()) {
            return null;
        }
        Path dir;
        try {
            dir = FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("lyrics_local");
        } catch (Throwable t) {
            return null;
        }
        if (!Files.isDirectory(dir)) {
            return null;
        }
        List<String> wantTitles = new ArrayList<>();
        List<String> wantArtists = new ArrayList<>();
        for (TrackQuery q : readings) {
            String ct = TrackMatcher.stylizedFold(TrackMatcher.core(q.title()));
            if (!ct.isEmpty() && !wantTitles.contains(ct)) {
                wantTitles.add(ct);
            }
            String pa = TrackMatcher.stylizedFold(TrackMatcher.primaryArtist(q.artist()));
            if (!pa.isEmpty() && !wantArtists.contains(pa)) {
                wantArtists.add(pa);
            }
        }
        for (Entry e : find(readings.get(0), rawTitle, rawArtist)) {
            String ct = TrackMatcher.stylizedFold(TrackMatcher.core(e.title));
            if (!ct.isEmpty() && !wantTitles.contains(ct)) {
                wantTitles.add(ct);
            }
            for (String ea : e.artists) {
                String sa = TrackMatcher.stylizedFold(ea);
                if (!sa.isEmpty() && !wantArtists.contains(sa)) {
                    wantArtists.add(sa);
                }
            }
        }

        Path best = null;
        boolean bestLrc = false;
        try (Stream<Path> files = Files.list(dir)) {
            for (Path file : files.toList()) {
                if (!Files.isRegularFile(file)) {
                    continue;
                }
                String name = file.getFileName().toString();
                String low = name.toLowerCase(Locale.ROOT);
                boolean isLrc = low.endsWith(".lrc");
                if (!isLrc && !low.endsWith(".txt")) {
                    continue;
                }
                String stem = name.substring(0, name.length() - 4).trim();
                boolean matched = false;
                int sep = stem.indexOf(" - ");
                if (sep > 0) {
                    String fa = TrackMatcher.stylizedFold(stem.substring(0, sep));
                    String ft = TrackMatcher.stylizedFold(TrackMatcher.core(stem.substring(sep + 3)));
                    if (wantTitles.contains(ft) && (wantArtists.isEmpty() || wantArtists.contains(fa))) {
                        matched = true;
                    }
                } else {
                    String ft = TrackMatcher.stylizedFold(TrackMatcher.core(stem));
                    if (wantTitles.contains(ft)) {
                        matched = true;
                    }
                }
                if (matched && (best == null || (isLrc && !bestLrc))) {
                    best = file;
                    bestLrc = isLrc;
                }
            }
        } catch (Exception e) {
            return null;
        }
        if (best == null) {
            return null;
        }
        try {
            String text = Files.readString(best, StandardCharsets.UTF_8).trim();
            if (text.isEmpty()) {
                return null;
            }
            return new LyricsSources.Found(LOCAL_SOURCE, bestLrc ? LyricsSources.Found.LRC : LyricsSources.Found.PLAIN, text);
        } catch (Exception e) {
            return null;
        }
    }

    private static boolean matchesTitle(Entry e, String foldT, String coreT, String styT) {
        if (!foldT.isEmpty() && e.names.contains(foldT)) {
            return true;
        }
        if (!coreT.isEmpty() && e.names.contains(coreT)) {
            return true;
        }
        return !styT.isEmpty() && e.stylizedNames.contains(styT);
    }

    private static boolean artistInText(List<String> artists, String text) {
        String ft = " " + TrackMatcher.stylizedFold(text) + " ";
        for (String a : artists) {
            String sa = TrackMatcher.stylizedFold(a);
            if (sa.length() >= 4 && ft.contains(" " + sa + " ")) {
                return true;
            }
        }
        return false;
    }

    private static String str(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        return e == null || e.isJsonNull() || !e.isJsonPrimitive() ? "" : e.getAsString();
    }
}
