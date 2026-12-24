package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.ItemSwap;
import zombie.client.util.Rotations;

/**
 * Smart elytra target built for GrimNew. It chases with a real intercept — «перегон»: it flies
 * to where the target WILL be, cutting them off instead of trailing their tail — and once close
 * it circles the target at a set radius, sweeping the crosshair over them pass after pass, and
 * hits in flight when the sweep lines up. Fireworks are used like a real pilot uses them: only
 * when they are actually needed (speed below the threshold, or the target pulling away), never
 * spammed.
 *
 * <p>The steering turns the REAL camera, smoothly and inside human turn caps — because elytra
 * flight follows the look, so the movement packets always match the look the server sees. That
 * is exactly what Grim's elytra checks validate, and it is why no packet rotation is ever sent
 * mid-flight. AttackAura knows about this module ({@link #steering()}): while the flight is
 * being steered it attacks along the flight look instead of sending its own rotation packets,
 * so the two work as one pilot.
 */
public final class ElytraTarget extends Module {
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "GrimNew", "Выкл")
            .describe("GrimNew: человеческие капы поворота, никаких пакетных поворотов в полёте"));
    private final ModeSetting targetMode = add(new ModeSetting("Цель", "Цель ауры", "Цель ауры", "Ближайший")
            .describe("Цель ауры — летаем за тем, кого бьёт AttackAura"));
    private final NumberSetting orbitRadius = add(new NumberSetting("Радиус кружения", 6.0, 3.0, 12.0, 0.5, " бл."));
    private final NumberSetting attackRange = add(new NumberSetting("Радиус удара", 3.2, 2.5, 4.5, 0.1, " бл."));
    private final NumberSetting steerSpeed = add(new NumberSetting("Скорость руления", 22, 5, 45, 1, "°/тик")
            .describe("Кап поворота камеры за тик — как у живого пилота"));
    private final NumberSetting steerNoise = add(new NumberSetting("Шум руления", 1.2, 0.0, 3.0, 0.1, "°"));
    private final BoolSetting intercept = add(new BoolSetting("Перегон", true)
            .describe("Лететь не в хвост, а в точку, где цель окажется"));
    private final BoolSetting circle = add(new BoolSetting("Кружить", true)
            .describe("Кружить вокруг цели на заданном радиусе"));
    private final BoolSetting hitInFlight = add(new BoolSetting("Бить в полёте", true)
            .describe("Бить, когда проход выводит прицел на цель (пакетных поворотов в полёте нет)"));
    private final BoolSetting smartFireworks = add(new BoolSetting("Умные фейерверки", true)
            .describe("Юзать ракеты только когда реально нужно"));
    private final NumberSetting fireworkSpeed = add(new NumberSetting("Фейерверк: мин. скорость", 0.9, 0.4, 2.0, 0.1, " бл/тик")
            .visibleWhen(smartFireworks::enabled));
    private final NumberSetting fireworkDelay = add(new NumberSetting("Фейерверк: задержка", 700, 200, 2000, 50, " мс")
            .visibleWhen(smartFireworks::enabled));
    private final ModeSetting swap = add(new ModeSetting("Свап фейерверков", "Умный", "Умный", "Хотбар", "Инвентарь")
            .visibleWhen(smartFireworks::enabled));

    private static boolean steeringNow;
    private static LivingEntity flyTargetNow;

    /** True while this module is actively steering an elytra flight (AttackAura plays along). */
    public static boolean steering() {
        return steeringNow;
    }

    /** The player being flown at right now, or null. */
    public static LivingEntity flyTarget() {
        return flyTargetNow;
    }

    private LivingEntity target;
    private int orbitDir = 1;
    private long orbitFlipAt;
    private long nextFireworkAt;
    private long nextHitAt;
    private long nextTargetScanAt;
    private double noiseSeed = ThreadLocalRandom.current().nextDouble() * 100.0;
    private float lastYawStep;
    private float lastPitchStep;
    private int restoreToSlot = -1;
    private long restoreAt;
    private boolean fireworkQueued;

    public ElytraTarget() {
        super("ElytraTarget", "Умный полёт на элитре за целью: перегон, кружение, умные фейерверки, удары в полёте, совместим с AttackAura", Category.COMBAT);
    }

    @Override
    public String getSuffix() {
        return bypass.get();
    }

    @Override
    protected void onDisable() {
        steeringNow = false;
        flyTargetNow = null;
        target = null;
        restoreToSlot = -1;
        fireworkQueued = false;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || player.isSpectator()
                || !player.isAlive() || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            steeringNow = false;
            return;
        }
        long now = System.currentTimeMillis();
        String byp = bypass.get();

        if (restoreToSlot >= 0 && now >= restoreAt) {
            ItemSwap.selectSlot(player, restoreToSlot);
            restoreToSlot = -1;
        }

        target = pickTarget(client, player, now);
        flyTargetNow = target;
        if (target == null || !player.isGliding()) {
            steeringNow = false;
            return;
        }
        steeringNow = true;

        double dist = Math.sqrt(target.squaredDistanceTo(player));

        // ---- where to fly -------------------------------------------------------------
        Vec3d targetPos = new Vec3d(target.getX(), target.getY(), target.getZ());
        Vec3d steerTo;
        if (circle.enabled() && dist < orbitRadius.get() * 1.7) {
            // orbit: fly the tangent around the target, corrected onto the radius, holding a
            // little above their head — the sweep carries the crosshair over them
            double mx = player.getX() - targetPos.x;
            double mz = player.getZ() - targetPos.z;
            double len = Math.sqrt(mx * mx + mz * mz);
            if (len < 1.0e-3) {
                mx = 1.0;
                mz = 0.0;
                len = 1.0;
            }
            double ux = mx / len;
            double uz = mz / len;
            // tangent = radial rotated 90° in the orbit direction
            double tx = -uz * orbitDir;
            double tz = ux * orbitDir;
            double radial = (dist - orbitRadius.get()) / orbitRadius.get();
            double dy = MathHelper.clamp((targetPos.y + 1.2) - player.getY(), -4.0, 4.0);
            double sx = player.getX() + tx * 4.0 - ux * radial * 3.0;
            double sz = player.getZ() + tz * 4.0 - uz * radial * 3.0;
            steerTo = new Vec3d(sx, player.getY() + dy, sz);
            if (now >= orbitFlipAt) {
                if (ThreadLocalRandom.current().nextDouble() < 0.3) {
                    orbitDir = -orbitDir; // a pilot does not orbit like a carousel
                }
                orbitFlipAt = now + ItemSwap.randomMs(2500, 6000);
            }
        } else {
            // «перегон»: lead the target — fly to where they will be, not where they are
            double mx = player.getVelocity().horizontalLengthSquared();
            double mySpeed = Math.max(0.35, Math.sqrt(mx));
            double lead = 0.0;
            if (intercept.enabled()) {
                Vec3d tv = target.getVelocity();
                lead = Math.min(15.0, dist / mySpeed) * 0.8;
                targetPos = targetPos.add(tv.x * lead, 0.0, tv.z * lead);
            }
            double dy = MathHelper.clamp((targetPos.y + 1.0) - player.getY(), -6.0, 6.0);
            steerTo = new Vec3d(targetPos.x, player.getY() + dy, targetPos.z);
        }

        // ---- steer the camera like a pilot ----------------------------------------------
        float[] ang = Rotations.anglesTo(steerTo.x, steerTo.y, steerTo.z);
        steer(player, ang[0], ang[1], byp, now);

        // ---- fireworks, only when needed -------------------------------------------------
        if (fireworkQueued || smartFireworks.enabled() && now >= nextFireworkAt && fireworksNeeded(player, dist)) {
            if (fireworkQueued) {
                fireworkQueued = false;
            }
            useFirework(client, player, byp, now);
        }

        // ---- hit in flight: the sweep lined up, the hand swings ---------------------------
        if (hitInFlight.enabled() && now >= nextHitAt && dist <= attackRange.get()
                && lookingAt(player, target) && player.getAttackCooldownProgress(0.5f) >= 0.9f) {
            // GrimNew: no packet rotation mid-flight — the camera IS the flight look, so the
            // movement stays consistent and Grim stays quiet
            client.interactionManager.attackEntity(player, target);
            player.swingHand(Hand.MAIN_HAND);
            nextHitAt = now + ItemSwap.randomMs(450, 650);
        }
    }

    /** Smooth, capped, slightly noisy camera turn — a real hand on a real mouse. */
    private void steer(ClientPlayerEntity player, float wantYaw, float wantPitch, String byp, long now) {
        float cap = steerSpeed.getFloat() * ("Выкл".equals(byp) ? 1.5f : 1.0f);
        float dy = MathHelper.wrapDegrees(wantYaw - player.getYaw());
        float dp = wantPitch - player.getPitch();

        double t = (now % 100000L) / 1000.0;
        float noiseAmp = steerNoise.getFloat();
        float noiseYaw = (float) Math.sin(t * 1.9 + noiseSeed) * noiseAmp;
        float noisePitch = (float) Math.sin(t * 2.3 + noiseSeed * 1.7) * noiseAmp * 0.5f;

        float yawStep = MathHelper.clamp(dy + noiseYaw, -cap, cap);
        float pitchStep = MathHelper.clamp(dp + noisePitch, -cap * 0.6f, cap * 0.6f);
        float momentum = 0.5f + ThreadLocalRandom.current().nextFloat() * 0.35f;
        yawStep = lastYawStep + (yawStep - lastYawStep) * momentum;
        pitchStep = lastPitchStep + (pitchStep - lastPitchStep) * momentum;

        // Real-mouse quantization: the camera — and therefore the look the flight's movement
        // packets carry — turns in whole mouse counts, exactly like a real hand on a mouse
        // (Grim's aim GCD / off-grid analysis has nothing to catch)
        float gcd = (float) Rotations.mouseGcd();
        yawStep = Rotations.quantize(yawStep, gcd);
        pitchStep = Rotations.quantize(pitchStep, gcd);
        if (Math.abs(yawStep) < 1.0e-4f && Math.abs(dy) > 0.05f) {
            yawStep = Math.signum(dy) * gcd;
        }
        if (Math.abs(pitchStep) < 1.0e-4f && Math.abs(dp) > 0.05f) {
            pitchStep = Math.signum(dp) * gcd;
        }
        lastYawStep = yawStep;
        lastPitchStep = pitchStep;

        player.setYaw(player.getYaw() + yawStep);
        player.setPitch(MathHelper.clamp(player.getPitch() + pitchStep, -85f, 85f));
    }

    private boolean fireworksNeeded(ClientPlayerEntity player, double dist) {
        double speedSq = player.getVelocity().horizontalLengthSquared();
        if (speedSq < fireworkSpeed.get() * fireworkSpeed.get()) {
            return true;
        }
        return dist > 14.0; // the target is pulling away — close the gap
    }

    /**
     * One firework, used like a pilot: swapped in honestly, used along the flight look (the
     * steering already keeps the look on the flight path — no packet rotation needed), swapped
     * back a beat later.
     */
    private void useFirework(MinecraftClient client, ClientPlayerEntity player, String byp, long now) {
        int prevSlot = player.getInventory().getSelectedSlot();
        int hotbar = ItemSwap.findHotbar(player, Items.FIREWORK_ROCKET);
        int inv = ItemSwap.findInventory(player, Items.FIREWORK_ROCKET);
        boolean wantInventory = swap.is("Инвентарь") || (swap.is("Умный") && hotbar < 0);
        if (!wantInventory && hotbar >= 0) {
            ItemSwap.selectSlot(player, hotbar);
        } else if (inv >= 0) {
            if (!ItemSwap.canClickNow(player, byp)) {
                fireworkQueued = true; // the swap waits for a still tick (GrimNew InventoryMove)
                return;
            }
            int targetSlot = hotbar >= 0 ? hotbar : ItemSwap.targetHotbarSlot(player);
            if (!ItemSwap.moveToHotbar(client, player, inv, targetSlot)) {
                return;
            }
            ItemSwap.selectSlot(player, targetSlot);
        } else {
            nextFireworkAt = now + 1000L; // no rockets — do not re-check every tick
            return;
        }
        client.interactionManager.interactItem(player, Hand.MAIN_HAND);
        restoreToSlot = prevSlot;
        restoreAt = now + ItemSwap.randomMs(250, 420);
        nextFireworkAt = now + ItemSwap.delayMs(byp, fireworkDelay.getInt());
    }

    /** True when the crosshair is close enough to the target for a hit to land mid-sweep. */
    private static boolean lookingAt(ClientPlayerEntity player, LivingEntity target) {
        Vec3d center = target.getBoundingBox().getCenter();
        float[] ang = Rotations.anglesTo(center.x, center.y, center.z);
        double dy = Math.abs(MathHelper.wrapDegrees(ang[0] - player.getYaw()));
        double dp = Math.abs(ang[1] - player.getPitch());
        return dy < 40.0 && dp < 40.0;
    }

    private LivingEntity pickTarget(MinecraftClient client, ClientPlayerEntity player, long now) {
        LivingEntity aura = zombie.client.module.impl.AttackAura.currentTarget();
        if (targetMode.is("Цель ауры") && aura instanceof PlayerEntity p && p.isAlive()
                && !Friends.protects(p) && !AntiBot.isBot(p)
                && p.squaredDistanceTo(player) < 64.0 * 64.0) {
            return aura;
        }
        if (now < nextTargetScanAt && target instanceof PlayerEntity prev && prev.isAlive()
                && !Friends.protects(prev)) {
            return target;
        }
        nextTargetScanAt = now + 500L;
        PlayerEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity other) || other == player || !other.isAlive()
                    || other.isSpectator() || Friends.protects(other) || AntiBot.isBot(other)) {
                continue;
            }
            double d = other.squaredDistanceTo(player);
            if (d < bestDist && d < 48.0 * 48.0) {
                bestDist = d;
                best = other;
            }
        }
        return best;
    }
}
