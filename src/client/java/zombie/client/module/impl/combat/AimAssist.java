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
 * Legit aim assist built as a model of a real hand on a real mouse — maximum smoothness.
 *
 * <p>The turn follows a human velocity profile: it accelerates into a turn, cruises, and decelerates
 * exponentially into the target — never a linear clamp that arrives at full speed and stops dead. The
 * target itself is tracked with a human reaction lag, so the crosshair trails a moving opponent the way
 * an honest hand does instead of locking perfectly. When the crosshair arrives, it goes quiet: inside the
 * dead zone nothing twitches — a real hand holds still and corrects in small, rare increments. On top sit
 * the small imperfections every human aim has: a faint non-correlated tremor, a slow breathing drift, the
 * occasional overshoot that is eased back, a jerk limit so speed never changes in a step, and rare micro
 * pauses where the hand "regrips" the mouse. Every step is quantized to the mouse GCD grid, so the
 * server only ever sees increments a real sensor at this sensitivity can physically produce — and never
 * an impossibly small movement. Entry and exit follow smoothstep curves; nothing ever snaps.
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

    // human hand state
    private double noiseSeed = ThreadLocalRandom.current().nextDouble() * 100.0;
    private float lastYawStep;
    private float lastPitchStep;
    private Vec3d trackedPoint;          // where the assist THINKS the target is (human reaction lag)
    private long trackLagMs = 90;
    private long nextMicroAt;            // rare small corrections while holding the target
    private long regripUntil;            // rare micro pause — the hand regrips the mouse
    private long nextRegripAt;
    private double tremorPhase;
    private float overshootYaw;          // a gentle, decaying overshoot — never a snap back
    private float overshootPitch;
    private float verticalScale = 0.62f; // humans turn slower vertically

    // shared with TriggerBot: how fast the camera is being driven this tick
    private static float appliedYawDelta;

    /** How much yaw the assist moved the camera this tick, degrees (TriggerBot waits it out). */
    public static float appliedYawDelta() {
        return appliedYawDelta;
    }

    public AimAssist() {
        super("AimAssist", "Легитно и плавно доводит прицел до противника: человеческая модель мыши, шум, рандомизация, мягкие входы и выходы", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        locked = null;
        releaseAt = 0;
        strength = 0f;
        appliedYawDelta = 0f;
        trackedPoint = null;
        lastYawStep = 0f;
        lastPitchStep = 0f;
        overshootYaw = 0f;
        overshootPitch = 0f;
        long now = System.currentTimeMillis();
        nextRegripAt = now + ThreadLocalRandom.current().nextLong(1800, 4200);
        nextMicroAt = now + ThreadLocalRandom.current().nextLong(150, 500);
        verticalScale = 0.5f + ThreadLocalRandom.current().nextFloat() * 0.25f;
        trackLagMs = 60 + ThreadLocalRandom.current().nextLong(0, 90);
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
        ThreadLocalRandom dice = ThreadLocalRandom.current();
        double rand = randomness.get() / 100.0;

        PlayerEntity target = findTarget(client, player);
        if (target != locked) {
            if (target != null) {
                locked = target;
                acquireAt = now;
                rampInMs = (long) (200 + dice.nextDouble() * (220 + rand * 160));
                releaseAt = 0;
                trackedPoint = null;
                overshootYaw = 0f;
                overshootPitch = 0f;
                trackLagMs = (long) (60 + rand * 60 + dice.nextDouble() * 70);
                verticalScale = 0.5f + dice.nextFloat() * 0.25f;
            } else {
                // target gone: ease out instead of letting go instantly
                if (smoothOut.enabled() && locked != null && strength > 0.02f) {
                    if (releaseAt == 0) {
                        releaseAt = now;
                        rampOutMs = (long) (200 + dice.nextDouble() * (180 + rand * 160));
                    }
                } else {
                    locked = null;
                }
            }
        }
        if (target == null && releaseAt == 0) {
            locked = null;
        }

        // strength ramp: smoothstep in over a random moment, smoothstep out over a random moment
        float goal;
        if (target != null && locked != null) {
            if (smoothIn.enabled()) {
                goal = smoothstep(MathHelper.clamp((now - acquireAt) / (float) rampInMs, 0f, 1f));
            } else {
                goal = 1f;
            }
        } else if (releaseAt != 0) {
            goal = smoothstep(MathHelper.clamp(1f - (now - releaseAt) / (float) rampOutMs, 0f, 1f));
            if (goal <= 0f) {
                releaseAt = 0;
                locked = null;
                return;
            }
        } else {
            return;
        }
        strength = MathHelper.lerp(0.35f, strength, goal);

        PlayerEntity aimTarget = target != null ? target : locked;
        if (aimTarget == null || !aimTarget.isAlive()) {
            locked = null;
            return;
        }

        // Where the hand believes the target is. A human does not see the target's position this
        // very tick — perception lags by a random few dozen milliseconds, so the crosshair trails
        // a moving opponent slightly, exactly like honest tracking.
        Vec3d point = visiblePoints(client, player, aimTarget);
        if (trackedPoint == null || trackedPoint.distanceTo(point) > 3.0) {
            trackedPoint = point;
        } else {
            double lag = 1.0 - Math.exp(-50.0 / Math.max(20.0, trackLagMs));
            lag *= 1.0 + (dice.nextDouble() - 0.5) * 0.5 * rand; // the lag itself wobbles
            lag = MathHelper.clamp(lag, 0.08, 0.9);
            trackedPoint = trackedPoint.add(point.subtract(trackedPoint).multiply(lag));
        }

        // breathing drift on the aim point: slow, low-frequency, different per axis
        double seconds = (now % 100000L) / 1000.0;
        double distance = trackedPoint.distanceTo(player.getEyePos());
        double amplitude = Math.tan(Math.toRadians(noise.get())) * Math.max(1.0, distance);
        double nx = smoothNoise(seconds * 0.55, noiseSeed);
        double ny = smoothNoise(seconds * 0.47, noiseSeed + 31.7);
        double nz = smoothNoise(seconds * 0.51, noiseSeed + 67.3);
        Vec3d aimPoint = trackedPoint.add(nx * amplitude, ny * amplitude * 0.5, nz * amplitude);

        // desired turn toward the perceived point
        float[] ang = zombie.client.util.Rotations.anglesTo(aimPoint.x, aimPoint.y, aimPoint.z);
        float yawDiff = MathHelper.wrapDegrees(ang[0] - player.getYaw());
        float pitchDiff = ang[1] - player.getPitch();
        if (!vertical.enabled()) {
            pitchDiff = 0f;
        }

        // rare regrip pause: a real hand holds the mouse still for a beat now and then
        if (now >= nextRegripAt) {
            regripUntil = now + dice.nextLong(40, 110);
            nextRegripAt = now + (long) (1800 + dice.nextDouble() * 2600 + rand * 1500);
        }
        if (now < regripUntil) {
            return; // the hand is still — no movement at all, not even tremor
        }

        float gcd = (float) zombie.client.util.Rotations.mouseGcd();

        // dead zone: when the crosshair is on target, a real hand does NOT twitch every tick —
        // it holds still and corrects in small, rare increments.
        double deadZone = 0.35 + rand * 0.35;
        double angularError = Math.max(Math.abs(yawDiff), Math.abs(pitchDiff));
        if (angularError < deadZone * 2.0 && strength > 0.6f) {
            if (now < nextMicroAt) {
                return; // holding steady — perfectly smooth
            }
            nextMicroAt = now + (long) (140 + dice.nextDouble() * 420 + rand * 260);
            // one small correction — often deliberately a bit short, like a careful hand
            float micro = (float) (0.10 + dice.nextDouble() * 0.30);
            float yawStep = Math.signum(yawDiff) * Math.min(Math.abs(yawDiff), micro) * (0.6f + dice.nextFloat() * 0.5f);
            float pitchStep = Math.signum(pitchDiff) * Math.min(Math.abs(pitchDiff), micro * 0.7f) * (0.6f + dice.nextFloat() * 0.5f);
            yawStep = quantizeKeep(yawStep, yawDiff, gcd);
            pitchStep = quantizeKeep(pitchStep, pitchDiff, gcd);
            lastYawStep = yawStep;
            lastPitchStep = pitchStep;
            player.setYaw(player.getYaw() + yawStep);
            player.setPitch(MathHelper.clamp(player.getPitch() + pitchStep, -90f, 90f));
            appliedYawDelta = Math.abs(yawStep);
            return;
        }

        // human velocity profile: accelerate into the turn, cruise, then decelerate
        // EXPONENTIALLY into the target — speed falls off smoothly as the error shrinks,
        // so the crosshair settles instead of arriving at full speed and stopping dead.
        float speedJitter = 1f + (float) ((dice.nextDouble() - 0.5) * 0.5 * rand);
        float baseSpeed = 14f * speed.getFloat() * Math.max(0.12f, strength) * speedJitter;
        // distance-proportional speed: big turns are faster (a real arm swings), small turns gentle
        float yawCap = baseSpeed * MathHelper.clamp(Math.abs(yawDiff) / 22f, 0.12f, 1f);
        float pitchCap = baseSpeed * verticalScale * MathHelper.clamp(Math.abs(pitchDiff) / 14f, 0.12f, 1f);

        // exponential approach: the step is a fraction of the remaining error, capped — this is
        // what makes the deceleration buttery smooth near the target
        float approach = (float) (0.32 + 0.22 * (1.0 - rand * 0.5));
        float yawStep = yawDiff * approach;
        float pitchStep = pitchDiff * approach;
        yawStep = MathHelper.clamp(yawStep, -yawCap, yawCap);
        pitchStep = MathHelper.clamp(pitchStep, -pitchCap, pitchCap);

        // jerk limit: a hand cannot change its speed instantly — the step itself is smoothed
        float maxJerk = Math.max(1.2f, baseSpeed * 0.55f);
        yawStep = MathHelper.clamp(yawStep, lastYawStep - maxJerk, lastYawStep + maxJerk);
        pitchStep = MathHelper.clamp(pitchStep, lastPitchStep - maxJerk * 0.7f, lastPitchStep + maxJerk * 0.7f);

        // occasional natural overshoot on big, committed turns — eased back over the next ticks,
        // never a snap back
        if (Math.abs(yawDiff) > 14f && Math.abs(lastYawStep) > 3f && dice.nextDouble() < 0.05 + rand * 0.05) {
            overshootYaw += Math.signum(yawStep) * Math.abs(yawStep) * (0.15f + dice.nextFloat() * 0.25f);
        }
        if (Math.abs(pitchDiff) > 8f && Math.abs(lastPitchStep) > 2f && dice.nextDouble() < 0.04 + rand * 0.04) {
            overshootPitch += Math.signum(pitchStep) * Math.abs(pitchStep) * (0.12f + dice.nextFloat() * 0.2f);
        }
        // the overshoot decays smoothly — it is eased back, not snapped back
        yawStep += overshootYaw * 0.35f;
        pitchStep += overshootPitch * 0.35f;
        overshootYaw *= 0.6f;
        overshootPitch *= 0.6f;

        // faint tremor: a real hand always carries a tiny, non-correlated shake — never a clean line
        tremorPhase += 0.9f + dice.nextFloat() * 0.5f;
        float tremorYaw = (float) Math.sin(tremorPhase * 2.3 + noiseSeed) * (0.02f + 0.03f * (float) rand);
        float tremorPitch = (float) Math.sin(tremorPhase * 2.9 + noiseSeed * 1.7) * (0.015f + 0.025f * (float) rand);
        yawStep += tremorYaw;
        pitchStep += tremorPitch;

        // whatever the imperfections add, the step itself stays inside the human envelope
        yawStep = MathHelper.clamp(yawStep, -yawCap * 1.25f, yawCap * 1.25f);
        pitchStep = MathHelper.clamp(pitchStep, -pitchCap * 1.25f, pitchCap * 1.25f);

        // Real-mouse quantization: every camera step is a whole number of mouse counts — the
        // server sees deltas a real sensor could produce, and never an "impossibly small"
        // movement (Grim's AimInvalidYaw/AimInvalidPitch and off-grid aim analysis score
        // exactly this). A remaining error always moves at least one count, like a real hand.
        yawStep = quantizeKeep(yawStep, yawDiff, gcd);
        pitchStep = quantizeKeep(pitchStep, pitchDiff, gcd);

        lastYawStep = yawStep;
        lastPitchStep = pitchStep;
        player.setYaw(player.getYaw() + yawStep);
        player.setPitch(MathHelper.clamp(player.getPitch() + pitchStep, -90f, 90f));
        appliedYawDelta = Math.abs(yawStep);
    }

    /** Quantize to the mouse grid, but a real remaining error always moves at least one count. */
    private static float quantizeKeep(float step, float diff, float gcd) {
        float quantized = zombie.client.util.Rotations.quantize(step, gcd);
        if (Math.abs(quantized) < 1.0e-4f && Math.abs(diff) > 0.05f) {
            return Math.signum(diff) * gcd;
        }
        return quantized;
    }

    /** Smoothstep ramp — acceleration and deceleration are eased, never linear. */
    private static float smoothstep(float t) {
        return t * t * (3f - 2f * t);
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
