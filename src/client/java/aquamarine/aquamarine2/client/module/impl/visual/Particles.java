package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.combat.TotemPops;
import aquamarine.aquamarine2.client.render.fx.FxEvents;
import aquamarine.aquamarine2.client.render.fx.Tubes;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Particle effects (part of Ambience): bursts on hits, under your steps and on jumps, the totem colours when an enemy
 * pops a totem, volumetric lightning striking what you hit, and 3D weather ({@link WeatherFx}).
 *
 * <p>Every particle is a little different: its size, spin, life, colour along the gradient and, with several types
 * on, its shape are picked at random, and they fly with drag, gravity and a bounce off the floor they came from.
 */
public final class Particles extends VisualModule implements FxEvents.Listener {
    private static Particles instance;

    private static final List<String> TYPES = List.of("Stars", "Hearts", "Sparks", "Orbs", "Snowflakes", "Embers",
            "Petals", "Shards", "Bubbles", "Lightning", "Crosses", "Spikes");

    private final MultiSetting types = add(new MultiSetting("Types", TYPES, "Stars", "Sparks")
            .describe("Several on: every particle picks one at random. Lightning: a bolt strikes the target"));
    private final MultiSetting triggers = add(new MultiSetting("Triggers", List.of("Hits", "Walking", "Jumps", "In world"), "Hits")
            .describe("Hits: bursts out of what gets hurt. Walking: a few under your steps. Jumps: a ring as you take off. "
                    + "In world: ambient particles drift around you wherever you are"));
    private final ModeSetting trigger = add(new ModeSetting("Hit source", "My hits", "My hits", "Any damage")
            .describe("My hits: only entities you hit. Any damage: every hurt entity nearby")
            .visibleWhen(() -> triggers.isEnabled("Hits")));
    private final NumberSetting amount = add(new NumberSetting("Amount", 14, 2, 40, 1)
            .describe("Particles per hit")
            .visibleWhen(() -> triggers.isEnabled("Hits")));
    private final NumberSetting stepAmount = add(new NumberSetting("Step amount", 3, 1, 12, 1)
            .describe("Particles per step")
            .visibleWhen(() -> triggers.isEnabled("Walking")));
    private final NumberSetting jumpAmount = add(new NumberSetting("Jump amount", 16, 4, 40, 1)
            .describe("Particles in the take-off ring")
            .visibleWhen(() -> triggers.isEnabled("Jumps")));
    private final NumberSetting worldAmount = add(new NumberSetting("World amount", 30, 5, 100, 1).suffix("%")
            .describe("How many ambient particles drift around you in the world")
            .visibleWhen(() -> triggers.isEnabled("In world")));
    private final NumberSetting particleBudget = add(new NumberSetting("Particle budget", 512, 64, 1024, 64)
            .describe("Maximum live particles; during combat fewer are drawn to keep frame time predictable"));
    private final NumberSetting size = add(new NumberSetting("Size", 0.22, 0.08, 0.6, 0.01).suffix(" bl"));
    private final NumberSetting randomness = add(new NumberSetting("Randomness", 60, 0, 100, 1).suffix("%")
            .describe("How much size, speed, spin and life differ between particles"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.3, 2.5, 0.05).suffix("x"));
    private final NumberSetting life = add(new NumberSetting("Life", 1.4, 0.4, 4.0, 0.1).suffix(" s"));
    private final BoolSetting physics = add(new BoolSetting("Gravity", true)
            .describe("Particles fall and bounce off the ground; off: they float away"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true).describe("Additive light with a soft bloom"));
    private final NumberSetting boltSize = add(new NumberSetting("Lightning thickness", 1.0, 0.4, 2.5, 0.05).suffix("x")
            .visibleWhen(() -> types.isEnabled("Lightning")));
    private final BoolSetting fromTotem = add(new BoolSetting("From totem", true)
            .describe("When an enemy pops a totem, a fountain of particles in the vanilla totem colours bursts out "
                    + "of them; the vanilla totem particles are hidden"));
    private final BoolSetting rain = add(new BoolSetting("3D rain", false)
            .describe("Real 3D raindrops that bend the light behind them and splash on the ground, in place of the "
                    + "flat vanilla rain; snow in cold biomes"));
    private final NumberSetting rainAmount = add(new NumberSetting("Rain amount", 60, 5, 100, 1).suffix("%")
            .visibleWhen(rain::isEnabled));
    private final NumberSetting dropLength = add(new NumberSetting("Drop length", 1.0, 0.4, 2.0, 0.05).suffix("x")
            .visibleWhen(rain::isEnabled));
    private final NumberSetting windSetting = add(new NumberSetting("Rain wind", 25, 0, 100, 1).suffix("%")
            .describe("Drops lean and drift a little with the wind; they never fly sideways")
            .visibleWhen(rain::isEnabled));
    private final BoolSetting splashes = add(new BoolSetting("Splashes", true)
            .visibleWhen(rain::isEnabled));

    private static final int MAX = 1024;
    private final double[] pos = new double[MAX * 3];
    private final double[] vel = new double[MAX * 3];
    private final double[] floor = new double[MAX];
    private final float[] rot = new float[MAX * 2];
    private final float[] age = new float[MAX * 3];
    private final int[] kind = new int[MAX];
    private final int[] colour = new int[MAX];
    /** Always falls (splash droplets, totem glitter) whatever the gravity setting. */
    private final boolean[] heavy = new boolean[MAX];
    private final boolean[] hover = new boolean[MAX];
    /** Collision cache per particle: the block last looked up and its box (min > max = empty). */
    private final long[] cell = new long[MAX];
    private final float[] box = new float[MAX * 6];
    private int count;
    private long lastFrame;
    private final Random random = new Random();

    private final List<Bolt> bolts = new ArrayList<>();

    // world ambient particles (in-world trigger)
    private double worldTimer;
    private double worldX;
    private double worldY;
    private double worldZ;

    // walking / jumping
    private double stepX;
    private double stepZ;
    private boolean wasOnGround = true;

    public Particles() {
        super("Particles", "Particles on hits, steps, jumps and totem pops, lightning and 3D rain");
        instance = this;
        FxEvents.register(this);
        TotemPops.listen(this::onTotem);
        WorldFx.register(WeatherFx.INSTANCE);
    }

    static Particles instance() {
        return instance;
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled();
    }

    @Override
    protected void onDisable() {
        count = 0;
        bolts.clear();
    }

    /** The vanilla totem particles are hidden while ours replace them. */
    public static boolean hidesVanillaTotem() {
        Particles self = instance;
        return self != null && self.isEnabled() && self.fromTotem.isEnabled();
    }

    // ================================================================== weather settings (read by WeatherFx)

    boolean rainOn() {
        return isEnabled() && rain.isEnabled();
    }

    float rainAmount() {
        return rainAmount.getFloat() / 100f;
    }

    float dropLength() {
        return dropLength.getFloat();
    }

    float rainWind() {
        return windSetting.getFloat() / 100f;
    }

    boolean splashesOn() {
        return splashes.isEnabled();
    }

    // ================================================================== triggers

    @Override
    public void onDamage(LivingEntity entity, float damage, boolean ours) {
        if (!canSpawn() || !triggers.isEnabled("Hits") || entity == mc.player || trigger.is("My hits") && !ours) {
            return;
        }
        burst(entity);
    }

    private void onTotem(Entity entity) {
        if (!isEnabled() || !fromTotem.isEnabled() || entity == mc.player || mc.world == null || !canSpawn()) {
            return;
        }
        // a burst in every direction (a sphere, not a fountain): glowing crosses and four-pointed spikes in the
        // vanilla totem colours, slowed by the air and sinking gently as they fade
        double cx = entity.getX();
        double cy = entity.getY() + entity.getHeight() * 0.55;
        double cz = entity.getZ();
        for (int i = 0; i < 64; i++) {
            int p = slot();
            double u = random.nextDouble() * 2 - 1;
            double a = random.nextDouble() * Math.PI * 2;
            double ring = Math.sqrt(1 - u * u);
            double dx = Math.cos(a) * ring;
            double dy = u;
            double dz = Math.sin(a) * ring;
            double v = 0.14 + random.nextDouble() * 0.26;
            set(p, cx + dx * 0.25, cy + dy * entity.getHeight() * 0.3, cz + dz * 0.25, dx * v, dy * v, dz * v,
                    entity.getY() + 0.05);
            age[p * 3 + 1] = 1.0f + random.nextFloat() * 1.2f;
            age[p * 3 + 2] = 0.4f + random.nextFloat() * 0.5f;
            kind[p] = random.nextInt(2) == 0 ? WorldFx.CROSS : WorldFx.SPIKE;
            rot[p * 2] = random.nextFloat() * 6.28f;
            rot[p * 2 + 1] = (random.nextFloat() - 0.5f) * 2.4f;
            colour[p] = totemColour();
            heavy[p] = true;
        }
    }

    /** The vanilla totem palette: mostly greens, now and then a yellow. */
    private int totemColour() {
        float r;
        float g;
        float b;
        float k = random.nextFloat();
        if (random.nextInt(4) == 0) {
            r = 0.6f + k * 0.2f;
            g = 0.6f + k * 0.3f;
            b = k * 0.2f;
        } else {
            r = 0.1f + k * 0.2f;
            g = 0.4f + k * 0.3f;
            b = k * 0.2f;
        }
        return 0xFF000000 | ((int) (r * 255f) << 16) | ((int) (g * 255f) << 8) | (int) (b * 255f);
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null) {
            return;
        }
        if (!canSpawn()) {
            // the window is minimised (or the frame froze): the game still ticks, but nobody sees the particles -
            // drop them instead of piling up thousands that all show (and eat the fps) when you come back
            clearAll();
            stepX = player.getX();
            stepZ = player.getZ();
            wasOnGround = player.isOnGround();
            worldTimer = 0f;
            return;
        }
        boolean onGround = player.isOnGround();
        if (triggers.isEnabled("Walking") && onGround && !player.isSneaking()) {
            double dx = player.getX() - stepX;
            double dz = player.getZ() - stepZ;
            if (dx * dx + dz * dz > 0.85 * 0.85) {
                stepX = player.getX();
                stepZ = player.getZ();
                steps(player);
            }
        } else if (!onGround) {
            stepX = player.getX();
            stepZ = player.getZ();
        }
        if (triggers.isEnabled("Jumps") && wasOnGround && !onGround && player.getVelocity().y > 0.2) {
            jumpRing(player);
        }
        // ambient particles that drift around you wherever you are
        if (triggers.isEnabled("In world")) {
            worldX = player.getX();
            worldY = player.getY();
            worldZ = player.getZ();
            double rate = worldAmount.getFloat() / 100f * 6f; // particles per second
            worldTimer += dtSeconds(player);
            if (worldTimer > 1f / Math.max(0.5f, rate)) {
                worldTimer = 0f;
                spawnWorld(player);
            }
        }
        wasOnGround = onGround;
    }

    /** Particles only spawn while the world is being drawn. */
    private boolean canSpawn() {
        return WorldFx.worldVisible() && !mc.getWindow().isMinimized();
    }

    private void clearAll() {
        count = 0;
        bolts.clear();
        lastFrame = 0L;
    }

    /** Seconds since the last tick (the tick runs at ~20 Hz, so one tick is ~0.05 s). */
    private static double dtSeconds(Entity e) {
        return 0.05;
    }

    /** One ambient particle drifting near the player, drawn like a burst particle but with no target. */
    private void spawnWorld(Entity player) {
        int n = 1 + random.nextInt(2);
        for (int i = 0; i < n; i++) {
            int p = slot();
            double a = random.nextDouble() * Math.PI * 2;
            double r = 1.2 + random.nextDouble() * 2.4;
            double x = worldX + Math.cos(a) * r;
            double z = worldZ + Math.sin(a) * r;
            double y = worldY + 0.2 + random.nextDouble() * player.getHeight() * 1.2;
            double v = 0.01 + random.nextDouble() * 0.03;
            set(p, x, y, z, Math.cos(a) * v, 0.01 + random.nextDouble() * 0.05, Math.sin(a) * v, worldY + 0.02);
            // ambient particles live longer, drift gently and float in the air around the player
            hover[p] = true;
            age[p * 3 + 1] = life.getFloat() * 1.8f * jitter(0.5f);
            age[p * 3 + 2] = jitter(0.7f);
        }
    }

    private void steps(Entity player) {
        int n = stepAmount.getInt();
        float sp = speed.getFloat();
        for (int i = 0; i < n; i++) {
            int p = slot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = (0.01 + random.nextDouble() * 0.03) * sp;
            set(p, player.getX() + Math.cos(a) * 0.25, player.getY() + 0.05, player.getZ() + Math.sin(a) * 0.25,
                    Math.cos(a) * v, 0.04 + random.nextDouble() * 0.06 * sp, Math.sin(a) * v, player.getY() + 0.02);
            age[p * 3 + 1] *= 0.6f;
            age[p * 3 + 2] *= 0.6f;
        }
    }

    private void jumpRing(Entity player) {
        int n = jumpAmount.getInt();
        float sp = speed.getFloat();
        double phase = random.nextDouble() * Math.PI * 2;
        for (int i = 0; i < n; i++) {
            int p = slot();
            double a = phase + i * Math.PI * 2 / n + (random.nextDouble() - 0.5) * 0.3;
            double v = (0.07 + random.nextDouble() * 0.04) * sp;
            set(p, player.getX() + Math.cos(a) * 0.3, player.getY() + 0.05, player.getZ() + Math.sin(a) * 0.3,
                    Math.cos(a) * v, 0.02 + random.nextDouble() * 0.04, Math.sin(a) * v, player.getY() + 0.02);
            age[p * 3 + 1] *= 0.7f;
            age[p * 3 + 2] *= 0.75f;
        }
    }

    private void burst(Entity entity) {
        if (types.isEnabled("Lightning")) {
            strike(entity);
            if (types.get().size() == 1) {
                return;
            }
        }
        int n = amount.getInt();
        double cx = entity.getX();
        double cy = entity.getY() + entity.getHeight() * 0.6;
        double cz = entity.getZ();
        float sp = speed.getFloat();
        for (int i = 0; i < n; i++) {
            int p = slot();
            double yaw = random.nextDouble() * Math.PI * 2;
            double up = 0.15 + random.nextDouble() * 0.8;
            double v = (0.05 + random.nextDouble() * 0.12) * sp * jitter(0.5f);
            set(p, cx + (random.nextDouble() - 0.5) * entity.getWidth(),
                    cy + (random.nextDouble() - 0.5) * entity.getHeight() * 0.5,
                    cz + (random.nextDouble() - 0.5) * entity.getWidth(),
                    Math.cos(yaw) * v, up * v * 1.6, Math.sin(yaw) * v, entity.getY() + 0.05);
        }
    }

    /** A random factor around 1, as wide as the randomness setting allows. */
    private float jitter(float range) {
        float r = randomness.getFloat() / 100f * range;
        return 1f + (random.nextFloat() * 2f - 1f) * r;
    }

    private int slot() {
        int limit = Math.max(64, Math.min(MAX, particleBudget.getInt()));
        int p = count < limit ? count++ : random.nextInt(limit);
        cell[p] = Long.MIN_VALUE;
        return p;
    }

    private void set(int p, double x, double y, double z, double vx, double vy, double vz, double floorY) {
        pos[p * 3] = x;
        pos[p * 3 + 1] = y;
        pos[p * 3 + 2] = z;
        vel[p * 3] = vx;
        vel[p * 3 + 1] = vy;
        vel[p * 3 + 2] = vz;
        floor[p] = floorY;
        rot[p * 2] = random.nextFloat() * 6.283f;
        rot[p * 2 + 1] = (random.nextFloat() - 0.5f) * 8f * jitter(0.9f);
        age[p * 3] = 0f;
        age[p * 3 + 1] = life.getFloat() * jitter(0.45f);
        age[p * 3 + 2] = Math.max(0.25f, jitter(0.6f));
        kind[p] = pickShape();
        colour[p] = gradient(random.nextFloat());
        heavy[p] = false;
        hover[p] = false;
    }

    private int pickShape() {
        List<String> on = new ArrayList<>(4);
        for (String type : TYPES) {
            if (!type.equals("Lightning") && types.isEnabled(type)) {
                on.add(type);
            }
        }
        if (on.isEmpty()) {
            return WorldFx.SPARK;
        }
        return switch (on.get(random.nextInt(on.size()))) {
            case "Hearts" -> WorldFx.HEART;
            case "Sparks" -> WorldFx.SPARK;
            case "Orbs" -> WorldFx.ORB;
            case "Snowflakes" -> WorldFx.FLAKE;
            case "Embers" -> WorldFx.EMBER;
            case "Petals" -> random.nextInt(3) == 0 ? WorldFx.BLOSSOM : WorldFx.PETAL;
            case "Shards" -> WorldFx.DIAMOND;
            case "Bubbles" -> WorldFx.BUBBLE;
            case "Crosses" -> WorldFx.CROSS;
            case "Spikes" -> WorldFx.SPIKE;
            default -> WorldFx.STAR;
        };
    }

    // ================================================================== lightning

    /** A bolt: a jagged main channel from the sky to the target and a few branches, struck at once. */
    private static final class Bolt {
        final List<double[]> channels = new ArrayList<>();
        final List<Integer> counts = new ArrayList<>();
        final double x;
        final double y;
        final double z;
        float age;
        final float life = 0.75f;
        final float seed;

        Bolt(double x, double y, double z, float seed) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.seed = seed;
        }
    }

    private void strike(Entity target) {
        double tx = target.getX();
        double ty = target.getY() + target.getHeight() * 0.55;
        double tz = target.getZ();
        Bolt bolt = new Bolt(tx, target.getY(), tz, random.nextFloat());
        double sx = tx + (random.nextDouble() - 0.5) * 7;
        double sy = ty + 14 + random.nextDouble() * 9;
        double sz = tz + (random.nextDouble() - 0.5) * 7;
        double rough = 1.2 + random.nextDouble() * 0.9;
        double[] main = channel(sx, sy, sz, tx, ty, tz, 6, rough);
        bolt.channels.add(main);
        bolt.counts.add(main.length / 3);
        int branches = 2 + random.nextInt(4);
        int n = main.length / 3;
        for (int b = 0; b < branches; b++) {
            int at = 3 + random.nextInt(Math.max(1, n - 8));
            double bx = main[at * 3];
            double by = main[at * 3 + 1];
            double bz = main[at * 3 + 2];
            double len = (sy - ty) * (0.14 + random.nextDouble() * 0.28);
            double a = random.nextDouble() * Math.PI * 2;
            // a second fork sometimes splits the branch again
            int levels = random.nextInt(2) == 0 ? 5 : 4;
            double[] branch = channel(bx, by, bz, bx + Math.cos(a) * len * 0.7, by - len, bz + Math.sin(a) * len * 0.7,
                    levels, 0.7 + random.nextDouble() * 0.6);
            bolt.channels.add(branch);
            bolt.counts.add(branch.length / 3);
        }
        bolts.add(bolt);
        if (bolts.size() > 8) {
            bolts.remove(0);
        }
        // a spray of sparks where it lands: varied colour (white-hot to violet) and speed
        for (int i = 0; i < 22; i++) {
            int p = slot();
            double a = random.nextDouble() * Math.PI * 2;
            double up = random.nextDouble();
            double v = (0.06 + random.nextDouble() * 0.2) * (0.6f + up);
            set(p, tx + (random.nextDouble() - 0.5) * 0.4, ty + (random.nextDouble() - 0.5) * 0.3,
                    tz + (random.nextDouble() - 0.5) * 0.4, Math.cos(a) * v, 0.08 + up * 0.3, Math.sin(a) * v,
                    target.getY() + 0.05);
            kind[p] = random.nextInt(3) == 0 ? WorldFx.CROSS : WorldFx.SPARK;
            // hot white core fading to cool blue/violet at the edges
            float k = random.nextFloat();
            colour[p] = 0xFF000000 | ((int) ((0.9f + 0.1f * k) * 255f) << 16)
                    | ((int) ((0.9f + 0.1f * k) * 255f) << 8) | (int) ((0.95f + 0.05f * k) * 255f);
            if (k > 0.5f) {
                colour[p] = 0xFF8FA6FF;
            }
            age[p * 3 + 1] = 0.4f + random.nextFloat() * 0.6f;
            heavy[p] = true;
        }
    }

    /** Midpoint displacement: a jagged line with {@code 2^levels + 1} points. */
    private double[] channel(double x0, double y0, double z0, double x1, double y1, double z1, int levels, double rough) {
        int n = (1 << levels) + 1;
        double[] p = new double[n * 3];
        p[0] = x0;
        p[1] = y0;
        p[2] = z0;
        p[(n - 1) * 3] = x1;
        p[(n - 1) * 3 + 1] = y1;
        p[(n - 1) * 3 + 2] = z1;
        double len = Math.sqrt((x1 - x0) * (x1 - x0) + (y1 - y0) * (y1 - y0) + (z1 - z0) * (z1 - z0));
        double offset = len * 0.12 * rough;
        for (int step = n - 1; step > 1; step /= 2) {
            for (int i = 0; i + step < n; i += step) {
                int m = i + step / 2;
                for (int k = 0; k < 3; k++) {
                    p[m * 3 + k] = (p[i * 3 + k] + p[(i + step) * 3 + k]) * 0.5
                            + (random.nextDouble() - 0.5) * offset * (k == 1 ? 0.5 : 1.0);
                }
            }
            offset *= 0.55;
        }
        return p;
    }

    private void renderBolts(float dt, boolean combat) {
        while (bolts.size() > (combat ? 2 : 5)) {
            bolts.remove(0);
        }
        float thick = boltSize.getFloat();
        for (int b = bolts.size() - 1; b >= 0; b--) {
            Bolt bolt = bolts.get(b);
            bolt.age += dt;
            if (bolt.age >= bolt.life) {
                bolts.remove(b);
                continue;
            }
            float t = bolt.age;
            // full brightness at once, a dip and a re-strike like real lightning, then a quick fade
            float bright;
            if (t < 0.07f) {
                bright = 1f;
            } else if (t < 0.12f) {
                bright = 0.25f;
            } else if (t < 0.2f) {
                bright = 0.95f;
            } else {
                float k = (t - 0.2f) / (bolt.life - 0.2f);
                bright = (1f - k) * (1f - k) * (0.8f + 0.2f * (float) Math.sin(t * 90f + bolt.seed * 20f));
            }
            final float a = bright;
            for (int ch = 0; ch < bolt.channels.size(); ch++) {
                final int c = ch;
                double[] pts = bolt.channels.get(c);
                int n = bolt.counts.get(c);
                float w = (c == 0 ? 0.045f : 0.025f) * thick;
                // a white-hot core in a wide violet-blue glow; the bloom pass spreads it with no seams
                WorldFx.glow(2.2f);
                Tubes.tube(pts, n, false, w, 6, k -> alpha(0xFFF4F8FF, a * (c == 0 ? 1f : 0.85f - 0.4f * k)), false);
                WorldFx.glow(1.4f);
                Tubes.tube(pts, n, false, w * 3.2f, 8, k -> alpha(0xFF8FA6FF, a * 0.32f * (c == 0 ? 1f : 0.7f - 0.4f * k)),
                        false);
                WorldFx.glow(0f);
            }
            WorldFx.ground(true, WorldFx.LIGHT_POOL, bolt.x, bolt.y + 0.03, bolt.z, 4.5f, 0f, alpha(0xFFB9C8FF, 0.6f * a));
        }
    }

    // ================================================================== render

    @Override
    public boolean fxActive() {
        return super.fxActive() && (count > 0 || !bolts.isEmpty());
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.nanoTime();
        // lifetimes run on real time (a stall or a minimised window must not keep particles alive), the motion on a
        // clamped step so a long frame does not throw them through walls
        float real = lastFrame == 0L ? 0f : Math.min(5f, Math.max(WorldFx.frameSeconds(), 0f));
        float dt = Math.min(0.1f, real);
        lastFrame = now;
        int cap = Math.max(64, Math.min(MAX, particleBudget.getInt()));
        if (count > cap) {
            int keepFrom = count - cap;
            for (int i = 0; i < cap; i++) {
                copy(keepFrom + i, i);
            }
            count = cap;
        }
        boolean combat = FxEvents.target(700L) != null;
        int renderBudget = cap;
        float frameSeconds = WorldFx.frameSeconds();
        if (frameSeconds > 0.045f) {
            renderBudget = Math.max(64, renderBudget / 3);
        } else if (frameSeconds > 0.03f) {
            renderBudget = Math.max(64, renderBudget / 2);
        }
        if (combat) {
            renderBudget = Math.min(renderBudget, 192);
        }
        int renderFrom = Math.max(0, count - renderBudget);
        renderBolts(real, combat);
        // physics in 20 Hz units so the speeds read like Minecraft's
        float k = dt * 20f;
        double drag = Math.pow(0.94, k);
        boolean gravityOn = physics.isEnabled();
        float base = size.getFloat();
        boolean additive = glow.isEnabled();
        if (additive) {
            WorldFx.glow(0.8f);
        }
        for (int i = 0; i < count; i++) {
            age[i * 3] += real;
            if (age[i * 3] >= age[i * 3 + 1]) {
                // swap-remove
                count--;
                copy(count, i);
                i--;
                continue;
            }
            int j = i * 3;
            boolean gravity = gravityOn || heavy[i];
            boolean isHover = hover[i];
            int kd = kind[i];
            if (isHover) {
                // ambient particles float: a gentle bobbing instead of falling, a little sideways drift
                vel[j + 1] = (float) (vel[j + 1] + (Math.sin(age[i * 3] * 1.5 + i) * 0.0008 + 0.0015) * k);
                vel[j] *= drag;
                vel[j + 1] *= drag;
                vel[j + 2] *= drag;
                pos[j] += vel[j] * k;
                pos[j + 1] += vel[j + 1] * k;
                pos[j + 2] += vel[j + 2] * k;
                rot[i * 2] += rot[i * 2 + 1] * dt;
                float t = age[i * 3] / age[i * 3 + 1];
                float fade = t < 0.08f ? t / 0.08f : 1f - Math.max(0f, (t - 0.55f) / 0.45f);
                float sz = base * age[i * 3 + 2] * (1f - 0.35f * t);
                int c = alpha(colour[i], fade);
                if (i < renderFrom) {
                    continue;
                }
                if (kd == WorldFx.SPARK) {
                    double len = 2.5 * sz;
                    double vx = vel[j];
                    double vy = vel[j + 1];
                    double vz = vel[j + 2];
                    double l = Math.sqrt(vx * vx + vy * vy + vz * vz) + 1e-4;
                    WorldFx.streak(true, WorldFx.SPARK, pos[j], pos[j + 1], pos[j + 2],
                            pos[j] - vx / l * len, pos[j + 1] - vy / l * len, pos[j + 2] - vz / l * len,
                            sz, alpha(c, 0.75f * fade), 0);
                } else if (kd == WorldFx.BUBBLE) {
                    WorldFx.refract(true);
                    WorldFx.param(0f, age[i * 3 + 2] * 37f, 1f);
                    WorldFx.billboard(false, kd, pos[j], pos[j + 1], pos[j + 2], sz, 0f, c);
                    WorldFx.resetParam();
                    WorldFx.refract(false);
                } else {
                    WorldFx.param(1f, age[i * 3 + 2] * 97f, 1f);
                    WorldFx.billboard(true, WorldFx.GLOW, pos[j], pos[j + 1], pos[j + 2], sz * 2.4f, 0f,
                            alpha(c, 0.5f * fade));
                    WorldFx.billboard(true, kd, pos[j], pos[j + 1], pos[j + 2], sz * 0.7f, rot[i * 2],
                            alpha(c, 0.85f * fade));
                    WorldFx.resetParam();
                }
                continue;
            }
            if (gravity) {
                // light things (petals, bubbles, embers) sink or rise slowly instead of dropping
                double g = kd == WorldFx.PETAL || kd == WorldFx.BLOSSOM ? 0.006
                        : kd == WorldFx.BUBBLE ? -0.004 : kd == WorldFx.EMBER ? -0.002 : heavy[i] ? 0.012 : 0.035;
                vel[j + 1] -= g * k;
            } else {
                vel[j + 1] += 0.004 * k;
            }
            if (kd == WorldFx.PETAL || kd == WorldFx.BLOSSOM) {
                // petals flutter side to side as they fall
                double flutter = Math.sin(age[i * 3] * 5.0 + i) * 0.004 * k;
                vel[j] += flutter;
                vel[j + 2] -= flutter * 0.6;
            }
            vel[j] *= drag;
            vel[j + 1] *= gravity ? 1.0 : drag;
            vel[j + 2] *= drag;
            pos[j] += vel[j] * k;
            pos[j + 1] += vel[j + 1] * k;
            pos[j + 2] += vel[j + 2] * k;
            if (gravity && pos[j + 1] < floor[i]) {
                pos[j + 1] = floor[i];
                vel[j + 1] = -vel[j + 1] * 0.45;
                vel[j] *= 0.7;
                vel[j + 2] *= 0.7;
                rot[i * 2 + 1] *= 0.6f;
            }
            // bounce off solid blocks: nudge out of the block we are inside and reflect the velocity
            if (mc.world != null) {
                double nx = pos[j] + vel[j] * k * 1.5;
                double nz = pos[j + 2] + vel[j + 2] * k * 1.5;
                if (blockSolid(i, nx, pos[j + 1], nz)) {
                    if (Math.abs(vel[j]) > Math.abs(vel[j + 2])) {
                        vel[j] = -vel[j] * 0.4f;
                    } else {
                        vel[j + 2] = -vel[j + 2] * 0.4f;
                    }
                    vel[j] *= 0.7;
                    vel[j + 2] *= 0.7;
                    rot[i * 2 + 1] *= 0.5f;
                }
            }
            rot[i * 2] += rot[i * 2 + 1] * dt;
            float t = age[i * 3] / age[i * 3 + 1];
            float fade = t < 0.08f ? t / 0.08f : 1f - Math.max(0f, (t - 0.55f) / 0.45f);
            float s = base * age[i * 3 + 2] * (1f - 0.35f * t);
            int c = alpha(colour[i], fade);
            if (i < renderFrom) {
                continue;
            }
            if (kd == WorldFx.SPARK) {
                double len = 2.5 * s;
                double vx = vel[j];
                double vy = vel[j + 1];
                double vz = vel[j + 2];
                double l = Math.sqrt(vx * vx + vy * vy + vz * vz);
                if (l < 1e-4) {
                    vy = 1;
                    l = 1;
                }
                double ex = pos[j] - vx / l * len;
                double ey = pos[j + 1] - vy / l * len;
                double ez = pos[j + 2] - vz / l * len;
                WorldFx.streak(true, WorldFx.SPARK, ex, ey, ez, pos[j], pos[j + 1], pos[j + 2], s * 0.6f, c, c);
            } else if (kd == WorldFx.BUBBLE) {
                // a round glass bubble: the sphere lens bends the real frame behind it (refraction pass)
                WorldFx.refract(true);
                WorldFx.param(0f, age[i * 3 + 2] * 37f, 1f);
                WorldFx.billboard(false, kd, pos[j], pos[j + 1], pos[j + 2], s, 0f, c);
                WorldFx.resetParam();
                WorldFx.refract(false);
            } else {
                boolean add = additive || kd == WorldFx.GLOW || kd == WorldFx.ORB || kd == WorldFx.EMBER
                        || kd == WorldFx.SPARKLE || kd == WorldFx.SPIKE || kd == WorldFx.CROSS;
                WorldFx.billboard(add, kd, pos[j], pos[j + 1], pos[j + 2], s, rot[i * 2], c);
            }
        }
        WorldFx.glow(0f);
        if (count == 0 && bolts.isEmpty()) {
            lastFrame = 0L;
        }
    }

    /**
     * True if the point is inside a solid block's collision box. Looking a block up costs a chunk access and a shape
     * build, and with a thousand particles that was most of the module's frame time; so each particle remembers the
     * block it last asked about and its box, and only asks the world again when it crosses into another block.
     */
    private boolean blockSolid(int i, double x, double y, double z) {
        int bx = (int) Math.floor(x);
        int by = (int) Math.floor(y);
        int bz = (int) Math.floor(z);
        long key = BlockPos.asLong(bx, by, bz);
        int b = i * 6;
        if (cell[i] != key) {
            cell[i] = key;
            box[b] = 1f;
            box[b + 3] = 0f;
            BlockPos at = new BlockPos(bx, by, bz);
            BlockState state = mc.world.getBlockState(at);
            if (!state.isAir()) {
                VoxelShape shape = state.getCollisionShape(mc.world, at);
                if (!shape.isEmpty()) {
                    box[b] = (float) shape.getMin(Direction.Axis.X);
                    box[b + 1] = (float) shape.getMin(Direction.Axis.Y);
                    box[b + 2] = (float) shape.getMin(Direction.Axis.Z);
                    box[b + 3] = (float) shape.getMax(Direction.Axis.X);
                    box[b + 4] = (float) shape.getMax(Direction.Axis.Y);
                    box[b + 5] = (float) shape.getMax(Direction.Axis.Z);
                }
            }
        }
        if (box[b] > box[b + 3]) {
            return false;
        }
        double lx = x - bx;
        double ly = y - by;
        double lz = z - bz;
        return lx >= box[b] && lx <= box[b + 3] && ly >= box[b + 1] && ly <= box[b + 4]
                && lz >= box[b + 2] && lz <= box[b + 5];
    }

    private void copy(int from, int to) {
        if (from == to) {
            return;
        }
        System.arraycopy(pos, from * 3, pos, to * 3, 3);
        System.arraycopy(vel, from * 3, vel, to * 3, 3);
        System.arraycopy(age, from * 3, age, to * 3, 3);
        System.arraycopy(rot, from * 2, rot, to * 2, 2);
        floor[to] = floor[from];
        kind[to] = kind[from];
        colour[to] = colour[from];
        heavy[to] = heavy[from];
        hover[to] = hover[from];
        cell[to] = cell[from];
        System.arraycopy(box, from * 6, box, to * 6, 6);
    }

    /** A splash droplet from the weather: a tiny bead jumping off the ground. */
    void splashDroplet(double x, double y, double z) {
        int p = slot();
        double a = random.nextDouble() * Math.PI * 2;
        double v = 0.015 + random.nextDouble() * 0.03;
        pos[p * 3] = x;
        pos[p * 3 + 1] = y + 0.02;
        pos[p * 3 + 2] = z;
        vel[p * 3] = Math.cos(a) * v;
        vel[p * 3 + 1] = 0.06 + random.nextDouble() * 0.06;
        vel[p * 3 + 2] = Math.sin(a) * v;
        floor[p] = y;
        rot[p * 2] = 0f;
        rot[p * 2 + 1] = 0f;
        age[p * 3] = 0f;
        age[p * 3 + 1] = 0.3f + random.nextFloat() * 0.2f;
        age[p * 3 + 2] = 0.12f + random.nextFloat() * 0.1f;
        kind[p] = WorldFx.DROP;
        colour[p] = 0xFFCFE0F5;
        heavy[p] = true;
    }
}
