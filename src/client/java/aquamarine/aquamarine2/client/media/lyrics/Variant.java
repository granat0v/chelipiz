package aquamarine.aquamarine2.client.media.lyrics;

/**
 * How an edited upload differs from the original recording.
 *
 * @param speed      playback speed relative to the original (1.25 = sped up by a quarter), when known
 * @param speedKnown whether {@code speed} was stated ("1.25x", "125%") or is only a direction
 * @param direction  +1 sped up, -1 slowed, 0 same speed or unknown
 * @param reversed   played backwards
 */
public record Variant(double speed, boolean speedKnown, int direction, boolean reversed) {
    public static final Variant NONE = new Variant(1.0, true, 0, false);

    /** Whether the timing of the original has to be changed at all. */
    public boolean edited() {
        return reversed || direction != 0 || (speedKnown && Math.abs(speed - 1.0) > 0.005);
    }

    /** The stated speed, else the usual one for the kind of edit. */
    public double speedGuess() {
        if (speedKnown) {
            return speed;
        }
        return direction > 0 ? 1.25 : direction < 0 ? 0.8 : 1.0;
    }

    /** The lowest speed this edit can have. */
    public double minSpeed() {
        if (speedKnown) {
            return speed * 0.97;
        }
        return direction > 0 ? 1.02 : direction < 0 ? 0.5 : 0.95;
    }

    /** The highest speed this edit can have. */
    public double maxSpeed() {
        if (speedKnown) {
            return speed * 1.03;
        }
        return direction > 0 ? 1.8 : direction < 0 ? 1.01 : 1.05;
    }
}
