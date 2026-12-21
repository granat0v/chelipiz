package zombie.client.media.lyrics;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Parsers for the word-timed formats of the newer lyric services:
 * <ul>
 *   <li><b>TTML</b> as Apple Music uses it (Better Lyrics, lrc.red, Unison): {@code <p begin end>}
 *       lines with {@code <span begin end>} words or syllables; text between spans is the spacing;</li>
 *   <li><b>LyricsPlus JSON</b>: lines with {@code syllabus} arrays in milliseconds;</li>
 *   <li><b>Lyricsfile</b> (LRCLIB): YAML with {@code lines} and per-word {@code start_ms}.</li>
 * </ul>
 * Background vocals, translations and transliterations are left out: the player shows one voice.
 */
final class RichParsers {
    private static final String TTM = "http://www.w3.org/ns/ttml#metadata";
    private static final String ITUNES = "http://music.apple.com/lyric-ttml-internal";

    private RichParsers() {
    }

    /** Lyrics plus the length the source states for its recording (0 when it does not say). */
    record Parsed(Lyrics lyrics, long durationMs) {
    }

    // ------------------------------------------------------------------ TTML

    /** TTML clock values: {@code 1:02:03.456}, {@code 2:03.4}, {@code 27.395}, {@code 12.5s}, {@code 500ms}. */
    static long ttmlTime(String v) {
        if (v == null || v.isBlank()) {
            return -1L;
        }
        String s = v.trim().toLowerCase(Locale.ROOT);
        try {
            if (s.endsWith("ms")) {
                return Math.round(Double.parseDouble(s.substring(0, s.length() - 2)));
            }
            if (s.endsWith("s")) {
                return Math.round(Double.parseDouble(s.substring(0, s.length() - 1)) * 1000.0);
            }
            String[] parts = s.split(":");
            double total = 0.0;
            for (String p : parts) {
                total = total * 60.0 + Double.parseDouble(p);
            }
            return Math.round(total * 1000.0);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private static DocumentBuilder xml() throws Exception {
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(true);
        f.setExpandEntityReferences(false);
        f.setXIncludeAware(false);
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        f.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        return f.newDocumentBuilder();
    }

    private static String role(Element e) {
        String r = e.getAttributeNS(TTM, "role");
        if (r.isEmpty()) {
            r = e.getAttribute("ttm:role");
        }
        return r;
    }

    /** Parses TTML; null when it holds no line. */
    static Parsed ttml(String text, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        Document doc;
        try {
            doc = xml().parse(new InputSource(new StringReader(text.strip())));
        } catch (Exception e) {
            return null;
        }
        Element root = doc.getDocumentElement();
        String timing = root.getAttributeNS(ITUNES, "timing");
        if (timing.isEmpty()) {
            timing = root.getAttribute("itunes:timing");
        }
        boolean noTiming = timing.equalsIgnoreCase("none");
        long bodyDur = -1L;
        NodeList bodies = root.getElementsByTagNameNS("*", "body");
        if (bodies.getLength() > 0) {
            bodyDur = ttmlTime(((Element) bodies.item(0)).getAttribute("dur"));
        }
        List<Lyrics.Line> lines = new ArrayList<>();
        boolean anyWords = false;
        NodeList ps = root.getElementsByTagNameNS("*", "p");
        for (int i = 0; i < ps.getLength(); i++) {
            Element p = (Element) ps.item(i);
            long begin = ttmlTime(p.getAttribute("begin"));
            long end = ttmlTime(p.getAttribute("end"));
            List<Lyrics.Word> main = new ArrayList<>();
            List<Lyrics.Word> background = new ArrayList<>();
            StringBuilder plain = new StringBuilder();
            collect(p, main, background, plain, false);
            List<Lyrics.Word> words = main.isEmpty() ? background : main;
            String content;
            if (!words.isEmpty()) {
                trimTrailing(words);
                StringBuilder b = new StringBuilder();
                for (Lyrics.Word w : words) {
                    b.append(w.text());
                }
                content = b.toString().strip();
                anyWords = true;
                if (begin < 0L) {
                    begin = words.get(0).start();
                }
                if (end < 0L) {
                    end = words.get(words.size() - 1).end();
                }
            } else {
                content = plain.toString().replaceAll("\\s+", " ").strip();
            }
            if (content.isEmpty()) {
                continue;
            }
            if (noTiming || begin < 0L) {
                lines.add(new Lyrics.Line(0L, 0L, content, List.of(new Lyrics.Word(content, 0L, 0L))));
                continue;
            }
            if (end <= begin) {
                end = begin + 2500L;
            }
            if (words.isEmpty()) {
                words = LrcParser.spread(content, begin, end - begin);
            }
            lines.add(new Lyrics.Line(begin, end, content, List.copyOf(words)));
        }
        if (lines.isEmpty()) {
            return null;
        }
        boolean synced = lines.stream().anyMatch(l -> l.start() > 0L || l.end() > 0L);
        if (!synced) {
            return new Parsed(new Lyrics(List.copyOf(lines), false, false, source), Math.max(0L, bodyDur));
        }
        return new Parsed(LrcParser.withBreaks(lines, anyWords, source), Math.max(0L, bodyDur));
    }

    /** Walks a line's children: timed spans become words, the text between them their spacing. */
    private static void collect(Node parent, List<Lyrics.Word> main, List<Lyrics.Word> background, StringBuilder plain, boolean bg) {
        for (Node n = parent.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == Node.TEXT_NODE || n.getNodeType() == Node.CDATA_SECTION_NODE) {
                String t = n.getNodeValue();
                plain.append(t);
                List<Lyrics.Word> target = bg ? background : main;
                if (!t.isEmpty() && Character.isWhitespace(t.charAt(t.length() - 1)) && !target.isEmpty()) {
                    Lyrics.Word last = target.get(target.size() - 1);
                    if (!last.text().endsWith(" ")) {
                        target.set(target.size() - 1, new Lyrics.Word(last.text() + " ", last.start(), last.end()));
                    }
                }
                continue;
            }
            if (n.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }
            Element e = (Element) n;
            String r = role(e);
            if (r.equals("x-translation") || r.equals("x-transliteration") || r.equals("x-roman")) {
                continue;
            }
            if (!e.getLocalName().equals("span")) {
                if (e.getLocalName().equals("br")) {
                    plain.append(' ');
                }
                continue;
            }
            boolean isBg = bg || r.equals("x-bg");
            boolean hasSpans = e.getElementsByTagNameNS("*", "span").getLength() > 0;
            long b = ttmlTime(e.getAttribute("begin"));
            long en = ttmlTime(e.getAttribute("end"));
            if (hasSpans || b < 0L) {
                StringBuilder inner = new StringBuilder();
                collect(e, main, background, inner, isBg);
                if (!isBg) {
                    plain.append(inner);
                }
                continue;
            }
            String word = e.getTextContent().replaceAll("\\s+", " ");
            if (word.isBlank()) {
                continue;
            }
            if (isBg) {
                word = word.replace("(", "").replace(")", "");
            } else {
                plain.append(word);
            }
            (isBg ? background : main).add(new Lyrics.Word(word, b, Math.max(b + 1L, en)));
        }
    }

    private static void trimTrailing(List<Lyrics.Word> words) {
        Lyrics.Word last = words.get(words.size() - 1);
        words.set(words.size() - 1, new Lyrics.Word(last.text().stripTrailing(), last.start(), last.end()));
        Lyrics.Word first = words.get(0);
        words.set(0, new Lyrics.Word(first.text().stripLeading(), first.start(), first.end()));
    }

    // ------------------------------------------------------------------ LyricsPlus

    /** LyricsPlus JSON; null when it holds no line. Its metadata title/artist go to {@code meta} if given. */
    static Parsed lyricsPlus(String text, String source, String[] meta) {
        if (text == null || text.isBlank()) {
            return null;
        }
        JsonObject root;
        try {
            root = JsonParser.parseString(text).getAsJsonObject();
        } catch (RuntimeException e) {
            return null;
        }
        if (!root.has("lyrics") || !root.get("lyrics").isJsonArray()) {
            return null;
        }
        JsonObject md = root.has("metadata") && root.get("metadata").isJsonObject() ? root.getAsJsonObject("metadata") : new JsonObject();
        if (meta != null && meta.length >= 2) {
            meta[0] = str(md, "title");
            meta[1] = str(md, "artist");
        }
        String type = str(root, "type").toLowerCase(Locale.ROOT);
        boolean wordType = type.startsWith("word") || type.startsWith("syllab");
        List<Lyrics.Line> lines = new ArrayList<>();
        boolean anyWords = false;
        boolean anyTime = false;
        for (JsonElement el : root.getAsJsonArray("lyrics")) {
            if (!el.isJsonObject()) {
                continue;
            }
            JsonObject l = el.getAsJsonObject();
            long start = num(l, "time");
            long dur = num(l, "duration");
            List<Lyrics.Word> main = new ArrayList<>();
            List<Lyrics.Word> bg = new ArrayList<>();
            if (l.has("syllabus") && l.get("syllabus").isJsonArray()) {
                for (JsonElement se : l.getAsJsonArray("syllabus")) {
                    if (!se.isJsonObject()) {
                        continue;
                    }
                    JsonObject s = se.getAsJsonObject();
                    String w = str(s, "text");
                    if (w.isEmpty()) {
                        continue;
                    }
                    long ws = num(s, "time");
                    long we = ws + Math.max(1L, num(s, "duration"));
                    boolean background = s.has("isBackground") && !s.get("isBackground").isJsonNull() && s.get("isBackground").getAsBoolean();
                    (background ? bg : main).add(new Lyrics.Word(background ? w.replace("(", "").replace(")", "") : w, ws, we));
                }
            }
            List<Lyrics.Word> words = main.isEmpty() ? bg : main;
            String content;
            if (wordType && !words.isEmpty()) {
                trimTrailing(words);
                StringBuilder b = new StringBuilder();
                for (Lyrics.Word w : words) {
                    b.append(w.text());
                }
                content = b.toString().strip();
                anyWords = true;
            } else {
                content = str(l, "text").strip();
                words = List.of();
            }
            if (content.isEmpty()) {
                continue;
            }
            anyTime |= start > 0L;
            long end = start + Math.max(1L, dur);
            if (!words.isEmpty()) {
                end = Math.max(end, words.get(words.size() - 1).end());
            } else if (dur <= 0L) {
                end = start + 2500L;
            }
            if (words.isEmpty()) {
                words = LrcParser.spread(content, start, end - start);
            }
            lines.add(new Lyrics.Line(start, end, content, List.copyOf(words)));
        }
        if (lines.isEmpty()) {
            return null;
        }
        long total = num(md, "totalDuration");
        if (total <= 0L) {
            total = num(md, "songDuration");
        }
        if (total <= 0L) {
            total = num(md, "durationMs");
        }
        if (total <= 0L) {
            long sec = num(md, "duration");
            total = sec > 0L && sec < 10_000L ? sec * 1000L : sec;
        }
        if (!anyTime) {
            List<Lyrics.Line> plain = new ArrayList<>();
            for (Lyrics.Line l : lines) {
                plain.add(new Lyrics.Line(0L, 0L, l.text(), List.of(new Lyrics.Word(l.text(), 0L, 0L))));
            }
            return new Parsed(new Lyrics(List.copyOf(plain), false, false, source), total);
        }
        return new Parsed(LrcParser.withBreaks(lines, anyWords, source), total);
    }

    // ------------------------------------------------------------------ Lyricsfile (LRCLIB)

    /**
     * LRCLIB's Lyricsfile: a small, regular YAML document. Read line by line; indentation tells line
     * items from word items. Words without {@code end_ms} end where the next one starts.
     */
    static Lyrics lyricsfile(String text, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        List<LineB> lines = new ArrayList<>();
        LineB line = null;
        WordB word = null;
        boolean inLines = false;
        int lineDash = -1;
        int wordDash = -1;
        for (String raw : text.split("\\r?\\n")) {
            if (raw.isBlank() || raw.stripLeading().startsWith("#")) {
                continue;
            }
            int indent = raw.length() - raw.stripLeading().length();
            String s = raw.strip();
            if (indent == 0) {
                inLines = s.startsWith("lines:");
                line = null;
                word = null;
                continue;
            }
            if (!inLines) {
                continue;
            }
            boolean dash = s.startsWith("- ") || s.equals("-");
            if (dash) {
                s = s.length() > 1 ? s.substring(2).strip() : "";
                if (line == null || indent <= lineDash) {
                    lineDash = indent;
                    line = new LineB();
                    lines.add(line);
                    word = null;
                    wordDash = -1;
                } else {
                    wordDash = indent;
                    word = new WordB();
                    line.words.add(word);
                }
                indent += 2;
                if (s.isEmpty()) {
                    continue;
                }
            }
            int colon = keyColon(s);
            if (colon < 0 || line == null) {
                continue;
            }
            String key = s.substring(0, colon).strip();
            String value = scalar(s.substring(colon + 1).strip());
            boolean wordKey = word != null && indent > wordDash && wordDash >= 0;
            if (!wordKey && key.equals("words")) {
                word = null;
                continue;
            }
            if (wordKey) {
                switch (key) {
                    case "text" -> word.text = value;
                    case "start_ms" -> word.start = parseLong(value);
                    case "end_ms" -> word.end = parseLong(value);
                    default -> {
                    }
                }
            } else {
                switch (key) {
                    case "text" -> line.text = value;
                    case "start_ms" -> line.start = parseLong(value);
                    case "end_ms" -> line.end = parseLong(value);
                    default -> {
                    }
                }
            }
        }
        List<Lyrics.Line> out = new ArrayList<>();
        boolean anyWords = false;
        for (int i = 0; i < lines.size(); i++) {
            LineB l = lines.get(i);
            String content = l.text == null ? "" : l.text.strip();
            if (content.isEmpty() || l.start < 0L) {
                continue;
            }
            long nextStart = -1L;
            for (int j = i + 1; j < lines.size(); j++) {
                if (lines.get(j).start >= 0L) {
                    nextStart = lines.get(j).start;
                    break;
                }
            }
            long end = l.end > l.start ? l.end : nextStart > l.start ? nextStart : l.start + 3000L;
            List<Lyrics.Word> words = new ArrayList<>();
            for (int k = 0; k < l.words.size(); k++) {
                WordB w = l.words.get(k);
                if (w.text == null || w.text.isEmpty() || w.start < 0L) {
                    continue;
                }
                long we = w.end > w.start ? w.end
                        : k + 1 < l.words.size() && l.words.get(k + 1).start > w.start ? l.words.get(k + 1).start
                        : Math.min(end, w.start + 250L + 70L * w.text.strip().length());
                words.add(new Lyrics.Word(w.text, w.start, Math.max(w.start + 1L, we)));
            }
            if (!words.isEmpty()) {
                anyWords = true;
                trimTrailing(words);
                end = Math.max(end, words.get(words.size() - 1).end());
            } else {
                words = LrcParser.spread(content, l.start, end - l.start);
            }
            out.add(new Lyrics.Line(l.start, end, content, List.copyOf(words)));
        }
        if (out.isEmpty()) {
            return null;
        }
        return LrcParser.withBreaks(out, anyWords, source);
    }

    private static final class LineB {
        String text;
        long start = -1L;
        long end = -1L;
        final List<WordB> words = new ArrayList<>();
    }

    private static final class WordB {
        String text;
        long start = -1L;
        long end = -1L;
    }

    /** The colon that ends a YAML key (not one inside a quoted value). */
    private static int keyColon(String s) {
        if (s.startsWith("\"") || s.startsWith("'")) {
            return -1;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ':' && (i + 1 == s.length() || s.charAt(i + 1) == ' ')) {
                return i;
            }
            if (c == ' ' || c == '"' || c == '\'') {
                return -1;
            }
        }
        return -1;
    }

    /** A YAML scalar: double-quoted with escapes, single-quoted, or plain (comments removed). */
    static String scalar(String v) {
        if (v.isEmpty()) {
            return "";
        }
        if (v.startsWith("\"")) {
            StringBuilder b = new StringBuilder();
            for (int i = 1; i < v.length(); i++) {
                char c = v.charAt(i);
                if (c == '"') {
                    break;
                }
                if (c == '\\' && i + 1 < v.length()) {
                    char n = v.charAt(++i);
                    switch (n) {
                        case 'n' -> b.append('\n');
                        case 't' -> b.append('\t');
                        case '0' -> {
                        }
                        case 'u' -> {
                            if (i + 4 < v.length()) {
                                try {
                                    b.append((char) Integer.parseInt(v.substring(i + 1, i + 5), 16));
                                } catch (NumberFormatException ignored) {
                                }
                                i += 4;
                            }
                        }
                        case 'U' -> {
                            if (i + 8 < v.length()) {
                                try {
                                    b.appendCodePoint(Integer.parseInt(v.substring(i + 1, i + 9), 16));
                                } catch (IllegalArgumentException ignored) {
                                }
                                i += 8;
                            }
                        }
                        default -> b.append(n);
                    }
                } else {
                    b.append(c);
                }
            }
            return b.toString();
        }
        if (v.startsWith("'")) {
            int end = v.length() - 1;
            while (end > 0 && v.charAt(end) != '\'') {
                end--;
            }
            return v.substring(1, Math.max(1, end)).replace("''", "'");
        }
        int hash = v.indexOf(" #");
        return (hash >= 0 ? v.substring(0, hash) : v).strip();
    }

    private static long parseLong(String v) {
        try {
            return Math.round(Double.parseDouble(v.strip()));
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private static String str(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        return e == null || e.isJsonNull() || !e.isJsonPrimitive() ? "" : e.getAsString();
    }

    private static long num(JsonObject o, String key) {
        JsonElement e = o == null ? null : o.get(key);
        if (e == null || e.isJsonNull() || !e.isJsonPrimitive()) {
            return 0L;
        }
        try {
            return Math.round(e.getAsDouble());
        } catch (RuntimeException ex) {
            return 0L;
        }
    }
}
