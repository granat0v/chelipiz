package aquamarine.aquamarine2.client.media.lyrics;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;

/**
 * Word-timed formats of the extra sources:
 * <ul>
 *   <li><b>KRC</b> (Kugou): {@code [lineStart,lineDur]<offset,dur,0>word<offset,dur,0>word...}, word
 *       offsets relative to the line; delivered encrypted (XOR with a fixed key, then zlib);</li>
 *   <li><b>Richsync</b> (Musixmatch): a JSON array of lines {@code {ts, te, l: [{c, o}]}}, seconds,
 *       character groups with offsets from the line start.</li>
 * </ul>
 */
final class MoreParsers {
    private static final byte[] KRC_KEY = {64, 71, 97, 119, 94, 50, 116, 71, 81, 54, 49, 45, (byte) 206, (byte) 210, 110, 105};
    private static final Pattern KRC_LINE = Pattern.compile("^\\[(\\d+),(\\d+)](.*)$");
    private static final Pattern KRC_WORD = Pattern.compile("<(\\d+),(\\d+),\\d+>([^<]*)");

    private MoreParsers() {
    }

    /** Decrypts a KRC download (base64 of "krc1" + XOR-ed zlib data) into its text, or null. */
    static String decryptKrc(String base64) {
        try {
            byte[] raw = Base64.getDecoder().decode(base64.trim());
            if (raw.length <= 4 || raw[0] != 'k' || raw[1] != 'r' || raw[2] != 'c' || raw[3] != '1') {
                return null;
            }
            byte[] data = new byte[raw.length - 4];
            for (int i = 0; i < data.length; i++) {
                data[i] = (byte) (raw[i + 4] ^ KRC_KEY[i % KRC_KEY.length]);
            }
            Inflater inflater = new Inflater();
            inflater.setInput(data);
            ByteArrayOutputStream out = new ByteArrayOutputStream(data.length * 4);
            byte[] buf = new byte[8192];
            while (!inflater.finished()) {
                int n = inflater.inflate(buf);
                if (n == 0 && (inflater.needsInput() || inflater.needsDictionary())) {
                    break;
                }
                out.write(buf, 0, n);
            }
            inflater.end();
            String text = out.toString(StandardCharsets.UTF_8);
            return text.startsWith("\uFEFF") ? text.substring(1) : text;
        } catch (Exception e) {
            return null;
        }
    }

    /** Parses decrypted KRC text. */
    static Lyrics krc(String text, String source) {
        if (text == null || text.isBlank()) {
            return null;
        }
        List<Lyrics.Line> lines = new ArrayList<>();
        for (String raw : text.split("\\r?\\n")) {
            Matcher m = KRC_LINE.matcher(raw.trim());
            if (!m.matches()) {
                continue;
            }
            long start = Long.parseLong(m.group(1));
            long dur = Long.parseLong(m.group(2));
            List<Lyrics.Word> words = new ArrayList<>();
            StringBuilder line = new StringBuilder();
            Matcher w = KRC_WORD.matcher(m.group(3));
            while (w.find()) {
                long ws = start + Long.parseLong(w.group(1));
                long wd = Long.parseLong(w.group(2));
                String word = w.group(3);
                if (word.isEmpty()) {
                    continue;
                }
                words.add(new Lyrics.Word(word, ws, ws + Math.max(1L, wd)));
                line.append(word);
            }
            String content = line.toString().trim();
            if (content.isEmpty() || LrcParser.isCredit(content)) {
                continue;
            }
            lines.add(new Lyrics.Line(start, start + Math.max(1L, dur), content, words));
        }
        return lines.isEmpty() ? null : LrcParser.withBreaks(lines, true, source);
    }

    /** Parses a Musixmatch richsync body. */
    static Lyrics richsync(String json, String source) {
        if (json == null || json.isBlank()) {
            return null;
        }
        JsonElement root = JsonParser.parseString(json);
        if (!root.isJsonArray()) {
            return null;
        }
        List<Lyrics.Line> lines = new ArrayList<>();
        for (JsonElement el : root.getAsJsonArray()) {
            if (!el.isJsonObject()) {
                continue;
            }
            JsonObject o = el.getAsJsonObject();
            long ts = Math.round(num(o, "ts") * 1000.0);
            long te = Math.round(num(o, "te") * 1000.0);
            JsonArray groups = o.has("l") && o.get("l").isJsonArray() ? o.getAsJsonArray("l") : new JsonArray();
            List<String> texts = new ArrayList<>();
            List<Long> starts = new ArrayList<>();
            for (JsonElement g : groups) {
                if (!g.isJsonObject()) {
                    continue;
                }
                JsonObject go = g.getAsJsonObject();
                String c = go.has("c") && !go.get("c").isJsonNull() ? go.get("c").getAsString() : "";
                if (c.isEmpty()) {
                    continue;
                }
                long at = ts + Math.round(num(go, "o") * 1000.0);
                if (c.isBlank()) {
                    // spaces come as groups of their own: they belong to the word before
                    if (!texts.isEmpty()) {
                        texts.set(texts.size() - 1, texts.get(texts.size() - 1) + " ");
                    }
                    continue;
                }
                texts.add(c);
                starts.add(at);
            }
            List<Lyrics.Word> words = new ArrayList<>(texts.size());
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < texts.size(); i++) {
                long ws = starts.get(i);
                long we = i + 1 < texts.size() ? starts.get(i + 1) : Math.max(ws + 1L, te);
                words.add(new Lyrics.Word(texts.get(i), ws, Math.max(ws + 1L, we)));
                line.append(texts.get(i));
            }
            String content = line.toString().trim();
            if (content.isEmpty()) {
                String x = o.has("x") && !o.get("x").isJsonNull() ? o.get("x").getAsString().trim() : "";
                if (x.isEmpty()) {
                    continue;
                }
                content = x;
                words = LrcParser.spread(x, ts, Math.max(1L, te - ts));
            }
            lines.add(new Lyrics.Line(ts, Math.max(ts + 1L, te), content, words));
        }
        return lines.isEmpty() ? null : LrcParser.withBreaks(lines, true, source);
    }

    private static double num(JsonObject o, String key) {
        JsonElement e = o.get(key);
        if (e == null || e.isJsonNull()) {
            return 0.0;
        }
        try {
            return e.getAsDouble();
        } catch (RuntimeException ex) {
            return 0.0;
        }
    }
}
