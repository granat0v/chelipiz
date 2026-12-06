package aquamarine.aquamarine2.client.ui.anim;

/**
 * Frame-rate independent exponential approach to a target value.
 * Speed is the inverse time constant: higher values settle faster.
 */
public final class Anim {
    private float value;
    private float target;
    private final float speed;

    public Anim(float initial, float speed) {
        this.value = initial;
        this.target = initial;
        this.speed = speed;
    }

    public float update(float dt, float target) {
        this.target = target;
        return update(dt);
    }

    public float update(float dt) {
        float k = 1f - (float) Math.exp(-speed * dt);
        value += (target - value) * k;
        if (Math.abs(target - value) < 1.0e-4f) {
            value = target;
        }
        return value;
    }

    public void target(float target) {
        this.target = target;
    }

    public void snap(float v) {
        value = v;
        target = v;
    }

    public float get() {
        return value;
    }

    public float target() {
        return target;
    }

    public boolean settled() {
        return value == target;
    }
}
