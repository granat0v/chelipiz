package zombie.client.media.lyrics;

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
    private static final Pattern FEAT_TAIL = Pattern.compile("\\s+(feat\\.?|ft\\.|featuring|prod\\.?|p\\.|w/|dir\\.?|при уч\\.?)\\s+.*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern DASH_TAIL = Pattern.compile("\\s+[-–—|/•·~]\\s+(.*)$");
    private static final Pattern NOISE = Pattern.compile(
            "(feat|ft\\.|featuring|with |w/|prod\\b|\\bp\\.\\s*\\S|\\bprod\\.\\s*by|dir\\b|official|video|audio|lyric|visuali[sz]er|\\bhd\\b|\\bhq\\b|\\b4k\\b|remaster|explicit|\\bclean\\b|radio edit|"
                    + "\\bmono\\b|\\bstereo\\b|bonus|\\bmv\\b|m/v|клип|премьера|from |\\bost\\b|soundtrack|single|version|ver\\.|\\bedit\\b|\\d{4}|"
                    + "reupload|перезалив|слив|leak(?:ed)?|unreleased|snippet|сниппет|демка|free\\s*dl|free\\s*download|out\\s*now|"
                    + "bass\\s*boosted|boosted|full\\s*(?:version|song|audio)|no\\s*tag|extended|type\\s*beat|soundcloud|youtube|"
                    + "\\bhexd\\b|\\bhexed\\b|tg\\s*@|тг\\s*@|t\\.me/)",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern REUPLOAD_ARTIST = Pattern.compile(
            "(?iu)(reupload|archive|vault|leak|plug|plugg|sound(?:s)?|audio|music|lyrics?|edits?|nightcore|slowed|sped\\s*up|speed\\s*up|"
                    + "vibe(?:s)?|radio|channel|tv\\b|beats?|prod\\b|clips?|fan\\b|repost|mirror|upload|records|dump|stash|rare|"
                    + "^user[-_\\s]*\\d+$|"
                    + "слив|архив|перезалив|музыка|песни|текст|треки|фан|канал|саунд|лейбл|залив)");
    private static final Pattern PROMO_TAG = Pattern.compile("(?iu)(^|\\s)(?:tg|тг|telegram|телеграм|vk|вк|inst|ig)\\s*:?\\s*(?:@\\S+|t\\.me/\\S+|vk\\.com/\\S+)");
    private static final Pattern URL_TAIL = Pattern.compile("(?iu)(^|\\s)(?:https?://\\S+|t\\.me/\\S+|vk\\.com/\\S+|soundcloud\\.com/\\S+)");
    private static final Pattern MENTION = Pattern.compile("(^|\\s)@\\S+");
    private static final Pattern PLUS_TAG = Pattern.compile("(?iu)\\s+\\+\\s*[@\\p{L}\\p{N}_.-]+(?:\\s*$)");
    private static final Pattern LEADING_PLUS = Pattern.compile("^\\s*\\+\\s*([^\\s]+)\\s+");
    private static final Pattern KAOMOJI = Pattern.compile("[›>][\\p{L}\\p{N}_⩊ωoO.-]{1,3}[‹<]|\\^_\\^");
    private static final String[] MARKERS = {"live", "acoustic", "remix", "rmx", "sped up", "speed up", "slowed", "reverb",
            "instrumental", "karaoke", "cover", "demo", "nightcore", "unplugged", "reprise", "orchestral", "piano",
            "8d", "mashup", "bootleg", "vip", "a cappella", "acapella", "концерт", "акустик", "ремикс",
            "reversed", "reverse", "daycore", "spedup", "speedup", "ускоренная", "ускоренный", "замедленная", "замедленный",
            "реверс"};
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

    /**
     * Folds like {@link #fold}, and inside mixed Cyrillic/Latin words maps stylized Latin lookalikes
     * (e.g. {@code стоuт} -> {@code стоит}, {@code лuцом} -> {@code лицом}) back to Cyrillic letters
     * so stylized underground titles match standard spellings reliably. Pure Latin words are untouched.
     */
    public static String stylizedFold(String s) {
        String f = fold(s);
        if (f.isEmpty()) {
            return f;
        }
        String[] words = f.split(" ");
        StringBuilder out = new StringBuilder(f.length());
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                out.append(' ');
            }
            String w = words[i];
            if (hasCyrillic(w) && hasLatin(w)) {
                for (int j = 0; j < w.length(); j++) {
                    out.append(switch (w.charAt(j)) {
                        case 'u' -> 'и';
                        case 'a' -> 'а';
                        case 'e' -> 'е';
                        case 'o' -> 'о';
                        case 'c' -> 'с';
                        case 'p' -> 'р';
                        case 'x' -> 'х';
                        case 'y' -> 'у';
                        case 'k' -> 'к';
                        case 'm' -> 'м';
                        case 't' -> 'т';
                        case 'h' -> 'н';
                        case 'b' -> 'в';
                        default -> w.charAt(j);
                    });
                }
            } else {
                out.append(w);
            }
        }
        return out.toString();
    }

    private static boolean hasCyrillic(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '\u0400' && ch <= '\u04FF') {
                return true;
            }
        }
        return false;
    }

    private static boolean hasLatin(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                return true;
            }
        }
        return false;
    }

    /** Version markers present in a title (live, remix, ...). */
    public static Set<String> markers(String title) {
        String f = " " + fold(title) + " ";
        Set<String> found = new LinkedHashSet<>();
        for (String m : MARKERS) {
            if (f.contains(" " + m + " ")) {
                found.add(switch (m) {
                    case "speed up", "spedup", "speedup", "ускоренная", "ускоренный" -> "sped up";
                    case "замедленная", "замедленный" -> "slowed";
                    case "reverse", "реверс" -> "reversed";
                    case "rmx" -> "remix";
                    default -> m;
                });
            }
        }
        return found;
    }

    /** The title without brackets, featured artists, SoundCloud promo/collab tails and descriptive " - ..." tails. */
    public static String core(String title) {
        if (title == null) {
            return "";
        }
        String t = stripSocialNoise(title);
        t = BRACKETS.matcher(t).replaceAll(" ");
        t = FEAT_TAIL.matcher(t).replaceAll("");
        t = stripCollabTails(t);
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
        String ta = translit(stylizedFold(ca));
        String tb = translit(stylizedFold(cb));
        if (ca.equals(cb) || translit(ca).equals(translit(cb)) || ta.equals(tb)) {
            return true;
        }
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

    /** Individual artist names, folded; drops SoundCloud tags (#2016), @handles and kaomoji, keeps bracket aliases. */
    public static List<String> artists(String artist) {
        List<String> out = new ArrayList<>();
        if (artist == null) {
            return out;
        }
        String a = stripArtistNoise(artist);
        // Extract parenthesized/bracketed aliases separately before splitting the main name
        Matcher bm = BRACKETS.matcher(a);
        while (bm.find()) {
            String inner = fold(bm.group(1));
            if (!inner.isEmpty() && !out.contains(inner)) {
                out.add(inner);
            }
        }
        String outside = BRACKETS.matcher(a).replaceAll(" ");
        for (String part : ARTIST_SPLIT.split(outside)) {
            String f = fold(part);
            if (!f.isEmpty() && !out.contains(f)) {
                out.add(f);
            }
        }
        String whole = fold(outside);
        if (!whole.isEmpty() && !out.contains(whole)) {
            out.add(whole);
        }
        if (out.isEmpty()) {
            String fallback = fold(artist);
            if (!fallback.isEmpty()) {
                out.add(fallback);
            }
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
        // "The Beatles" / "Beatles" and spaced vs joined aliases ("Big Baby Tape" / "BigBabyTape")
        for (String x : la) {
            String sx = translit(x).replace(" ", "");
            for (String y : lb) {
                if (x.replaceFirst("^the ", "").equals(y.replaceFirst("^the ", ""))) {
                    return true;
                }
                String sy = translit(y).replace(" ", "");
                if (sx.length() >= 5 && sx.equals(sy)) {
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
            // a bare title says little: the very same title, and both lengths known and fitting
            if (durationMs <= 0L || !titleMatches(q.title(), title) || !sameCore(q.title(), title)) {
                return false;
            }
            if (q.durationMs() > 0L) {
                return Math.abs(q.durationMs() - durationMs) <= 2000L;
            }
            return q.edited() && q.lengthFits(durationMs, 2000L);
        }
        return titleMatches(q.title(), title) && artistMatches(q.artist(), artist)
                && (q.durationMs() > 0L ? durationMatches(q.durationMs(), durationMs) : q.lengthFits(durationMs, DURATION_TOLERANCE_MS));
    }

    /** Equal core titles, in either script (including stylized Cyrillic homoglyphs). */
    static boolean sameCore(String a, String b) {
        String ca = core(a);
        String cb = core(b);
        return !ca.isEmpty() && (ca.equals(cb) || translit(ca).equals(translit(cb))
                || translit(stylizedFold(ca)).equals(translit(stylizedFold(cb))));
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
        String ta = translit(stylizedFold(a));
        String tb = translit(stylizedFold(b));
        boolean exact = a.equals(b) || translit(a).equals(translit(b)) || ta.equals(tb);
        if (q.artist().isBlank()) {
            return exact; // without an artist only the very same title is trusted
        }
        boolean titleOk = exact
                || (Math.min(ta.length(), tb.length()) >= 8 && similarity(ta, tb) >= 0.92);
        if (!titleOk) {
            return false;
        }
        // Require a matching artist whenever the catalog reports one; if the catalog omits artist, require an exact title.
        if (artist == null || artist.isBlank()) {
            return exact;
        }
        return artistMatches(q.artist(), artist);
    }

    private static final Pattern DASH_SPLIT = Pattern.compile("^(.+?)\\s+(?:[-–—|•·~]|//|:)\\s+(.+)$");
    private static final Pattern QUOTED = Pattern.compile("^(.+?)\\s*[«\"“„](.+?)[»\"”“]\\s*(.*)$");
    private static final Pattern NOISE_BRACKET = Pattern.compile("\\s*[(\\[{【（「]([^)\\]}】）」]*)[)\\]}】）」]");
    private static final Pattern PRIMARY_SPLIT = Pattern.compile(
            "\\s*(,|;|/|&|\\s+x\\s+|\\s+×\\s+|\\s+feat\\.?\\s+|\\s+ft\\.?\\s+|\\s+featuring\\s+|\\s+при уч\\.?\\s+)\\s*",
            Pattern.CASE_INSENSITIVE);

    /** The title as written, without "(Official Video)", "[Lyrics]", "(feat. X)", promo tags and such; version markers stay. */
    public static String cleanTitle(String title) {
        if (title == null) {
            return "";
        }
        String work = stripSocialNoise(title);
        Matcher m = NOISE_BRACKET.matcher(work);
        StringBuilder b = new StringBuilder();
        while (m.find()) {
            String inner = m.group(1);
            boolean noise = NOISE.matcher(inner).find() && markers(inner).isEmpty();
            m.appendReplacement(b, noise ? "" : Matcher.quoteReplacement(m.group()));
        }
        m.appendTail(b);
        String t = FEAT_TAIL.matcher(b.toString()).replaceAll("");
        t = stripCollabTails(t);
        Matcher dash = DASH_TAIL.matcher(t);
        if (dash.find()) {
            String tail = dash.group(1);
            if (NOISE.matcher(tail).find() && markers(tail).isEmpty()) {
                t = t.substring(0, dash.start());
            }
        }
        t = t.replace('_', ' ').replaceAll("\\s+", " ").trim().replaceAll("^[\"'«“]+|[\"'»”]+$", "").trim();
        return t.isEmpty() ? title.trim() : t;
    }

    /** Strips SoundCloud/Telegram promo tags, hashtags, mentions, URLs and kaomoji/symbols. */
    static String stripSocialNoise(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        String t = URL_TAIL.matcher(s).replaceAll(" ");
        t = PROMO_TAG.matcher(t).replaceAll(" ");
        t = HASHTAGS.matcher(t).replaceAll(" ");
        t = MENTION.matcher(t).replaceAll(" ");
        t = KAOMOJI.matcher(t).replaceAll(" ");
        t = SYMBOLS.matcher(t).replaceAll(" ");
        return t.replaceAll("\\s+", " ").trim();
    }

    /** Strips leading "+ collab " and trailing "+guest" SoundCloud suffixes while leaving ordinary titles intact. */
    static String stripCollabTails(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        String t = s.trim();
        for (int i = 0; i < 3; i++) {
            Matcher pm = PLUS_TAG.matcher(t);
            if (pm.find() && pm.start() > 2) {
                t = t.substring(0, pm.start()).trim();
            } else {
                break;
            }
        }
        Matcher lm = LEADING_PLUS.matcher(t);
        if (lm.find()) {
            String rest = t.substring(lm.end()).trim();
            if (!rest.isEmpty()) {
                t = rest;
            }
        }
        return t.replaceAll("\\s*[+×]\\s*$", "").trim();
    }

    /** Cleans SoundCloud artist fields like "ONDA ANDAR #2016", "mlefi>_<", "Artist - Topic", keeping names usable. */
    public static String stripArtistNoise(String artist) {
        if (artist == null || artist.isBlank()) {
            return "";
        }
        String a = artist.replaceAll("(?i)\\s*-\\s*topic$", "")
                .replaceAll("(?i)vevo$", "")
                .replaceAll("(?i)\\s+official$", "");
        String cleaned = stripSocialNoise(a);
        return cleaned.isBlank() ? a.replace('#', ' ').replaceAll("\\s+", " ").trim() : cleaned;
    }

    /** Emoji, pictographs, dingbats and their joiners: never part of a catalog title. */
    private static final Pattern SYMBOLS = Pattern.compile("[\\p{So}\\p{Sk}\\p{Cs}\\x{FE0F}\\x{200D}\\x{20E3}\\x{1F3FB}-\\x{1F3FF}★☆♡♥♪♫]+");
    private static final Pattern HASHTAGS = Pattern.compile("(^|\\s)#\\S+");

    /** Edit words: what a sped up, slowed or reversed upload adds to the original title. */
    private static final String EDIT_WORDS = "(?:(?:super|ultra|extra|very)\\s+)?(?:sped[\\s-]*up|speed[\\s-]*up|slowed(?:\\s*(?:\\+|and|&|n|/|x)\\s*reverb(?:ed)?)?"
            + "|reverb(?:ed)?|nightcore|daycore|reversed?|backwards?|ускоренн\\S*|замедленн\\S*|реверс\\S*|в\\s+реверсе|задом\\s+наперед)"
            + "(?:\\s*(?:\\+|and|&|/)\\s*(?:reverb(?:ed)?|bass\\s*boosted|8d))?(?:\\s+(?:version|ver\\.?|edit|remix|mix|audio|версия))?";
    private static final Pattern EDIT_PHRASE = Pattern.compile("(?iu)(?<![\\p{L}\\p{N}])" + EDIT_WORDS + "(?![\\p{L}\\p{N}])");
    private static final Pattern SPEED_X = Pattern.compile("(?iu)(?<![\\p{L}\\p{N}.,])(?:x\\s*(\\d(?:[.,]\\d{1,3})?)|(\\d(?:[.,]\\d{1,3})?)\\s*x)(?![\\p{L}\\p{N}])");
    private static final Pattern SPEED_PCT = Pattern.compile("(?iu)(?<![\\p{N}.,])(\\d{2,3})\\s*%");
    private static final Pattern TIKTOK = Pattern.compile("(?iu)(?<![\\p{L}])(?:tik\\s*tok|tiktok)(?:\\s+(?:version|ver\\.?|edit|remix|trend))?(?![\\p{L}])");

    /**
     * How the playing track is edited, from the edit words in its title, album or channel name
     * ("Song (sped up)", "Song - Slowed + Reverb", "Song reversed", "Song 1.25x", "Nightcore - Song").
     */
    public static Variant variantOf(String title, String artist, String album) {
        String t = title == null ? "" : title;
        String all = (t + " \u0001 " + (album == null ? "" : album) + " \u0001 " + (artist == null ? "" : artist)).toLowerCase(Locale.ROOT);
        boolean editWords = EDIT_PHRASE.matcher(all).find();
        String f = " " + fold(all) + " ";
        boolean sped = f.contains(" sped up ") || f.contains(" speed up ") || f.contains(" spedup ") || f.contains(" speedup ")
                || f.contains(" nightcore ") || f.contains(" ускоренная ") || f.contains(" ускоренный ") || f.contains(" ускоренная версия ");
        boolean slowed = f.contains(" slowed ") || f.contains(" daycore ") || f.contains(" замедленная ") || f.contains(" замедленный ");
        boolean reverb = f.contains(" reverb ") || f.contains(" reverbed ");
        // "Reverse" alone can be a song: only a tail word or one in brackets counts
        String ft = " " + fold(t) + " ";
        boolean reversed = (ft.contains(" reversed ") || f.contains(" backwards ") || f.contains(" реверс ") || f.contains(" в реверсе ")
                || f.contains(" задом наперед ")) && !fold(t).equals("reversed")
                || (ft.trim().endsWith(" reverse") || BRACKET_REVERSE.matcher(t).find()) && !fold(t).equals("reverse");
        double speed = 1.0;
        boolean known = false;
        String lower = t.toLowerCase(Locale.ROOT);
        Matcher x = SPEED_X.matcher(lower);
        while (x.find()) {
            double v = parseNumber(x.group(1) != null ? x.group(1) : x.group(2));
            if (v >= 0.5 && v <= 2.0 && Math.abs(v - 1.0) > 0.01 && (editWords || x.group().contains("."))) {
                speed = v;
                known = true;
            }
        }
        Matcher pct = SPEED_PCT.matcher(lower);
        while (!known && pct.find()) {
            double v = Integer.parseInt(pct.group(1)) / 100.0;
            if (v >= 0.5 && v <= 2.0 && Math.abs(v - 1.0) > 0.01 && (editWords || lower.contains("speed"))) {
                speed = v;
                known = true;
            }
        }
        int direction = known ? (speed > 1.0 ? 1 : -1) : sped ? 1 : slowed || reverb ? -1 : 0;
        if (!known && !sped && !slowed && !reverb && !reversed) {
            return Variant.NONE;
        }
        return new Variant(speed, known, direction, reversed);
    }

    private static final Pattern BRACKET_REVERSE = Pattern.compile("(?iu)[(\\[{【（「|\\-–—]\\s*reverse\\s*[)\\]}】）」]?\\s*$|[(\\[{【（「]\\s*reverse\\s*[)\\]}】）」]");

    private static double parseNumber(String s) {
        try {
            return Double.parseDouble(s.replace(',', '.'));
        } catch (RuntimeException e) {
            return 1.0;
        }
    }

    /**
     * The title of the original: edit words, speed figures and "TikTok version" removed wherever
     * they stand, then the usual clean-up. "Song (Slowed + Reverb) [Lyrics]" becomes "Song".
     */
    public static String stripEdit(String title) {
        if (title == null) {
            return "";
        }
        String t = SYMBOLS.matcher(title).replaceAll(" ");
        String before = t;
        t = EDIT_PHRASE.matcher(t).replaceAll(" ");
        t = TIKTOK.matcher(t).replaceAll(" ");
        t = SPEED_X.matcher(t).replaceAll(" ");
        if (!t.equals(before)) {
            t = SPEED_PCT.matcher(t).replaceAll(" ");
        }
        // brackets and dash tails left empty or holding only joiners
        t = t.replaceAll("[(\\[{【（「]\\s*(?:[+&/,x]|and|n|\\s)*[)\\]}】）」]", " ");
        t = t.replaceAll("\\s+[-–—|/:+&]+\\s*(?:[+&/,]|and|\\s)*$", " ");
        t = t.replaceAll("^\\s*(?:[+&/,:|]|\\s)*[-–—]\\s+", " ");
        t = t.replaceAll("\\s+", " ").trim();
        String c = cleanTitle(t);
        return c.isBlank() ? cleanTitle(title) : c;
    }

    /** An artist with edit words (channels like "Nightcore Reality", "sped up songs") is no artist at all. */
    public static boolean editChannel(String artist) {
        return artist != null && EDIT_PHRASE.matcher(artist).find();
    }

    /** True when the reported artist looks like a SoundCloud/YouTube reuploader, archive, or lyrics channel. */
    public static boolean isReuploadArtist(String artist) {
        if (artist == null || artist.isBlank()) {
            return true;
        }
        return editChannel(artist) || REUPLOAD_ARTIST.matcher(artist).find()
                || artist.trim().startsWith("@") || artist.contains("http");
    }

    /** The first named artist, without YouTube suffixes, SoundCloud hashtags (#2016), @handles or kaomoji. */
    public static String primaryArtist(String artist) {
        if (artist == null) {
            return "";
        }
        String a = stripArtistNoise(artist);
        String[] parts = PRIMARY_SPLIT.split(a);
        return parts.length > 0 && !parts[0].isBlank() ? parts[0].trim() : a;
    }

    /**
     * Ways to read what the player reports, best first: as reported; cleaned up (noise out of the
     * title, the first artist only); and for browsers, which report the channel as the artist and
     * "Artist - Title (Official Video)" or "Artist «Title»" as the title, those splits.
     * <p>
     * An edited upload (sped up, slowed, reversed) is first asked for as it is, since some catalogs
     * carry official sped up releases with their own timing; then the same readings with the edit
     * words removed ask for the original, whose lyrics are re-timed to what is playing. The title
     * alone comes last, as a loose reading that needs the very same title and a fitting length.
     */
    public static List<TrackQuery> readings(String title, String artist, String album, long durationMs) {
        java.util.LinkedHashMap<String, TrackQuery> out = new java.util.LinkedHashMap<>();
        String t = title == null ? "" : title.trim();
        String a = artist == null ? "" : artist.trim();
        String al = album == null ? "" : album.trim();
        if (t.isEmpty()) {
            return new ArrayList<>();
        }
        Variant v = variantOf(t, a, al);
        boolean channel = editChannel(a);
        if (!a.isEmpty()) {
            String cleanA = primaryArtist(a);
            put(out, t, a, al, durationMs, Variant.NONE, durationMs, false);
            put(out, cleanTitle(t), cleanA, al, durationMs, Variant.NONE, durationMs, false);
        }
        String strippedTitle = stripSocialNoise(t);
        Matcher m = DASH_SPLIT.matcher(strippedTitle.isEmpty() ? t : strippedTitle);
        boolean dash = m.matches();
        String dashArtist = dash ? primaryArtist(m.group(1).trim()) : "";
        String dashTitle = dash ? m.group(2).trim() : "";
        if (dash && !editChannel(dashArtist)) {
            put(out, cleanTitle(dashTitle), dashArtist, "", durationMs, Variant.NONE, durationMs, false);
        }
        // SoundCloud/YouTube sometimes invert "Title - Artist": add the flipped split as a loose reading
        if (dash && !dashTitle.isBlank() && !editChannel(primaryArtist(dashTitle))) {
            put(out, cleanTitle(m.group(1).trim()), primaryArtist(dashTitle), "", durationMs, Variant.NONE, durationMs, true);
        }
        Matcher q = QUOTED.matcher(t);
        boolean quoted = q.matches() && !q.group(1).isBlank();
        String quotedArtist = quoted ? primaryArtist(q.group(1).replaceAll("[-–—:]\\s*$", "").trim()) : "";
        String quotedTitle = quoted ? q.group(2).trim() : "";
        if (quoted) {
            put(out, quotedTitle, quotedArtist, "", durationMs, Variant.NONE, durationMs, false);
        }
        if (a.isEmpty() && out.isEmpty() && !v.edited()) {
            put(out, cleanTitle(t), "", "", durationMs, Variant.NONE, durationMs, false);
        }
        List<TrackQuery> list = new ArrayList<>(out.values());
        if (list.size() > 5) {
            list = new ArrayList<>(list.subList(0, 5));
        }
        if (v.edited()) {
            // the original: its length is the playing one undone by a stated speed, else unknown
            long original = v.speedKnown() ? Math.round(durationMs * v.speed()) : !v.reversed() || v.direction() != 0 ? 0L : durationMs;
            java.util.LinkedHashMap<String, TrackQuery> base = new java.util.LinkedHashMap<>();
            String strippedAlbum = al.isEmpty() ? "" : stripEdit(al);
            if (!a.isEmpty() && !channel) {
                put(base, stripEdit(t), primaryArtist(a), strippedAlbum, original, v, durationMs, false);
            }
            if (dash) {
                String da = editChannel(dashArtist) ? "" : dashArtist;
                if (!da.isEmpty()) {
                    put(base, stripEdit(dashTitle), da, "", original, v, durationMs, false);
                } else if (!stripEdit(dashTitle).isBlank()) {
                    // "Nightcore - Song": the part after the dash is the title
                    put(base, stripEdit(dashTitle), "", "", original, v, durationMs, true);
                }
            }
            if (quoted) {
                put(base, stripEdit(quotedTitle), editChannel(quotedArtist) ? "" : quotedArtist, "", original, v, durationMs, false);
            }
            put(base, stripEdit(dash ? dashTitle : t), "", "", original, v, durationMs, true);
            for (TrackQuery bq : base.values()) {
                if (list.size() >= 10) {
                    break;
                }
                list.add(bq);
            }
        } else if (!a.isEmpty()) {
            // Reuploads / wrong uploader (even without duration): keep title-alone reading so Genius & Catalog can resolve the true artist.
            String key = fold(cleanTitle(t)) + "|";
            boolean have = false;
            for (TrackQuery x : list) {
                have |= (fold(x.title()) + '|' + fold(x.artist())).equals(key);
            }
            if (!have) {
                list.add(new TrackQuery(cleanTitle(t), "", "", durationMs, Variant.NONE, durationMs, true));
            }
        }
        return list;
    }

    private static void put(java.util.Map<String, TrackQuery> out, String title, String artist, String album, long durationMs,
                            Variant variant, long playingMs, boolean loose) {
        if (title.isBlank()) {
            return;
        }
        String key = fold(title) + '|' + fold(artist) + '|' + variant.edited();
        out.putIfAbsent(key, new TrackQuery(title, artist, album, durationMs, variant, playingMs, loose));
    }
}
