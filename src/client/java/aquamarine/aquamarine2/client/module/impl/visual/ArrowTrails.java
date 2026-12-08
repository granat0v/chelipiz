package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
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
 * Arrow Trails: a light ribbon behind arrows, tridents and (optionally) pearls and other throwables. Your own
 * shots use the gradient and are wider; everyone else's use one quiet colour. When a projectile stops (stuck in a
 * block or gone) its trail keeps fading out instead of disappearing.
 */
public final class ArrowTrails extends VisualModule {
    private final MultiSetting kinds = add(new MultiSetting("Projectiles", List.of("Arrows", "Tridents", "Pearls",
            "Others"), "Arrows", "Tridents", "Pearls"));
    private final MultiSetting whose = add(new MultiSetting("Whose", List.of("Mine", "Others"), "Mine", "Others"));
    private final ColorSetting others = add(new ColorSetting("Others colour", 0xFFB9C3CF, false)
            .visibleWhen(() -> whose.has("Others")));
    private final NumberSetting length = add(new NumberSetting("Length", 1.2, 0.3, 3.0, 0.1).suffix(" s")
            .describe("How long a point of the trail lives"));
    private final NumberSetting width = add(new NumberSetting("Width", 0.12, 0.04, 0.4, 0.01).suffix(" bl"));
    private final NumberSetting glow = add(new NumberSetting("Glow", 55, 0, 100, 5).suffix("%"));
    private final BoolSetting sparkle = add(new BoolSetting("Head spark", true)
            .describe("A bright point on the flying tip"));

    private static final int MAX_POINTS = 96;

    private static final class Trail {
        final double[] pts = new double[MAX_POINTS * 3];
        final long[] at = new long[MAX_POINTS];
        int start;
        int count;
        boolean mine;
        boolean alive;
        boolean flying;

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

    public ArrowTrails() {
        super("Arrow Trails", "Light trails behind arrows and tridents, yours highlighted");
    }

    @Override
    protected void onDisable() {
        trails.clear();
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
        long now = System.currentTimeMillis();
        long life = (long) (length.getFloat() * 1000f);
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
            draw(t, now, life, w);
        }
    }

    private void draw(Trail t, long now, long life, float w) {
        int n = t.count;
        for (int i = 0; i < n; i++) {
            int k = (t.start + i) % MAX_POINTS;
            line[i * 3] = t.pts[k * 3];
            line[i * 3 + 1] = t.pts[k * 3 + 1];
            line[i * 3 + 2] = t.pts[k * 3 + 2];
        }
        long oldest = t.at[t.start];
        long newest = t.at[t.last()];
        float span = Math.max(1f, newest - oldest);
        boolean mine = t.mine;
        float width = mine ? w : w * 0.7f;
        int other = others.argb() | 0xFF000000;
        float phase = WorldFx.time() * 0.4f;
        // the age of every point fades it; u runs tail (0) to tip (1)
        WorldFx.ribbon(true, WorldFx.BEAM, line, n, width, u -> {
            long at = (long) (oldest + span * u);
            float age = Math.min(1f, (now - at) / (float) life);
            float a = (1f - age) * (1f - age) * Math.min(1f, u * 4f + 0.2f);
            int c = mine ? gradient(u * 0.7f + phase) : other;
            return alpha(c, a * (mine ? 0.95f : 0.6f));
        });
        WorldFx.ribbon(true, WorldFx.STRIP, line, n, width * 5f, u -> {
            long at = (long) (oldest + span * u);
            float age = Math.min(1f, (now - at) / (float) life);
            int c = mine ? gradient(u * 0.7f + phase) : other;
            return alpha(c, (1f - age) * (mine ? 0.16f : 0.08f));
        });
        if (sparkle.isEnabled() && t.flying) {
            int l = t.last();
            int c = mine ? colorA() : other;
            WorldFx.billboard(true, WorldFx.SPARKLE, t.pts[l * 3], t.pts[l * 3 + 1], t.pts[l * 3 + 2],
                    width * 3.5f, WorldFx.time() * 2f, alpha(c, 0.9f));
        }
    }
}
