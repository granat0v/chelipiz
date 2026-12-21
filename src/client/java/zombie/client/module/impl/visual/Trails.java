package zombie.client.module.impl.visual;

import zombie.client.render.fx.WorldFx;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.fxutil.ColorUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

/**
 * What a player leaves behind. Every path is smoothed (Catmull-Rom through the samples) so turns stay round, and
 * everything fades out softly instead of being cut off.
 */
public final class Trails extends VisualModule {
    private final MultiSetting style = add(new MultiSetting("Types", List.of("Footprints", "Beam", "Bubbles", "Wind", "Path"), "Beam")
            .describe("Any mix at once. Footprints: glowing steps of your feet. Beam: a glowing line follows you. Bubbles: bubbles "
                    + "that bend the light and pop. Wind: soft streams of light with gusts. Path: the blocks you "
                    + "walked over light up"));
    private final MultiSetting targets = add(new MultiSetting("Targets", List.of("Self", "Players"), "Self"));
    private final NumberSetting length = add(new NumberSetting("Length", 1.5, 0.3, 6.0, 0.1).suffix(" s")
            .describe("How long the trail stays"));
    private final NumberSetting width = add(new NumberSetting("Width", 0.12, 0.03, 0.6, 0.01).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Beam") || style.isEnabled("Wind")));
    private final NumberSetting beamHeight = add(new NumberSetting("Height", 0.2, 0.0, 1.8, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Beam")));
    private final NumberSetting stepSize = add(new NumberSetting("Footprint size", 1.0, 0.5, 2.0, 0.05).suffix("x")
            .visibleWhen(() -> style.isEnabled("Footprints")));
    private final NumberSetting bubbles = add(new NumberSetting("Bubble amount", 50, 10, 100, 1).suffix("%")
            .visibleWhen(() -> style.isEnabled("Bubbles")));
    private final NumberSetting streams = add(new NumberSetting("Streams", 3, 1, 5, 1)
            .describe("Density of volumetric wind gust lines around the mist trail")
            .visibleWhen(() -> style.isEnabled("Wind")));
    private final NumberSetting pathGlow = add(new NumberSetting("Border glow", 0.25, 0.05, 0.8, 0.05).suffix(" bl")
            .visibleWhen(() -> style.isEnabled("Path")));
    private final BoolSetting pathFlight = add(new BoolSetting("In flight", true)
            .describe("Draw the path even while jumping or flying; off, it only shows while walking on the ground")
            .visibleWhen(() -> style.isEnabled("Path")));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 80, 10, 100, 1).suffix("%"));

    private static final class Sample {
        double x;
        double y;
        double z;
        long time;
    }

    private static final class Trail {
        final ArrayDeque<Sample> samples = new ArrayDeque<>();
        double stepX;
        double stepZ;
        boolean stepInit;
        boolean left;
        double bubbleDist;
        double gustDist;
        double lastX;
        double lastZ;
        double velX;
        double velY;
        double velZ;
        long lastMove;
    }

    /** Volumetric 3D wind gust line drifting individually inside and around the player's mist trail. */
    private static final class Gust {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        double dirX;
        double dirY;
        double dirZ;
        double curveX;
        double curveY;
        double curveZ;
        float curveAmp;
        float length;
        float thickness;
        float tintMix; // 0 = pure white, ~0.78 = light accent tint
        long born;
        float life;
    }

    private static final class Step {
        double x;
        double y;
        double z;
        float yaw;
        boolean left;
        long born;
        float size;
    }

    private static final class Bubble {
        double x;
        double y;
        double z;
        float size;
        float seed;
        long born;
        float life;
    }

    private final Map<Entity, Trail> trails = new WeakHashMap<>();
    private final List<Step> steps = new ArrayList<>();
    private final List<Bubble> bubbleList = new ArrayList<>();
    private final List<Gust> gustList = new ArrayList<>();
    /** Path: block (packed) -> last time it was walked on. */
    private final Map<Long, Long> lit = new HashMap<>();
    private final Map<Long, Integer> litY = new HashMap<>();
    private final Random random = new Random();
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final List<Entity> trackedList = new ArrayList<>();
    private net.minecraft.client.world.ClientWorld lastWorld;
    private Sample[] sampleBuf = new Sample[64];
    private double[] points = new double[256 * 3];
    private float[] pointAges = new float[256];
    private final double[] gustPts = new double[8 * 3];
    private final float[] gustW = new float[8];

    public Trails() {
        super("Trails", "A trail behind you: footprints, a beam, bubbles, wind or glowing blocks");
    }

    @Override
    public String getSuffix() {
        return style.get().size() == 1 ? style.get().iterator().next() : style.get().size() + "";
    }

    @Override
    protected void onDisable() {
        trails.clear();
        steps.clear();
        bubbleList.clear();
        gustList.clear();
        lit.clear();
        litY.clear();
    }

    @Override
    public boolean fxActive() {
        return super.fxActive() && mc.player != null;
    }

    private List<Entity> tracked() {
        trackedList.clear();
        if (mc.world == null || mc.player == null) {
            return trackedList;
        }
        if (mc.world != lastWorld) {
            trails.clear();
            steps.clear();
            bubbleList.clear();
            gustList.clear();
            lit.clear();
            litY.clear();
            lastWorld = mc.world;
        }
        if (targets.isEnabled("Self")) {
            trackedList.add(mc.player);
        }
        if (targets.isEnabled("Players")) {
            for (PlayerEntity p : mc.world.getPlayers()) {
                if (p != mc.player && p.squaredDistanceTo(mc.player) < 64 * 64) {
                    trackedList.add(p);
                }
            }
        }
        return trackedList;
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.currentTimeMillis();
        WorldFx.glow(0.6f);
        long life = (long) (length.getFloat() * 1000f);
        float a = opacity.getFloat() / 100f;
        for (Entity e : tracked()) {
            Trail t = trails.computeIfAbsent(e, k -> new Trail());
            double x = ix(e, tickDelta);
            double y = iy(e, tickDelta);
            double z = iz(e, tickDelta);
            record(t, x, y, z, now);
            while (!t.samples.isEmpty() && now - t.samples.peekFirst().time > life) {
                t.samples.pollFirst();
            }
            if (style.isEnabled("Footprints")) {
                footstep(t, e, x, y, z, now);
            }
            if (style.isEnabled("Bubbles")) {
                spawnBubbles(t, e, x, y, z, now);
            }
            if (style.isEnabled("Path")) {
                walkPath(e, now);
            }
            if (style.isEnabled("Beam") && visibleTrail(e)) {
                beam(t, now, life, a);
            }
            if (style.isEnabled("Wind") && visibleTrail(e)) {
                wind(t, now, life, a, e);
            }
        }
        if (style.isEnabled("Footprints")) {
            drawSteps(now, life, a);
        }
        if (style.isEnabled("Bubbles")) {
            drawBubbles(now, a);
        }
        if (style.isEnabled("Path")) {
            drawPath(now, life, a);
        }
        if (style.isEnabled("Wind")) {
            drawGusts(now, a);
        }
    }

    /** Our own trail is still drawn in first person (it is behind us), it only starts a little back. */
    private static boolean visibleTrail(Entity e) {
        return true;
    }

    private void record(Trail t, double x, double y, double z, long now) {
        Sample last = t.samples.peekLast();
        if (last != null) {
            double dx = x - last.x;
            double dy = y - last.y;
            double dz = z - last.z;
            double dSq = dx * dx + dy * dy + dz * dz;
            if (dSq < 0.08 * 0.08) {
                return;
            }
            if (dSq > 16) {
                // teleported: start over instead of a long line across the world
                t.samples.clear();
                t.velX = t.velY = t.velZ = 0;
                t.lastMove = now;
            } else {
                long dtMs = Math.max(1L, now - t.lastMove);
                double inv = 1000.0 / dtMs;
                t.velX = t.velX * 0.55 + dx * inv * 0.45;
                t.velY = t.velY * 0.55 + dy * inv * 0.45;
                t.velZ = t.velZ * 0.55 + dz * inv * 0.45;
                t.lastMove = now;
            }
        } else {
            t.lastMove = now;
        }
        Sample s = new Sample();
        s.x = x;
        s.y = y;
        s.z = z;
        s.time = now;
        t.samples.addLast(s);
        if (t.samples.size() > 260) {
            t.samples.pollFirst();
        }
    }

    /**
     * Centripetal Catmull-Rom subdivision (alpha = 0.5) into {@link #points} + {@link #pointAges}.
     * Centripetal parameterization eliminates cusps, overshoots and self-intersecting loops on tight turns.
     */
    private int smooth(Trail t, double yOffset, int sub, long now, long life) {
        int n = t.samples.size();
        if (n < 2) {
            return 0;
        }
        if (sampleBuf.length < n) {
            sampleBuf = new Sample[n * 2];
        }
        int idx = 0;
        for (Sample sample : t.samples) {
            sampleBuf[idx++] = sample;
        }
        Sample[] s = sampleBuf;
        int total = (n - 1) * sub + 1;
        if (points.length < total * 3) {
            points = new double[total * 3 * 2];
        }
        if (pointAges.length < total) {
            pointAges = new float[total * 2];
        }
        double invLife = 1.0 / Math.max(1L, life);
        int k = 0;
        for (int i = 0; i < n - 1; i++) {
            Sample p1 = s[i];
            Sample p2 = s[i + 1];
            Sample p0 = i > 0 ? s[i - 1] : null;
            Sample p3 = i + 2 < n ? s[i + 2] : null;
            double p0x = p0 != null ? p0.x : p1.x + (p1.x - p2.x);
            double p0y = p0 != null ? p0.y : p1.y + (p1.y - p2.y);
            double p0z = p0 != null ? p0.z : p1.z + (p1.z - p2.z);
            double p3x = p3 != null ? p3.x : p2.x + (p2.x - p1.x);
            double p3y = p3 != null ? p3.y : p2.y + (p2.y - p1.y);
            double p3z = p3 != null ? p3.z : p2.z + (p2.z - p1.z);

            double t0 = 0.0;
            double t1 = tj(t0, p0x, p0y, p0z, p1.x, p1.y, p1.z);
            double t2 = tj(t1, p1.x, p1.y, p1.z, p2.x, p2.y, p2.z);
            double t3 = tj(t2, p2.x, p2.y, p2.z, p3x, p3y, p3z);
            double span = Math.max(1.0e-5, t2 - t1);

            for (int j = 0; j < sub; j++) {
                double u = j / (double) sub;
                double tt = t1 + span * u;
                points[k * 3] = ccr(t0, t1, t2, t3, tt, p0x, p1.x, p2.x, p3x);
                points[k * 3 + 1] = ccr(t0, t1, t2, t3, tt, p0y, p1.y, p2.y, p3y) + yOffset;
                points[k * 3 + 2] = ccr(t0, t1, t2, t3, tt, p0z, p1.z, p2.z, p3z);
                double st = p1.time + (p2.time - p1.time) * u;
                pointAges[k] = (float) Math.max(0.0, Math.min(1.0, 1.0 - (now - st) * invLife));
                k++;
            }
        }
        Sample lastS = s[n - 1];
        points[k * 3] = lastS.x;
        points[k * 3 + 1] = lastS.y + yOffset;
        points[k * 3 + 2] = lastS.z;
        pointAges[k] = (float) Math.max(0.0, Math.min(1.0, 1.0 - (now - lastS.time) * invLife));
        return k + 1;
    }

    private static double tj(double ti, double ax, double ay, double az, double bx, double by, double bz) {
        double dx = bx - ax;
        double dy = by - ay;
        double dz = bz - az;
        return ti + Math.max(1.0e-4, Math.pow(dx * dx + dy * dy + dz * dz, 0.25));
    }

    private static double ccr(double t0, double t1, double t2, double t3, double t,
                              double p0, double p1, double p2, double p3) {
        double a1 = ((t1 - t) * p0 + (t - t0) * p1) / Math.max(1.0e-5, t1 - t0);
        double a2 = ((t2 - t) * p1 + (t - t1) * p2) / Math.max(1.0e-5, t2 - t1);
        double a3 = ((t3 - t) * p2 + (t - t2) * p3) / Math.max(1.0e-5, t3 - t2);
        double b1 = ((t2 - t) * a1 + (t - t0) * a2) / Math.max(1.0e-5, t2 - t0);
        double b2 = ((t3 - t) * a2 + (t - t1) * a3) / Math.max(1.0e-5, t3 - t1);
        return ((t2 - t) * b1 + (t - t1) * b2) / Math.max(1.0e-5, t2 - t1);
    }

    private float sampleAge(float k, int count) {
        int idx = Math.max(0, Math.min(count - 1, Math.round(k * (count - 1))));
        return pointAges[idx];
    }

    // ------------------------------------------------------------------ beam

    private void beam(Trail t, long now, long life, float a) {
        int n = smooth(t, beamHeight.getFloat(), 4, now, life);
        if (n < 2) {
            return;
        }
        float w = width.getFloat();
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(0.85f);
        // Single unified camera-facing neon ribbon (zero seam overlap, zero corner twist, smooth age-based fade)
        WorldFx.ribbonSmooth(true, WorldFx.NEON_LINE, points, n, w * 1.9f,
                k -> {
                    float age = sampleAge(k, n);
                    float headSoft = Math.min(1f, (1f - k) * 14f + 0.15f);
                    float tailFade = age * age * (3f - 2f * age);
                    return alpha(gradient(age * 0.85f), a * tailFade * headSoft);
                },
                k -> {
                    float age = sampleAge(k, n);
                    return Float.floatToRawIntBits(0.45f + 0.55f * (float) Math.sqrt(Math.max(0f, age)));
                });
        WorldFx.glow(prevGlow);
    }

    // ------------------------------------------------------------------ wind (mist + 3D gust lines)

    private void wind(Trail t, long now, long life, float a, Entity e) {
        float h = e.getHeight();
        int n = smooth(t, h * 0.48, 4, now, life);
        if (n >= 2) {
            float w = Math.max(0.28f, width.getFloat() * 4.4f);
            float prevGlow = WorldFx.glowStrength();
            WorldFx.glow(0.32f);
            WorldFx.param(1f, (System.identityHashCode(e) & 255) / 255f, 1f);
            // Single seamless vapour/mist band behind the player that widens and dissipates naturally at the tail.
            WorldFx.ribbonSmooth(true, WorldFx.WIND_MIST, points, n, w,
                    k -> {
                        float age = sampleAge(k, n);
                        // Smooth start behind player + long organic dissolve into thin air (never ends like a cut tail)
                        float near = smoothstep(0.0f, 0.08f, 1f - k);
                        float fade = age * age * (3f - 2f * age) * near;
                        int col = ColorUtil.lerp(0xFFF6F9FF, gradient(age * 0.45f), 0.35f + 0.35f * (1f - age));
                        return alpha(col, a * 0.52f * fade);
                    },
                    k -> {
                        float age = sampleAge(k, n);
                        // Slightly narrow right behind shoulders, expanding gently as vapour disperses backward
                        return Float.floatToRawIntBits(0.68f + (1f - age) * 1.15f);
                    });
            WorldFx.resetParam();
            WorldFx.glow(prevGlow);
        }
        spawnGusts(t, e, now);
    }

    private static float smoothstep(float e0, float e1, float x) {
        float t = Math.max(0f, Math.min(1f, (x - e0) / Math.max(1e-5f, e1 - e0)));
        return t * t * (3f - 2f * t);
    }

    private void spawnGusts(Trail t, Entity e, long now) {
        double speed = Math.sqrt(t.velX * t.velX + t.velZ * t.velZ);
        if (speed < 0.35 || t.samples.isEmpty()) {
            return;
        }
        int density = streams.getInt();
        double dtDist = speed * Math.min(0.05, Math.max(0.001, WorldFx.frameSeconds()));
        t.gustDist += dtDist;
        double every = 0.42 - density * 0.055; // sparse and realistic, light on FPS
        int maxActive = 18 + density * 6;
        while (t.gustDist >= every && gustList.size() < maxActive) {
            t.gustDist -= every;
            spawnGust(t, e, speed, now);
        }
    }

    private void spawnGust(Trail t, Entity e, double speed, long now) {
        // Pick a random point near the player or inside the recent mist wake
        double h = e.getHeight();
        double dirX = t.velX / speed;
        double dirZ = t.velZ / speed;
        double sideX = -dirZ;
        double sideZ = dirX;
        double back = random.nextDouble() * 1.8;
        double lateral = (random.nextDouble() - 0.5) * (0.95 + back * 0.55);
        double vert = (0.14 + random.nextDouble() * 0.92) * h + (random.nextDouble() - 0.5) * 0.35;

        Gust g = new Gust();
        g.x = e.getX() - dirX * back + sideX * lateral;
        g.y = e.getY() + vert;
        g.z = e.getZ() - dirZ * back + sideZ * lateral;
        // Align roughly along the player's airflow with slight organic tilt
        double pitch = (random.nextDouble() - 0.5) * 0.24;
        double yawJit = (random.nextDouble() - 0.5) * 0.32;
        double cs = Math.cos(yawJit);
        double sn = Math.sin(yawJit);
        g.dirX = dirX * cs - dirZ * sn;
        g.dirY = pitch;
        g.dirZ = dirX * sn + dirZ * cs;
        double dl = Math.sqrt(g.dirX * g.dirX + g.dirY * g.dirY + g.dirZ * g.dirZ);
        g.dirX /= dl;
        g.dirY /= dl;
        g.dirZ /= dl;
        // Gentle backward/sideways drift like real displaced air
        double drift = 0.25 + random.nextDouble() * 0.75;
        g.vx = -g.dirX * drift + (random.nextDouble() - 0.5) * 0.18;
        g.vy = (random.nextDouble() - 0.5) * 0.16;
        g.vz = -g.dirZ * drift + (random.nextDouble() - 0.5) * 0.18;

        // Subtle curved arc axis perpendicular to the flow direction
        g.curveX = -g.dirZ + (random.nextDouble() - 0.5) * 0.35;
        g.curveY = (random.nextDouble() - 0.5) * 0.9;
        g.curveZ = g.dirX + (random.nextDouble() - 0.5) * 0.35;
        double cl = Math.sqrt(g.curveX * g.curveX + g.curveY * g.curveY + g.curveZ * g.curveZ);
        if (cl > 1e-4) {
            g.curveX /= cl;
            g.curveY /= cl;
            g.curveZ /= cl;
        }
        g.curveAmp = (0.04f + random.nextFloat() * 0.14f) * (random.nextBoolean() ? 1f : -1f);
        g.length = 0.45f + random.nextFloat() * 1.25f;
        g.thickness = 0.007f + random.nextFloat() * 0.015f;
        // Mostly pure white / bright airy silver-white, occasionally tinted lightly toward the client accent
        g.tintMix = (float) Math.pow(random.nextFloat(), 1.65) * 0.78f;
        g.born = now;
        g.life = 0.45f + random.nextFloat() * 0.75f;
        gustList.add(g);
    }

    private void drawGusts(long now, float a) {
        if (gustList.isEmpty()) {
            return;
        }
        // Strictly NO bloom / NO neon glow on the gust lines: crisp volumetric translucent airflow streaks.
        float prevGlow = WorldFx.glowStrength();
        WorldFx.glow(0f);
        Iterator<Gust> it = gustList.iterator();
        final int segs = gustW.length;
        while (it.hasNext()) {
            Gust g = it.next();
            float ageS = (now - g.born) / 1000f;
            float p = ageS / g.life;
            if (p >= 1f) {
                it.remove();
                continue;
            }
            float fadeIn = smoothstep(0f, 0.18f, p);
            float fadeOut = 1f - smoothstep(0.42f, 1f, p);
            float fade = a * 0.62f * fadeIn * fadeOut;
            if (fade < 0.01f) {
                continue;
            }
            double cx = g.x + g.vx * ageS;
            double cy = g.y + g.vy * ageS;
            double cz = g.z + g.vz * ageS;
            float len = g.length * (0.72f + 0.38f * p);
            int baseCol = ColorUtil.lerp(0xFFFFFFFF, gradient(g.tintMix), g.tintMix);
            for (int i = 0; i < segs; i++) {
                float u = i / (float) (segs - 1);
                float along = (u - 0.5f) * len;
                float bend = (float) Math.sin(u * Math.PI) * g.curveAmp;
                gustPts[i * 3] = cx + g.dirX * along + g.curveX * bend;
                gustPts[i * 3 + 1] = cy + g.dirY * along + g.curveY * bend;
                gustPts[i * 3 + 2] = cz + g.dirZ * along + g.curveZ * bend;
                // Taper smoothly to fine points at both ends
                float taper = (float) Math.pow(Math.sin(u * Math.PI), 0.85);
                gustW[i] = g.thickness * (0.12f + 0.88f * taper);
            }
            WorldFx.ribbonCross(false, WorldFx.SOLID, gustPts, segs, gustW, k -> {
                float endA = (float) Math.sin(k * Math.PI);
                return alpha(ColorUtil.lerp(baseCol, 0xFFFFFFFF, (1f - endA) * 0.3f), fade * endA);
            });
        }
        WorldFx.glow(prevGlow);
    }

    // ------------------------------------------------------------------ footprints

    private void footstep(Trail t, Entity e, double x, double y, double z, long now) {
        if (!t.stepInit) {
            t.stepX = x;
            t.stepZ = z;
            t.stepInit = true;
            return;
        }
        if (!e.isOnGround()) {
            t.stepX = x;
            t.stepZ = z;
            return;
        }
        double dx = x - t.stepX;
        double dz = z - t.stepZ;
        double d = Math.sqrt(dx * dx + dz * dz);
        double stride = e.isSprinting() ? 0.78 : e.isSneaking() ? 0.42 : 0.6;
        if (d < stride) {
            return;
        }
        t.stepX = x;
        t.stepZ = z;
        t.left = !t.left;
        double sideX = -dz / d * 0.14;
        double sideZ = dx / d * 0.14;
        Step s = new Step();
        s.x = x + (t.left ? sideX : -sideX);
        s.z = z + (t.left ? sideZ : -sideZ);
        s.y = e.getY() + 0.012;
        s.yaw = (float) Math.atan2(dz, dx) - (float) (Math.PI / 2);
        s.left = t.left;
        s.born = now;
        s.size = stepSize.getFloat();
        steps.add(s);
        if (steps.size() > 300) {
            steps.remove(0);
        }
    }

    private void drawSteps(long now, long life, float a) {
        steps.removeIf(s -> now - s.born > life * 2);
        for (Step s : steps) {
            float age = (now - s.born) / (float) (life * 2);
            float in = Math.min(1f, (now - s.born) / 150f);
            float fade = a * in * (1f - age) * (1f - age);
            WorldFx.param(s.left ? 1f : 0f, 0f, 0f);
            float c = (float) Math.cos(s.yaw);
            float sn = (float) Math.sin(s.yaw);
            float hw = 0.09f * s.size;
            float hl = 0.18f * s.size;
            double ax = c * hw;
            double az = sn * hw;
            double bx = -sn * hl;
            double bz = c * hl;
            int col = alpha(gradient(age * 0.5f), fade);
            // a rectangular footprint: a short heel block and a longer toe block, like the Minecraft player's
            WorldFx.quad(true, WorldFx.FOOTPRINT,
                    s.x - ax - bx * 0.6f, s.y, s.z - az - bz * 0.6f, col,
                    s.x + ax - bx * 0.6f, s.y, s.z + az - bz * 0.6f, col,
                    s.x + ax + bx, s.y, s.z + az + bz, col,
                    s.x - ax + bx, s.y, s.z - az + bz, col);
        }
        WorldFx.resetParam();
    }

    // ------------------------------------------------------------------ bubbles

    private void spawnBubbles(Trail t, Entity e, double x, double y, double z, long now) {
        double dx = x - t.lastX;
        double dz = z - t.lastZ;
        t.lastX = x;
        t.lastZ = z;
        double d = Math.sqrt(dx * dx + dz * dz);
        if (d > 4) {
            return;
        }
        t.bubbleDist += d;
        double every = 0.5 - 0.42 * bubbles.getFloat() / 100f;
        while (t.bubbleDist > every) {
            t.bubbleDist -= every;
            Bubble b = new Bubble();
            b.x = x + (random.nextDouble() - 0.5) * 0.7;
            b.y = y + 0.2 + random.nextDouble() * e.getHeight() * 0.8;
            b.z = z + (random.nextDouble() - 0.5) * 0.7;
            b.size = 0.08f + random.nextFloat() * 0.18f;
            b.seed = random.nextFloat();
            b.born = now;
            b.life = (0.6f + random.nextFloat() * 0.6f) * length.getFloat();
            bubbleList.add(b);
        }
        if (bubbleList.size() > 240) {
            bubbleList.subList(0, bubbleList.size() - 240).clear();
        }
    }

    private void drawBubbles(long now, float a) {
        float time = WorldFx.time();
        Iterator<Bubble> it = bubbleList.iterator();
        WorldFx.refract(true);
        float[] sun = mc.world != null ? WorldFx.sunDir(mc.world.getTimeOfDay()) : new float[]{0.3f, 0.85f, 0.42f};
        while (it.hasNext()) {
            Bubble b = it.next();
            float age = (now - b.born) / 1000f;
            float k = age / b.life;
            if (k >= 1f) {
                it.remove();
                continue;
            }
            // rise slowly and wobble; pop at the end
            double y = b.y + age * 0.35;
            double x = b.x + Math.sin(time * 2.2 + b.seed * 20) * 0.05;
            double z = b.z + Math.cos(time * 1.9 + b.seed * 13) * 0.05;
            float pop = k > 0.88f ? (k - 0.88f) / 0.12f : 0f;
            float grow = Math.min(1f, age / 0.25f);
            WorldFx.param(pop, b.seed, 1f);
            float sz = b.size * (0.6f + 0.4f * grow) * (1f + pop * 0.3f);
            // a real 3D sphere that refracts the scene behind it, lit by the sun - not a flat billboard
            WorldFx.sphere3D(false, WorldFx.BUBBLE_3D, x, y, z, sz, 7, 4, sun,
                    alpha(ColorUtil.lerp(gradient(b.seed), 0xFFFFFFFF, 0.4f), a * grow));
        }
        WorldFx.refract(false);
        WorldFx.resetParam();
    }

    // ------------------------------------------------------------------ path

    private static long key(int x, int z) {
        return ((long) x << 32) ^ (z & 0xFFFFFFFFL);
    }

    private void walkPath(Entity e, long now) {
        // when "In flight" is off, the path only appears while actually walking on the ground
        if (!e.isOnGround() && !pathFlight.isEnabled()) {
            return;
        }
        // every block under the feet: on a seam that is two, at a corner four
        double hw = e.getWidth() * 0.5 - 0.02;
        int y = (int) Math.floor(e.getY() - 0.2);
        int x0 = (int) Math.floor(e.getX() - hw);
        int x1 = (int) Math.floor(e.getX() + hw);
        int z0 = (int) Math.floor(e.getZ() - hw);
        int z1 = (int) Math.floor(e.getZ() + hw);
        BlockPos.Mutable m = cursor;
        for (int bx = x0; bx <= x1; bx++) {
            for (int bz = z0; bz <= z1; bz++) {
                m.set(bx, y, bz);
                if (mc.world != null && mc.world.getBlockState(m).getCollisionShape(mc.world, m).isEmpty()) {
                    continue;
                }
                long k = key(bx, bz);
                lit.put(k, now);
                litY.put(k, y);
            }
        }
    }

    private float litAlpha(int x, int z, int y, long now, long life) {
        Long t = lit.get(key(x, z));
        if (t == null) {
            return 0f;
        }
        Integer ly = litY.get(key(x, z));
        if (ly == null || ly != y) {
            return 0f;
        }
        float age = (now - t) / (float) life;
        if (age >= 1f) {
            return 0f;
        }
        float in = (float) Math.min(1f, (now - t) / 240f);
        float k = 1f - age;
        // smooth fade in and a soft ease-out, so the path appears and disappears without a hard pop
        return k * k * (3f - 2f * k) * (in * in * (3f - 2f * in));
    }

    private void drawPath(long now, long life, float a) {
        long limit = life * 2;
        for (Iterator<Map.Entry<Long, Long>> it = lit.entrySet().iterator(); it.hasNext(); ) {
            Map.Entry<Long, Long> en = it.next();
            if (now - en.getValue() > limit) {
                litY.remove(en.getKey());
                it.remove();
            }
        }
        long pathLife = limit;
        float glowH = pathGlow.getFloat();
        for (Map.Entry<Long, Long> en : lit.entrySet()) {
            long k = en.getKey();
            int bx = (int) (k >> 32);
            int bz = (int) k;
            int by = litY.get(k);
            float self = litAlpha(bx, bz, by, now, pathLife);
            if (self <= 0f) {
                continue;
            }
            double y = by + 1.004;
            // corners take the average of the four blocks around them, so neighbours blend without steps
            float c00 = corner(bx, bz, by, now, pathLife);
            float c10 = corner(bx + 1, bz, by, now, pathLife);
            float c11 = corner(bx + 1, bz + 1, by, now, pathLife);
            float c01 = corner(bx, bz + 1, by, now, pathLife);
            int col = gradient(((bx + bz) & 15) / 16f);
            WorldFx.quad(true, WorldFx.SOLID,
                    bx, y, bz, alpha(col, a * 0.32f * c00),
                    bx + 1, y, bz, alpha(col, a * 0.32f * c10),
                    bx + 1, y, bz + 1, alpha(col, a * 0.32f * c11),
                    bx, y, bz + 1, alpha(col, a * 0.32f * c01));
            // walls of light rise only along the outer border (fading where a neighbour is less lit)
            border(bx, bz, by, -1, 0, self, col, a, glowH, now, pathLife, bx, bz, bx, bz + 1);
            border(bx, bz, by, 1, 0, self, col, a, glowH, now, pathLife, bx + 1, bz, bx + 1, bz + 1);
            border(bx, bz, by, 0, -1, self, col, a, glowH, now, pathLife, bx, bz, bx + 1, bz);
            border(bx, bz, by, 0, 1, self, col, a, glowH, now, pathLife, bx, bz + 1, bx + 1, bz + 1);
        }
    }

    private float corner(int cx, int cz, int y, long now, long life) {
        float a00 = litAlpha(cx - 1, cz - 1, y, now, life);
        float a10 = litAlpha(cx, cz - 1, y, now, life);
        float a01 = litAlpha(cx - 1, cz, y, now, life);
        float a11 = litAlpha(cx, cz, y, now, life);
        float s = a00 + a10 + a01 + a11;
        int n = (a00 > 0f ? 1 : 0) + (a10 > 0f ? 1 : 0) + (a01 > 0f ? 1 : 0) + (a11 > 0f ? 1 : 0);
        return n == 0 ? 0f : s / 4f + (s / n - s / 4f) * 0.5f;
    }

    private void border(int bx, int bz, int by, int dx, int dz, float self, int col, float a, float h, long now,
                        long life, double x0, double z0, double x1, double z1) {
        float other = litAlpha(bx + dx, bz + dz, by, now, life);
        float k = Math.max(0f, self - other);
        if (k <= 0.01f) {
            return;
        }
        double y = by + 1.004;
        int bottom = alpha(col, a * 0.75f * k);
        int top = alpha(col, 0f);
        WorldFx.quadUv(true, WorldFx.SOLID, x0, y, z0, bottom, 0f, 0f, x1, y, z1, bottom, 1f, 0f,
                x1, y + h * k, z1, top, 1f, 1f, x0, y + h * k, z0, top, 0f, 1f);
        // a bright line along the foot of the wall
        int line = alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.3f), a * 0.8f * k);
        WorldFx.quadUv(true, WorldFx.STRIP, x0, y, z0, line, 0f, 0f, x1, y, z1, line, 1f, 0f,
                x1, y + 0.04, z1, line, 1f, 1f, x0, y + 0.04, z0, line, 0f, 1f);
    }
}
