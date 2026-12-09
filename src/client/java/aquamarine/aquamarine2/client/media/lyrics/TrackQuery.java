package aquamarine.aquamarine2.client.media.lyrics;

/**
 * What is being looked up: one reading of the player's metadata. {@code durationMs} 0 = unknown.
 * <p>
 * A reading of an edited upload (sped up, slowed, reversed) asks for the original recording: its
 * {@code variant} says how the playing track differs, {@code playingMs} is the length of what is
 * playing, and {@code durationMs} is the original's length when it is known (else 0). A {@code loose}
 * reading is a last resort (the title alone, for instance) that is tried after all the others.
 */
public record TrackQuery(String title, String artist, String album, long durationMs, Variant variant, long playingMs,
                         boolean loose) {
    public TrackQuery(String title, String artist, String album, long durationMs) {
        this(title, artist, album, durationMs, Variant.NONE, durationMs, false);
    }

    /** Cache identity: folded names and the length rounded to seconds. */
    public String cacheKey() {
        return TrackMatcher.fold(artist) + '|' + TrackMatcher.fold(title) + '|' + Math.round(durationMs / 1000.0);
    }

    /** Whether this reading asks for the original of an edited upload. */
    public boolean edited() {
        return variant.edited();
    }

    /** The best guess at the original's length: the known one, else the playing length undone by the usual speed. */
    public long expectedOriginalMs() {
        if (durationMs > 0L) {
            return durationMs;
        }
        return playingMs > 0L ? Math.round(playingMs * variant.speedGuess()) : 0L;
    }

    /**
     * Whether a catalog recording of {@code theirMs} can be the original of what is playing. Plain
     * readings use the usual few seconds; edited ones accept the range a speed change can explain.
     */
    public boolean lengthFits(long theirMs, long toleranceMs) {
        if (theirMs <= 0L) {
            return true;
        }
        if (durationMs > 0L) {
            // a bare title says little: its length has to be close
            return Math.abs(durationMs - theirMs) <= (loose || artist.isBlank() ? Math.min(toleranceMs, 2000L) : toleranceMs);
        }
        if (!edited() || playingMs <= 0L) {
            return true;
        }
        double ratio = theirMs / (double) playingMs; // original length over playing length = speed
        return ratio >= variant.minSpeed() - 0.01 && ratio <= variant.maxSpeed() + 0.01;
    }
}
