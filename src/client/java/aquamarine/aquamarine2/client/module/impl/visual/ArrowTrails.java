package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.FxParticles;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.Box;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Arrow Trails: light behind arrows, tridents and (optionally) pearls and other throwables, in one of four looks:
 * <ul>
 *   <li>Comet - an energy trail that narrows to the tail, a lens glow on the tip, sparks shed along the way;</li>
 *   <li>Ribbon - a clean, even band of light;</li>
 *   <li>Helix - two thin strands winding around the flight path;</li>
 *   <li>Stardust - a faint thread and a stream of twinkling motes that drift and settle.</li>
 * </ul>
 * Every glow fades to zero inside its own geometry, so nothing is cut off at an edge. Your shots use the gradient,
 * everyone else's one quiet colour. When a projectile stops its trail keeps fading out instead of vanishing.
 */
public final class ArrowTrails extends VisualModule {
    private final ModeSetting style = add(new ModeSetting("Style", "Comet", "Comet", "Ribbon", "Helix", "Stardust"));
    private final MultiSetting kinds = add(new MultiSetting("Projectiles", List.of("Arrows", "Tridents", "Pearls",
            "Others"), "Arrows", "Tridents", "Pearls"));
    private final MultiSetting whose = add(new MultiSetting("Whose", List.of("Mine", "Others"), "Mine", "Others"));
    private final ColorSetting others = add(new ColorSetting("Others colour", 0xFFB9C3CF, false)
            .visibleWhen(() -> whose.has("Others")));
    private final NumberSetting length = add(new NumberSetting("Length", 1.0, 0.3, 3.0, 0.1).suffix(" s")
            .describe("How long a point of the trail lives"));
    private final NumberSetting width = add(new NumberSetting("Width", 0.16, 0.05, 0.5, 0.01).suffix(" bl"));
    private final NumberSetting particles = add(new NumberSetting("Particles", 50, 0, 100, 5).suffix("%")
            .describe("How many sparks the trail sheds"));
    private final NumberSetting glow = add(new NumberSetting("Glow", 60, 0, 100, 5).suffix("%"));

    private static final int MAX_POINTS = 96;

    private static final class Trail {
        final double[] pts = new double[MAX_POINTS * 3];
        final long[] at = new long[MAX_POINTS];
        int start;
        int count;
        boolean mine;
        boolean alive;
        boolean flying;
        float seed = java.util.concurrent.ThreadLocalRandom.current().nextFloat();
        /** Fractional particles carried over between frames. */
        float emit;
        double hx;
        double hy;
        double hz;
        double vx;
        double vy;
        double vz;

        void add(double x, double y, double z, long now) {
            int i = (start + count) % MAX_POINTS;
            if (count == MAX_POINTS) {
                start = (start + 1) % MAX_POINTS;
            } else {
                count++;
            }
            pts[i * 3] = x;
            pts[i * 3 + 1] = y;
            pts[i * 3 + 2] = z;
            at[i] = now;
        }

        int last() {
            return (start + count - 1) % MAX_POINTS;
        }

        void dropOlder(long limit) {
            while (count > 0 && at[start] < limit) {
                start = (start + 1) % MAX_POINTS;
                count--;
            }
        }
    }

    private final Map<Integer, Trail> trails = new HashMap<>();
    private final double[] line = new double[MAX_POINTS * 3];
    private final double[] strand = new double[MAX_POINTS * 3];
    private final FxParticles sparks = new FxParticles(700).physics(2.6f, 0.9f);
    private net.minecraft.client.world.ClientWorld lastWorld;

    public ArrowTrails() {
        super("Arrow Trails", "Light trails behind arrows and tridents, yours highlighted");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    protected void onDisable() {
        trails.clear();
        sparks.clear();
    }

    private boolean wanted(ProjectileEntity p) {
        if (p instanceof TridentEntity) {
            return kinds.has("Tridents");
        }
        if (p instanceof PersistentProjectileEntity) {
            return kinds.has("Arrows");
        }
        if (p instanceof EnderPearlEntity) {
            return kinds.has("Pearls");
        }
        return kinds.has("Others");
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.player == null || mc.world == null) {
            trails.clear();
            sparks.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            trails.clear();
            sparks.clear();
            lastWorld = mc.world;
        }
        long now = System.currentTimeMillis();
        long life = (long) (length.getFloat() * 1000f);
        float dt = Math.min(0.25f, WorldFx.frameSeconds());
        for (Trail t : trails.values()) {
            t.alive = false;
        }
        Box area = mc.player.getBoundingBox().expand(96.0);
        for (ProjectileEntity p : mc.world.getEntitiesByClass(ProjectileEntity.class, area, e -> true)) {
            if (!wanted(p)) {
                continue;
            }
            Entity owner = p.getOwner();
            boolean mine = owner == mc.player;
            if (mine ? !whose.has("Mine") : !whose.has("Others")) {
                continue;
            }
            double x = ix(p, tickDelta);
            double y = iy(p, tickDelta) + p.getHeight() * 0.5;
            double z = iz(p, tickDelta);
            boolean moving = Math.abs(p.getX() - p.lastX) + Math.abs(p.getY() - p.lastY)
                    + Math.abs(p.getZ() - p.lastZ) > 1.0e-3;
            Trail t = trails.get(p.getId());
            if (t == null) {
                if (!moving) {
                    continue;
                }
                t = new Trail();
                trails.put(p.getId(), t);
            }
            t.alive = true;
            t.mine = mine;
            t.flying = moving;
            t.vx = p.getX() - p.lastX;
            t.vy = p.getY() - p.lastY;
            t.vz = p.getZ() - p.lastZ;
            if (moving) {
                int l = t.last();
                double dx = t.count == 0 ? 1 : x - t.pts[l * 3];
                double dy = t.count == 0 ? 1 : y - t.pts[l * 3 + 1];
                double dz = t.count == 0 ? 1 : z - t.pts[l * 3 + 2];
                if (dx * dx + dy * dy + dz * dz > 0.04) {
                    t.add(x, y, z, now);
                } else if (t.count > 0) {
                    // keep the tip glued to the projectile between samples
                    t.pts[l * 3] = x;
                    t.pts[l * 3 + 1] = y;
                    t.pts[l * 3 + 2] = z;
                }
                t.hx = x;
                t.hy = y;
                t.hz = z;
            }
        }
        float w = width.getFloat();
        float g = glow.getFloat() / 100f;
        WorldFx.glow(g);
        for (Iterator<Map.Entry<Integer, Trail>> it = trails.entrySet().iterator(); it.hasNext(); ) {
            Trail t = it.next().getValue();
            if (!t.alive) {
                t.flying = false;
            }
            t.dropOlder(now - life);
            if (t.count < 2) {
                if (!t.alive || t.count == 0 && !t.flying) {
                    it.remove();
                }
                continue;
            }
            draw(t, now, life, w, dt);
        }
        WorldFx.resetParam();
        sparks.tickAndDraw(dt, g * 0.8f);
    }

    private int colour(Trail t, float u) {
        return t.mine ? gradient(u * 0.7f + WorldFx.time() * 0.35f) : others.argb() | 0xFF000000;
    }

    /** Alpha of a trail point by its age; u runs tail (0) to tip (1). */
    private static float fade(Trail t, float u, long now, long life) {
        long oldest = t.at[t.start];
        long newest = t.at[t.last()];
        long at = (long) (oldest + Math.max(1f, newest - oldest) * u);
        float age = Math.min(1f, (now - at) / (float) life);
        return (1f - age) * (1f - age);
    }

    private void draw(Trail t, long now, long life, float w, float dt) {
        int n = t.count;
        for (int i = 0; i < n; i++) {
            int k = (t.start + i) % MAX_POINTS;
            line[i * 3] = t.pts[k * 3];
            line[i * 3 + 1] = t.pts[k * 3 + 1];
            line[i * 3 + 2] = t.pts[k * 3 + 2];
        }
        float width = t.mine ? w : w * 0.7f;
        float strength = t.mine ? 1f : 0.65f;
        WorldFx.param(1f, t.seed, 1f);
        float rate; // sparks per second while flying
        switch (style.get()) {
            case "Ribbon" -> {
                WorldFx.ribbon(true, WorldFx.BEAM, line, n, width, u -> alpha(colour(t, u),
                        fade(t, u, now, life) * Math.min(1f, u * 5f) * 0.85f * strength));
                rate = 18f;
            }
            case "Helix" -> {
                WorldFx.ribbon(true, WorldFx.TRAIL, line, n, width * 0.5f, u -> alpha(colour(t, u),
                        fade(t, u, now, life) * 0.45f * strength));
                for (int s = 0; s < 2; s++) {
                    helix(n, width * 1.6f, s * (float) Math.PI, t.seed);
                    final int side = s;
                    WorldFx.ribbon(true, WorldFx.TRAIL, strand, n, width * 0.55f, u -> alpha(
                            colour(t, u + side * 0.25f), fade(t, u, now, life) * 0.95f * strength));
                }
                rate = 24f;
            }
            case "Stardust" -> {
                WorldFx.ribbon(true, WorldFx.TRAIL, line, n, width * 0.45f, u -> alpha(colour(t, u),
                        fade(t, u, now, life) * 0.55f * strength));
                rate = 110f;
            }
            default -> { // Comet
                WorldFx.ribbon(true, WorldFx.TRAIL, line, n, width * 1.7f, u -> alpha(colour(t, u),
                        fade(t, u, now, life) * strength));
                rate = 55f;
            }
        }
        if (t.flying) {
            int c = colour(t, 1f);
            boolean comet = style.is("Comet");
            WorldFx.billboard(true, WorldFx.LENS, t.hx, t.hy, t.hz, width * (comet ? 7f : 4.5f), 0f,
                    alpha(ColorUtil.lerp(c, 0xFFFFFFFF, 0.25f), 0.85f * strength));
            emit(t, rate * particles.getFloat() / 100f * (t.mine ? 1f : 0.5f), dt, width);
        }
    }

    /** One strand of the helix around the trail line: a fixed frame per point, turning with the distance. */
    private void helix(int n, float radius, float phase, float seed) {
        double dist = 0;
        double upX = 0;
        double upY = 1;
        double upZ = 0;
        float spin = WorldFx.time() * 5f + seed * 10f;
        for (int i = 0; i < n; i++) {
            int a = Math.max(0, i - 1);
            int b = Math.min(n - 1, i + 1);
            double tx = line[b * 3] - line[a * 3];
            double ty = line[b * 3 + 1] - line[a * 3 + 1];
            double tz = line[b * 3 + 2] - line[a * 3 + 2];
            double tl = Math.sqrt(tx * tx + ty * ty + tz * tz);
            if (tl < 1.0e-6) {
                tx = 1;
                ty = 0;
                tz = 0;
                tl = 1;
            }
            tx /= tl;
            ty /= tl;
            tz /= tl;
            if (Math.abs(ty) > 0.95) {
                upX = 1;
                upY = 0;
                upZ = 0;
            }
            // side = t x up, lift = side x t
            double sx = ty * upZ - tz * upY;
            double sy = tz * upX - tx * upZ;
            double sz = tx * upY - ty * upX;
            double sl = Math.max(1.0e-6, Math.sqrt(sx * sx + sy * sy + sz * sz));
            sx /= sl;
            sy /= sl;
            sz /= sl;
            double lx = sy * tz - sz * ty;
            double ly = sz * tx - sx * tz;
            double lz = sx * ty - sy * tx;
            if (i > 0) {
                double dx = line[i * 3] - line[(i - 1) * 3];
                double dy = line[i * 3 + 1] - line[(i - 1) * 3 + 1];
                double dz = line[i * 3 + 2] - line[(i - 1) * 3 + 2];
                dist += Math.sqrt(dx * dx + dy * dy + dz * dz);
            }
            // the strands close in on the tip
            float u = i / (float) Math.max(1, n - 1);
            double r = radius * (0.35 + 0.65 * Math.sqrt(1.0 - u));
            double ang = dist * 2.6 - spin + phase;
            double cs = Math.cos(ang) * r;
            double sn = Math.sin(ang) * r;
            strand[i * 3] = line[i * 3] + sx * cs + lx * sn;
            strand[i * 3 + 1] = line[i * 3 + 1] + sy * cs + ly * sn;
            strand[i * 3 + 2] = line[i * 3 + 2] + sz * cs + lz * sn;
        }
    }

    /** Sheds sparks near the tip, thrown slightly sideways and backwards. */
    private void emit(Trail t, float perSecond, float dt, float width) {
        if (perSecond <= 0f) {
            return;
        }
        t.emit += perSecond * dt;
        int n = Math.min(12, (int) t.emit);
        t.emit -= n;
        boolean dust = style.is("Stardust");
        for (int i = 0; i < n; i++) {
            // spread back along the last piece of the path so a fast arrow leaves an even line, not clumps
            double back = Math.random();
            double px = t.hx - t.vx * back;
            double py = t.hy - t.vy * back;
            double pz = t.hz - t.vz * back;
            float spread = dust ? 0.35f : 0.8f;
            float vx = (float) ((Math.random() - 0.5) * spread - t.vx * 2.0);
            float vy = (float) ((Math.random() - 0.5) * spread - t.vy * 2.0 + (dust ? 0.12 : 0.25));
            float vz = (float) ((Math.random() - 0.5) * spread - t.vz * 2.0);
            int c = colour(t, (float) Math.random());
            c = ColorUtil.lerp(c, 0xFFFFFFFF, (float) Math.random() * 0.35f);
            float lifeS = dust ? 0.9f + (float) Math.random() * 0.9f : 0.35f + (float) Math.random() * 0.45f;
            float size = width * (dust ? 1.4f + (float) Math.random() * 1.4f : 1.1f + (float) Math.random());
            sparks.spawn(WorldFx.MOTE, px, py, pz, vx, vy, vz, lifeS, size, alpha(c, t.mine ? 0.95f : 0.6f));
        }
    }
}
