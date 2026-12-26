package zombie.client.module.impl.visual;
import zombie.client.module.Category;

import zombie.client.render.fx.FxOverlay;
import zombie.client.render.fx.WorldFx;
import zombie.client.render.font.Fonts;
import zombie.client.render.fx.Render2D;
import zombie.client.ui.Theme;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.fxutil.ColorUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Where a bow, crossbow (all three multishot arrows), trident, pearl, snowball, egg, potion or experience bottle
 * will land — and where everything already in the air will come down. A soft glowing flight path, a glow ring that
 * lies on the blocks it falls on (bending over steps and slabs), and a small tag at the landing spot with the
 * projectile's icon, the time until it lands, the distance and who threw it.
 */
public final class Trajectories extends VisualModule {
    /** Main label colour of the landing tag, matching the NameTags text convention. */

    private final NumberSetting width = add(new NumberSetting("Line width", 0.05, 0.02, 0.15, 0.005).suffix(" bl"));
    private final BoolSetting lineGlow = add(new BoolSetting("Line glow", true)
            .describe("A wide soft glow under the flight path"));
    private final BoolSetting entities = add(new BoolSetting("Entity hits", true)
            .describe("Stop the line at an entity in the way and mark it"));
    private final BoolSetting landing = add(new BoolSetting("Landing circle", true)
            .describe("A glow ring that lies on the blocks where the projectile lands"));
    private final NumberSetting circleSize = add(new NumberSetting("Circle size", 0.55, 0.25, 1.5, 0.05).suffix(" bl")
            .visibleWhen(landing::isEnabled));
    private final BoolSetting tag = add(new BoolSetting("Landing tag", true)
            .describe("A small tag over the landing spot"));
    private final MultiSetting tagInfo = add(new MultiSetting("Tag shows", List.of("Icon", "Time", "Distance",
            "Thrower"), "Icon", "Time", "Distance", "Thrower").visibleWhen(tag::isEnabled));
    private final BoolSetting flying = add(new BoolSetting("Flying projectiles", true)
            .describe("Also predict arrows, pearls, tridents and potions already in the air — yours and others'"));
    private final NumberSetting flyingRange = add(new NumberSetting("Flying range", 64, 16, 128, 4).suffix(" bl")
            .visibleWhen(flying::isEnabled));

    private final BoolSetting pearls = add(new BoolSetting("Pearl predict", true)
            .describe("Ender pearls: a silhouette where the thrower will appear and a countdown; warns on the island "
                    + "when someone else's pearl lands near you"));
    private final BoolSetting fireworks = add(new BoolSetting("Fireworks", true)
            .describe("Predict firework rockets (crossbow, hand and elytra boosts) with a flight timer cycle"));
    private final BoolSetting witherSkulls = add(new BoolSetting("Wither skulls", true)
            .describe("Predict wither skeleton skulls (flying and in hand) with an impact timer cycle"));
    private final BoolSetting timerRing = add(new BoolSetting("Timer circle", true)
            .describe("Circular timer cycle on fireworks and wither skulls while used or flying"));
    private final java.util.Set<Integer> pearlAlerts = new java.util.HashSet<>();
    private final Map<Integer, Integer> lifeMax = new HashMap<>();
    private int activeBoostId = -1;
    private float activeBoostRemain;
    private float activeBoostMax = 1f;
    private ItemStack activeBoostStack = ItemStack.EMPTY;

    private static final int STEPS = 160;
    private static final int RING = 44;
    private static final int MAX_FLYING = 24;
    private static final float[] SPREAD_1 = {0f};
    private static final float[] SPREAD_3 = {0f, -10f, 10f};
    private static final double[] RING_COS = new double[RING];
    private static final double[] RING_SIN = new double[RING];
    static {
        for (int k = 0; k < RING; k++) {
            double a = k * Math.PI * 2 / RING;
            RING_COS[k] = Math.cos(a);
            RING_SIN[k] = Math.sin(a);
        }
    }
    private final java.util.Set<Integer> aliveIds = new java.util.HashSet<>();
    private net.minecraft.client.world.ClientWorld lastWorld;

    /** One simulated flight. Kept between frames so the ring heights on the ground are only re-sampled on change. */
    private static final class Sim {
        final double[] pts = new double[(STEPS + 2) * 3];
        int n;
        int ticks;
        boolean landed;
        double hx;
        double hy;
        double hz;
        Direction side = Direction.UP;
        Entity entity;
        // the ground ring: heights at RING angles on the inner and outer radius
        final double[] inner = new double[RING];
        final double[] outer = new double[RING];
        double ringX = Double.NaN;
        double ringY;
        double ringZ;
        float ringR;
        // tag
        ItemStack stack = ItemStack.EMPTY;
        String thrower = "";
        int colour;
        boolean mine;
        boolean pearl;
        boolean firework;
        boolean witherSkull;
        boolean chargedSkull;
        boolean flyingEntity;
        int remainTicks;
        int maxTicks;
        double ex;
        double ey;
        double ez;
    }

    private final Sim[] own = {new Sim(), new Sim(), new Sim()};
    private int ownCount;
    private final Map<Integer, Sim> flyingSims = new HashMap<>();
    private final List<Sim> drawn = new ArrayList<>();
    private final double[] smooth = new double[(STEPS * 3 + 2) * 3];
    private final float[] screen = new float[3];

    public Trajectories() {
        super("Trajectories", "Shows where your bow, pearl or potion will land", Category.VISUALS);
    }

    private record Kind(double speed, double gravity, double drag, float pitchOffset, int count, ItemStack icon) {
    }

    private Kind kind(ItemStack stack, boolean using) {
        if (stack.isOf(Items.BOW)) {
            if (!using) {
                return null;
            }
            float pull = BowItem.getPullProgress(mc.player.getItemUseTime());
            return pull < 0.1f ? null : new Kind(pull * 3.0, 0.05, 0.99, 0f, 1, new ItemStack(Items.ARROW));
        }
        if (stack.isOf(Items.CROSSBOW)) {
            if (!CrossbowItem.isCharged(stack)) {
                return null;
            }
            ChargedProjectilesComponent charged = stack.get(DataComponentTypes.CHARGED_PROJECTILES);
            List<ItemStack> loaded = charged != null ? charged.getProjectiles() : List.of();
            int count = Math.max(1, Math.min(3, loaded.size()));
            ItemStack first = loaded.isEmpty() ? new ItemStack(Items.ARROW) : loaded.get(0);
            if (first.isOf(Items.FIREWORK_ROCKET)) {
                if (!fireworks.isEnabled()) {
                    return null;
                }
                // rockets fly straight and burst when their flight duration expires
                return new Kind(1.6, 0.0, 1.0, 0f, count, first);
            }
            return new Kind(3.15, 0.05, 0.99, 0f, count, first);
        }
        if (stack.isOf(Items.FIREWORK_ROCKET)) {
            return fireworks.isEnabled() ? new Kind(1.6, 0.0, 1.0, 0f, 1, stack) : null;
        }
        if (stack.isOf(Items.WITHER_SKELETON_SKULL)) {
            return witherSkulls.isEnabled() ? new Kind(1.15, 0.0, 0.99, 0f, 1, stack) : null;
        }
        if (stack.isOf(Items.TRIDENT)) {
            return using ? new Kind(2.5, 0.05, 0.99, 0f, 1, stack) : null;
        }
        if (stack.isOf(Items.ENDER_PEARL) || stack.isOf(Items.SNOWBALL) || stack.isOf(Items.EGG)
                || stack.isOf(Items.BLUE_EGG) || stack.isOf(Items.BROWN_EGG)) {
            return new Kind(1.5, 0.03, 0.99, 0f, 1, stack);
        }
        if (stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION)) {
            return new Kind(0.5, 0.05, 0.99, -20f, 1, stack);
        }
        if (stack.isOf(Items.EXPERIENCE_BOTTLE)) {
            return new Kind(0.7, 0.07, 0.99, -20f, 1, stack);
        }
        return null;
    }

    private Kind current() {
        if (mc.player == null) {
            return null;
        }
        ItemStack active = mc.player.isUsingItem() ? mc.player.getActiveItem() : ItemStack.EMPTY;
        if (!active.isEmpty()) {
            Kind k = kind(active, true);
            if (k != null) {
                return k;
            }
        }
        Kind k = kind(mc.player.getMainHandStack(), false);
        return k != null ? k : kind(mc.player.getOffHandStack(), false);
    }

    private static int fireworkLifeTicks(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return 25;
        }
        FireworksComponent fw = stack.get(DataComponentTypes.FIREWORKS);
        int duration = fw != null ? Math.max(1, fw.flightDuration()) : 1;
        // Vanilla rocket lifetime: 10 * (flightDuration + 1) + random(0..5) + random(0..6) ticks
        return 10 * (duration + 1) + 5;
    }

    // ------------------------------------------------------------------ simulation

    private void simulate(Sim s, double x, double y, double z, double vx, double vy, double vz, double gravity,
                          double drag, Entity ignore, double sideX, double sideZ) {
        simulate(s, x, y, z, vx, vy, vz, gravity, drag, ignore, sideX, sideZ, STEPS, false);
    }

    private void simulate(Sim s, double x, double y, double z, double vx, double vy, double vz, double gravity,
                          double drag, Entity ignore, double sideX, double sideZ, int maxSteps, boolean burstAtEnd) {
        int n = 0;
        s.pts[0] = x + sideX;
        s.pts[1] = y;
        s.pts[2] = z + sideZ;
        n++;
        s.landed = false;
        s.entity = null;
        s.ticks = 0;
        int limit = Math.max(1, Math.min(STEPS, maxSteps));
        for (int i = 0; i < limit; i++) {
            Vec3d from = new Vec3d(x, y, z);
            Vec3d to = new Vec3d(x + vx, y + vy, z + vz);
            BlockHitResult block = mc.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER,
                    RaycastContext.FluidHandling.NONE, ignore));
            boolean hitBlock = false;
            if (block.getType() != HitResult.Type.MISS) {
                to = block.getPos();
                hitBlock = true;
                s.side = block.getSide();
            }
            if (entities.isEnabled() && i > 0) {
                Entity e = entityOnSegment(from, to, ignore);
                if (e != null) {
                    s.entity = e;
                    hitBlock = false;
                    to = e.getBoundingBox().raycast(from, to).orElse(to);
                }
            }
            x = to.x;
            y = to.y;
            z = to.z;
            double side = Math.max(0, 1 - (i + 1) / 6.0);
            s.pts[n * 3] = x + sideX * side;
            s.pts[n * 3 + 1] = y;
            s.pts[n * 3 + 2] = z + sideZ * side;
            n++;
            s.ticks = i + 1;
            if (hitBlock || s.entity != null) {
                s.landed = true;
                break;
            }
            if (burstAtEnd && i == limit - 1) {
                s.side = Direction.UP;
                s.landed = true;
                break;
            }
            if (y < mc.world.getBottomY() - 8) {
                break;
            }
            vx *= drag;
            vy *= drag;
            vz *= drag;
            vy -= gravity;
        }
        s.n = n;
        s.hx = x;
        s.hy = y;
        s.hz = z;
    }

    private Entity entityOnSegment(Vec3d from, Vec3d to, Entity ignore) {
        Box sweep = new Box(from, to).expand(0.3);
        Entity best = null;
        double bestDist = Double.MAX_VALUE;
        for (Entity e : mc.world.getOtherEntities(ignore, sweep,
                e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator())) {
            var r = e.getBoundingBox().expand(0.3).raycast(from, to);
            if (r.isPresent()) {
                double d = r.get().squaredDistanceTo(from);
                if (d < bestDist) {
                    bestDist = d;
                    best = e;
                }
            }
        }
        return best;
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderFx(float tickDelta) {
        if (mc.player == null || mc.world == null) {
            drawn.clear();
            flyingSims.clear();
            pearlAlerts.clear();
            lifeMax.clear();
            activeBoostId = -1;
            activeBoostRemain = 0f;
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            flyingSims.clear();
            pearlAlerts.clear();
            lifeMax.clear();
            activeBoostId = -1;
            activeBoostRemain = 0f;
            lastWorld = mc.world;
        }
        drawn.clear();
        ownCount = 0;
        activeBoostId = -1;
        activeBoostRemain = 0f;
        Kind kind = current();
        if (kind != null) {
            simulateOwn(kind, tickDelta);
        }
        if (flying.isEnabled()) {
            simulateFlying(tickDelta);
        } else {
            flyingSims.clear();
        }
        for (Sim s : drawn) {
            drawSim(s);
        }
    }

    private void simulateOwn(Kind kind, float tickDelta) {
        float yaw = mc.player.getYaw(tickDelta);
        float pitch = mc.player.getPitch(tickDelta);
        double yawR = Math.toRadians(yaw);
        double pitchR = Math.toRadians(pitch + kind.pitchOffset());
        double x = ix(mc.player, tickDelta);
        double y = iy(mc.player, tickDelta) + mc.player.getStandingEyeHeight() - 0.1;
        double z = iz(mc.player, tickDelta);
        Vec3d ownV = mc.player.getVelocity();
        double sideX = -Math.cos(yawR) * 0.16;
        double sideZ = -Math.sin(yawR) * 0.16;
        // multishot: the side arrows leave 10 degrees to either side
        float[] spread = kind.count() >= 3 ? SPREAD_3 : SPREAD_1;
        for (int i = 0; i < spread.length; i++) {
            double yr = yawR + Math.toRadians(spread[i]);
            double dx = -Math.sin(yr) * Math.cos(pitchR);
            double dy = -Math.sin(pitchR);
            double dz = Math.cos(yr) * Math.cos(pitchR);
            double vx = dx * kind.speed() + ownV.x;
            double vy = dy * kind.speed() + (mc.player.isOnGround() ? 0 : ownV.y);
            double vz = dz * kind.speed() + ownV.z;
            Sim s = own[i];
            boolean isFw = kind.icon().isOf(Items.FIREWORK_ROCKET);
            boolean isSkull = kind.icon().isOf(Items.WITHER_SKELETON_SKULL);
            int maxSteps = isFw ? fireworkLifeTicks(kind.icon()) : isSkull ? 72 : STEPS;
            simulate(s, x, y, z, vx, vy, vz, kind.gravity(), kind.drag(), mc.player, sideX, sideZ, maxSteps, isFw);
            s.stack = kind.icon();
            s.pearl = kind.icon().isOf(Items.ENDER_PEARL);
            s.firework = isFw;
            s.witherSkull = isSkull;
            s.chargedSkull = false;
            s.flyingEntity = false;
            s.maxTicks = maxSteps;
            s.remainTicks = s.ticks;
            s.ex = x;
            s.ey = y;
            s.ez = z;
            s.thrower = mc.player.getName().getString();
            s.mine = true;
            s.colour = isSkull ? 0xFFA855F7 : isFw ? 0xFFFF9F43 : colorA();
            if (s.n >= 2) {
                drawn.add(s);
                ownCount++;
            }
        }
    }

    private void simulateFlying(float tickDelta) {
        double range = flyingRange.getFloat();
        Box area = mc.player.getBoundingBox().expand(range);
        List<ProjectileEntity> list = mc.world.getEntitiesByClass(ProjectileEntity.class, area, e -> true);
        aliveIds.clear();
        int count = 0;
        for (ProjectileEntity p : list) {
            if (count >= MAX_FLYING) {
                break;
            }
            double gravity;
            double drag = 0.99;
            int maxSteps = STEPS;
            boolean burstAtEnd = false;
            boolean isFw = false;
            boolean isSkull = false;
            boolean chargedSkull = false;
            int maxLife = 0;
            int remainLife = 0;
            ItemStack stack;
            if (p instanceof PersistentProjectileEntity arrow) {
                gravity = 0.05;
                stack = p instanceof TridentEntity ? new ItemStack(Items.TRIDENT) : arrow.getItemStack();
            } else if (p instanceof ThrownEntity thrown) {
                gravity = thrown instanceof PotionEntity ? 0.05 : thrown instanceof ExperienceBottleEntity ? 0.07 : 0.03;
                stack = thrown instanceof ThrownItemEntity item ? item.getStack() : ItemStack.EMPTY;
            } else if (p instanceof FireworkRocketEntity fw) {
                if (!fireworks.isEnabled()) {
                    continue;
                }
                isFw = true;
                gravity = 0.0;
                drag = 1.0;
                burstAtEnd = true;
                stack = fw instanceof FlyingItemEntity fi ? fi.getStack() : FIREWORK_ICON;
                if (stack == null || stack.isEmpty()) {
                    stack = FIREWORK_ICON;
                }
                int est = fireworkLifeTicks(stack);
                maxLife = lifeMax.compute(fw.getId(), (k, prev) -> prev == null ? Math.max(est, fw.age + 4)
                        : Math.max(prev, fw.age + 1));
                remainLife = Math.max(0, maxLife - fw.age);
                maxSteps = Math.max(1, remainLife);
                aliveIds.add(fw.getId());
                Entity fwOwner = fw.getOwner();
                boolean selfBoost = fwOwner == mc.player
                        || (mc.player.isGliding() && fw.squaredDistanceTo(mc.player) < 9.0);
                if (selfBoost && remainLife > 0) {
                    activeBoostId = fw.getId();
                    activeBoostRemain = Math.max(0f, remainLife - tickDelta);
                    activeBoostMax = Math.max(1f, maxLife);
                    activeBoostStack = stack;
                }
            } else if (p instanceof WitherSkullEntity skull) {
                if (!witherSkulls.isEnabled()) {
                    continue;
                }
                isSkull = true;
                chargedSkull = skull.isCharged();
                gravity = 0.0;
                drag = 0.99;
                maxSteps = 80;
                stack = WITHER_SKULL_ICON;
            } else {
                continue;
            }
            Vec3d v = p.getVelocity();
            // stuck in a block or lying still: nothing to predict (fireworks boosting close to player still keep timer)
            boolean still = Math.abs(p.getX() - p.lastX) + Math.abs(p.getY() - p.lastY) + Math.abs(p.getZ() - p.lastZ)
                    < 1.0e-3;
            if (!isFw && (v.lengthSquared() < 0.004 || still || p.age < 1)) {
                continue;
            }
            if (isFw && (v.lengthSquared() < 0.002 || remainLife <= 0)) {
                continue;
            }
            aliveIds.add(p.getId());
            Sim s = flyingSims.computeIfAbsent(p.getId(), id -> new Sim());
            double ex = ix(p, tickDelta);
            double ey = iy(p, tickDelta);
            double ez = iz(p, tickDelta);
            simulate(s, ex, ey, ez, v.x, v.y, v.z, gravity, drag, p, 0, 0, maxSteps, burstAtEnd);
            Entity owner = p.getOwner();
            s.mine = owner == mc.player;
            s.thrower = owner != null ? owner.getName().getString() : "";
            s.stack = stack;
            s.pearl = p instanceof net.minecraft.entity.projectile.thrown.EnderPearlEntity;
            s.firework = isFw;
            s.witherSkull = isSkull;
            s.chargedSkull = chargedSkull;
            s.flyingEntity = true;
            s.ex = ex;
            s.ey = ey;
            s.ez = ez;
            if (isFw) {
                s.maxTicks = Math.max(1, maxLife);
                s.remainTicks = Math.min(remainLife, s.ticks);
            } else if (isSkull) {
                int skullMax = lifeMax.compute(p.getId(), (k, prev) -> {
                    int total = Math.max(20, p.age + s.ticks);
                    return prev == null ? total : Math.max(prev, total);
                });
                s.maxTicks = skullMax;
                s.remainTicks = Math.max(0, s.ticks);
            } else {
                s.maxTicks = Math.max(1, s.ticks);
                s.remainTicks = Math.max(0, s.ticks);
            }
            double dx = s.hx - mc.player.getX();
            double dz = s.hz - mc.player.getZ();
            if (s.pearl && !s.mine && pearls.isEnabled() && s.landed && dx * dx + dz * dz < 64.0
                    && Math.abs(s.hy - mc.player.getY()) < 8.0 && pearlAlerts.add(p.getId())) {
                zombie.client.hud.HudEvents.event("Жемчуг врага",
                        zombie.client.render.font.Icons.TARGET,
                        (s.thrower.isEmpty() ? "Жемчуг" : s.thrower) + " летит к вам",
                        String.format(Locale.ROOT, "через %.1f с · %.0f м", s.ticks / 20f, Math.sqrt(dx * dx + dz * dz)),
                        0xFFB278FF);
            }
            boolean danger = !s.mine && (s.entity == mc.player || dx * dx + dz * dz < 9.0);
            if (isSkull) {
                s.colour = chargedSkull ? 0xFF38BDF8 : 0xFFA855F7;
            } else if (isFw) {
                s.colour = s.mine ? colorA() : danger ? 0xFFFF4D5E : 0xFFFF9F43;
            } else {
                s.colour = s.mine ? colorA() : danger ? 0xFFFF4D5E : colorB();
            }
            if (s.n >= 2) {
                drawn.add(s);
                count++;
            }
        }
        flyingSims.keySet().retainAll(aliveIds);
        pearlAlerts.retainAll(aliveIds);
        lifeMax.keySet().retainAll(aliveIds);
    }

    /** Catmull-Rom subdivision of the tick points, so fast arrows draw a smooth arc instead of a polyline. */
    private int smoothPath(Sim s) {
        int n = s.n;
        double[] p = s.pts;
        int m = 0;
        int sub = 3;
        for (int i = 0; i < n - 1; i++) {
            int i0 = Math.max(0, i - 1);
            int i2 = i + 1;
            int i3 = Math.min(n - 1, i + 2);
            for (int k = 0; k < sub; k++) {
                double t = k / (double) sub;
                double t2 = t * t;
                double t3 = t2 * t;
                for (int c = 0; c < 3; c++) {
                    double a = p[i0 * 3 + c];
                    double b = p[i * 3 + c];
                    double d = p[i2 * 3 + c];
                    double e = p[i3 * 3 + c];
                    smooth[m * 3 + c] = 0.5 * (2 * b + (-a + d) * t + (2 * a - 5 * b + 4 * d - e) * t2
                            + (-a + 3 * b - 3 * d + e) * t3);
                }
                m++;
            }
        }
        smooth[m * 3] = p[(n - 1) * 3];
        smooth[m * 3 + 1] = p[(n - 1) * 3 + 1];
        smooth[m * 3 + 2] = p[(n - 1) * 3 + 2];
        return m + 1;
    }

    private void drawSim(Sim s) {
        int m = smoothPath(s);
        float phase = WorldFx.time() * 0.3f;
        int base = s.colour;
        boolean mine = s.mine;
        float w = width.getFloat() * (mine ? 1f : 0.75f);
        WorldFx.ribbon(true, WorldFx.BEAM, smooth, m, w, k -> {
            // fade in right in front of the camera, so your own line does not cover the view
            float near = mine ? Math.min(1f, k * m / 10f) : Math.min(1f, k * m / 3f);
            float end = 1f - 0.4f * k;
            int c = mine && base == colorA() ? gradient(k * 0.8f + phase) : base;
            return alpha(c, 0.9f * near * end);
        });
        if (lineGlow.isEnabled()) {
            WorldFx.ribbon(true, WorldFx.STRIP, smooth, m, w * 6f, k -> {
                float near = mine ? Math.min(1f, k * m / 10f) : Math.min(1f, k * m / 3f);
                int c = mine && base == colorA() ? gradient(k * 0.8f + phase) : base;
                return alpha(c, 0.14f * near * (1f - 0.5f * k));
            });
        }
        if (!landing.isEnabled() || !s.landed) {
            return;
        }
        if (s.entity != null) {
            Box b = s.entity.getBoundingBox().expand(0.05);
            int c = s.mine ? 0xFFFF4D5E : base;
            WorldFx.box(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, alpha(c, 0.14f), alpha(c, 0.9f), 0.03f, true);
            return;
        }
        float r = circleSize.getFloat();
        float pulse = (WorldFx.time() * 0.8f) % 1f;
        if (s.side == Direction.UP) {
            groundRing(s, r, base, mine, phase, pulse);
        } else {
            wallRing(s, r, base, pulse);
        }
        if (s.pearl && pearls.isEnabled()) {
            arrival(s, base);
        }
        if ((s.firework || s.witherSkull) && timerRing.isEnabled()) {
            float frac = s.maxTicks > 0 ? Math.max(0f, Math.min(1f, s.remainTicks / (float) s.maxTicks)) : 0f;
            float ringR = (s.witherSkull && s.chargedSkull ? 1.55f : 1.15f) * (0.35f + 0.65f * frac);
            WorldFx.ground(true, WorldFx.RING, s.hx, s.hy + 0.04, s.hz, ringR * 2f, WorldFx.time() * 1.4f,
                    alpha(base, 0.85f));
            WorldFx.billboard(true, WorldFx.ORB, s.hx, s.hy + 0.12, s.hz, 0.34f + 0.22f * (1f - frac), 0f,
                    alpha(base, 0.50f));
        }
    }

    /**
     * Where the pearl's thrower appears: a player-sized glass silhouette standing on the landing spot (pushed out of
     * the wall for side hits), a beam of light and a countdown ring closing in as the landing nears.
     */
    private void arrival(Sim s, int base) {
        double x = s.hx;
        double y = s.hy;
        double z = s.hz;
        if (s.side != Direction.UP) {
            x += s.side.getOffsetX() * 0.35;
            z += s.side.getOffsetZ() * 0.35;
            y = s.side == Direction.DOWN ? y - 1.8 : y;
        }
        float t = WorldFx.time();
        float soon = 1f - Math.min(1f, s.ticks / 40f);
        float a = 0.55f + 0.45f * soon;
        int c = s.mine ? base : 0xFFB278FF;
        // silhouette: a soft capsule-like column (body) with a head bead
        WorldFx.glow(0.6f);
        WorldFx.box(x - 0.3, y, z - 0.3, x + 0.3, y + 1.8, z + 0.3, alpha(c, 0.07f * a), alpha(c, 0.75f * a), 0.022f,
                true);
        WorldFx.billboard(true, WorldFx.ORB, x, y + 1.55, z, 0.42f, 0f, alpha(c, 0.55f * a));
        // beam
        WorldFx.streak(true, WorldFx.BEAM, x, y, z, x, y + 3.2 + soon, z, 0.28f, alpha(c, 0.55f * a), alpha(c, 0f));
        // countdown: a ring around the feet that closes from 1.4 to 0.4 blocks
        float ring = 0.4f + 1.0f * Math.min(1f, s.ticks / 40f);
        WorldFx.ground(true, WorldFx.RING, x, y + 0.03, z, ring * 2f, t * 0.8f, alpha(c, 0.8f * a));
        WorldFx.ground(true, WorldFx.LIGHT_POOL, x, y + 0.02, z, 1.6f, 0f, alpha(c, 0.25f * a));
    }

    private double surfaceY(double x, double z, double refY) {
        BlockHitResult hit = mc.world.raycast(new RaycastContext(new Vec3d(x, refY + 0.55, z),
                new Vec3d(x, refY - 1.6, z), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE,
                mc.player));
        return hit.getType() == HitResult.Type.MISS ? refY : hit.getPos().y;
    }

    /** A ring that lies on the blocks: heights are sampled at every angle and re-sampled only when it moves. */
    private void groundRing(Sim s, float r, int base, boolean mine, float phase, float pulse) {
        float rIn = r * 0.80f;
        if (Double.isNaN(s.ringX) || Math.abs(s.ringX - s.hx) + Math.abs(s.ringY - s.hy) + Math.abs(s.ringZ - s.hz)
                > 0.04 || s.ringR != r) {
            for (int k = 0; k < RING; k++) {
                double cx = RING_COS[k];
                double cz = RING_SIN[k];
                s.inner[k] = surfaceY(s.hx + cx * rIn, s.hz + cz * rIn, s.hy);
                s.outer[k] = surfaceY(s.hx + cx * r, s.hz + cz * r, s.hy);
            }
            s.ringX = s.hx;
            s.ringY = s.hy;
            s.ringZ = s.hz;
            s.ringR = r;
        }
        double lift = 0.018;
        // the inner glow: a soft dish from the centre to the ring
        int dishEdge = alpha(mine ? colorA() : base, 0.22f);
        int dishMid = alpha(mine ? colorA() : base, 0.05f);
        for (int k = 0; k < RING; k++) {
            int k1 = (k + 1) % RING;
            WorldFx.triangle(true, WorldFx.SOLID,
                    s.hx, s.hy + lift, s.hz, dishMid, 0.5f, 0.5f,
                    s.hx + RING_COS[k] * rIn, s.inner[k] + lift, s.hz + RING_SIN[k] * rIn, dishEdge, 0f, 0f,
                    s.hx + RING_COS[k1] * rIn, s.inner[k1] + lift, s.hz + RING_SIN[k1] * rIn, dishEdge, 1f, 0f);
        }
        // the ring itself: a soft strip from the inner to the outer radius
        float rWide = r * 1.12f;
        for (int k = 0; k < RING; k++) {
            int k1 = (k + 1) % RING;
            int c0 = alpha(mine ? gradient(k / (float) RING + phase) : base, 0.95f);
            int c1 = alpha(mine ? gradient(k1 / (float) RING + phase) : base, 0.95f);
            double i0x = s.hx + RING_COS[k] * (rIn - 0.02);
            double i0z = s.hz + RING_SIN[k] * (rIn - 0.02);
            double i1x = s.hx + RING_COS[k1] * (rIn - 0.02);
            double i1z = s.hz + RING_SIN[k1] * (rIn - 0.02);
            double o0x = s.hx + RING_COS[k] * rWide;
            double o0z = s.hz + RING_SIN[k] * rWide;
            double o1x = s.hx + RING_COS[k1] * rWide;
            double o1z = s.hz + RING_SIN[k1] * rWide;
            WorldFx.quadUv(true, WorldFx.STRIP,
                    i0x, s.inner[k] + lift, i0z, c0, 0f, 0f,
                    i1x, s.inner[k1] + lift, i1z, c1, 1f, 0f,
                    o1x, s.outer[k1] + lift, o1z, c1, 1f, 1f,
                    o0x, s.outer[k] + lift, o0z, c0, 0f, 1f);
        }
        // a pulse that runs outward over the dish
        float pr = rIn * (0.15f + 0.85f * pulse);
        float pa = (1f - pulse) * 0.5f;
        float pw = r * 0.12f;
        for (int k = 0; k < RING; k++) {
            int k1 = (k + 1) % RING;
            double a0 = k * Math.PI * 2 / RING;
            double a1 = k1 * Math.PI * 2 / RING;
            double h0 = s.hy + (s.inner[k] - s.hy) * (pr / rIn) + lift * 1.5;
            double h1 = s.hy + (s.inner[k1] - s.hy) * (pr / rIn) + lift * 1.5;
            int c = alpha(mine ? colorB() : base, pa);
            WorldFx.quadUv(true, WorldFx.STRIP,
                    s.hx + Math.cos(a0) * (pr - pw), h0, s.hz + Math.sin(a0) * (pr - pw), c, 0f, 0f,
                    s.hx + Math.cos(a1) * (pr - pw), h1, s.hz + Math.sin(a1) * (pr - pw), c, 1f, 0f,
                    s.hx + Math.cos(a1) * (pr + pw), h1, s.hz + Math.sin(a1) * (pr + pw), c, 1f, 1f,
                    s.hx + Math.cos(a0) * (pr + pw), h0, s.hz + Math.sin(a0) * (pr + pw), c, 0f, 1f);
        }
    }

    /** On a wall or a ceiling the ring lies flat on the face it hit. */
    private void wallRing(Sim s, float r, int base, float pulse) {
        Direction d = s.side;
        double nx = d.getOffsetX();
        double ny = d.getOffsetY();
        double nz = d.getOffsetZ();
        // two axes in the face plane
        double ux;
        double uy;
        double uz;
        double vx;
        double vy;
        double vz;
        if (ny != 0) {
            ux = 1;
            uy = 0;
            uz = 0;
            vx = 0;
            vy = 0;
            vz = 1;
        } else {
            ux = -nz;
            uy = 0;
            uz = nx;
            vx = 0;
            vy = 1;
            vz = 0;
        }
        double cx = s.hx + nx * 0.018;
        double cy = s.hy + ny * 0.018;
        double cz = s.hz + nz * 0.018;
        ringInPlane(cx, cy, cz, ux, uy, uz, vx, vy, vz, r * 0.8f, r * 1.12f, alpha(base, 0.95f));
        float pr = r * 0.8f * (0.15f + 0.85f * pulse);
        ringInPlane(cx, cy, cz, ux, uy, uz, vx, vy, vz, pr - r * 0.12f, pr + r * 0.12f, alpha(base, (1f - pulse) * 0.5f));
    }

    private void ringInPlane(double cx, double cy, double cz, double ux, double uy, double uz, double vx, double vy,
                             double vz, float r0, float r1, int c) {
        r0 = Math.max(0f, r0);
        for (int k = 0; k < RING; k++) {
            double a0 = k * Math.PI * 2 / RING;
            double a1 = (k + 1) * Math.PI * 2 / RING;
            double c0 = Math.cos(a0);
            double s0 = Math.sin(a0);
            double c1 = Math.cos(a1);
            double s1 = Math.sin(a1);
            WorldFx.quadUv(true, WorldFx.STRIP,
                    cx + (ux * c0 + vx * s0) * r0, cy + (uy * c0 + vy * s0) * r0, cz + (uz * c0 + vz * s0) * r0, c, 0f, 0f,
                    cx + (ux * c1 + vx * s1) * r0, cy + (uy * c1 + vy * s1) * r0, cz + (uz * c1 + vz * s1) * r0, c, 1f, 0f,
                    cx + (ux * c1 + vx * s1) * r1, cy + (uy * c1 + vy * s1) * r1, cz + (uz * c1 + vz * s1) * r1, c, 1f, 1f,
                    cx + (ux * c0 + vx * s0) * r1, cy + (uy * c0 + vy * s0) * r1, cz + (uz * c0 + vz * s0) * r1, c, 0f, 1f);
        }
    }

    // ------------------------------------------------------------------ landing tag

    private boolean hasSpecialCooldown(float tickDelta) {
        if (mc.player == null) {
            return false;
        }
        if (fireworks.isEnabled() && (activeBoostId >= 0 && activeBoostRemain > 0f
                || mc.player.getItemCooldownManager().getCooldownProgress(FIREWORK_ICON, tickDelta) > 0.01f)) {
            return true;
        }
        return witherSkulls.isEnabled()
                && mc.player.getItemCooldownManager().getCooldownProgress(WITHER_SKULL_ICON, tickDelta) > 0.01f;
    }

    @Override
    public boolean overlayActive() {
        if (!isEnabled()) {
            return false;
        }
        if (tag.isEnabled() && !drawn.isEmpty()) {
            return true;
        }
        return timerRing.isEnabled() && (!drawn.isEmpty() || hasSpecialCooldown(0f));
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        // only one tag for the multishot fan: the middle arrow speaks for all three
        for (int i = 0; i < drawn.size(); i++) {
            Sim s = drawn.get(i);
            boolean special = s.firework || s.witherSkull;
            if (special && s.flyingEntity && timerRing.isEnabled()) {
                if (FxOverlay.toScreen(s.ex, s.ey + 0.35, s.ez, screen)) {
                    float progress = s.maxTicks > 0
                            ? Math.max(0f, Math.min(1f, (s.remainTicks - (s.firework ? tickDelta : 0f)) / s.maxTicks))
                            : 0f;
                    drawTimerRing(s.stack, screen[0], screen[1], Math.max(0.65f, Math.min(1.05f, 8f / Math.max(1f, screen[2]))),
                            progress, Math.max(0f, s.remainTicks / 20f), s.colour);
                }
            }
            if (!tag.isEnabled() || !s.landed || (i > 0 && i < ownCount)) {
                continue;
            }
            double ty = s.entity != null ? s.entity.getBoundingBox().maxY + 0.45 : s.hy + 0.55;
            if (!FxOverlay.toScreen(s.hx, ty, s.hz, screen)) {
                continue;
            }
            drawTag(s, screen[0], screen[1], screen[2]);
        }

        // Dedicated screen-space timer circle when using a firework (e.g. elytra boost behind camera) or wither skull cooldown
        if (timerRing.isEnabled() && mc.player != null) {
            float cy = height * 0.5f + 42f;
            int count = 0;
            float fwBoost = activeBoostId >= 0 ? activeBoostRemain / Math.max(1f, activeBoostMax) : 0f;
            float fwCd = fireworks.isEnabled()
                    ? mc.player.getItemCooldownManager().getCooldownProgress(FIREWORK_ICON, tickDelta) : 0f;
            float skCd = witherSkulls.isEnabled()
                    ? mc.player.getItemCooldownManager().getCooldownProgress(WITHER_SKULL_ICON, tickDelta) : 0f;
            boolean showFw = fireworks.isEnabled() && (fwBoost > 0.01f || fwCd > 0.01f);
            boolean showSk = witherSkulls.isEnabled() && skCd > 0.01f;
            if (showFw) count++;
            if (showSk) count++;
            if (count > 0) {
                float gap = 40f;
                float startX = width * 0.5f - (count - 1) * gap * 0.5f;
                int idx = 0;
                if (showFw) {
                    float frac = fwBoost > 0.01f ? fwBoost : fwCd;
                    float sec = fwBoost > 0.01f ? activeBoostRemain / 20f : -1f;
                    drawTimerRing(activeBoostStack.isEmpty() ? FIREWORK_ICON : activeBoostStack,
                            startX + idx * gap, cy, 1.0f, frac, sec, 0xFFFF9F43);
                    idx++;
                }
                if (showSk) {
                    drawTimerRing(WITHER_SKULL_ICON, startX + idx * gap, cy, 1.0f, skCd, -1f, 0xFFA855F7);
                }
            }
        }
    }

    private void drawTimerRing(ItemStack stack, float cx, float cy, float k, float progress, float remainSec, int accent) {
        float r = 13.5f * k;
        float iconS = 14f * k;
        Render2D.circle(cx, cy, r + 2.5f * k, 0xB80B1018);
        Render2D.circleStroke(cx, cy, r, 2.2f * k, 0x38FFFFFF);
        float p = Math.max(0f, Math.min(1f, progress));
        float start = (float) (-Math.PI * 0.5);
        Render2D.arc(cx, cy, r, start, start + (float) (Math.PI * 2.0 * p), 2.5f * k, accent);
        Render2D.item(stack == null || stack.isEmpty() ? ARROW : stack, cx - iconS * 0.5f, cy - iconS * 0.5f, iconS);
        if (remainSec >= 0f) {
            String txt = String.format(Locale.ROOT, "%.1fs", remainSec);
            Render2D.text(txt, cx, cy + r + 7.5f * k, Fonts.TEXT_BOLD, 8.2f * k, accent, Render2D.CENTER);
        }
    }

    private static final net.minecraft.item.ItemStack ARROW = new net.minecraft.item.ItemStack(net.minecraft.item.Items.ARROW);
    private static final net.minecraft.item.ItemStack FIREWORK_ICON = new net.minecraft.item.ItemStack(net.minecraft.item.Items.FIREWORK_ROCKET);
    private static final net.minecraft.item.ItemStack WITHER_SKULL_ICON = new net.minecraft.item.ItemStack(net.minecraft.item.Items.WITHER_SKELETON_SKULL);

    private void drawTag(Sim s, float x, float y, float dist) {
        float k = Math.max(0.6f, Math.min(1.1f, 9f / Math.max(1f, dist)));
        boolean showIcon = tagInfo.isEnabled("Icon");
        StringBuilder top = new StringBuilder();
        if (tagInfo.isEnabled("Time")) {
            top.append(String.format(Locale.ROOT, "%.1fs", s.ticks / 20f));
        }
        if (tagInfo.isEnabled("Distance")) {
            double dx = s.hx - mc.player.getX();
            double dy = s.hy - mc.player.getY();
            double dz = s.hz - mc.player.getZ();
            if (!top.isEmpty()) {
                top.append("  ·  ");
            }
            top.append(String.format(Locale.ROOT, "%.1fm", Math.sqrt(dx * dx + dy * dy + dz * dz)));
        }
        String who = tagInfo.isEnabled("Thrower") ? s.thrower : "";
        if (top.isEmpty() && who.isEmpty() && !showIcon) {
            return;
        }
        float fs = 11f * k;
        float small = 9f * k;
        float pad = 6f * k;
        float iconS = showIcon ? 16f * k : 0f;
        boolean ring = timerRing.isEnabled() && (s.firework || s.witherSkull);
        float ringR = 10.5f * k;
        float lead = showIcon ? (ring ? ringR * 2f : iconS) : 0f;
        float tw = Math.max(top.isEmpty() ? 0f : Render2D.textWidth(top.toString(), Fonts.TEXT_BOLD, fs),
                who.isEmpty() ? 0f : Render2D.textWidth(who, Fonts.TEXT, small));
        float lines = (top.isEmpty() ? 0 : fs) + (who.isEmpty() ? 0 : small + 2f * k);
        float h = Math.max(lead, lines) + pad * 2f;
        float w = pad * 2f + lead + (tw > 0 ? (lead > 0 ? 5f * k : 0f) + tw : 0f);
        float bx = x - w / 2f;
        float by = y - h;
        int accent = s.colour;
        // the shared tag plate: the same look and material as the name tags
        Tags.plate(Render2D.canvas(), bx, by, w, h, k, accent, 1f);
        float cx = bx + pad;
        if (showIcon) {
            ItemStack icon = s.stack == null || s.stack.isEmpty() ? ARROW : s.stack;
            if (ring) {
                float rcx = cx + ringR;
                float rcy = by + h * 0.5f;
                float frac = s.maxTicks > 0 ? Math.max(0f, Math.min(1f, s.remainTicks / (float) s.maxTicks)) : 0f;
                Render2D.circleStroke(rcx, rcy, ringR, 2.0f * k, 0x38FFFFFF);
                float start = (float) (-Math.PI * 0.5);
                Render2D.arc(rcx, rcy, ringR, start, start + (float) (Math.PI * 2.0 * frac), 2.1f * k, accent);
                float innerIcon = 13f * k;
                Render2D.item(icon, rcx - innerIcon * 0.5f, rcy - innerIcon * 0.5f, innerIcon);
                cx += ringR * 2f + 5f * k;
            } else {
                Render2D.item(icon, cx, by + (h - iconS) / 2f, iconS);
                cx += iconS + 5f * k;
            }
        }
        float ly = by + (h - lines) / 2f;
        if (!top.isEmpty()) {
            Render2D.text(top.toString(), cx, ly + fs / 2f, Fonts.TEXT_BOLD, fs, Tags.textColor(), Render2D.LEFT);
            ly += fs + 2f * k;
        }
        if (!who.isEmpty()) {
            Render2D.text(who, cx, ly + small / 2f, Fonts.TEXT, small, Tags.dimColor(), Render2D.LEFT);
        }
        // a small stem down to the spot
        Render2D.line(x, by + h, x, y + 6f * k, 1.2f * k, ColorUtil.withAlpha(accent, 0.55f));
    }

    @Override
    protected void onDisable() {
        flyingSims.clear();
        drawn.clear();
        lifeMax.clear();
        pearlAlerts.clear();
        activeBoostId = -1;
        activeBoostRemain = 0f;
    }
}
