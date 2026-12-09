package aquamarine.aquamarine2.client.media.lyrics;

import java.util.ArrayList;
import java.util.List;

/**
 * Moves the lyrics of an original recording onto an edited upload of it: a sped up or slowed
 * version plays every line earlier or later by the same factor, a reversed one plays the song from
 * its end, so the lines (and the words in them) come in the opposite order, mirrored in time.
 *
 * @param playingMs  length of what is playing
 * @param originalMs length of the original recording, 0 when unknown
 * @param exact      whether {@code originalMs} came from a catalog (else it is a guess from the edit)
 * @param speed      the usual speed of this kind of edit, used when the original's length is unknown
 * @param reversed   played backwards
 */
public record Retime(long playingMs, long originalMs, boolean exact, double speed, boolean reversed) {

    /** For a lookup of the original: the length the source states wins over the reading's guess. */
    static Retime of(TrackQuery q, long sourceLengthMs) {
        long original = sourceLengthMs > 0L ? sourceLengthMs : q.durationMs();
        boolean exact = sourceLengthMs > 0L || (q.durationMs() > 0L && q.variant().speedKnown());
        return new Retime(q.playingMs(), original, exact, q.variant().speedGuess(), q.variant().reversed());
    }

    /** The original's length to parse against (LRC needs it for the end of the last line). */
    long parseLengthMs() {
        if (originalMs > 0L) {
            return originalMs;
        }
        return playingMs > 0L ? Math.round(playingMs * speed) : 0L;
    }

    Lyrics apply(Lyrics l) {
        if (l == null || l.empty() || !l.synced()) {
            if (l != null && reversed && !l.synced()) {
                List<Lyrics.Line> lines = new ArrayList<>(l.lines());
                java.util.Collections.reverse(lines);
                return new Lyrics(List.copyOf(lines), false, false, l.source());
            }
            return l;
        }
        long lastEnd = 0L;
        for (Lyrics.Line line : l.lines()) {
            lastEnd = Math.max(lastEnd, Math.max(line.start(), line.end()));
        }
        long original = originalMs;
        if (!exact) {
            long guess = original > 0L ? original : playingMs > 0L ? Math.round(playingMs * speed) : 0L;
            // the song cannot end before its last line
            original = Math.max(guess, lastEnd + 1500L);
        }
        double k = playingMs > 0L && original > 0L ? playingMs / (double) original : 1.0 / speed;
        long play = playingMs > 0L ? playingMs : Math.round(Math.max(original, lastEnd) * k);
        if (!exact && lastEnd * k > play - 300L && lastEnd > 0L) {
            k = Math.max(0.3, (play - 300L) / (double) lastEnd);
        }
        List<Lyrics.Line> out = new ArrayList<>(l.lines().size());
        for (Lyrics.Line line : l.lines()) {
            out.add(map(line, k, play));
        }
        if (reversed) {
            java.util.Collections.reverse(out);
        }
        return new Lyrics(List.copyOf(out), true, l.wordTimed(), l.source());
    }

    private long at(long t, double k, long play) {
        long s = Math.round(t * k);
        return reversed ? Math.max(0L, play - s) : s;
    }

    private Lyrics.Line map(Lyrics.Line line, double k, long play) {
        long a = at(line.start(), k, play);
        long b = at(line.end(), k, play);
        List<Lyrics.Word> words = new ArrayList<>(line.words().size());
        for (Lyrics.Word w : line.words()) {
            long wa = at(w.start(), k, play);
            long wb = at(w.end(), k, play);
            words.add(new Lyrics.Word(w.text(), Math.min(wa, wb), Math.max(wa, wb)));
        }
        String text = line.text();
        if (reversed && words.size() > 1) {
            // the words are heard last to first; syllables of one word stay together
            List<Lyrics.Word> grouped = new ArrayList<>();
            StringBuilder cur = new StringBuilder();
            long gs = Long.MAX_VALUE;
            long ge = 0L;
            for (int i = 0; i < words.size(); i++) {
                Lyrics.Word w = words.get(i);
                cur.append(w.text());
                gs = Math.min(gs, w.start());
                ge = Math.max(ge, w.end());
                boolean ends = w.text().isEmpty() || Character.isWhitespace(w.text().charAt(w.text().length() - 1));
                if (ends || i == words.size() - 1) {
                    if (!cur.toString().isBlank()) {
                        grouped.add(new Lyrics.Word(cur.toString().strip(), gs, ge));
                    }
                    cur.setLength(0);
                    gs = Long.MAX_VALUE;
                    ge = 0L;
                }
            }
            java.util.Collections.reverse(grouped);
            StringBuilder b2 = new StringBuilder();
            words.clear();
            for (int i = 0; i < grouped.size(); i++) {
                Lyrics.Word w = grouped.get(i);
                String spaced = i < grouped.size() - 1 ? w.text() + " " : w.text();
                words.add(new Lyrics.Word(spaced, w.start(), w.end()));
                b2.append(spaced);
            }
            text = b2.toString();
        }
        return new Lyrics.Line(Math.min(a, b), Math.max(a, b), text, List.copyOf(words));
    }
}
