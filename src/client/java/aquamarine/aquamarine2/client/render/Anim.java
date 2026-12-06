package aquamarine.aquamarine2.client.render;

/** Easing + spring helpers for smooth GUI motion. */
public final class Anim {
    private Anim() {
    }

    public static float linear(float t) {
        return t;
    }

    public static float easeOutCubic(float t) {
        float u = 1f - t;
        return 1f - u * u * u;
    }

    public static float easeInOutCubic(float t) {
        return t < 0.5f ? 4f * t * t * t : 1f - (float) Math.pow(-2f * t + 2f, 3) / 2f;
    }

    public static float easeOutBack(float t) {
        float c1 = 1.70158f;
        float c3 = c1 + 1f;
        float u = t - 1f;
        return 1f + c3 * u * u * u + c1 * u * u;
    }

    public static float easeOutExpo(float t) {
        return t >= 1f ? 1f : 1f - (float) Math.pow(2f, -10f * t);
    }

    public static float easeInOutQuad(float t) {
        return t < 0.5f ? 2f * t * t : 1f - (float) Math.pow(-2f * t + 2f, 2) / 2f;
    }

    /** Critically-damped-ish spring. */
    public static final class Spring {
        public float value;
        public float velocity;

        public Spring(float start) {
            value = start;
        }

        public float update(float dt, float target, float stiffness, float damping) {
            float force = (target - value) * stiffness - velocity * damping;
            velocity += force * dt;
            value += velocity * dt;
            return value;
        }
    }

    /** One-shot timed animation. */
    public static final class Tween {
        private float from;
        private float to;
        private long startMs;
        private long durationMs = 300;
        private java.util.function.Function<Float, Float> easing = Anim::easeOutCubic;
        private boolean active;

        public Tween start(float from, float to, long durationMs, java.util.function.Function<Float, Float> easing) {
            this.from = from;
            this.to = to;
            this.durationMs = Math.max(1, durationMs);
            this.easing = easing;
            this.startMs = System.currentTimeMillis();
            this.active = true;
            return this;
        }

        public float get() {
            if (!active) return to;
            float t = (System.currentTimeMillis() - startMs) / (float) durationMs;
            if (t >= 1f) {
                active = false;
                return to;
            }
            return from + (to - from) * easing.apply(Math.max(0f, t));
        }

        public boolean done() {
            return !active;
        }
    }

    public static long nowMs() {
        return System.currentTimeMillis();
    }
}
