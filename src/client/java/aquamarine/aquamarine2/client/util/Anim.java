package aquamarine.aquamarine2.client.util;

/**
 * Frame-rate independent smooth animation value.
 * Advance with {@link #update(double)} once per rendered frame.
 */
public class Anim {
    private double value;
    private double target;
    /** 0..1, higher = faster (per second). */
    private double speed;

    public Anim(double initial, double speed) {
        this.value = initial;
        this.target = initial;
        this.speed = speed;
    }

    public Anim(double initial) {
        this(initial, 10);
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setTarget(double target) {
        this.target = target;
    }

    public double getTarget() {
        return target;
    }

    public void setValue(double value) {
        this.value = value;
        this.target = value;
    }

    /** Moves the current value towards the target with an exponential ease. */
    public void update(double deltaSeconds) {
        if (deltaSeconds <= 0) deltaSeconds = 1.0 / 60.0;
        double t = 1.0 - Math.exp(-speed * deltaSeconds);
        value += (target - value) * t;
        // Snap when close enough to avoid asymptotic crawling
        if (Math.abs(target - value) < 0.0005) value = target;
    }

    public double value() {
        return value;
    }

    public boolean isDone() {
        return value == target;
    }

    /** Linear interpolation between two values driven by this animation progress (0..1 expected). */
    public double lerp(double from, double to) {
        return from + (to - from) * value;
    }

    public int lerpInt(int from, int to) {
        return (int) Math.round(from + (to - from) * value);
    }

    /** easeOutCubic of the animated 0..1 progress. */
    public double easeOut() {
        double x = Math.max(0, Math.min(1, value));
        double inv = 1 - x;
        return 1 - inv * inv * inv;
    }
}
