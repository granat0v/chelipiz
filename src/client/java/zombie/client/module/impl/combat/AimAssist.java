package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/**
 * Legit aim assist: the camera itself always eases toward the opponent — smoothly, at human turn
 * speeds, with randomized speed and aim point, smooth aim noise and random entries and exits. A
 * new target never snaps the crosshair: the assist ramps in over a random moment, and when the
 * target is gone the turn hands control back over a random moment too. It never fights the player
 * — every tick is capped and every correction is the size a real hand makes.
 */
public final class AimAssist extends Module {
    private final NumberSetting range = add(new NumberSetting("Радиус", 3.6, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting fov = add(new NumberSetting("Обзор", 60, 10, 180, 5, "°"));
    private final NumberSetting speed = add(new NumberSetting("Скорость", 0.45, 0.05, 1.0, 0.05, "x")
            .describe("Базовая скорость доводки прицела"));
    private final NumberSetting noise = add(new NumberSetting("Шум", 1.6, 0.0, 5.0, 0.2, "°")
            .describe("Плавный дрейф точки прицеливания"));
    private final NumberSetting randomness = add(new NumberSetting("Рандомизация", 35, 0, 100, 5, "%")
            .describe("Разброс скорости, точки прицела и моментов входа/выхода"));
    private final BoolSetting smoothIn = add(new BoolSetting("Плавный вход", true)
            .describe("Новая цель: прицел плавно набирает ход вместо рывка"));
    private final BoolSetting smoothOut = add(new BoolSetting("Плавный выход", true)
            .describe("Цель потеряна: доводка плавно отдаёт управление обратно"));
    private final BoolSetting vertical = add(new BoolSetting("Вертикаль", true)
            .describe("Доводить прицел и по вертикали"));
    private final BoolSetting visiblePoints = add(new BoolSetting("Видимые точки", true)
            .describe("Целиться в видимую точку хитбокса (корректно через блоки)"));

    // smooth entry / exit state
    private PlayerEntity locked;
    private long acquireAt;
    private long rampInMs = 250;
    private long releaseAt;
    private long rampOutMs = 200;
    private float strength;
    private double noiseSeed = ThreadLocalRandom.current().nextDouble() * 100.0;
    private float lastYawStep;
    private float lastPitchStep;

    // shared with TriggerBot: how fast the camera is being driven this tick
    private static float appliedYawDelta;

    /** How much yaw the assist moved the camera this tick, degrees (TriggerBot waits it out). */
    public static float appliedYawDelta() {
        return appliedYawDelta;
    }

    public AimAssist() {
        super("AimAssist", "Легитно и плавно доводит прицел до противника: шум, рандомизация, мягкие входы и выходы", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        locked = null;
        releaseAt = 0;
        strength = 0f;
        appliedYawDelta = 0f;
    }

    @Override
    protected void onDisable() {
        appliedYawDelta = 0f;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        appliedYawDelta = 0f;
        if (player == null || client.world == null || player.isSpectator() || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        double rand = randomness.get() / 100.0;

        PlayerEntity target = findTarget(client, player);
        if (target != locked) {
            if (target != null) {
                locked = target;
                acquireAt = now;
                rampInMs = (long) (150 + ThreadLocalRandom.current().nextDouble() * (200 + rand * 150));
                releaseAt = 0;
            } else {
                // target gone: ease out instead of letting go instantly
                if (smoothOut.enabled() && locked != null && strength > 0.02f) {
                    if (releaseAt == 0) {
                        releaseAt = now;
                        rampOutMs = (long) (150 + ThreadLocalRandom.current().nextDouble() * (150 + rand * 150));
                    }
                } else {
                    locked = null;
                }
            }
        }
        if (target == null && releaseAt == 0) {
            locked = null;
        }

        // strength ramp: in over a random moment, out over a random moment
        float goal;
        if (target != null && locked != null) {
            if (smoothIn.enabled()) {
                goal = MathHelper.clamp((now - acquireAt) / (float) rampInMs, 0f, 1f);
            } else {
                goal = 1f;
            }
        } else if (releaseAt != 0) {
            goal = MathHelper.clamp(1f - (now - releaseAt) / (float) rampOutMs, 0f, 1f);
            if (goal <= 0f) {
                releaseAt = 0;
                locked = null;
                return;
            }
        } else {
            return;
        }
        strength = MathHelper.lerp(0.45f, strength, goal);

        PlayerEntity aimTarget = target != null ? target : locked;
        if (aimTarget == null || !aimTarget.isAlive()) {
            locked = null;
            return;
        }

        // aim point: a random point inside the hitbox, with a smooth drift on top
        Vec3d point = visiblePoints(client, player, aimTarget);
        double seconds = (now % 100000L) / 1000.0;
        double distance = point.distanceTo(player.getEyePos());
        double amplitude = Math.tan(Math.toRadians(noise.get())) * Math.max(1.0, distance);
        double nx = smoothNoise(seconds, noiseSeed);
        double ny = smoothNoise(seconds, noiseSeed + 31.7);
        double nz = smoothNoise(seconds, noiseSeed + 67.3);
        point = point.add(nx * amplitude, ny * amplitude * 0.5, nz * amplitude);

        // desired turn toward the point
        float[] ang = zombie.client.util.Rotations.anglesTo(point.x, point.y, point.z);
        float yawDiff = MathHelper.wrapDegrees(ang[0] - player.getYaw());
        float pitchDiff = ang[1] - player.getPitch();
        if (!vertical.enabled()) {
            pitchDiff = 0f;
        }

        // human turn: randomized speed, per-tick hard cap, momentum between ticks, rare overshoot
        float speedJitter = 1f + (float) ((ThreadLocalRandom.current().nextDouble() - 0.5) * 0.6 * rand);
        float maxStep = 14f * speed.getFloat() * Math.max(0.15f, strength) * speedJitter;
        float yawStep = MathHelper.clamp(yawDiff, -maxStep, maxStep);
        float pitchStep = MathHelper.clamp(pitchDiff, -maxStep * 0.6f, maxStep * 0.6f);
        float momentum = 0.45f + ThreadLocalRandom.current().nextFloat() * 0.4f;
        yawStep = lastYawStep + (yawStep - lastYawStep) * momentum;
        pitchStep = lastPitchStep + (pitchStep - lastPitchStep) * momentum;
        // humans sometimes swing a touch past the target and come back
        if (Math.abs(yawDiff) > 8f && ThreadLocalRandom.current().nextDouble() < 0.06 + rand * 0.06) {
            yawStep *= 1.15f;
        }
        yawStep = MathHelper.clamp(yawStep, -maxStep * 1.15f, maxStep * 1.15f);
        pitchStep = MathHelper.clamp(pitchStep, -maxStep * 0.75f, maxStep * 0.75f);

        // Real-mouse quantization: every camera step is a whole number of mouse counts — the
        // server sees deltas a real sensor could produce, and never an "impossibly small"
        // movement (Grim's AimInvalidYaw/AimInvalidPitch and off-grid aim analysis score
        // exactly this). A remaining error always moves at least one count, like a real hand.
        float gcd = (float) zombie.client.util.Rotations.mouseGcd();
        yawStep = zombie.client.util.Rotations.quantize(yawStep, gcd);
        pitchStep = zombie.client.util.Rotations.quantize(pitchStep, gcd);
        if (Math.abs(yawStep) < 1.0e-4f && Math.abs(yawDiff) > 0.05f) {
            yawStep = Math.signum(yawDiff) * gcd;
        }
        if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(pitchDiff) > 0.05f) {
            pitchStep = Math.signum(pitchDiff) * gcd;
        }
        lastYawStep = yawStep;
        lastPitchStep = pitchStep;

        player.setYaw(player.getYaw() + yawStep);
        player.setPitch(MathHelper.clamp(player.getPitch() + pitchStep, -90f, 90f));
        appliedYawDelta = Math.abs(yawStep);
    }

    /** Best target in the cone, respecting friends and bots. */
    private PlayerEntity findTarget(MinecraftClient client, ClientPlayerEntity player) {
        double reach = range.get();
        double halfFov = fov.get() / 2.0;
        Vec3d eyes = player.getEyePos();
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (Entity entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity target) || target == player || !target.isAlive()
                    || target.isSpectator() || Friends.protects(target) || AntiBot.isBot(target)) {
                continue;
            }
            double distance = target.getBoundingBox().squaredMagnitude(eyes);
            if (distance > reach * reach) {
                continue;
            }
            float[] ang = zombie.client.util.Rotations.anglesTo(
                    target.getBoundingBox().getCenter().x, target.getBoundingBox().getCenter().y,
                    target.getBoundingBox().getCenter().z);
            double yawDiff = Math.abs(MathHelper.wrapDegrees(ang[0] - player.getYaw()));
            if (yawDiff > halfFov) {
                continue;
            }
            double score = yawDiff + distance * 2.0;
            if (score < bestScore) {
                bestScore = score;
                best = target;
            }
        }
        return best;
    }

    /** A visible point inside the hitbox — never a point hidden behind a block. */
    private Vec3d visiblePoints(MinecraftClient client, ClientPlayerEntity player, PlayerEntity target) {
        Vec3d eyes = player.getEyePos();
        if (!visiblePoints.enabled()) {
            return randomPoint(target);
        }
        Vec3d first = randomPoint(target);
        if (visible(client, player, eyes, first)) {
            return first;
        }
        for (int i = 0; i < 5; i++) {
            Vec3d alt = randomPoint(target);
            if (visible(client, player, eyes, alt)) {
                return alt;
            }
        }
        return target.getBoundingBox().getCenter();
    }

    private static Vec3d randomPoint(PlayerEntity target) {
        var box = target.getBoundingBox();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double x = box.minX + random.nextDouble() * (box.maxX - box.minX);
        double y = box.minY + (box.maxY - box.minY) * (0.25 + random.nextDouble() * 0.75);
        double z = box.minZ + random.nextDouble() * (box.maxZ - box.minZ);
        return new Vec3d(x, y, z);
    }

    private static boolean visible(MinecraftClient client, ClientPlayerEntity player, Vec3d eyes, Vec3d point) {
        var hit = client.world.raycast(new net.minecraft.world.RaycastContext(eyes, point,
                net.minecraft.world.RaycastContext.ShapeType.COLLIDER,
                net.minecraft.world.RaycastContext.FluidHandling.ANY, player));
        return hit.getType() == net.minecraft.util.hit.HitResult.Type.MISS
                || hit.getPos().squaredDistanceTo(point) < 0.36;
    }

    private static double smoothNoise(double t, double seed) {
        return (Math.sin(t * 1.7 + seed) + Math.sin(t * 2.9 + seed * 1.7) * 0.6
                + Math.sin(t * 5.3 + seed * 2.3) * 0.3) / 1.9;
    }
}
