package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.Easing;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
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
    private final MultiSetting style = add(new MultiSetting("Types", List.of("Wave", "Aquarium", "Glow", "Spikes", "Fire", "Light", "Glitch", "Notes", "Pulse"), "Wave")
            .describe("Any mix at once. Wave: a ripple that bends the ground like water after a drop. Aquarium: a ring "
                    + "with a wall of light whose wave rises up. Glow: a clean glowing ring. Spikes: crystals grow "
                    + "out of the ground. Fire: flames around the circle. Light: a pool of light without a ring. "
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
    private final NumberSetting glitch = add(new NumberSetting("Glitch strength", 70, 10, 100, 1).suffix("%")
            .visibleWhen(() -> style.isEnabled("Glitch")));
    private final NumberSetting notes = add(new NumberSetting("Notes", 6, 2, 12, 1)
            .visibleWhen(() -> style.isEnabled("Notes")));
    private final NumberSetting pulseRange = add(new NumberSetting("Pulse distance", 8, 2, 22, 1).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Pulse")));
    private final NumberSetting hop = add(new NumberSetting("Hop height", 0.25, 0.0, 0.6, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Pulse")));

    private static final int SEG = 64;

    private static final class Circle {
        double x;
        double y;
        double z;
        long start;
        float rotation;
        long seed;
        final float[] segY = new float[SEG + 1];
        final float[] segV = new float[SEG + 1];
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

    /** Top of the ground under (x, z), searching down from just above {@code fromY}. */
    private float groundAt(double x, double z, double fromY) {
        if (mc.world == null) {
            return (float) fromY;
        }
        int top = (int) Math.floor(fromY + 0.3);
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        for (int y = top; y >= top - 6; y--) {
            pos.set(bx, y, bz);
            BlockState st = mc.world.getBlockState(pos);
            VoxelShape shape = st.getCollisionShape(mc.world, pos);
            if (!shape.isEmpty()) {
                double maxY = y + shape.getMax(Direction.Axis.Y);
                if (maxY <= fromY + 0.3) {
                    return (float) maxY;
                }
            }
        }
        return (float) (fromY - 6);
    }

    /**
     * Moves every ring segment towards the ground under it: up at once onto higher ground, down with gravity off an
     * edge (it accelerates, so it reads as a real fall).
     */
    private void settle(Circle c, float r, float dt) {
        if (settledThisFrame) {
            return;
        }
        settledThisFrame = true;
        for (int i = 0; i <= SEG; i++) {
            double ang = c.rotation + i * Math.PI * 2 / SEG;
            double x = c.x + Math.cos(ang) * r;
            double z = c.z + Math.sin(ang) * r;
            float g = groundAt(x, z, c.y);
            if (g >= c.segY[i]) {
                // land on higher ground immediately, with a little bounce damping
                c.segY[i] = g;
                c.segV[i] = 0f;
            } else {
                // fall off the edge: gravity plus a little drag so it slides down naturally, not a hard drop
                c.segV[i] += 26f * dt;
                c.segV[i] *= (float) Math.pow(0.92, dt * 60f);
                c.segY[i] = Math.max(g, c.segY[i] - c.segV[i] * dt);
                // a small settling bounce when it reaches the lower ground
                if (c.segY[i] <= g + 0.02f) {
                    c.segV[i] *= 0.3f;
                }
            }
        }
    }

    /** A ring of width {@code w} at radius {@code r}, lying on the settled segment heights. */
    private void ring(Circle c, float r, float w, float alpha, boolean additive, int shape, float lift) {
        float phase = c.rotation / (float) (Math.PI * 2);
        double pc = Math.cos(c.rotation);
        double ps = Math.sin(c.rotation);
        int pcol = alpha(gradient(phase), alpha);
        for (int i = 1; i <= SEG; i++) {
            double ang = c.rotation + i * Math.PI * 2 / SEG;
            double cs = Math.cos(ang);
            double sn = Math.sin(ang);
            float t = i / (float) SEG;
            int col = alpha(gradient(t + phase), alpha);
            double y0 = c.segY[i - 1] + lift;
            double y1 = c.segY[i] + lift;
            float r0 = Math.max(0f, r - w);
            float r1 = r + w;
            WorldFx.quadUv(additive, shape,
                    c.x + pc * r0, y0, c.z + ps * r0, pcol, (i - 1f) / SEG, 0f,
                    c.x + cs * r0, y1, c.z + sn * r0, col, t, 0f,
                    c.x + cs * r1, y1, c.z + sn * r1, col, t, 1f,
                    c.x + pc * r1, y0, c.z + ps * r1, pcol, (i - 1f) / SEG, 1f);
            pc = cs;
            ps = sn;
            pcol = col;
        }
    }

    private static float fadeOut(float p) {
        return 1f - Easing.clamp01((p - 0.35f) / 0.65f);
    }

    // ------------------------------------------------------------------ styles

    /**
     * Wave: a ripple running out over the ground like a drop on still water. The picture behind it is pushed out on
     * the crest and pulled back in the trough (the screen copy, chromatic split), a second weaker ripple follows,
     * and only a hair-thin crest line glows so the distortion stays the star.
     */
    private void wave(Circle c, float p, float max, float a, float dt) {
        if (p >= 1f) {
            return;
        }
        float e = Easing.outQuart(p);
        float r = Math.max(0.05f, max * e);
        settle(c, r, dt);
        float fade = a * (1f - Easing.clamp01((p - 0.25f) / 0.75f));
        float strength = distortion.getFloat() / 100f * 1.6f;
        float th = 0.07f * ringWidth.getFloat() / 100f * (0.7f + e * 0.8f);
        ripple(c, r, th, strength * fade, fade);
        float p2 = (p - 0.16f) / 0.84f;
        if (p2 > 0f) {
            float r2 = Math.max(0.05f, max * 0.78f * Easing.outQuart(p2));
            ripple(c, r2, th * 0.75f, strength * fade * 0.55f, fade * 0.5f);
        }
        // the crest: a fine glowing line riding the front of the ripple, lying on the settled terrain
        ring(c, r + th * 0.4f, 0.012f + th * 0.12f, fade * 0.75f, true, WorldFx.STRIP, 0.012f);
    }

    private void ripple(Circle c, float r, float th, float strength, float fade) {
        if (strength < 0.02f && fade < 0.02f) {
            return;
        }
        float half = r + th * 3.2f + 0.05f;
        WorldFx.refract(true);
        WorldFx.param(r / half, th / half, strength);
        WorldFx.ground(false, WorldFx.LENS_RING, c.x, c.y + 0.014, c.z, half * 2f, 0f, alpha(colorB(), fade));
        WorldFx.refract(false);
        WorldFx.resetParam();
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
        float e = Easing.outCubic(Math.min(1f, p * 1.5f));
        float r = Math.max(0.05f, max * 0.75f * e);
        settle(c, r, dt);
        float fade = a * fadeOut(p);
        float time = WorldFx.time();
        int flames = 28;
        double camX = WorldFx.cameraX();
        double camZ = WorldFx.cameraZ();
        for (int i = 0; i < flames; i++) {
            float k = i / (float) flames;
            int seg = Math.round(k * SEG);
            double ang = c.rotation + k * Math.PI * 2;
            double x = c.x + Math.cos(ang) * r;
            double z = c.z + Math.sin(ang) * r;
            double y = c.segY[seg];
            // each flame flickers with its own phase and a random height, tapering upward
            float flick = 0.6f + 0.4f * (float) Math.sin(time * 7f + i * 2.3f + c.seed);
            float h = flameHeight.getFloat() * flick * (0.3f + 0.7f * e) * (0.7f + 0.6f * (1f - k));
            float w = h * 0.5f * (0.8f + 0.4f * flick);
            double fx = camX - x;
            double fz = camZ - z;
            double len = Math.sqrt(fx * fx + fz * fz);
            if (len < 1e-4) {
                continue;
            }
            double sx = -fz / len * w * 0.5;
            double sz = fx / len * w * 0.5;
            // a hot core at the base, the flame colour rising into the tip
            int col = alpha(flameColour(k * (0.4f + 0.6f * flick)), fade * (0.7f + 0.3f * flick));
            WorldFx.param(flick, i * 0.37f, 1f);
            WorldFx.quadUv(true, WorldFx.FLAME, x - sx, y, z - sz, col, 0f, 0f, x + sx, y, z + sz, col, 1f, 0f,
                    x + sx, y + h, z + sz, col, 1f, 1f, x - sx, y + h, z - sz, col, 0f, 1f);
        }
        WorldFx.resetParam();
        ring(c, r, 0.08f, fade * 0.6f, true, WorldFx.STRIP, 0.012f);
        WorldFx.ground(true, WorldFx.GLOW, c.x, c.y + 0.02, c.z, r * 3.0f, 0f, alpha(flameColour(0.5f), fade * 0.35f));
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
