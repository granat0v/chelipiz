package aquamarine.aquamarine2.anim;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Tiny tween engine: ease values over time, driven once per frame from the
 * render loop. Also exposes standalone easing functions.
 */
public final class Anim {
    private static final List<Tween> TWEENS = new ArrayList<>();

    private Anim() {}

    // ---------------------------------------------------------------- easing
    public static float linear(float t) { return t; }

    public static float easeOutCubic(float t) {
        float u = 1f - t;
        return 1f - u * u * u;
    }

    public static float easeInOutCubic(float t) {
        return t < 0.5f ? 4f * t * t * t : 1f - (float) Math.pow(-2f * t + 2f, 3) / 2f;
    }

    public static float easeOutBack(float t) {
        float c1 = 1.70158f, c3 = c1 + 1f;
        float u = t - 1f;
        return 1f + c3 * u * u * u + c1 * u * u;
    }

    public static float easeOutElastic(float t) {
        if (t <= 0f) return 0f;
        if (t >= 1f) return 1f;
        float p = 0.3f;
        return (float) (Math.pow(2, -10f * t) * Math.sin((t - p / 4f) * (2f * (float) Math.PI) / p) + 1f);
    }

    public interface Easing { float apply(float t); }

    // --------------------------------------------------------------- tweening
    /** Animate a mutable holder from -> to. */
    public static void to(Value v, float target, long durationMs, Easing ease) {
        // replace an existing tween on the same holder
        TWEENS.removeIf(t -> t.target == v);
        if (durationMs <= 0 || v.value == target) {
            v.value = target;
            return;
        }
        TWEENS.add(new Tween(v, v.value, target, System.currentTimeMillis(), durationMs, ease));
    }

    public static void tick() {
        if (TWEENS.isEmpty()) return;
        long now = System.currentTimeMillis();
        Iterator<Tween> it = TWEENS.iterator();
        while (it.hasNext()) {
            Tween t = it.next();
            float p = Math.min(1f, (now - t.start) / (float) t.duration);
            float e = t.ease.apply(p);
            t.target.value = t.from + (t.to - t.from) * e;
            if (p >= 1f) it.remove();
        }
    }

    public static int activeTweens() { return TWEENS.size(); }

    /** Mutable float holder. */
    public static final class Value {
        public float value;
        public Value(float v) { this.value = v; }
        public Value set(float v) { this.value = v; return this; }
        public Value animateTo(float v, long ms, Easing e) { to(this, v, ms, e); return this; }
    }

    private record Tween(Value target, float from, float to, long start, long duration, Easing ease) {}
}
