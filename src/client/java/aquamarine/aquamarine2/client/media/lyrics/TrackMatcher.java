package aquamarine.aquamarine2.client.media.lyrics;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Decides whether a catalog entry is the track that is playing. The rule is strict on purpose:
 * no lyrics are better than the lyrics of another song.
 * <ul>
 *   <li>Titles must be equal once noise is removed: "(feat. X)", "- Remastered 2011",
 *       "[Official Video]", "(Lyrics)" and the like, case, accents and punctuation.</li>
 *   <li>Version markers must agree: a live, acoustic, remix, sped up or instrumental version
 *       never matches the studio one and vice versa.</li>
 *   <li>At least one artist must be shared (split on "&", ",", "feat.", "x", ...; YouTube's
 *       "- Topic" and "VEVO" are dropped).</li>
 *   <li>Durations, when both are known, must be within a few seconds (players and catalogs round
 *       differently, and uploads often carry a second of silence).</li>
 * </ul>
 * Names written in another script count as the same ("Кино" / "Kino"), and a title may differ by a
 * typo or a missing word when it is long enough.
 */
public final class TrackMatcher {
    public static final long DURATION_TOLERANCE_MS = 3500L;

    private static final Pattern BRACKETS = Pattern.compile("[(\\[{【（「](.*?)[)\\]}】）」]");
    private static final Pattern FEAT_TAIL = Pattern.compile("\\s+(feat\\.?|ft\\.|featuring|prod\\.?|при уч\\.?)\\s+.*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern DASH_TAIL = Pattern.compile("\\s+[-–—|/]\\s+(.*)$");
    private static final Pattern NOISE = Pattern.compile(
            "(feat|ft\\.|featuring|with |prod|official|video|audio|lyric|visuali[sz]er|\\bhd\\b|\\bhq\\b|\\b4k\\b|remaster|explicit|\\bclean\\b|radio edit|"
                    + "\\bmono\\b|\\bstereo\\b|bonus|\\bmv\\b|m/v|клип|премьера|official|from |\\bost\\b|soundtrack|single|version|ver\\.|\\bedit\\b|\\d{4})",
            Pattern.CASE_INSENSITIVE);
    private static final String[] MARKERS = {"live", "acoustic", "remix", "sped up", "speed up", "slowed", "reverb",
            "instrumental", "karaoke", "cover", "demo", "nightcore", "unplugged", "reprise", "orchestral", "piano",
            "8d", "mashup", "bootleg", "vip", "a cappella", "acapella", "концерт", "акустик", "ремикс"};
    private static final Pattern ARTIST_SPLIT = Pattern.compile(
            "\\s*(,|&|;|/|\\+|、|\\s+x\\s+|\\s+×\\s+|\\s+and\\s+|\\s+и\\s+|\\s+feat\\.?\\s+|\\s+ft\\.?\\s+|\\s+featuring\\s+|\\s+with\\s+|\\s+vs\\.?\\s+)\\s*",
            Pattern.CASE_INSENSITIVE);

    private TrackMatcher() {
    }

    /** Lower case, compatibility forms folded, accents and punctuation removed, spaces collapsed. */
    public static String fold(String s) {
        if (s == null) {
            return "";
        }
        String t = Normalizer.normalize(s, Normalizer.Form.NFKC).toLowerCase(Locale.ROOT)
                .replace('ё', 'е').replace("&", " and ").replace('’', '\'').replace('‘', '\'').replace('`', '\'');
        t = Normalizer.normalize(t, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        t = t.replace("'", "");
        StringBuilder b = new StringBuilder(t.length());
        boolean space = true;
        for (int i = 0; i < t.length(); ) {
            int cp = t.codePointAt(i);
            i += Character.charCount(cp);
            if (Character.isLetterOrDigit(cp)) {
                b.appendCodePoint(cp);
                space = false;
            } else if (!space) {
                b.append(' ');
                space = true;
            }
        }
        return b.toString().trim();
    }

    /** Version markers present in a title (live, remix, ...). */
    public static Set<String> markers(String title) {
        String f = " " + fold(title) + " ";
        Set<String> found = new LinkedHashSet<>();
        for (String m : MARKERS) {
            if (f.contains(" " + m + " ")) {
                found.add(m.equals("speed up") ? "sped up" : m);
            }
        }
        return found;
    }

    /** The title without brackets, featured artists and descriptive " - ..." tails. */
    public static String core(String title) {
        if (title == null) {
            return "";
        }
        String t = BRACKETS.matcher(title).replaceAll(" ");
        t = FEAT_TAIL.matcher(t).replaceAll("");
        Matcher dash = DASH_TAIL.matcher(t);
        if (dash.find()) {
            String tail = dash.group(1);
            if (NOISE.matcher(tail).find() || !markers(tail).isEmpty()) {
                t = t.substring(0, dash.start());
            }
        }
        String f = fold(t);
        return f.isEmpty() ? fold(title) : f;
    }

    public static boolean titleMatches(String a, String b) {
        String ca = core(a);
        String cb = core(b);
        if (ca.isEmpty() || cb.isEmpty() || !markers(a).equals(markers(b))) {
            return false;
        }
        if (ca.equals(cb) || translit(ca).equals(translit(cb))) {
            return true;
        }
        String ta = translit(ca);
        String tb = translit(cb);
        int shorter = Math.min(ta.length(), tb.length());
        // "Song" / "Song Pt 2" stays apart, but a long title may lose a word or carry a typo
        return shorter >= 10 && similarity(ta, tb) >= 0.88;
    }

    private static final String[] CYR = {"а", "a", "б", "b", "в", "v", "г", "g", "д", "d", "е", "e", "ж", "zh", "з", "z",
            "и", "i", "й", "y", "к", "k", "л", "l", "м", "m", "н", "n", "о", "o", "п", "p", "р", "r", "с", "s", "т", "t",
            "у", "u", "ф", "f", "х", "h", "ц", "ts", "ч", "ch", "ш", "sh", "щ", "sch", "ъ", "", "ы", "y", "ь", "", "э", "e",
            "ю", "yu", "я", "ya", "і", "i", "ї", "yi", "є", "ye", "ґ", "g"};
    private static final java.util.Map<Integer, String> CYR_MAP = new java.util.HashMap<>();

    static {
        for (int i = 0; i < CYR.length; i += 2) {
            CYR_MAP.put(CYR[i].codePointAt(0), CYR[i + 1]);
        }
    }

    /**
     * A folded string in Latin letters, with the spellings that vary between romanizations brought
     * together (kh/h, ks/x, j/y, w/v), so "Кино" and "Kino" or "Мумий Тролль" and "Mumiy Troll" meet.
     */
    public static String translit(String folded) {
        StringBuilder b = new StringBuilder(folded.length() + 8);
        folded.codePoints().forEach(cp -> {
            String r = CYR_MAP.get(cp);
            if (r != null) {
                b.append(r);
            } else {
                b.appendCodePoint(cp);
            }
        });
        // fold() has already turned "й" into "и", so word endings like "-ий", "-ый" arrive as "ii", "yi"
        return b.toString().replace("kh", "h").replace("ks", "x").replace("j", "y").replace("w", "v")
                .replaceAll("[iy][iy](?=\\s|$)", "y").replaceAll("(.)\\1", "$1");
    }

    /** 1 - edit distance / length of the longer string. */
    static double similarity(String a, String b) {
        int n = a.length();
        int m = b.length();
        if (n == 0 || m == 0) {
            return 0.0;
        }
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];
        for (int j = 0; j <= m; j++) {
            prev[j] = j;
        }
        for (int i = 1; i <= n; i++) {
            cur[0] = i;
            for (int j = 1; j <= m; j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                cur[j] = Math.min(Math.min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost);
            }
            int[] t = prev;
            prev = cur;
            cur = t;
        }
        return 1.0 - prev[m] / (double) Math.max(n, m);
    }

    /** Individual artist names, folded. */
    public static List<String> artists(String artist) {
        List<String> out = new ArrayList<>();
        if (artist == null) {
            return out;
        }
        String a = artist.replaceAll("(?i)\\s*-\\s*topic$", "").replaceAll("(?i)vevo$", "").replaceAll("(?i)\\s+official$", "");
        for (String part : ARTIST_SPLIT.split(a)) {
            String f = fold(part);
            if (!f.isEmpty()) {
                out.add(f);
            }
        }
        String whole = fold(a);
        if (!whole.isEmpty() && !out.contains(whole)) {
            out.add(whole);
        }
        return out;
    }

    public static boolean artistMatches(String a, String b) {
        List<String> la = artists(a);
        List<String> lb = artists(b);
        if (la.isEmpty() || lb.isEmpty()) {
            return false;
        }
        for (String x : la) {
            if (lb.contains(x)) {
                return true;
            }
        }
        // another script: "Кино" / "Kino"
        for (String x : la) {
            String tx = translit(x);
            for (String y : lb) {
                if (tx.length() >= 3 && tx.equals(translit(y))) {
                    return true;
                }
            }
        }
        // "The Beatles" / "Beatles"
        for (String x : la) {
            for (String y : lb) {
                if (x.replaceFirst("^the ", "").equals(y.replaceFirst("^the ", ""))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean durationMatches(long oursMs, long theirsMs) {
        return oursMs <= 0L || theirsMs <= 0L || Math.abs(oursMs - theirsMs) <= DURATION_TOLERANCE_MS;
    }

    /** Full check of a catalog entry against the query. */
    public static boolean matches(TrackQuery q, String title, String artist, long durationMs) {
        if (q.artist().isBlank()) {
            // a bare title says little: only with both lengths known and close
            return q.durationMs() > 0L && durationMs > 0L && Math.abs(q.durationMs() - durationMs) <= 2000L
                    && titleMatches(q.title(), title);
        }
        return titleMatches(q.title(), title) && artistMatches(q.artist(), artist) && durationMatches(q.durationMs(), durationMs);
    }

    /**
     * Check for curated sources that already searched by title, artist and length themselves (Better
     * Lyrics, LyricsPlus, lrc.red, Unison): the core titles must agree (one may extend the other, as in
     * "Song" / "Song (2015 Remaster)") and an artist must be shared. Version markers are not compared,
     * the length check of the caller tells versions apart.
     */
    public static boolean looselyMatches(TrackQuery q, String title, String artist) {
        String a = core(q.title());
        String b = core(title);
        if (a.isEmpty() || b.isEmpty()) {
            return false;
        }
        String ta = translit(a);
        String tb = translit(b);
        boolean titleOk = a.equals(b) || ta.equals(tb)
                || (Math.min(a.length(), b.length()) >= 4 && (ta.startsWith(tb) || tb.startsWith(ta)))
                || (Math.min(ta.length(), tb.length()) >= 10 && similarity(ta, tb) >= 0.88);
        if (!titleOk) {
            return false;
        }
        return artist == null || artist.isBlank() || q.artist().isBlank() || artistMatches(q.artist(), artist);
    }

    private static final Pattern DASH_SPLIT = Pattern.compile("^(.+?)\\s+[-–—|]\\s+(.+)$");
    private static final Pattern QUOTED = Pattern.compile("^(.+?)\\s*[«\"“„](.+?)[»\"”“]\\s*(.*)$");
    private static final Pattern NOISE_BRACKET = Pattern.compile("\\s*[(\\[{【（「]([^)\\]}】）」]*)[)\\]}】）」]");
    private static final Pattern PRIMARY_SPLIT = Pattern.compile(
            "\\s*(,|;|/|&|\\s+x\\s+|\\s+×\\s+|\\s+feat\\.?\\s+|\\s+ft\\.?\\s+|\\s+featuring\\s+|\\s+при уч\\.?\\s+)\\s*",
            Pattern.CASE_INSENSITIVE);

    /** The title as written, without "(Official Video)", "[Lyrics]", "(feat. X)" and such; version markers stay. */
    public static String cleanTitle(String title) {
        if (title == null) {
            return "";
        }
        Matcher m = NOISE_BRACKET.matcher(title);
        StringBuilder b = new StringBuilder();
        while (m.find()) {
            String inner = m.group(1);
            boolean noise = NOISE.matcher(inner).find() && markers(inner).isEmpty();
            m.appendReplacement(b, noise ? "" : Matcher.quoteReplacement(m.group()));
        }
        m.appendTail(b);
        String t = FEAT_TAIL.matcher(b.toString()).replaceAll("");
        Matcher dash = DASH_TAIL.matcher(t);
        if (dash.find()) {
            String tail = dash.group(1);
            if (NOISE.matcher(tail).find() && markers(tail).isEmpty()) {
                t = t.substring(0, dash.start());
            }
        }
        t = t.replaceAll("\\s+", " ").trim().replaceAll("^[\"'«“]+|[\"'»”]+$", "").trim();
        return t.isEmpty() ? title.trim() : t;
    }

    /** The first named artist, without the " - Topic" and "VEVO" of YouTube channels. */
    public static String primaryArtist(String artist) {
        if (artist == null) {
            return "";
        }
        String a = artist.replaceAll("(?i)\\s*-\\s*topic$", "").replaceAll("(?i)vevo$", "").replaceAll("(?i)\\s+official$", "").trim();
        String[] parts = PRIMARY_SPLIT.split(a);
        return parts.length > 0 && !parts[0].isBlank() ? parts[0].trim() : a;
    }

    /**
     * Ways to read what the player reports, best first: as reported; cleaned up (noise out of the
     * title, the first artist only); and for browsers, which report the channel as the artist and
     * "Artist - Title (Official Video)" or "Artist «Title»" as the title, those splits. A bare title is
     * the last resort when there is no artist at all.
     */
    public static List<TrackQuery> readings(String title, String artist, String album, long durationMs) {
        java.util.LinkedHashMap<String, TrackQuery> out = new java.util.LinkedHashMap<>();
        String t = title == null ? "" : title.trim();
        String a = artist == null ? "" : artist.trim();
        String al = album == null ? "" : album.trim();
        if (t.isEmpty()) {
            return new ArrayList<>();
        }
        if (!a.isEmpty()) {
            put(out, t, a, al, durationMs);
            put(out, cleanTitle(t), primaryArtist(a), al, durationMs);
        }
        Matcher m = DASH_SPLIT.matcher(t);
        if (m.matches()) {
            put(out, cleanTitle(m.group(2).trim()), primaryArtist(m.group(1).trim()), "", durationMs);
        }
        Matcher q = QUOTED.matcher(t);
        if (q.matches() && !q.group(1).isBlank()) {
            put(out, q.group(2).trim(), primaryArtist(q.group(1).replaceAll("[-–—:]\\s*$", "").trim()), "", durationMs);
        }
        if (a.isEmpty() && out.isEmpty()) {
            put(out, cleanTitle(t), "", "", durationMs);
        }
        List<TrackQuery> list = new ArrayList<>(out.values());
        return list.size() > 4 ? new ArrayList<>(list.subList(0, 4)) : list;
    }

    private static void put(java.util.Map<String, TrackQuery> out, String title, String artist, String album, long durationMs) {
        if (title.isBlank()) {
            return;
        }
        String key = fold(title) + '|' + fold(artist);
        out.putIfAbsent(key, new TrackQuery(title, artist, album, durationMs));
    }
}
