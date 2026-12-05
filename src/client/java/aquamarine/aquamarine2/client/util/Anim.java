package aquamarine.aquamarine2.client.util;

/**
 * Frame-rate-independent exponentially damped scalar animation.
 */
public final class Anim {

    private float value;
    private float target;

    public Anim(float initial) {
        this.value = initial;
        this.target = initial;
    }

    public Anim(float initial, float ignoredRate) {
        this(initial);
    }

    public void setTarget(float target) {
        this.target = target;
    }

    public void set(float target) {
        this.target = target;
    }

    public void snap(float v) {
        this.value = v;
        this.target = v;
    }

    public float update(float speed) {
        float dt = Time.dt();
        value += (target - value) * Maths.damp(speed, dt);
        if (Math.abs(target - value) < 0.0008f) {
            value = target;
        }
        return value;
    }

    public float value() {
        return value;
    }

    public float get() {
        return value;
    }

    public float target() {
        return target;
    }
}
