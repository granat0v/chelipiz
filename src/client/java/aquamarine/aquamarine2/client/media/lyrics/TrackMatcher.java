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
 *   <li>Durations, when both are known, must be within two seconds.</li>
 * </ul>
 */
public final class TrackMatcher {
    public static final long DURATION_TOLERANCE_MS = 2000L;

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
        return !ca.isEmpty() && ca.equals(cb) && markers(a).equals(markers(b));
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
        if (q.durationMs() > 0L && durationMs <= 0L) {
            return false;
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
        boolean titleOk = a.equals(b) || (Math.min(a.length(), b.length()) >= 4 && (a.startsWith(b) || b.startsWith(a)));
        if (!titleOk) {
            return false;
        }
        return artist == null || artist.isBlank() || artistMatches(q.artist(), artist);
    }

    /**
     * Ways to read what the player reports. Browsers playing a video report the channel as the
     * artist and "Artist - Title (Official Video)" as the title, so that split is tried as well.
     */
    public static List<TrackQuery> readings(String title, String artist, String album, long durationMs) {
        List<TrackQuery> out = new ArrayList<>();
        String t = title == null ? "" : title.trim();
        String a = artist == null ? "" : artist.trim();
        if (!a.isEmpty()) {
            out.add(new TrackQuery(t, a, album == null ? "" : album.trim(), durationMs));
        }
        Matcher m = Pattern.compile("^(.+?)\\s+[-–—]\\s+(.+)$").matcher(t);
        if (m.matches()) {
            String left = m.group(1).trim();
            String right = m.group(2).trim();
            out.add(new TrackQuery(right, left, "", durationMs));
        }
        return out;
    }
}
