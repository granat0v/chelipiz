package zombie.client.module.impl.visual;

import zombie.client.render.fx.WorldFx;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.fxutil.Easing;
import zombie.client.fxutil.ColorUtil;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

/**
 * Effects on the ground where a player jumps or lands. Rings follow the terrain: where a ring spreads past the edge
 * of a block it falls down to the lower ground with gravity, segment by segment, instead of hanging in the air.
 */
public final class JumpCircles extends VisualModule {
    private final MultiSetting style = add(new MultiSetting("Types", List.of("Wave", "Aquarium", "Glow", "Spikes", "Fire", "Fracture", "Light", "Glitch", "Notes", "Pulse"), "Wave")
            .describe("Any mix at once. Wave: glowing ring over volumetric liquid-glass distortion. Aquarium: a ring "
                    + "with a wall of light whose wave rises up. Glow: a clean glowing ring. Spikes: crystals grow "
                    + "out of the ground. Fire: organic multi-layered flames with scorched ground and embers. "
                    + "Fracture: volumetric bullet-in-glass crack glowing outward with shards. Light: a pool of light. "
                    + "Glitch: a glitching hole into the ground. Notes: notes running along staff lines. "
                    + "Pulse: a wave runs over the blocks, they light up and hop"));
    private final MultiSetting targets = add(new MultiSetting("Targets", List.of("Self", "Players"), "Self"));
    private final NumberSetting size = add(new NumberSetting("Size", 1.4, 0.5, 3.0, 0.05).suffix(" bl"));
    private final NumberSetting duration = add(new NumberSetting("Duration", 1.2, 0.4, 3.0, 0.1).suffix(" s"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 85, 10, 100, 1).suffix("%"));
    private final NumberSetting ringWidth = add(new NumberSetting("Ring width", 100, 30, 250, 5).suffix("%")
            .visibleWhen(() -> style.isEnabled("Wave") || style.isEnabled("Glow") || style.isEnabled("Aquarium")));
    private final NumberSetting distortion = add(new NumberSetting("Distortion", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> style.isEnabled("Wave")));
    private final NumberSetting wallHeight = add(new NumberSetting("Wall height", 0.6, 0.2, 1.5, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Aquarium")));
    private final NumberSetting arches = add(new NumberSetting("Arches", 12, 0, 24, 1)
            .visibleWhen(() -> style.isEnabled("Aquarium")));
    private final NumberSetting spikes = add(new NumberSetting("Crystals", 10, 3, 24, 1)
            .visibleWhen(() -> style.isEnabled("Spikes")));
    private final NumberSetting spikeHeight = add(new NumberSetting("Crystal height", 0.6, 0.2, 1.5, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Spikes")));
    private final ModeSetting fireColour = add(new ModeSetting("Fire colour", "Fire", "Fire", "Client", "Custom")
            .visibleWhen(() -> style.isEnabled("Fire")));
    private final ColorSetting fireCustom = add(new ColorSetting("Flame colour", 0xFF5BC8FF, false)
            .visibleWhen(() -> style.isEnabled("Fire") && fireColour.is("Custom")));
    private final NumberSetting flameHeight = add(new NumberSetting("Flame height", 0.5, 0.2, 1.2, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Fire")));
    private final NumberSetting cracks = add(new NumberSetting("Cracks", 10, 5, 16, 1)
            .visibleWhen(() -> style.isEnabled("Fracture")));
    private final NumberSetting glitch = add(new NumberSetting("Glitch strength", 70, 10, 100, 1).suffix("%")
            .visibleWhen(() -> style.isEnabled("Glitch")));
    private final NumberSetting notes = add(new NumberSetting("Notes", 6, 2, 12, 1)
            .visibleWhen(() -> style.isEnabled("Notes")));
    private final NumberSetting pulseRange = add(new NumberSetting("Pulse distance", 8, 2, 22, 1).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Pulse")));
    private final NumberSetting hop = add(new NumberSetting("Hop height", 0.25, 0.0, 0.6, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Pulse")));

    private static final int SEG = 36;
    private static final float[] UNIT_COS = new float[SEG + 1];
    private static final float[] UNIT_SIN = new float[SEG + 1];
    static {
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2.0 / SEG;
            UNIT_COS[i] = (float) Math.cos(ang);
            UNIT_SIN[i] = (float) Math.sin(ang);
        }
    }

    private static final class Circle {
        double x;
        double y;
        double z;
        long start;
        float rotation;
        long seed;
        final float[] segY = new float[SEG + 1];
        final float[] segV = new float[SEG + 1];
        final float[] segG = new float[SEG + 1];
        float lastSampleR = -1f;
        long lastSampleMs;
        long lastFrame;
    }

    private static final class State {
        boolean ground = true;
        int air;
    }

    private final List<Circle> circles = new ArrayList<>();
    private final Map<Entity, State> states = new WeakHashMap<>();
    private final BlockPos.Mutable pos = new BlockPos.Mutable();
    private final Random random = new Random();
    private net.minecraft.client.world.ClientWorld lastWorld;
    private boolean settledThisFrame;

    /** Deterministic zero-allocation PRNG (SplitMix64) for procedural glitch / spike variation. */
    private static long mix64(long x) {
        x += 0x9E3779B97F4A7C15L;
        x = (x ^ (x >>> 30)) * 0xBF58476D1CE4E5B9L;
        x = (x ^ (x >>> 27)) * 0x94D049BB133111EBL;
        return x ^ (x >>> 31);
    }

    private static float nextFloat(long[] state) {
        state[0] = mix64(state[0]);
        return ((state[0] >>> 40) & 0xFFFFFF) / 16777216f;
    }

    public JumpCircles() {
        super("JumpCircles", "Effects on the ground where you jump");
    }

    @Override
    public String getSuffix() {
        return style.get().size() == 1 ? style.get().iterator().next() : style.get().size() + "";
    }

    @Override
    protected void onDisable() {
        circles.clear();
        states.clear();
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) {
            circles.clear();
            states.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            circles.clear();
            states.clear();
            lastWorld = mc.world;
        }
        if (targets.isEnabled("Self")) {
            track(mc.player);
        }
        if (targets.isEnabled("Players")) {
            for (PlayerEntity player : mc.world.getPlayers()) {
                if (player != mc.player && player.squaredDistanceTo(mc.player) < 48 * 48) {
                    track(player);
                }
            }
        }
    }

    private void track(Entity entity) {
        State state = states.computeIfAbsent(entity, e -> new State());
        boolean ground = entity.isOnGround();
        if (state.ground && !ground && entity.getVelocity().y > 0.2) {
            spawn(entity);
        }
        state.air = ground ? 0 : state.air + 1;
        state.ground = ground;
    }

    /** Public for previews: a circle at a point. */
    public void spawnAt(double x, double y, double z) {
        if (circles.size() > 48) {
            circles.remove(0);
        }
        Circle c = new Circle();
        c.x = x;
        c.y = y;
        c.z = z;
        c.start = System.currentTimeMillis();
        c.rotation = (float) (random.nextFloat() * Math.PI * 2);
        c.seed = random.nextLong();
        for (int i = 0; i <= SEG; i++) {
            c.segY[i] = (float) y;
            c.segG[i] = (float) y;
        }
        circles.add(c);
    }

    private void spawn(Entity entity) {
        spawnAt(entity.getX(), entity.isOnGround() ? entity.getY() : entity.lastY, entity.getZ());
    }

    @Override
    public boolean fxActive() {
        return super.fxActive() && !circles.isEmpty();
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.currentTimeMillis();
        float life = duration.getFloat() * 1000f;
        float a = opacity.getFloat() / 100f;
        float max = size.getFloat();
        float lifeK = style.isEnabled("Pulse") ? 1.6f : style.isEnabled("Spikes") ? 1.3f : 1f;
        WorldFx.glow(0.6f);
        circles.removeIf(c -> now - c.start > life * lifeK);
        for (Circle c : circles) {
            float p = (now - c.start) / life;
            float dt = c.lastFrame == 0L ? 0f : Math.min(0.1f, (now - c.lastFrame) / 1000f);
            c.lastFrame = now;
            settledThisFrame = false;
            // any mix of types on the same circle; each keeps its own timing inside the shared life
            float pl = Math.min(1.0001f, p);
            if (style.isEnabled("Wave") && pl <= 1f) {
                wave(c, pl, max, a, dt);
            }
            if (style.isEnabled("Aquarium") && pl <= 1f) {
                aquarium(c, pl, max, a, dt);
            }
            if (style.isEnabled("Glow") && pl <= 1f) {
                glow(c, pl, max, a, dt);
            }
            if (style.isEnabled("Spikes") && p <= 1.3f) {
                spikes(c, p / 1.3f, max, a);
            }
            if (style.isEnabled("Fire") && pl <= 1f) {
                fire(c, pl, max, a, dt);
            }
            if (style.isEnabled("Fracture") && pl <= 1f) {
                fracture(c, pl, max, a, dt);
            }
            if (style.isEnabled("Light") && pl <= 1f) {
                light(c, pl, max, a);
            }
            if (style.isEnabled("Glitch") && pl <= 1f) {
                glitch(c, pl, max, a);
            }
            if (style.isEnabled("Notes") && pl <= 1f) {
                notes(c, pl, max, a, dt);
            }
            if (style.isEnabled("Pulse") && p <= 1.6f) {
                pulse(c, p / 1.6f, a);
            }
        }
    }

    // ------------------------------------------------------------------ terrain

    /** Top of the ground under (x, z), searching down from just above {@code fromY}, capped smoothly to avoid cliff drops. */
    private float groundAt(double x, double z, double fromY) {
        if (mc.world == null) {
            return (float) fromY;
        }
        int top = (int) Math.floor(fromY + 0.35);
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        for (int y = top; y >= top - 4; y--) {
            pos.set(bx, y, bz);
            BlockState st = mc.world.getBlockState(pos);
            VoxelShape shape = st.getCollisionShape(mc.world, pos);
            if (!shape.isEmpty()) {
                double maxY = y + shape.getMax(Direction.Axis.Y);
                if (maxY <= fromY + 0.35) {
                    return (float) maxY;
                }
            }
        }
        return (float) (fromY - 2.6);
    }

    /**
     * Smooth silky terrain drape: segments glide down off block edges with gentle damped gravity, ease softly
     * onto higher steps instead of snapping, and relax against their neighbours around the ring so the drop
     * flows gracefully like liquid/cloth instead of breaking into jagged stairs.
     */
    private void settle(Circle c, float r, float dt) {
        if (settledThisFrame) {
            return;
        }
        settledThisFrame = true;
        float step = Math.min(dt, 0.05f);
        float riseLerp = 1f - (float) Math.exp(-15f * step);
        float drag = (float) Math.pow(0.88, step * 60f);
        long nowMs = System.currentTimeMillis();
        // HUGE CPU win: only re-sample world block heights when radius moves noticeably or every ~32ms
        boolean resample = c.lastSampleR < 0f || Math.abs(r - c.lastSampleR) >= 0.05f || (nowMs - c.lastSampleMs) >= 32L;
        if (resample) {
            c.lastSampleR = r;
            c.lastSampleMs = nowMs;
        }
        double rc = Math.cos(c.rotation);
        double rs = Math.sin(c.rotation);
        for (int i = 0; i < SEG; i++) {
            float g = c.segG[i];
            if (resample) {
                double cs = rc * UNIT_COS[i] - rs * UNIT_SIN[i];
                double sn = rs * UNIT_COS[i] + rc * UNIT_SIN[i];
                g = groundAt(c.x + cs * r, c.z + sn * r, c.y);
                c.segG[i] = g;
            }
            float diff = g - c.segY[i];
            if (diff >= 0f) {
                c.segY[i] += diff * riseLerp;
                c.segV[i] = 0f;
            } else {
                float dist = -diff;
                float spring = Math.min(1f, dist * 2.2f);
                c.segV[i] += (9.5f * spring + 2.8f) * step;
                c.segV[i] *= drag;
                float maxSpeed = Math.min(4.2f, dist * 5.2f + 0.35f);
                if (c.segV[i] > maxSpeed) {
                    c.segV[i] = maxSpeed;
                }
                c.segY[i] = Math.max(g, c.segY[i] - c.segV[i] * step);
                if (c.segY[i] - g < 0.01f) {
                    c.segY[i] = g;
                    c.segV[i] *= 0.25f;
                }
            }
        }
        // Single fast neighbour relaxation pass keeps edges silky smooth at 1/3 the cost
        float smoothK = Math.min(0.45f, 0.26f + step * 3.8f);
        for (int i = 0; i < SEG; i++) {
            float prev = c.segY[(i - 1 + SEG) % SEG];
            float next = c.segY[(i + 1) % SEG];
            float avg = (prev + next) * 0.5f;
            float blended = c.segY[i] + (avg - c.segY[i]) * smoothK;
            c.segY[i] = Math.max(c.segG[i], blended);
        }
        c.segY[SEG] = c.segY[0];
        c.segG[SEG] = c.segG[0];
        c.segV[SEG] = c.segV[0];
    }

    private float avgY(Circle c) {
        float sum = 0f;
        for (int i = 0; i < SEG; i++) {
            sum += c.segY[i];
        }
        return sum / SEG;
    }

    /** A ring of width {@code w} at radius {@code r}, using precomputed trig & adaptive LOD stride. */
    private void ring(Circle c, float r, float w, float alpha, boolean additive, int shape, float lift) {
        float phase = c.rotation / (float) (Math.PI * 2);
        double rc = Math.cos(c.rotation);
        double rs = Math.sin(c.rotation);
        int stride = zombie.client.module.impl.Optimazer.isLowPower()
                || zombie.client.module.impl.Optimazer.fxScale() < 0.65f ? 2 : 1;
        float r0 = Math.max(0f, r - w);
        float r1 = r + w;
        double pc = rc;
        double ps = rs;
        int prevIdx = 0;
        float prevT = 0f;
        int pcol = alpha(gradient(phase), alpha);
        for (int i = stride; i <= SEG; i += stride) {
            int idx = Math.min(i, SEG);
            double cs = rc * UNIT_COS[idx] - rs * UNIT_SIN[idx];
            double sn = rs * UNIT_COS[idx] + rc * UNIT_SIN[idx];
            float t = idx / (float) SEG;
            int col = alpha(gradient(t + phase), alpha);
            double y0 = c.segY[prevIdx] + lift;
            double y1 = c.segY[idx] + lift;
            WorldFx.quadUv(additive, shape,
                    c.x + pc * r0, y0, c.z + ps * r0, pcol, prevT, 0f,
                    c.x + cs * r0, y1, c.z + sn * r0, col, t, 0f,
                    c.x + cs * r1, y1, c.z + sn * r1, col, t, 1f,
                    c.x + pc * r1, y0, c.z + ps * r1, pcol, prevT, 1f);
            pc = cs;
            ps = sn;
            prevIdx = idx;
            prevT = t;
            pcol = col;
        }
    }

    private static float fadeOut(float p) {
        return 1f - Easing.clamp01((p - 0.35f) / 0.65f);
    }

    // ------------------------------------------------------------------ styles

    /**
     * Wave: a crisp, lush glowing ring riding OVER a volumetric liquid-glass distortion disc that bends the
     * world both around the ripple front AND smoothly inside under the glow ring.
     */
    private void wave(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outQuart(p);
        float r = Math.max(0.08f, max * e);
        settle(c, r, dt);
        float fade = a * (1f - Easing.clamp01((p - 0.28f) / 0.72f));
        float rw = ringWidth.getFloat() / 100f;
        float strength = distortion.getFloat() / 100f * 2.0f;
        float th = 0.095f * rw * (0.72f + e * 0.75f);
        float glassY = avgY(c) * 0.45f + (float) c.y * 0.55f + 0.011f;
        // 1) Volumetric liquid-glass lens UNDER the glow ring (covering both inside and around the front)
        if (strength > 0.02f && fade > 0.01f) {
            float half = r + th * 3.8f + 0.14f;
            WorldFx.refract(true);
            WorldFx.param(r / half, th / half, strength * fade);
            WorldFx.ground(false, WorldFx.LENS_RING, c.x, glassY, c.z, half * 2f, 0f, alpha(colorB(), fade));
            WorldFx.refract(false);
            WorldFx.resetParam();
        }
        // 2) Full multi-layered glow circle riding smoothly over the draped terrain
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(0.95f);
        ring(c, r, 0.085f * rw, fade * 0.42f, true, WorldFx.STRIP, 0.016f);
        ring(c, r, 0.045f * rw, fade * 0.92f, true, WorldFx.NEON_LINE, 0.017f);
        ring(c, r, 0.014f * rw, fade * 0.85f, true, WorldFx.BEAM, 0.018f);
        WorldFx.glow(prevGlow);
    }

    private void glow(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outCubic(p);
        float r = Math.max(0.02f, max * e);
        settle(c, r, dt);
        float fade = a * fadeOut(p);
        float w = 0.06f * ringWidth.getFloat() / 100f * (1f + e * 0.5f);
        ring(c, r, w, fade, true, WorldFx.BEAM, 0.012f);
        ring(c, r, w * 4f, fade * 0.3f, true, WorldFx.STRIP, 0.011f);
    }

    private void aquarium(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outCubic(Math.min(1f, p * 1.4f));
        float r = Math.max(0.05f, max * 0.8f * e);
        settle(c, r, dt);
        float fade = a * fadeOut(p);
        float w = 0.05f * ringWidth.getFloat() / 100f;
        ring(c, r, w, fade, true, WorldFx.BEAM, 0.012f);
        // the wall: rises, its top runs as a wave around; pillars brighter than the arches between them
        float rise = Easing.outBack(Math.min(1f, p * 1.8f));
        float h = wallHeight.getFloat() * rise;
        float time = WorldFx.time();
        int archCount = arches.getInt();
        float phase = c.rotation / (float) (Math.PI * 2);
        for (int i = 1; i <= SEG; i++) {
            double a0 = c.rotation + (i - 1) * Math.PI * 2 / SEG;
            double a1 = c.rotation + i * Math.PI * 2 / SEG;
            float t0 = (i - 1f) / SEG;
            float t1 = i / (float) SEG;
            float h0 = h * (0.65f + 0.35f * (float) Math.sin(a0 * 3 - time * 5f));
            float h1 = h * (0.65f + 0.35f * (float) Math.sin(a1 * 3 - time * 5f));
            float k0 = archCount == 0 ? 1f : 0.45f + 0.55f * (float) Math.pow(Math.abs(Math.cos(a0 * archCount / 2.0)), 3);
            float k1 = archCount == 0 ? 1f : 0.45f + 0.55f * (float) Math.pow(Math.abs(Math.cos(a1 * archCount / 2.0)), 3);
            int b0 = alpha(gradient(t0 + phase), fade * 0.75f * k0);
            int b1 = alpha(gradient(t1 + phase), fade * 0.75f * k1);
            int top0 = alpha(gradient(t0 + phase + 0.25f), 0f);
            int top1 = alpha(gradient(t1 + phase + 0.25f), 0f);
            double y0 = c.segY[i - 1] + 0.01;
            double y1 = c.segY[i] + 0.01;
            double x0 = c.x + Math.cos(a0) * r;
            double z0 = c.z + Math.sin(a0) * r;
            double x1 = c.x + Math.cos(a1) * r;
            double z1 = c.z + Math.sin(a1) * r;
            WorldFx.quadUv(true, WorldFx.SOLID, x0, y0, z0, b0, t0, 0f, x1, y1, z1, b1, t1, 0f,
                    x1, y1 + h1, z1, top1, t1, 1f, x0, y0 + h0, z0, top0, t0, 1f);
            // a bright crest line on the wave
            int crest0 = alpha(gradient(t0 + phase), fade * 0.5f * k0);
            int crest1 = alpha(gradient(t1 + phase), fade * 0.5f * k1);
            WorldFx.quadUv(true, WorldFx.STRIP, x0, y0 + h0 * 0.82, z0, crest0, t0, 0f, x1, y1 + h1 * 0.82, z1, crest1,
                    t1, 0f, x1, y1 + h1 * 0.98, z1, crest1, t1, 1f, x0, y0 + h0 * 0.98, z0, crest0, t0, 1f);
        }
    }

    private void spikes(Circle c, float p, float max, float a) {
        if (p >= 1f) {
            return;
        }
        long[] rnd = {c.seed};
        int n = spikes.getInt();
        float grow = Easing.outBack(Math.min(1f, p * 3.5f));
        float sink = Easing.inCubic(Easing.clamp01((p - 0.65f) / 0.35f));
        float height = spikeHeight.getFloat();
        float fade = a * (1f - sink * 0.6f);
        WorldFx.opaque(true);
        for (int i = 0; i < n; i++) {
            double ang = c.rotation + (i + nextFloat(rnd) * 0.6f) * Math.PI * 2 / n;
            float r = max * (0.35f + nextFloat(rnd) * 0.55f);
            double x = c.x + Math.cos(ang) * r;
            double z = c.z + Math.sin(ang) * r;
            float g = groundAt(x, z, c.y);
            float h = height * (0.5f + nextFloat(rnd) * 0.7f) * grow * (1f - sink);
            float base = 0.05f + nextFloat(rnd) * 0.06f;
            float tiltX = (nextFloat(rnd) - 0.5f) * 0.5f + (float) Math.cos(ang) * 0.25f;
            float tiltZ = (nextFloat(rnd) - 0.5f) * 0.5f + (float) Math.sin(ang) * 0.25f;
            int col = gradient(i / (float) n + c.rotation);
            crystal(x, g - 0.02, z, base, h, tiltX, tiltZ, nextFloat(rnd) * 6.28f, col, fade);
        }
        WorldFx.opaque(false);
        for (int i = 0; i < n; i++) {
            float k = i / (float) n;
            double ang = c.rotation + k * Math.PI * 2;
            float r = max * 0.6f;
            WorldFx.ground(true, WorldFx.GLOW, c.x + Math.cos(ang) * r, c.y + 0.02, c.z + Math.sin(ang) * r,
                    0.7f, 0f, alpha(gradient(k), 0.35f * a * grow * (1f - sink)));
        }
    }

    /** A six-sided crystal: a short prism and a pointed tip, faceted and shaded, glowing brighter towards the tip. */
    private void crystal(double x, double y, double z, float r, float h, float tiltX, float tiltZ, float spin, int col,
                         float alpha) {
        if (h < 0.01f) {
            return;
        }
        int sides = 6;
        double tipX = x + tiltX * h;
        double tipZ = z + tiltZ * h;
        double shoulder = 0.7;
        for (int s = 0; s < sides; s++) {
            double a0 = spin + s * Math.PI * 2 / sides;
            double a1 = spin + (s + 1) * Math.PI * 2 / sides;
            double bx0 = x + Math.cos(a0) * r;
            double bz0 = z + Math.sin(a0) * r;
            double bx1 = x + Math.cos(a1) * r;
            double bz1 = z + Math.sin(a1) * r;
            double sx0 = bx0 + tiltX * h * shoulder;
            double sz0 = bz0 + tiltZ * h * shoulder;
            double sx1 = bx1 + tiltX * h * shoulder;
            double sz1 = bz1 + tiltZ * h * shoulder;
            double sy = y + h * shoulder;
            float facet = 0.62f + 0.38f * (float) Math.abs(Math.cos((a0 + a1) * 0.5 - 0.8));
            int dark = alpha(ColorUtil.shade(col, (facet - 1f) * 0.9f - 0.1f), alpha);
            int mid = alpha(ColorUtil.lerp(ColorUtil.shade(col, facet - 1f), 0xFFFFFFFF, 0.15f), alpha);
            int tip = alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.55f), alpha);
            WorldFx.quad(false, WorldFx.SOLID, bx0, y, bz0, dark, bx1, y, bz1, dark, sx1, sy, sz1, mid, sx0, sy, sz0, mid);
            WorldFx.triangle(false, WorldFx.SOLID, sx0, sy, sz0, mid, 0f, 0f, sx1, sy, sz1, mid, 1f, 0f,
                    tipX, y + h, tipZ, tip, 0.5f, 1f);
        }
    }

    private int flameColour(float t) {
        return switch (fireColour.get()) {
            case "Client" -> gradient(t);
            case "Custom" -> fireCustom.getArgb() | 0xFF000000;
            default -> ColorUtil.lerp(0xFFFF6A00, 0xFFFFB000, t);
        };
    }

    private void fire(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outCubic(Math.min(1f, p * 1.45f));
        float r = Math.max(0.05f, max * 0.78f * e);
        settle(c, r, dt);
        float fade = a * fadeOut(p);
        float time = WorldFx.time();
        double camX = WorldFx.cameraX();
        double camZ = WorldFx.cameraZ();

        // 1) Slightly scorched / charred ground ring with cooling embers (non-bloom alpha pass)
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(0f);
        WorldFx.param(p, (c.seed & 255) / 255f, 1f);
        WorldFx.ground(false, WorldFx.SCORCH, c.x, avgY(c) * 0.35f + (float) c.y * 0.65f + 0.011f, c.z,
                Math.max(0.6f, max * 1.95f * (0.45f + 0.55f * e)), c.rotation, alpha(flameColour(0.25f), a * 0.85f));
        WorldFx.glow(prevGlow);

        // 2) Organic clustered flames with varied shapes, heights, widths, radial jitter, and swaying licks
        long[] rnd = {c.seed ^ 0x51A7F3B91E2D4C6BL};
        int clusterCount = 5 + (int) (nextFloat(rnd) * 3f);
        float[] clusterAng = new float[clusterCount];
        float[] clusterStr = new float[clusterCount];
        for (int ci = 0; ci < clusterCount; ci++) {
            clusterAng[ci] = (float) (c.rotation + (ci + nextFloat(rnd) * 0.75f) * Math.PI * 2 / clusterCount);
            clusterStr[ci] = 0.55f + nextFloat(rnd) * 0.75f;
        }

        int flames = 42;
        float baseH = flameHeight.getFloat();
        for (int i = 0; i < flames; i++) {
            float fSeed = nextFloat(rnd);
            int ci = i % clusterCount;
            // Cluster tongues organically around hot spots instead of an even fence of identical triangles
            float spread = (nextFloat(rnd) + nextFloat(rnd) - 1f) * 0.48f;
            double ang = clusterAng[ci] + spread;
            float rJit = r * (0.82f + nextFloat(rnd) * 0.30f);
            double x = c.x + Math.cos(ang) * rJit;
            double z = c.z + Math.sin(ang) * rJit;
            int seg = Math.floorMod(Math.round((float) ((ang - c.rotation) / (Math.PI * 2) * SEG)), SEG);
            double y = c.segY[seg];

            float phase = nextFloat(rnd) * 12f;
            float flick = 0.62f + 0.38f * (float) Math.sin(time * (5.5f + fSeed * 4.5f) + phase);
            float styleW = 0.45f + nextFloat(rnd) * 1.15f; // narrow tall licks .. wide broad campfire tongues
            float tall = (0.38f + nextFloat(rnd) * 0.96f) * clusterStr[ci] * (1.2f - Math.abs(spread) * 0.9f);
            float h = Math.max(0.08f, baseH * tall * flick * (0.28f + 0.72f * e));
            float w = h * (0.36f + 0.34f * styleW * 0.5f) * (0.85f + 0.3f * flick);

            double fx = camX - x;
            double fz = camZ - z;
            double len = Math.sqrt(fx * fx + fz * fz);
            if (len < 1e-4) {
                continue;
            }
            double sx = -fz / len * w * 0.5;
            double sz = fx / len * w * 0.5;
            // Slight outward/wind tilt so flames lean naturally instead of standing like vertical pickets
            double leanX = Math.cos(ang) * (0.04 + nextFloat(rnd) * 0.08) * h + Math.sin(time * 3f + phase) * 0.04 * h;
            double leanZ = Math.sin(ang) * (0.04 + nextFloat(rnd) * 0.08) * h + Math.cos(time * 2.7f + phase) * 0.04 * h;

            int col = alpha(flameColour(nextFloat(rnd) * 0.75f + flick * 0.25f),
                    fade * (0.55f + 0.45f * Math.min(1f, tall)));
            WorldFx.param(0.85f + 0.15f * flick, fSeed, styleW);
            WorldFx.quadUv(true, WorldFx.FLAME,
                    x - sx, y - 0.01, z - sz, col, 0f, 0f,
                    x + sx, y - 0.01, z + sz, col, 1f, 0f,
                    x + sx + leanX, y + h, z + sz + leanZ, col, 1f, 1f,
                    x - sx + leanX, y + h, z - sz + leanZ, col, 0f, 1f);
        }

        // 3) Rising drifting embers spun off from the hot clusters
        for (int i = 0; i < 14; i++) {
            float es = nextFloat(rnd);
            double ang = clusterAng[i % clusterCount] + (nextFloat(rnd) - 0.5f) * 0.6f + p * (0.6f + es);
            float er = r * (0.78f + nextFloat(rnd) * 0.35f) + p * 0.18f;
            float eh = (0.12f + p * (0.65f + es * 0.85f));
            double ex = c.x + Math.cos(ang) * er;
            double ez = c.z + Math.sin(ang) * er;
            int seg = Math.floorMod(Math.round((float) ((ang - c.rotation) / (Math.PI * 2) * SEG)), SEG);
            double ey = c.segY[seg] + eh;
            WorldFx.param(1f, es, 1f);
            WorldFx.billboard(true, WorldFx.EMBER, ex, ey, ez, 0.055f + es * 0.045f, 0f,
                    alpha(flameColour(0.75f + es * 0.25f), fade * (1f - es * 0.35f)));
        }
        WorldFx.resetParam();
        ring(c, r, 0.065f, fade * 0.42f, true, WorldFx.STRIP, 0.013f);
        WorldFx.ground(true, WorldFx.GLOW, c.x, avgY(c) * 0.35f + (float) c.y * 0.65f + 0.018f, c.z,
                r * 2.8f, 0f, alpha(flameColour(0.45f), fade * 0.28f));
    }

    /**
     * Fracture: volumetric glowing bullet-in-glass crack shattering outward across the ground. Combines a
     * refractive glass pass (bending the blocks underneath), a bright additive parallax crack layer with bloom,
     * and terrain-draped crack filaments spilling smoothly off adjacent block edges.
     */
    private void fracture(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float spread = Easing.outExpo(Math.min(1f, p * 3.8f));
        float r = Math.max(0.08f, max * spread);
        settle(c, r, dt);
        float fadeIn = Math.min(1f, p * 16f);
        float fadeOut = 1f - Easing.clamp01((p - 0.38f) / 0.62f);
        float fade = a * fadeIn * fadeOut;
        float seedNorm = ((c.seed & 0xFFFFL) / 65535f);
        float rayCount = cracks.getInt();
        float size = Math.max(0.4f, max * 2.35f);
        float gy = avgY(c) * 0.4f + (float) c.y * 0.6f + 0.013f;

        // 1) Refractive shattered glass shards bending the terrain underneath
        WorldFx.refract(true);
        WorldFx.param(p, seedNorm, rayCount);
        WorldFx.ground(false, WorldFx.FRACTURE, c.x, gy, c.z, size, c.rotation, alpha(colorB(), fade));
        WorldFx.refract(false);

        // 2) Luminous volumetric cracks radiating outward with bloom glow
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(0.95f);
        WorldFx.param(p, seedNorm, rayCount);
        WorldFx.ground(true, WorldFx.FRACTURE, c.x, gy + 0.003f, c.z, size, c.rotation, alpha(colorA(), fade));
        WorldFx.ground(true, WorldFx.GLOW, c.x, gy + 0.004f, c.z, size * 0.55f * (0.4f + 0.6f * spread),
                0f, alpha(ColorUtil.lerp(colorA(), 0xFFFFFFFF, 0.45f), fade * 0.52f * (1f - p * 0.45f)));

        // 3) Subtle terrain-following crack glow lines spilling smoothly down edges of nearby blocks
        WorldFx.resetParam();
        int spillRays = Math.min(8, Math.max(4, cracks.getInt() / 2));
        long[] rnd = {c.seed ^ 0x3F8A21C5D79B40E1L};
        double[] rp = new double[5 * 3];
        for (int i = 0; i < spillRays; i++) {
            float baseAng = (float) (c.rotation + (i + 0.2f + 0.6f * nextFloat(rnd)) * Math.PI * 2 / spillRays);
            float rayR = max * (0.62f + 0.42f * nextFloat(rnd)) * spread;
            int seg = Math.floorMod(Math.round((float) ((baseAng - c.rotation) / (Math.PI * 2) * SEG)), SEG);
            float edgeY = c.segY[seg];
            if (Math.abs(edgeY - c.y) < 0.06f) {
                continue;
            }
            for (int k = 0; k < 5; k++) {
                float u = k / 4f;
                float rk = rayR * (0.25f + 0.75f * u);
                float jig = (nextFloat(rnd) - 0.5f) * 0.07f * u;
                double px = c.x + Math.cos(baseAng + jig) * rk;
                double pz = c.z + Math.sin(baseAng + jig) * rk;
                float py = (float) (c.y * (1f - u) + edgeY * u) + 0.015f;
                rp[k * 3] = px;
                rp[k * 3 + 1] = py;
                rp[k * 3 + 2] = pz;
            }
            int col = alpha(ColorUtil.lerp(colorA(), colorB(), i / (float) spillRays), fade * 0.85f);
            WorldFx.ribbonSmooth(true, WorldFx.NEON_LINE, rp, 5, 0.036f, u -> col, null);
        }
        WorldFx.glow(prevGlow);
    }

    private void light(Circle c, float p, float max, float a) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outCubic(Math.min(1f, p * 1.3f));
        float fade = a * (1f - Easing.inCubic(p));
        WorldFx.param(1f, c.rotation, 1f);
        WorldFx.ground(true, WorldFx.LIGHT_POOL, c.x, c.y + 0.015, c.z, max * 2.6f * (0.5f + 0.5f * e), c.rotation,
                alpha(colorA(), fade * 0.8f));
        WorldFx.ground(true, WorldFx.GLOW, c.x, c.y + 0.016, c.z, max * 1.4f * e, 0f, alpha(colorB(), fade * 0.5f));
        WorldFx.resetParam();
    }

    private void glitch(Circle c, float p, float max, float a) {
        if (p >= 1f) {
            return;
        }
        float open = Easing.outBack(Math.min(1f, p * 3f));
        float close = Easing.inCubic(Easing.clamp01((p - 0.7f) / 0.3f));
        float s = max * 1.5f * open * (1f - close);
        if (s < 0.02f) {
            return;
        }
        float k = glitch.getFloat() / 100f;
        // the hole jumps and tears more now and then, with a random shape each time
        long tick = (long) (WorldFx.time() * 12f);
        long[] rnd = {c.seed ^ tick};
        double jx = nextFloat(rnd) < 0.4f * k ? (nextFloat(rnd) - 0.5f) * 0.2f * k : 0;
        double jz = nextFloat(rnd) < 0.4f * k ? (nextFloat(rnd) - 0.5f) * 0.2f * k : 0;
        float shapeSeed = nextFloat(rnd);
        WorldFx.param(a * (1f - close * 0.5f), (c.seed & 255) / 255f, shapeSeed);
        WorldFx.ground(false, WorldFx.GLITCH, c.x + jx, c.y + 0.013, c.z + jz, s, c.rotation + shapeSeed * 0.5f,
                alpha(colorA(), 1f));
        WorldFx.resetParam();
        // split colour copies that jitter independently
        float j1 = (nextFloat(rnd) - 0.5f) * 0.15f * k;
        float j2 = (nextFloat(rnd) - 0.5f) * 0.15f * k;
        WorldFx.ground(true, WorldFx.RING, c.x + 0.04f * k + j1, c.y + 0.014, c.z, s * 0.95f, c.rotation,
                alpha(0xFFFF2A6D, a * 0.4f * k));
        WorldFx.ground(true, WorldFx.RING, c.x - 0.04f * k + j2, c.y + 0.014, c.z, s * 0.92f, c.rotation + 0.1f,
                alpha(0xFF05D9E8, a * 0.4f * k));
    }

    private void notes(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outCubic(Math.min(1f, p * 1.6f));
        float r = Math.max(0.05f, max * 0.75f * e);
        settle(c, r, dt);
        float fade = a * fadeOut(p);
        // the staff: five thin lines in a circle
        for (int l = 0; l < 5; l++) {
            ring(c, r + (l - 2) * 0.05f, 0.008f, fade * 0.7f, true, WorldFx.BEAM, 0.012f);
        }
        int n = notes.getInt();
        float time = WorldFx.time();
        for (int i = 0; i < n; i++) {
            float k = i / (float) n;
            double ang = c.rotation + k * Math.PI * 2 + p * 2.2;
            int line = (i * 3) % 5;
            float rr = r + (line - 2) * 0.05f;
            double x = c.x + Math.cos(ang) * rr;
            double z = c.z + Math.sin(ang) * rr;
            int seg = Math.floorMod(Math.round((float) ((ang - c.rotation) / (Math.PI * 2) * SEG)), SEG);
            float bounce = Math.abs((float) Math.sin(time * 5f + i * 1.3f)) * 0.18f;
            double y = c.segY[seg] + 0.18 + bounce;
            WorldFx.param(i % 3, 0f, 1f);
            WorldFx.billboard(true, WorldFx.NOTE, x, y, z, 0.28f, (float) Math.sin(time * 3f + i) * 0.2f,
                    alpha(gradient(k), fade));
        }
        WorldFx.resetParam();
    }

    private void pulse(Circle c, float p, float a) {
        if (p >= 1f || mc.world == null) {
            return;
        }
        float range = pulseRange.getFloat();
        float front = Easing.outCubic(p) * range;
        float width = 1.4f;
        float fadeAll = 1f - Easing.clamp01((p - 0.6f) / 0.4f);
        int cx = (int) Math.floor(c.x);
        int cz = (int) Math.floor(c.z);
        int rr = (int) Math.ceil(range) + 1;
        float hopH = hop.getFloat();
        float glowMul = WorldFx.glowStrength();
        double minR = Math.max(0.0, front - width);
        double maxR = Math.min(range + 0.5, front + width);
        double minRSq = minR * minR;
        double maxRSq = maxR * maxR;
        for (int dz = -rr; dz <= rr; dz++) {
            for (int dx = -rr; dx <= rr; dx++) {
                double bx = cx + dx + 0.5;
                double bz = cz + dz + 0.5;
                double ddx = bx - c.x;
                double ddz = bz - c.z;
                double d2 = ddx * ddx + ddz * ddz;
                if (d2 < minRSq || d2 > maxRSq) {
                    continue;
                }
                double d = Math.sqrt(d2);
                float k = 1f - (float) Math.abs(d - front) / width;
                if (k <= 0f) {
                    continue;
                }
                k = k * k * (3f - 2f * k);
                float g = groundAt(bx, bz, c.y + 1.0);
                if (Math.abs(g - c.y) > 2.5) {
                    continue;
                }
                float fall = 1f - (float) (d / (range + 0.5));
                float lift = hopH * (float) Math.sin(Math.min(1f, k) * Math.PI * 0.5) * k;
                int col = gradient((float) (d / range) * 0.5f + p * 0.3f);
                float alphaK = a * k * fadeAll * (0.4f + 0.6f * fall);
                double x0 = cx + dx;
                double z0 = cz + dz;
                double top = g + lift + 0.002;
                // only the part above the ground can show: a shallow box (no bottom face) instead of a full block
                // keeps the overdraw of dozens of blocks down; the fill stays out of the bloom (the edges glow)
                double y0 = g + lift - Math.max(0.3, lift + 0.05);
                int ec = alpha(col, alphaK);
                float ew = (float) (top - y0);
                WorldFx.edgeFace(true, WorldFx.EDGE, ec, 0.035f, 0.998f, 0.998f, x0 + 0.001, top, z0 + 0.001,
                        x0 + 0.999, top, z0 + 0.001, x0 + 0.999, top, z0 + 0.999, x0 + 0.001, top, z0 + 0.999);
                WorldFx.edgeFace(true, WorldFx.EDGE, ec, 0.035f, 0.998f, ew, x0 + 0.001, y0, z0 + 0.001,
                        x0 + 0.999, y0, z0 + 0.001, x0 + 0.999, top, z0 + 0.001, x0 + 0.001, top, z0 + 0.001);
                WorldFx.edgeFace(true, WorldFx.EDGE, ec, 0.035f, 0.998f, ew, x0 + 0.001, y0, z0 + 0.999,
                        x0 + 0.999, y0, z0 + 0.999, x0 + 0.999, top, z0 + 0.999, x0 + 0.001, top, z0 + 0.999);
                WorldFx.edgeFace(true, WorldFx.EDGE, ec, 0.035f, 0.998f, ew, x0 + 0.001, y0, z0 + 0.001,
                        x0 + 0.001, y0, z0 + 0.999, x0 + 0.001, top, z0 + 0.999, x0 + 0.001, top, z0 + 0.001);
                WorldFx.edgeFace(true, WorldFx.EDGE, ec, 0.035f, 0.998f, ew, x0 + 0.999, y0, z0 + 0.001,
                        x0 + 0.999, y0, z0 + 0.999, x0 + 0.999, top, z0 + 0.999, x0 + 0.999, top, z0 + 0.001);
                int fc = alpha(col, alphaK * 0.5f);
                WorldFx.glow(0f);
                WorldFx.quad(true, WorldFx.FILL, x0, g + lift + 0.004, z0, fc, x0 + 1, g + lift + 0.004, z0, fc,
                        x0 + 1, g + lift + 0.004, z0 + 1, fc, x0, g + lift + 0.004, z0 + 1, fc);
                WorldFx.glow(glowMul);
            }
        }
    }
}
