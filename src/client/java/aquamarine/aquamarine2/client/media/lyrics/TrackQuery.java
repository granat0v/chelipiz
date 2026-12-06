package aquamarine.aquamarine2.client.media.lyrics;

/** What is being looked up: one reading of the player's metadata. {@code durationMs} 0 = unknown. */
public record TrackQuery(String title, String artist, String album, long durationMs) {
    /** Cache identity: folded names and the length rounded to seconds. */
    public String cacheKey() {
        return TrackMatcher.fold(artist) + '|' + TrackMatcher.fold(title) + '|' + Math.round(durationMs / 1000.0);
    }
}
