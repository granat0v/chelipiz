package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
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
        double lastX;
        double lastZ;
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
    /** Path: block (packed) -> last time it was walked on. */
    private final Map<Long, Long> lit = new HashMap<>();
    private final Map<Long, Integer> litY = new HashMap<>();
    private final Random random = new Random();
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final List<Entity> trackedList = new ArrayList<>();
    private net.minecraft.client.world.ClientWorld lastWorld;
    private Sample[] sampleBuf = new Sample[64];
    private double[] points = new double[256 * 3];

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
            if (dx * dx + dy * dy + dz * dz < 0.06 * 0.06) {
                return;
            }
            if (dx * dx + dy * dy + dz * dz > 16) {
                // teleported: start over instead of a long line across the world
                t.samples.clear();
            }
        }
        Sample s = new Sample();
        s.x = x;
        s.y = y;
        s.z = z;
        s.time = now;
        t.samples.addLast(s);
        if (t.samples.size() > 400) {
            t.samples.pollFirst();
        }
    }

    /** Catmull-Rom subdivision of the samples into {@link #points}; returns the number of points. */
    private int smooth(Trail t, double yOffset, int sub) {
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
        int k = 0;
        for (int i = 0; i < n - 1; i++) {
            Sample p0 = s[Math.max(0, i - 1)];
            Sample p1 = s[i];
            Sample p2 = s[i + 1];
            Sample p3 = s[Math.min(n - 1, i + 2)];
            for (int j = 0; j < sub; j++) {
                double u = j / (double) sub;
                points[k * 3] = cr(p0.x, p1.x, p2.x, p3.x, u);
                points[k * 3 + 1] = cr(p0.y, p1.y, p2.y, p3.y, u) + yOffset;
                points[k * 3 + 2] = cr(p0.z, p1.z, p2.z, p3.z, u);
                k++;
            }
        }
        Sample lastS = s[n - 1];
        points[k * 3] = lastS.x;
        points[k * 3 + 1] = lastS.y + yOffset;
        points[k * 3 + 2] = lastS.z;
        return k + 1;
    }

    private static double cr(double p0, double p1, double p2, double p3, double t) {
        double t2 = t * t;
        double t3 = t2 * t;
        return 0.5 * ((2 * p1) + (-p0 + p2) * t + (2 * p0 - 5 * p1 + 4 * p2 - p3) * t2 + (-p0 + 3 * p1 - 3 * p2 + p3) * t3);
    }

    // ------------------------------------------------------------------ beam

    private void beam(Trail t, long now, long life, float a) {
        int n = smooth(t, beamHeight.getFloat(), 4);
        if (n < 2) {
            return;
        }
        float w = width.getFloat();
        WorldFx.ribbon(true, WorldFx.BEAM, points, n, w * 0.45f,
                k -> alpha(gradient(k * 0.8f), a * k * k));
        WorldFx.ribbon(true, WorldFx.STRIP, points, n, w * 2.2f,
                k -> alpha(gradient(k * 0.8f + 0.1f), a * 0.35f * k));
    }

    // ------------------------------------------------------------------ wind

    private void wind(Trail t, long now, long life, float a, Entity e) {
        int count = streams.getInt();
        float w = width.getFloat();
        float time = WorldFx.time();
        float h = e.getHeight();
        // each stream is a soft 3D ribbon that flows along the path, swaying sideways and undulating up and down
        for (int sIdx = 0; sIdx < count; sIdx++) {
            float lane = count == 1 ? 0.5f : sIdx / (float) (count - 1);
            int n = smooth(t, h * (0.25f + 0.5f * lane), 5);
            if (n < 2) {
                continue;
            }
            double[] p = points;
            // offset each stream to its own lane around the path, then sway and undulate
            for (int i = 0; i < n; i++) {
                float k = i / (float) (n - 1);
                float sway = (float) Math.sin(k * 9f - time * 3f + sIdx * 2.1f) * 0.2f * (1f - k);
                int a0 = Math.max(0, i - 1);
                int b0 = Math.min(n - 1, i + 1);
                double dx = p[b0 * 3] - p[a0 * 3];
                double dz = p[b0 * 3 + 2] - p[a0 * 3 + 2];
                double len = Math.sqrt(dx * dx + dz * dz);
                if (len > 1e-6) {
                    // push out to the lane, then sway perpendicular to the path
                    double laneOff = (sIdx - (count - 1) * 0.5) * 0.18f;
                    p[i * 3] += -dz / len * (laneOff + sway);
                    p[i * 3 + 2] += dx / len * (laneOff + sway);
                }
                p[i * 3 + 1] += Math.sin(k * 7f - time * 2.4f + sIdx) * 0.08 * (1f - k);
            }
            final int fs = sIdx;
            // a wide soft glow ribbon (seamless: the ribbon builds a parallel-transported frame)
            WorldFx.ribbon(true, WorldFx.STRIP, p, n, w * 1.8f, k -> {
                float gust = 0.6f + 0.4f * (float) Math.max(0, Math.sin(k * 14f - time * 6f + fs * 1.7f));
                int col = ColorUtil.lerp(gradient(k * 0.5f), 0xFFFFFFFF, k * 0.7f);
                return alpha(col, a * 0.5f * k * gust);
            });
            // a brighter core ribbon on top
            WorldFx.ribbon(true, WorldFx.BEAM, p, n, w * 0.4f, k -> alpha(ColorUtil.lerp(gradient(k * 0.5f),
                    0xFFFFFFFF, k), a * 0.55f * k * k));
        }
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
