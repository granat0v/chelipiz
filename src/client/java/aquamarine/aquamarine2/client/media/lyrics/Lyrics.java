package aquamarine.aquamarine2.client.media.lyrics;

import java.util.List;

/**
 * Lyrics of one track. Synced lyrics carry a start and end per line and per word; when the source
 * only times lines, word times are spread over the line by {@link LrcParser} so the highlight still
 * moves through the words, and {@link #wordTimed} is false.
 *
 * @param source human readable origin ("LRCLIB", "NetEase", ...)
 */
public record Lyrics(List<Line> lines, boolean synced, boolean wordTimed, String source) {

    /** One word including its trailing space, so joining the words gives the line back. */
    public record Word(String text, long start, long end) {
    }

    /**
     * A line; an empty {@code text} marks an instrumental break.
     */
    public record Line(long start, long end, String text, List<Word> words) {
        public boolean gap() {
            return text.isBlank();
        }
    }

    public boolean empty() {
        return lines.isEmpty();
    }

    /** Index of the line playing at {@code ms}: the last one that started, or -1 before the first. */
    public int lineAt(long ms) {
        int lo = 0;
        int hi = lines.size() - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (lines.get(mid).start() <= ms) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }
}
