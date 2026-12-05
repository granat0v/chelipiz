package aquamarine.aquamarine2.client.gui;

/** Exponentially smoothed value used for every interface animation. */
public final class Anim {
    private double value;
    private double target;
    private double speed;

    public Anim(double initial, double speed) {
        this.value = initial;
        this.target = initial;
        this.speed = speed;
    }

    public void setTarget(double target) {
        this.target = target;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void snap(double v) {
        this.value = v;
        this.target = v;
    }

    /** Advances the value toward the target; returns the new value. */
    public double update(double dt) {
        if (speed <= 0) {
            value = target;
            return value;
        }
        double t = 1.0 - Math.exp(-speed * dt);
        value += (target - value) * t;
        if (Math.abs(target - value) < 0.0015) value = target;
        return value;
    }

    public double get() {
        return value;
    }

    public double getTarget() {
        return target;
    }

    public boolean isDone() {
        return value == target;
    }
}
