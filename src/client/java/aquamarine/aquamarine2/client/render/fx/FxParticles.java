package aquamarine.aquamarine2.client.render.fx;

/**
 * A small particle pool for the world effects: each particle has a position, a velocity, drag, gravity, a life, a
 * size curve and a colour, and is drawn as a camera-facing {@link WorldFx} billboard. Fixed-size arrays, no
 * allocation per particle; when the pool is full the oldest particle is replaced.
 */
public final class FxParticles {
    private final int capacity;
    private final double[] x;
    private final double[] y;
    private final double[] z;
    private final float[] vx;
    private final float[] vy;
    private final float[] vz;
    private final float[] age;
    private final float[] life;
    private final float[] size;
    private final float[] spin;
    private final float[] seed;
    private final int[] colour;
    private final byte[] shape;
    private int count;
    private int next;
    private float drag = 2.2f;
    private float gravity;

    public FxParticles(int capacity) {
        this.capacity = capacity;
        x = new double[capacity];
        y = new double[capacity];
        z = new double[capacity];
        vx = new float[capacity];
        vy = new float[capacity];
        vz = new float[capacity];
        age = new float[capacity];
        life = new float[capacity];
        size = new float[capacity];
        spin = new float[capacity];
        seed = new float[capacity];
        colour = new int[capacity];
        shape = new byte[capacity];
    }

    /** Velocity damping per second and downward pull (blocks/s²; negative rises). */
    public FxParticles physics(float drag, float gravity) {
        this.drag = drag;
        this.gravity = gravity;
        return this;
    }

    public int size() {
        return count;
    }

    public void clear() {
        count = 0;
        next = 0;
    }

    public void spawn(int shapeId, double px, double py, double pz, float svx, float svy, float svz, float lifeS,
                      float sizeB, int argb) {
        int i;
        if (count < capacity) {
            i = count++;
        } else {
            i = next;
            next = (next + 1) % capacity;
        }
        x[i] = px;
        y[i] = py;
        z[i] = pz;
        vx[i] = svx;
        vy[i] = svy;
        vz[i] = svz;
        age[i] = 0f;
        life[i] = Math.max(0.05f, lifeS);
        size[i] = sizeB;
        spin[i] = (float) (java.util.concurrent.ThreadLocalRandom.current().nextDouble() * Math.PI * 2.0);
        seed[i] = java.util.concurrent.ThreadLocalRandom.current().nextFloat();
        colour[i] = argb;
        shape[i] = (byte) shapeId;
    }

    /** Moves every particle by {@code dt} seconds and draws it; dead ones are removed. */
    public void tickAndDraw(float dt, float glow) {
        if (count == 0) {
            return;
        }
        float damp = (float) Math.exp(-drag * dt);
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(glow);
        for (int i = 0; i < count; ) {
            age[i] += dt;
            if (age[i] >= life[i]) {
                removeAt(i);
                continue;
            }
            vx[i] *= damp;
            vy[i] = vy[i] * damp - gravity * dt;
            vz[i] *= damp;
            x[i] += vx[i] * dt;
            y[i] += vy[i] * dt;
            z[i] += vz[i] * dt;
            float k = age[i] / life[i];
            // pops in quickly, holds, then shrinks and fades out
            float in = Math.min(1f, k * 8f);
            float out = 1f - k;
            float alpha = in * out * out;
            int c = colour[i];
            int a = Math.round(((c >>> 24) & 0xFF) * alpha);
            if (a > 1) {
                WorldFx.param(1f, seed[i], 1f);
                WorldFx.billboard(true, shape[i], x[i], y[i], z[i], size[i] * (0.55f + 0.45f * out),
                        spin[i] + age[i] * 0.8f, (a << 24) | (c & 0xFFFFFF));
            }
            i++;
        }
        WorldFx.resetParam();
        WorldFx.glow(prevGlow);
    }

    private void removeAt(int i) {
        int last = --count;
        if (i != last) {
            x[i] = x[last];
            y[i] = y[last];
            z[i] = z[last];
            vx[i] = vx[last];
            vy[i] = vy[last];
            vz[i] = vz[last];
            age[i] = age[last];
            life[i] = life[last];
            size[i] = size[last];
            spin[i] = spin[last];
            seed[i] = seed[last];
            colour[i] = colour[last];
            shape[i] = shape[last];
        }
        if (next > count) {
            next = 0;
        }
    }
}
