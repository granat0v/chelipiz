package aquamarine.aquamarine2.client.ui.anim;

/** Damped spring integrated with fixed sub-steps; used where a slight natural overshoot reads better. */
public final class Spring {
    private float value;
    private float velocity;
    private float target;
    private float stiffness;
    private float damping;

    public Spring(float initial, float stiffness, float damping) {
        this.value = initial;
        this.target = initial;
        this.stiffness = stiffness;
        this.damping = damping;
    }

    public float update(float dt) {
        float remaining = Math.min(dt, 0.1f);
        while (remaining > 0f) {
            float step = Math.min(remaining, 1f / 240f);
            float force = (target - value) * stiffness - velocity * damping;
            velocity += force * step;
            value += velocity * step;
            remaining -= step;
        }
        if (Math.abs(target - value) < 0.01f && Math.abs(velocity) < 0.01f) {
            value = target;
            velocity = 0f;
        }
        return value;
    }

    /** Changes the spring constants without touching the current motion. */
    public void tune(float stiffness, float damping) {
        this.stiffness = stiffness;
        this.damping = damping;
    }

    public void target(float target) {
        this.target = target;
    }

    public void snap(float v) {
        value = v;
        target = v;
        velocity = 0f;
    }

    public float get() {
        return value;
    }

    public float velocity() {
        return velocity;
    }

    public float target() {
        return target;
    }
}
