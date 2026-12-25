package zombie.client.module.impl.render;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.render.world.WetField;
import zombie.client.render.world.WetHeightmap;
import zombie.client.render.world.WetRipples;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

/**
 * A wet world after rain: open ground and walls turn dark and glossy, puddles reflect the scene and ripple under
 * raindrops and footsteps, leaves drip, steps and landings splash. The picture is a post pass over the world
 * ({@link zombie.client.render.world.WetGroundRenderer}); this module holds the settings, the column
 * heights around the player, the weather and the splash physics.
 */
public final class WetGround extends Module {
    private static WetGround instance;

    // ---- look
    private final ModeSetting weather = add(new ModeSetting("Weather", "Always", "Always", "After rain")
            .describe("Always: the world stays wet. After rain: it gets wet while it rains and slowly dries "
                    + "afterwards"));
    private final NumberSetting wetness = add(new NumberSetting("Wetness", 80, 0, 100, 1).suffix("%")
            .describe("How dark and glossy wet surfaces get"));
    private final NumberSetting spread = add(new NumberSetting("Puddle spread", 45, 0, 100, 1).suffix("%")
            .describe("How much of the open ground the puddles cover"));
    private final ModeSetting puddleSize = add(new ModeSetting("Puddle size", "Medium", "Small", "Medium", "Large")
            .describe("Size of single puddles"));
    private final BoolSetting walls = add(new BoolSetting("Wet walls", true)
            .describe("Walls open to the sky get wet too"));

    // ---- rain
    private final BoolSetting raindrops = add(new BoolSetting("Raindrops", false)
            .describe("Drops keep falling: rings run over the puddles and small splashes jump off the ground"));
    private final NumberSetting dropRate = add(new NumberSetting("Drop rate", 4, 1, 10, 1)
            .visibleWhen(() -> raindrops.isEnabled()));
    private final BoolSetting leafDrips = add(new BoolSetting("Leaf drips", true)
            .describe("Water drips from the underside of leaves"));

    // ---- physics
    private final BoolSetting physics = add(new BoolSetting("Water physics", true)
            .describe("Steps and jumps send rings over the puddles and splash water around"));
    private final BoolSetting particles = add(new BoolSetting("Particles", true)
            .describe("Show the wet-ground particles (raindrops, drips, splashes)"));
    private final BoolSetting sounds = add(new BoolSetting("Splash sounds", true)
            .describe("Quiet splashes for steps and landings in puddles")
            .visibleWhen(() -> physics.isEnabled()));
    private final BoolSetting others = add(new BoolSetting("Mobs and players", true)
            .describe("Other players and mobs splash too")
            .visibleWhen(() -> physics.isEnabled()));

    // ---- optimisation
    private final ModeSetting quality = add(new ModeSetting("Quality", "Medium", "Low", "Medium", "High", "Ultra")
            .describe("Reflection detail and how often the ground is re-read. Ultra also traces reflections on "
                    + "damp surfaces"));
    private final ModeSetting reflections = add(new ModeSetting("Reflections", "Screen space", "Screen space",
            "Sky only", "Off")
            .describe("Screen space: puddles mirror the world. Sky only: just the sky colour, the cheapest gloss"));
    private final NumberSetting radius = add(new NumberSetting("Radius", 64, 32, 128, 16)
            .describe("How far from you the ground is wet. Smaller is faster"));

    private final WetHeightmap heightmap = new WetHeightmap();
    private final Map<Entity, Stride> strides = new WeakHashMap<>();
    private final Random random = new Random();
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final List<Entity> walkers = new ArrayList<>();
    /** Wetness from the weather 0..1 (After rain). */
    private float weatherLevel;
    /** Fade-in after switching on 0..1. */
    private float appear;

    private static final class Stride {
        double x;
        double y;
        double z;
        double travelled;
        double fallSpeed;
        int airTicks;
        boolean onGround;
        boolean started;
    }

    public WetGround() {
        super("WetGround", "A wet world after rain: dark glossy ground, puddles with reflections, drops and splashes",
                Category.VISUALS);
        instance = this;
    }

    public static WetGround active() {
        zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
        if (amb == null || !amb.wetWorldActive()) {
            return null;
        }
        if (instance == null) {
            instance = new WetGround();
            instance.appear = 1f;
        }
        return instance;
    }

    /** Called every client tick by {@code Ambience.onTick()} so WetWorld integrates directly with 3D rain and storms. */
    public static void tickFromAmbience(zombie.client.module.impl.visual.Ambience amb, boolean rainingNow) {
        if (!amb.wetWorldActive()) {
            if (instance != null) {
                instance.heightmap.invalidate();
                instance.strides.clear();
                WetRipples.clear();
            }
            return;
        }
        if (instance == null) {
            instance = new WetGround();
        }
        instance.syncAndTick(amb, rainingNow);
    }

    private void syncAndTick(zombie.client.module.impl.visual.Ambience amb, boolean rainingNow) {
        ClientWorld world = mc.world;
        if (world == null || mc.player == null) {
            heightmap.invalidate();
            return;
        }
        weather.set(amb.wetAfterRain() ? "After rain" : "Always");
        wetness.set(amb.wetLevelPct());
        spread.set(amb.wetPuddlePct());
        puddleSize.set(amb.wetPuddleSize());
        walls.set(amb.wetWallsOn());
        raindrops.set(false); // 3D raindrops in WeatherFx now feed WetRipples directly!
        leafDrips.set(amb.wetLeafDripsOn());
        physics.set(amb.wetPhysicsOn());
        particles.set(amb.wetParticlesOn());
        sounds.set(amb.wetSoundsOn());
        others.set(amb.wetOthersOn());
        quality.set(amb.wetQuality());
        reflections.set(amb.wetReflections());
        radius.set(amb.wetRadius());

        appear = Math.min(1f, appear + 0.06f);
        boolean wetNow = rainingNow || world.getRainGradient(1f) > 0.2f;
        if (wetNow) {
            weatherLevel = Math.min(1f, weatherLevel + 1f / (20f * 8f));
        } else {
            weatherLevel = Math.max(0f, weatherLevel - 1f / (20f * 160f));
        }
        if (weather.is("After rain") && weatherLevel <= 0.001f && !wetNow) {
            return;
        }
        heightmap.update(world, mc.player.getX(), mc.player.getZ(), radius.getInt(), rowsPerTick());
        if (wetness() < 0.05f) {
            return;
        }
        if (leafDrips.isEnabled()) {
            spawnLeafDrips(world);
        }
        if (physics.isEnabled()) {
            tickPhysics(world);
        }
    }

    /** Public puddle depth lookup (0..1) so falling 3D raindrops splash aggressively inside WetWorld puddles. */
    public static float puddleAt(double x, double z) {
        WetGround self = instance;
        if (self == null) {
            return 0f;
        }
        return WetField.puddle(x, z, self.puddleShift(), self.puddleCoverage());
    }

    public static void tickFromAmbienceReset() {
        if (instance != null) {
            instance.heightmap.invalidate();
            instance.strides.clear();
            WetRipples.clear();
        }
    }

    @Override
    protected void onEnable() {
        appear = 0f;
    }

    @Override
    protected void onDisable() {
        heightmap.invalidate();
        strides.clear();
        WetRipples.clear();
    }

    // ================================================================== values for the pass

    public WetHeightmap heightmap() {
        return heightmap;
    }

    public float wetness() {
        float w = wetness.getFloat() / 100f * appear;
        return weather.is("Always") ? w : w * weatherLevel;
    }

    public float puddleCoverage() {
        return spread.getFloat() / 100f;
    }

    public int puddleShift() {
        return puddleSize.is("Small") ? 2 : puddleSize.is("Large") ? 4 : 3;
    }

    public float radius() {
        return radius.getFloat();
    }

    public int reflectionMode() {
        return reflections.is("Off") ? 0 : reflections.is("Sky only") ? 1 : 2;
    }

    public int traceSteps() {
        return switch (quality.get()) {
            case "Low" -> 12;
            case "High" -> 40;
            case "Ultra" -> 64;
            default -> 24;
        };
    }

    public boolean glossyTrace() {
        return quality.is("Ultra");
    }

    private int rowsPerTick() {
        return switch (quality.get()) {
            case "Low" -> 4;
            case "High" -> 16;
            case "Ultra" -> 32;
            default -> 8;
        };
    }

    public float rainRipples() {
        float rain = mc.world == null ? 0f : mc.world.getRainGradient(1f);
        return Math.max(raindrops.isEnabled() ? 0.55f + 0.05f * dropRate.getFloat() : 0f, rain);
    }

    public float walls() {
        return walls.isEnabled() ? 0.55f : 0f;
    }

    // ================================================================== tick

    @Override
    public void onTick() {
        ClientWorld world = mc.world;
        if (world == null || mc.player == null) {
            heightmap.invalidate();
            return;
        }
        appear = Math.min(1f, appear + 0.06f);
        if (world.getRainGradient(1f) > 0.2f) {
            weatherLevel = Math.min(1f, weatherLevel + 1f / (20f * 15f));
        } else {
            weatherLevel = Math.max(0f, weatherLevel - 1f / (20f * 150f));
        }
        if (weather.is("After rain") && weatherLevel <= 0.001f && world.getRainGradient(1f) <= 0.2f) {
            return;
        }
        heightmap.update(world, mc.player.getX(), mc.player.getZ(), radius.getInt(), rowsPerTick());
        if (wetness() < 0.05f) {
            return;
        }
        if (raindrops.isEnabled()) {
            spawnRaindrops(world);
        }
        if (leafDrips.isEnabled()) {
            spawnLeafDrips(world);
        }
        if (physics.isEnabled()) {
            tickPhysics(world);
        }
    }

    // ================================================================== particles

    private void spawnRaindrops(ClientWorld world) {
        if (!particles.isEnabled()) {
            return;
        }
        int count = dropRate.getInt() * 2;
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        for (int i = 0; i < count; i++) {
            double x = px + (random.nextDouble() * 2 - 1) * 14;
            double z = pz + (random.nextDouble() * 2 - 1) * 14;
            int bx = MathHelper.floor(x);
            int bz = MathHelper.floor(z);
            float top = heightmap.height(bx, bz);
            if (Float.isNaN(top)) {
                continue;
            }
            world.addParticleClient(ParticleTypes.RAIN, x, top + 0.02, z, 0, 0, 0);
        }
    }

    private void spawnLeafDrips(ClientWorld world) {
        if (!particles.isEnabled()) {
            return;
        }
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        for (int i = 0; i < 6; i++) {
            int bx = MathHelper.floor(px + (random.nextDouble() * 2 - 1) * 12);
            int bz = MathHelper.floor(pz + (random.nextDouble() * 2 - 1) * 12);
            if (heightmap.flag(bx, bz) != WetHeightmap.FLAG_LEAVES || random.nextFloat() > 0.45f) {
                continue;
            }
            int y = MathHelper.floor(heightmap.height(bx, bz)) - 1;
            int bottom = y;
            for (int k = 0; k < 8; k++) {
                BlockState below = world.getBlockState(cursor.set(bx, bottom - 1, bz));
                if (!below.isIn(BlockTags.LEAVES)) {
                    break;
                }
                bottom--;
            }
            if (!world.getBlockState(cursor.set(bx, bottom - 1, bz)).isAir()) {
                continue;
            }
            world.addParticleClient(ParticleTypes.DRIPPING_WATER, bx + 0.15 + random.nextDouble() * 0.7,
                    bottom - 0.05, bz + 0.15 + random.nextDouble() * 0.7, 0, 0, 0);
        }
    }

    // ================================================================== physics

    private void tickPhysics(ClientWorld world) {
        walkers.clear();
        walkers.add(mc.player);
        if (others.isEnabled()) {
            Box area = mc.player.getBoundingBox().expand(24, 8, 24);
            for (Entity entity : world.getOtherEntities(mc.player, area,
                    e -> e instanceof LivingEntity && !e.isSpectator() && e.isAlive())) {
                walkers.add(entity);
            }
        }
        for (Entity entity : walkers) {
            Stride s = strides.computeIfAbsent(entity, e -> new Stride());
            double x = entity.getX();
            double y = entity.getY();
            double z = entity.getZ();
            boolean ground = entity.isOnGround();
            if (s.started) {
                double dx = x - s.x;
                double dz = z - s.z;
                double dy = y - s.y;
                if (ground && !s.onGround && s.airTicks >= 3 && s.fallSpeed < -0.2) {
                    float strength = (float) MathHelper.clamp(0.5 + (-s.fallSpeed - 0.2) * 1.5, 0.5, 1.6);
                    land(world, entity, strength);
                    s.travelled = 0;
                } else if (ground && !entity.isSneaking()) {
                    double h = Math.sqrt(dx * dx + dz * dz);
                    if (h > 0.02 && h < 2.0) {
                        s.travelled += h;
                        if (s.travelled > 0.72) {
                            s.travelled = 0;
                            step(world, entity, dx / h, dz / h, h);
                        }
                    }
                }
                s.fallSpeed = dy;
            }
            s.airTicks = ground ? 0 : s.airTicks + 1;
            s.onGround = ground;
            s.x = x;
            s.y = y;
            s.z = z;
            s.started = true;
        }
        strides.keySet().removeIf(Entity::isRemoved);
    }

    /** Puddle depth under a position, or -1 when it is not a wet surface open to the sky. */
    private float wetAt(double x, double y, double z) {
        int bx = MathHelper.floor(x);
        int bz = MathHelper.floor(z);
        float top = heightmap.height(bx, bz);
        float flag = heightmap.flag(bx, bz);
        if (Float.isNaN(top) || flag == WetHeightmap.FLAG_FLUID || flag == WetHeightmap.FLAG_UNKNOWN
                || y < top - 0.65 || y > top + 0.2) {
            return -1f;
        }
        if (flag == WetHeightmap.FLAG_LEAVES) {
            return 0f;
        }
        return WetField.puddle(x, z, puddleShift(), puddleCoverage()) * Math.min(1f, wetness() * 1.25f);
    }

    private void step(ClientWorld world, Entity entity, double dirX, double dirZ, double speed) {
        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();
        float puddle = wetAt(x, y, z);
        if (puddle < 0f) {
            return;
        }
        boolean inPuddle = puddle > 0.3f;
        WetRipples.add(x, z, inPuddle ? 0.45f + 0.35f * puddle : 0.25f);
        zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
        if (amb != null && amb.walkSplashOn()) {
            // Smooth custom droplets + expanding ring (far prettier than vanilla square SPLASH particles)
            amb.puddleStepSplash(x, y, z, dirX, dirZ, speed, puddle, entity.isSprinting());
        } else {
            int count = particles.isEnabled()
                    ? (inPuddle ? 2 + random.nextInt(3) + (speed > 0.25 ? 2 : 0) : (random.nextFloat() < 0.35f ? 1 : 0)) : 0;
            for (int i = 0; i < count; i++) {
                double a = random.nextDouble() * Math.PI * 2;
                double sp = 0.03 + random.nextDouble() * 0.06;
                world.addParticleClient(ParticleTypes.SPLASH, x + Math.cos(a) * 0.2, y + 0.05, z + Math.sin(a) * 0.2,
                        Math.cos(a) * sp + dirX * speed * 0.25, 0, Math.sin(a) * sp + dirZ * speed * 0.25);
            }
        }
        if (inPuddle && sounds.isEnabled()) {
            boolean self = entity == mc.player;
            world.playSoundClient(x, y, z, SoundEvents.ENTITY_PLAYER_SWIM,
                    self ? SoundCategory.PLAYERS : SoundCategory.NEUTRAL,
                    (self ? 0.07f : 0.04f) + 0.05f * puddle, 1.45f + random.nextFloat() * 0.35f, false);
        }
    }

    private void land(ClientWorld world, Entity entity, float strength) {
        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();
        float puddle = wetAt(x, y, z);
        if (puddle < 0f) {
            return;
        }
        WetRipples.add(x, z, strength * (0.55f + 0.45f * puddle));
        zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
        if (amb != null && amb.walkSplashOn()) {
            amb.puddleStepSplash(x, y, z, 0, 0, strength * 0.7, puddle, true);
        } else {
            int count = particles.isEnabled() ? (int) (5 + 16 * strength * (0.25f + puddle)) : 0;
            for (int i = 0; i < count; i++) {
                double a = (i + random.nextDouble() * 0.6) / count * Math.PI * 2;
                double sp = (0.06 + random.nextDouble() * 0.12) * strength;
                world.addParticleClient(ParticleTypes.SPLASH, x + Math.cos(a) * 0.3, y + 0.05, z + Math.sin(a) * 0.3,
                        Math.cos(a) * sp, 0, Math.sin(a) * sp);
            }
        }
        if (puddle > 0.3f && sounds.isEnabled()) {
            boolean self = entity == mc.player;
            world.playSoundClient(x, y, z, SoundEvents.ENTITY_PLAYER_SPLASH,
                    self ? SoundCategory.PLAYERS : SoundCategory.NEUTRAL,
                    (self ? 0.1f : 0.06f) * strength * (0.5f + puddle), 1.25f + random.nextFloat() * 0.25f, false);
        }
    }
}
