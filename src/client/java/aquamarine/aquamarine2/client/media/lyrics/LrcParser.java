package aquamarine.aquamarine2.client.media.lyrics;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parsers for the lyric formats the sources return:
 * <ul>
 *   <li>LRC, {@code [mm:ss.xx]line}, several stamps per line allowed, with {@code [offset:]};</li>
 *   <li>enhanced LRC with word stamps, {@code [mm:ss.xx]<mm:ss.xx>word <mm:ss.xx>word};</li>
 *   <li>NetEase YRC, {@code [startMs,durMs](wordMs,wordDur,0)word...};</li>
 *   <li>plain text.</li>
 * </ul>
 * Lines timed only as a whole get word times spread by word length over the time the line is
 * likely sung, so the highlight sweeps through the words instead of lighting the whole line.
 */
public final class LrcParser {
    private static final Pattern TAG = Pattern.compile("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]");
    private static final Pattern WORD_TAG = Pattern.compile("<(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?>");
    private static final Pattern OFFSET = Pattern.compile("^\\[offset:\\s*([+-]?\\d+)\\s*]", Pattern.CASE_INSENSITIVE);
    private static final Pattern YRC_LINE = Pattern.compile("^\\[(\\d+),(\\d+)](.*)$");
    private static final Pattern YRC_WORD = Pattern.compile("\\((\\d+),(\\d+),\\d+\\)([^(]*)");
    /** Credit lines some catalogs put at the top ("作词 : ...", "Composer: ..."). */
    private static final Pattern CREDIT = Pattern.compile(
            "^\\s*(作词|作曲|编曲|制作人|混音|母带|和声|吉他|贝斯|鼓|录音|监制|出品|发行|词|曲|lyrics? by|composed by|written by|producer)\\s*[:：].*",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern TOKEN = Pattern.compile("\\S+\\s*");

    /** Whether a line is a credit (composer, producer, ...) rather than sung text. */
    static boolean isCredit(String line) {
        return CREDIT.matcher(line).matches();
    }

    private LrcParser() {
    }

    private record Entry(long time, String text, List<Lyrics.Word> words) {
    }

    private static long stamp(String m, String s, String frac) {
        long ms = 0L;
        if (frac != null && !frac.isEmpty()) {
            ms = Long.parseLong(frac);
            if (frac.length() == 1) {
                ms *= 100;
            } else if (frac.length() == 2) {
                ms *= 10;
            }
        }
        return Long.parseLong(m) * 60_000L + Long.parseLong(s) * 1000L + ms;
    }

    /** Parses LRC or enhanced LRC; null when there is not a single timed line. */
    public static Lyrics parseLrc(String text, long durationMs, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        long offset = 0L;
        List<Entry> entries = new ArrayList<>();
        boolean wordTimed = false;
        for (String raw : text.split("\\r?\\n")) {
            String line = raw.trim();
            Matcher off = OFFSET.matcher(line);
            if (off.find()) {
                offset = Long.parseLong(off.group(1));
                continue;
            }
            List<Long> times = new ArrayList<>();
            int pos = 0;
            Matcher m = TAG.matcher(line);
            while (m.find(pos) && m.start() == pos) {
                times.add(stamp(m.group(1), m.group(2), m.group(3)));
                pos = m.end();
                while (pos < line.length() && line.charAt(pos) == ' ' && pos + 1 < line.length() && line.charAt(pos + 1) == '[') {
                    pos++;
                }
            }
            if (times.isEmpty()) {
                continue;
            }
            String content = line.substring(pos);
            List<Lyrics.Word> words = null;
            if (WORD_TAG.matcher(content).find()) {
                words = enhancedWords(content);
                content = WORD_TAG.matcher(content).replaceAll("").replaceAll("\\s+", " ").trim();
                wordTimed = words != null && !words.isEmpty();
            } else {
                content = content.trim();
            }
            if (CREDIT.matcher(content).matches()) {
                continue;
            }
            for (long t : times) {
                entries.add(new Entry(t, content, words));
            }
        }
        if (entries.isEmpty()) {
            return null;
        }
        entries.sort((a, b) -> Long.compare(a.time, b.time));
        // LRC offset: positive values show the lyrics earlier
        long shift = -offset;
        List<Lyrics.Line> lines = new ArrayList<>();
        for (int i = 0; i < entries.size(); i++) {
            Entry e = entries.get(i);
            long start = Math.max(0L, e.time + shift);
            long next = i + 1 < entries.size() ? Math.max(0L, entries.get(i + 1).time + shift) : -1L;
            if (e.text.isEmpty()) {
                if (!lines.isEmpty() && lines.get(lines.size() - 1).gap()) {
                    continue;
                }
                long end = next >= 0L ? next : Math.max(start, durationMs);
                lines.add(new Lyrics.Line(start, end, "", List.of()));
                continue;
            }
            long span = next >= 0L ? next - start : Math.max(2500L, Math.min(8000L, durationMs - start));
            List<Lyrics.Word> words;
            if (e.words != null && !e.words.isEmpty()) {
                words = shiftWords(e.words, shift, next >= 0L ? next : start + span);
            } else {
                words = spread(e.text, start, span);
            }
            long end = words.isEmpty() ? start + span : Math.min(start + span, words.get(words.size() - 1).end() + 1500L);
            lines.add(new Lyrics.Line(start, Math.max(start + 1L, end), e.text, words));
            // a long instrumental part after the line gets the dots even without an empty LRC line
            if (next >= 0L && next - end >= 4000L && !entries.get(i + 1).text.isEmpty()) {
                lines.add(new Lyrics.Line(end, next, "", List.of()));
            }
        }
        // drop a trailing break: nothing follows it
        while (!lines.isEmpty() && lines.get(lines.size() - 1).gap()) {
            lines.remove(lines.size() - 1);
        }
        if (lines.isEmpty()) {
            return null;
        }
        return new Lyrics(List.copyOf(lines), true, wordTimed, source);
    }

    private static List<Lyrics.Word> enhancedWords(String content) {
        List<Lyrics.Word> words = new ArrayList<>();
        Matcher m = WORD_TAG.matcher(content);
        long prevTime = -1L;
        int prevEnd = -1;
        while (m.find()) {
            long t = stamp(m.group(1), m.group(2), m.group(3));
            if (prevTime >= 0L) {
                String w = content.substring(prevEnd, m.start());
                if (!w.isBlank()) {
                    words.add(new Lyrics.Word(w.replaceAll("\\s+", " ").stripLeading(), prevTime, t));
                } else if (!words.isEmpty()) {
                    // a closing stamp after the last word only ends it
                    Lyrics.Word last = words.remove(words.size() - 1);
                    words.add(new Lyrics.Word(last.text(), last.start(), t));
                }
            }
            prevTime = t;
            prevEnd = m.end();
        }
        if (prevTime >= 0L && prevEnd < content.length()) {
            String w = content.substring(prevEnd);
            if (!w.isBlank()) {
                words.add(new Lyrics.Word(w.replaceAll("\\s+", " ").stripLeading(), prevTime, -1L));
            }
        }
        return words;
    }

    private static List<Lyrics.Word> shiftWords(List<Lyrics.Word> words, long shift, long lineEnd) {
        List<Lyrics.Word> out = new ArrayList<>(words.size());
        for (int i = 0; i < words.size(); i++) {
            Lyrics.Word w = words.get(i);
            long start = Math.max(0L, w.start() + shift);
            long end = w.end() >= 0L ? w.end() + shift
                    : Math.min(lineEnd, start + 250L + 70L * w.text().strip().length());
            out.add(new Lyrics.Word(w.text(), start, Math.max(start + 1L, end)));
        }
        return out;
    }

    /** Word times for a line timed only as a whole: by length, over the part of the span likely sung. */
    static List<Lyrics.Word> spread(String text, long start, long span) {
        List<String> tokens = new ArrayList<>();
        boolean spaced = text.indexOf(' ') >= 0;
        if (!spaced && text.codePoints().anyMatch(LrcParser::cjk)) {
            text.codePoints().forEach(cp -> tokens.add(new String(Character.toChars(cp))));
        } else {
            Matcher m = TOKEN.matcher(text);
            while (m.find()) {
                tokens.add(m.group());
            }
        }
        if (tokens.isEmpty()) {
            return List.of();
        }
        float[] weight = new float[tokens.size()];
        float total = 0f;
        int letters = 0;
        for (int i = 0; i < tokens.size(); i++) {
            int n = (int) tokens.get(i).codePoints().filter(Character::isLetterOrDigit).count();
            letters += n;
            weight[i] = Math.max(1, n) + 1.5f;
            total += weight[i];
        }
        long window = (long) Math.min(span * 0.92f, Math.max(1200f, letters * 160f));
        window = Math.max(1L, Math.min(window, Math.max(1L, span)));
        List<Lyrics.Word> words = new ArrayList<>(tokens.size());
        float t = start;
        for (int i = 0; i < tokens.size(); i++) {
            float d = window * weight[i] / total;
            words.add(new Lyrics.Word(tokens.get(i), (long) t, (long) (t + d)));
            t += d;
        }
        return words;
    }

    private static boolean cjk(int cp) {
        Character.UnicodeScript s = Character.UnicodeScript.of(cp);
        return s == Character.UnicodeScript.HAN || s == Character.UnicodeScript.HIRAGANA
                || s == Character.UnicodeScript.KATAKANA || s == Character.UnicodeScript.HANGUL;
    }

    /** NetEase word-timed lyrics; null when nothing usable. */
    public static Lyrics parseYrc(String text, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        List<Lyrics.Line> lines = new ArrayList<>();
        for (String raw : text.split("\\r?\\n")) {
            Matcher m = YRC_LINE.matcher(raw.trim());
            if (!m.matches()) {
                continue;
            }
            long start = Long.parseLong(m.group(1));
            long dur = Long.parseLong(m.group(2));
            List<Lyrics.Word> words = new ArrayList<>();
            StringBuilder line = new StringBuilder();
            Matcher w = YRC_WORD.matcher(m.group(3));
            while (w.find()) {
                long ws = Long.parseLong(w.group(1));
                long wd = Long.parseLong(w.group(2));
                String word = w.group(3);
                if (word.isEmpty()) {
                    continue;
                }
                words.add(new Lyrics.Word(word, ws, ws + Math.max(1L, wd)));
                line.append(word);
            }
            String content = line.toString().trim();
            if (content.isEmpty() || CREDIT.matcher(content).matches()) {
                continue;
            }
            lines.add(new Lyrics.Line(start, start + Math.max(1L, dur), content, words));
        }
        if (lines.isEmpty()) {
            return null;
        }
        return withBreaks(lines, true, source);
    }

    /**
     * Finishes timed lines from any format: sorted by start, a break (shown as dots) inserted where
     * nothing is sung for four seconds or more.
     */
    static Lyrics withBreaks(List<Lyrics.Line> lines, boolean wordTimed, String source) {
        List<Lyrics.Line> sorted = new ArrayList<>(lines);
        sorted.sort((a, b) -> Long.compare(a.start(), b.start()));
        List<Lyrics.Line> out = new ArrayList<>(sorted.size() + 8);
        for (int i = 0; i < sorted.size(); i++) {
            Lyrics.Line line = sorted.get(i);
            out.add(line);
            if (i + 1 < sorted.size() && sorted.get(i + 1).start() - line.end() >= 4000L) {
                out.add(new Lyrics.Line(line.end(), sorted.get(i + 1).start(), "", List.of()));
            }
        }
        return new Lyrics(List.copyOf(out), true, wordTimed, source);
    }

    /** Plain text, one line per row; breaks between stanzas kept as gaps. */
    public static Lyrics parsePlain(String text, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        List<Lyrics.Line> lines = new ArrayList<>();
        for (String raw : text.split("\\r?\\n")) {
            String t = raw.trim();
            if (t.isEmpty()) {
                if (!lines.isEmpty() && !lines.get(lines.size() - 1).gap()) {
                    lines.add(new Lyrics.Line(0L, 0L, "", List.of()));
                }
                continue;
            }
            lines.add(new Lyrics.Line(0L, 0L, t, List.of(new Lyrics.Word(t, 0L, 0L))));
        }
        while (!lines.isEmpty() && lines.get(lines.size() - 1).gap()) {
            lines.remove(lines.size() - 1);
        }
        return lines.isEmpty() ? null : new Lyrics(List.copyOf(lines), false, false, source);
    }

    /** Time of the last line start, to check a lyric against the track length. */
    public static long lastStart(Lyrics lyrics) {
        return lyrics.lines().isEmpty() ? 0L : lyrics.lines().get(lyrics.lines().size() - 1).start();
    }
}
