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
 * Legit aim assist built as a model of a real hand on a real mouse — smooth to the level of every
 * single micro-movement, invisible in a crowd, never robotic.
 *
 * <p>The camera does not move in 20-per-tick steps anymore — that stutter is exactly what makes an
 * assist visible on a fast monitor. Instead the tick decides where the hand WANTS to turn, and the
 * turn itself is applied once per RENDERED FRAME, in mouse counts accumulated exactly like a real
 * mouse reports movement: each frame the pending turn is paid out in whole GCD counts, so at any
 * instant the rotation sits on the real mouse grid, yet on screen the motion is continuous — every
 * micro-movement, literally. A human velocity profile shapes it: accelerate, cruise, exponentially
 * decelerate into the target; the target itself is perceived with a human reaction lag so the
 * crosshair trails a moving opponent like honest tracking. On target the assist goes completely
 * quiet — inside the dead zone nothing twitches at all, corrections come as rare tiny increments.
 * The moment the player moves the mouse themselves the assist yields instantly and stays off —
 * it never fights the hand. Entry and exit are smoothstep curves; nothing ever snaps.
 */
public final class AimAssist extends Module {
    private final NumberSetting range = add(new NumberSetting("Радиус", 3.6, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting fov = add(new NumberSetting("Обзор", 60, 10, 180, 5, "°"));
    private final NumberSetting speed = add(new NumberSetting("Скорость", 0.35, 0.05, 1.0, 0.05, "x")
            .describe("Базовая скорость доводки прицела"));
    private final NumberSetting noise = add(new NumberSetting("Шум", 1.2, 0.0, 5.0, 0.2, "°")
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
    private final zombie.client.module.setting.ModeSetting bypass = add(new zombie.client.module.setting.ModeSetting(
            "Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix")
            .describe("Профиль: строже античит — медленнее доводка, больше лаг восприятия, шире мёртвая зона"));

    // smooth entry / exit state
    private PlayerEntity locked;
    private long acquireAt;
    private long rampInMs = 250;
    private long releaseAt;
    private long rampOutMs = 200;
    private float strength;

    // human hand state
    private double noiseSeed = ThreadLocalRandom.current().nextDouble() * 100.0;
    private Vec3d trackedPoint;          // where the assist THINKS the target is (human reaction lag)
    private long trackLagMs = 90;
    private long nextMicroAt;            // rare small corrections while holding the target
    private long regripUntil;            // rare micro pause — the hand regrips the mouse
    private long nextRegripAt;
    private float overshootYaw;          // a gentle, decaying overshoot — never a snap back
    private float overshootPitch;
    private float verticalScale = 0.62f; // humans turn slower vertically

    // the pending turn, paid out per rendered frame in real mouse counts
    private float wantYawPerTick;
    private float wantPitchPerTick;
    private float accumYaw;              // mouse counts waiting to be paid out
    private float accumPitch;
    private long lastFrameNanos;
    private float expectedYaw;           // the camera we left behind — to detect the player's own hand
    private boolean expectedValid;
    private long yieldUntil;             // the player moved the mouse — the assist stays off a beat
    private float frameAppliedYaw;       // applied this tick, for TriggerBot

    // shared with TriggerBot: how fast the camera is being driven this tick
    private static float appliedYawDelta;

    /** How much yaw the assist moved the camera this tick, degrees (TriggerBot waits it out). */
    public static float appliedYawDelta() {
        return appliedYawDelta;
    }

    public AimAssist() {
        super("AimAssist", "Легитно и незаметно доводит прицел до противника: плавность каждого микродвижения, человеческая модель мыши, уступка руке игрока", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        locked = null;
        releaseAt = 0;
        strength = 0f;
        appliedYawDelta = 0f;
        frameAppliedYaw = 0f;
        trackedPoint = null;
        wantYawPerTick = 0f;
        wantPitchPerTick = 0f;
        accumYaw = 0f;
        accumPitch = 0f;
        expectedValid = false;
        yieldUntil = 0L;
        lastFrameNanos = 0L;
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
        wantYawPerTick = 0f;
        wantPitchPerTick = 0f;
        accumYaw = 0f;
        accumPitch = 0f;
        expectedValid = false;
    }

    /**
     * The render-frame half of the hand: pays the pending turn out in whole mouse counts, a few
     * per frame, so the camera glides continuously instead of stepping 20 times a second. Called
     * once per frame from GameRenderer — the same place vanilla's own camera frame lives.
     */
    public static void frame() {
        AimAssist self = instance;
        if (self != null) {
            self.frameInternal(MinecraftClient.getInstance()); // the enabled-check lives inside
        }
    }

    private static AimAssist instance;

    {
        instance = this;
    }

    private void frameInternal(MinecraftClient client) {
        long nowNanos = System.nanoTime();
        float dt = lastFrameNanos == 0L ? 1f / 60f
                : MathHelper.clamp((nowNanos - lastFrameNanos) / 1.0e9f, 0f, 0.05f);
        lastFrameNanos = nowNanos;

        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || !isEnabled() || player.isSpectator() || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();

        // The player's own hand always wins: if the camera moved in a way we did not cause, the
        // player is moving their mouse — the assist yields instantly and stays off a random beat.
        if (expectedValid) {
            float foreign = Math.abs(MathHelper.wrapDegrees(player.getYaw() - expectedYaw));
            if (foreign > 0.02f) {
                yieldUntil = now + 250 + ThreadLocalRandom.current().nextLong(0, 350);
                wantYawPerTick = 0f;
                wantPitchPerTick = 0f;
                accumYaw = 0f;
                accumPitch = 0f;
            }
        }

        float gcd = (float) zombie.client.util.Rotations.mouseGcd();
        if (now < yieldUntil || gcd <= 1.0e-4f) {
            expectedYaw = player.getYaw();
            expectedValid = true;
            return;
        }

        // pay out this frame's share of the pending turn — in whole mouse counts, exactly the way
        // a real mouse reports motion, so every intermediate camera position is on the real grid
        accumYaw += wantYawPerTick * (dt / 0.05f);
        accumPitch += wantPitchPerTick * (dt / 0.05f);
        float applyYaw = 0f;
        float applyPitch = 0f;
        while (Math.abs(accumYaw) >= gcd && Math.abs(applyYaw) < 6f) {
            float step = Math.signum(accumYaw) * gcd;
            accumYaw -= step;
            applyYaw += step;
        }
        while (Math.abs(accumPitch) >= gcd && Math.abs(applyPitch) < 4f) {
            float step = Math.signum(accumPitch) * gcd;
            accumPitch -= step;
            applyPitch += step;
        }
        if (applyYaw != 0f || applyPitch != 0f) {
            player.setYaw(player.getYaw() + applyYaw);
            player.setPitch(MathHelper.clamp(player.getPitch() + applyPitch, -90f, 90f));
            frameAppliedYaw += Math.abs(applyYaw);
        }
        expectedYaw = player.getYaw();
        expectedValid = true;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        appliedYawDelta = frameAppliedYaw;
        frameAppliedYaw = 0f;
        if (player == null || client.world == null || player.isSpectator() || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
            return;
        }
        long now = System.currentTimeMillis();
        ThreadLocalRandom dice = ThreadLocalRandom.current();
        double rand = randomness.get() / 100.0;

        // the player is steering — no new intent until their hand rests
        if (now < yieldUntil) {
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
            expectedYaw = player.getYaw();
            expectedValid = true;
            return;
        }

        PlayerEntity target = findTarget(client, player);
        if (target != locked) {
            if (target != null) {
                locked = target;
                acquireAt = now;
                rampInMs = (long) (220 + dice.nextDouble() * (240 + rand * 170));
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
                        rampOutMs = (long) (220 + dice.nextDouble() * (200 + rand * 170));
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
                wantYawPerTick = 0f;
                wantPitchPerTick = 0f;
                return;
            }
        } else {
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
            return;
        }
        strength = MathHelper.lerp(0.35f, strength, goal);

        PlayerEntity aimTarget = target != null ? target : locked;
        if (aimTarget == null || !aimTarget.isAlive()) {
            locked = null;
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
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
        // imperfect lead: a fraction of the target's velocity, capped — enough to settle the
        // crosshair on a strafing opponent instead of trailing him forever, never a robot lead
        Vec3d targetVel = aimTarget.getVelocity();
        double leadScale = 0.55 + 0.45 * strength;
        Vec3d lead = new Vec3d(targetVel.x * leadScale, targetVel.y * leadScale * 0.4, targetVel.z * leadScale);
        if (lead.length() > 0.4) {
            lead = lead.multiply(0.4 / lead.length());
        }
        aimPoint = aimPoint.add(lead);

        // desired turn toward the perceived point — this becomes the pending turn the frames pay out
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
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
            return;
        }

        // dead zone: when the crosshair is on target, a real hand does NOT twitch every tick —
        // it holds still and corrects in small, rare increments.
        double deadZone = 0.35 + rand * 0.35;
        if ("Vulcan".equals(zombie.client.util.CombatAssist.normalizeBypass(bypass.get()))) {
            deadZone *= 1.6;
        } else if ("ShardAC".equals(zombie.client.util.CombatAssist.normalizeBypass(bypass.get()))) {
            deadZone *= 1.3;
        }
        double angularError = Math.max(Math.abs(yawDiff), Math.abs(pitchDiff));
        if (angularError < deadZone * 2.0 && strength > 0.6f) {
            wantYawPerTick = 0f;
            wantPitchPerTick = 0f;
            if (now < nextMicroAt) {
                return; // holding steady — perfectly smooth
            }
            nextMicroAt = now + (long) (160 + dice.nextDouble() * 460 + rand * 280);
            // one small correction — often deliberately a bit short, like a careful hand
            float micro = (float) (0.08 + dice.nextDouble() * 0.26);
            float yawStep = Math.signum(yawDiff) * Math.min(Math.abs(yawDiff), micro) * (0.6f + dice.nextFloat() * 0.5f);
            float pitchStep = Math.signum(pitchDiff) * Math.min(Math.abs(pitchDiff), micro * 0.7f) * (0.6f + dice.nextFloat() * 0.5f);
            wantYawPerTick = yawStep;
            wantPitchPerTick = pitchStep;
            return;
        }

        // human velocity profile: accelerate into the turn, cruise, then decelerate
        // EXPONENTIALLY into the target — speed falls off smoothly as the error shrinks,
        // so the crosshair settles instead of arriving at full speed and stopping dead.
        float speedJitter = 1f + (float) ((dice.nextDouble() - 0.5) * 0.5 * rand);
        // profile ceiling: Vulcan/Shard-class aim models score fast camera deltas even from a
        // "legit" assist — the stricter the profile, the slower the hand is allowed to be
        float profileSpeed = switch (zombie.client.util.CombatAssist.normalizeBypass(bypass.get())) {
            case "Vulcan" -> 0.55f;
            case "ShardAC" -> 0.7f;
            case "PolarAC" -> 0.85f;
            case "Matrix" -> 0.8f;
            case "Выкл" -> 1.3f;
            default -> 1.0f; // GrimNew: GCD-only aim check, full human speed
        };
        float baseSpeed = 14f * speed.getFloat() * profileSpeed * Math.max(0.12f, strength) * speedJitter;
        // distance-proportional speed: big turns are faster (a real arm swings), small turns gentle
        float yawCap = baseSpeed * MathHelper.clamp(Math.abs(yawDiff) / 22f, 0.12f, 1f);
        float pitchCap = baseSpeed * verticalScale * MathHelper.clamp(Math.abs(pitchDiff) / 14f, 0.12f, 1f);

        // exponential approach: the step is a fraction of the remaining error, capped — this is
        // what makes the deceleration buttery smooth near the target
        float approach = (float) (0.30 + 0.20 * (1.0 - rand * 0.5));
        float yawStep = yawDiff * approach;
        float pitchStep = pitchDiff * approach;
        yawStep = MathHelper.clamp(yawStep, -yawCap, yawCap);
        pitchStep = MathHelper.clamp(pitchStep, -pitchCap, pitchCap);

        // jerk limit: a hand cannot change its speed instantly — the step itself is smoothed
        float lastWantYaw = wantYawPerTick;
        float lastWantPitch = wantPitchPerTick;
        float maxJerk = Math.max(1.0f, baseSpeed * 0.45f);
        yawStep = MathHelper.clamp(yawStep, lastWantYaw - maxJerk, lastWantYaw + maxJerk);
        pitchStep = MathHelper.clamp(pitchStep, lastWantPitch - maxJerk * 0.7f, lastWantPitch + maxJerk * 0.7f);

        // occasional natural overshoot on big, committed turns — eased back over the next ticks,
        // never a snap back
        if (Math.abs(yawDiff) > 14f && Math.abs(lastWantYaw) > 3f && dice.nextDouble() < 0.05 + rand * 0.05) {
            overshootYaw += Math.signum(yawStep) * Math.abs(yawStep) * (0.15f + dice.nextFloat() * 0.25f);
        }
        if (Math.abs(pitchDiff) > 8f && Math.abs(lastWantPitch) > 2f && dice.nextDouble() < 0.04 + rand * 0.04) {
            overshootPitch += Math.signum(pitchStep) * Math.abs(pitchStep) * (0.12f + dice.nextFloat() * 0.2f);
        }
        // the overshoot decays smoothly — it is eased back, not snapped back
        yawStep += overshootYaw * 0.35f;
        pitchStep += overshootPitch * 0.35f;
        overshootYaw *= 0.6f;
        overshootPitch *= 0.6f;

        // whatever the imperfections add, the step itself stays inside the human envelope
        yawStep = MathHelper.clamp(yawStep, -yawCap * 1.25f, yawCap * 1.25f);
        pitchStep = MathHelper.clamp(pitchStep, -pitchCap * 1.25f, pitchCap * 1.25f);

        wantYawPerTick = yawStep;
        wantPitchPerTick = pitchStep;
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
