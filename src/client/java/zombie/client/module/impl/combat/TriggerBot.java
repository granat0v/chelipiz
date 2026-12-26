package zombie.client.module.impl.combat;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Anticheat;
import zombie.client.util.Clicks;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;
import zombie.client.util.SprintReset;

/**
 * Hits the target under the crosshair — with real anticheat bypasses, smart mace strikes and a
 * perfect pair with AimAssist.
 *
 * <p>Bypasses: «Грим» — hard reach cap 3.0, human reaction; «Полар» — FunTime-style timing;
 * «Шард»/«Вулкан» — a real bypass of Shard Nano 2 (SpaceTime) / Vulcan's aim windows: a transformer reading a 32-tick window
 * around every attack (delta yaw/pitch, attack_this_tick, ticks_since_attack, yaw/pitch
 * acceleration), threshold 0.9. So under «Шард» the hit only ever lands in a rotation-quiet tick
 * — the turn is finished and its acceleration has died BEFORE the attack tick, so the window the
 * model reads contains no spike at all — and the attack cadence is deliberately aperiodic: every
 * interval is checked against the recent ones and nudged away from them, because a metronome
 * inside the 32-tick window is exactly what the transformer scores.
 *
 * <p>The mace gets its own brain: while falling with the mace in hand it owns the tick, picks
 * the moment of the fall itself and strikes through the cooldown. Without a sword in hand the
 * module fights with striking blows — every hit is lined up as a critical, so even a fist hits
 * like a real strike instead of a slap.
 */
public final class TriggerBot extends Module {
    private static final Set<Item> SWORDS = Set.of(Items.WOODEN_SWORD, Items.STONE_SWORD,
            Items.IRON_SWORD, Items.GOLDEN_SWORD, Items.DIAMOND_SWORD, Items.NETHERITE_SWORD);

    private final NumberSetting range = add(new NumberSetting("Range", 3.2, 2.5, 6.0, 0.1, " bl"));
    private final NumberSetting cooldown = add(new NumberSetting("Cooldown", 95, 50, 100, 1, "%"));
    private final BoolSetting players = add(new BoolSetting("Players", true));
    private final BoolSetting mobs = add(new BoolSetting("Mobs", false));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар", "Шард", "Вулкан", "Матрикс"));
    private final BoolSetting smartCrit = add(new BoolSetting("Умные криты", true)
            .describe("Держать удар ради крита и бить сразу, когда окно крита открыто"));
    private final BoolSetting autoJump = add(new BoolSetting("Прыжок для критов", false)
            .visibleWhen(smartCrit::enabled));
    private final BoolSetting onlyCrit = add(new BoolSetting("Только криты", false));
    private final BoolSetting strikesWithoutSword = add(new BoolSetting("Разящие удары без меча", true)
            .describe("Без меча в руке каждый удар — разящий (критический): авто-прыжок и ожидание окна крита"));
    private final BoolSetting maceSmart = add(new BoolSetting("Умная булава", true)
            .describe("Удары булавой с падения: сама выбирает лучший момент и бьёт даже при КД"));
    private final NumberSetting maceMinFall = add(new NumberSetting("Булава: мин. падение", 2.0, 0.5, 8.0, 0.5, " бл.")
            .visibleWhen(maceSmart::enabled));
    private final ModeSetting maceMoment = add(new ModeSetting("Булава: момент", "Авто", "Авто", "Быстро", "Макс. урон")
            .visibleWhen(maceSmart::enabled)
            .describe("Авто: сама понимает, быстрое падение или медленное"));
    private final BoolSetting maceIgnoreCd = add(new BoolSetting("Булава: игнор КД", true)
            .visibleWhen(maceSmart::enabled)
            .describe("Бить с падения даже если кулдаун булавы не готов"));
    private final BoolSetting sprintReset = add(new BoolSetting("Сброс спринта", true)
            .describe("Человеческий W-tap ПОСЛЕ удара: спринт мягко отпускается и возвращается, как у живого игрока — редко и плавно"));
    private final BoolSetting aimAssistLink = add(new BoolSetting("Связка с AimAssist", true)
            .describe("Придержать удар, пока AimAssist доводит прицел — бить в момент наведения"));

    private LivingEntity aimed;
    private long aimedSince;
    private long delayMs;

    // rotation history — what Shard Nano 2's 32-tick window actually reads, tracked tick by tick
    private float lastTickYaw;
    private float lastTickPitch;
    private float lastDeltaYaw;
    private float lastDeltaPitch;
    private boolean rotationSeen;
    // Shard cadence: recent attack intervals, kept deliberately aperiodic
    private final Deque<Long> recentIntervals = new ArrayDeque<>();
    private long lastAttackAt;
    private long nextMaceAt;

    public TriggerBot() {
        super("TriggerBot", "Бьёт цель под прицелом: обходы Грим/Полар/Шард, умная булава, разящие удары без меча, идеальная связка с AimAssist", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        aimed = null;
        rotationSeen = false;
        recentIntervals.clear();
        lastAttackAt = 0L;
    }

    @Override
    protected void onDisable() {
        SprintReset.cancel();
        SprintReset.restore(MinecraftClient.getInstance());
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        SprintReset.tick(client); // the human W-tap presses "W" back in, in its own time

        // rotation deltas this tick — the exact features a neural aim model reads
        float deltaYaw = 0f;
        float deltaPitch = 0f;
        if (rotationSeen) {
            deltaYaw = MathHelper.wrapDegrees(player.getYaw() - lastTickYaw);
            deltaPitch = player.getPitch() - lastTickPitch;
        }
        lastTickYaw = player.getYaw();
        lastTickPitch = player.getPitch();
        float accelYaw = Math.abs(deltaYaw) - Math.abs(lastDeltaYaw);
        float accelPitch = Math.abs(deltaPitch) - Math.abs(lastDeltaPitch);
        lastDeltaYaw = deltaYaw;
        lastDeltaPitch = deltaPitch;
        rotationSeen = true;

        // real bypasses: Grim hard-flags hits past 3.0 blocks — the profile caps the reach
        double effRange = "Выкл".equals(bypass.get()) ? range.get()
                : Math.min(range.get(), CombatAssist.entityReach(bypass.get(), !player.isOnGround()));
        LivingEntity target = null;
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living && living.isAlive() && living != player
                && !Friends.protects(living) && !AntiBot.isBot(living)
                && living.getBoundingBox().squaredMagnitude(player.getEyePos()) <= effRange * effRange) {
            boolean allowed = living instanceof PlayerEntity p ? players.enabled() && !p.isSpectator()
                    : mobs.enabled();
            if (allowed) {
                target = living;
            }
        }

        // The mace owns the tick while falling: it understands the moment and ignores the
        // cooldown. Everything below only runs when the mace did not take over this tick.
        if (maceSmart.enabled() && holdingMace(player) && !player.isOnGround() && target != null) {
            if (tryMaceStrike(client, player, target, now)) {
                return;
            }
        } else if (maceSmart.enabled() && holdingMace(player) && !player.isOnGround() && target == null) {
            return; // falling with the mace, nobody under the crosshair — never waste the fall
        }

        if (target != aimed) {
            aimed = target;
            aimedSince = now;
            // human reaction: a real hand needs this long after the target appears — attacking
            // in the acquisition tick is the first thing every combat rhythm check looks for
            long reaction = CombatAssist.reactionDelayMs(bypass.get());
            delayMs = Math.max(triggerDelay() + (long) (Clicks.intervalMs(12, 16, 1.0) * 0.35), reaction);
            return;
        }
        if (aimed == null) {
            return;
        }

        boolean critWindow = CombatAssist.canCrit(player);

        // Striking blows without a sword: with no sword in hand every hit is lined up as a
        // critical — a fist or a weak item hits like a real strike instead of a slap. The crit
        // machinery below runs at full strength for those hits, jump included.
        boolean noSword = strikesWithoutSword.enabled() && !isSword(player.getMainHandStack())
                && !holdingMace(player);
        boolean critsOn = smartCrit.enabled() || noSword;

        // Crit setup: a small hop while the crosshair is on the target sets the crit up, and the
        // crit window itself never waits out the human delay — real hands click the moment the
        // hit is there. Without a sword the hop happens even standing still: the fall alone
        // makes the striking blow.
        if (noSword && player.isOnGround() && !player.getAbilities().flying && !player.isUsingItem()) {
            player.jump();
        } else if (critsOn && autoJump.enabled() && player.isOnGround()) {
            CombatAssist.critAutoJump(player);
        }
        if (onlyCrit.enabled() && !critWindow) {
            return;
        }
        long wait = critWindow ? Math.min(delayMs, 25L) : delayMs;
        if (now - aimedSince < wait) {
            return;
        }
        // smart holding: wait out the crit window when a crit is actually on its way, but never
        // stall forever — a striking blow that cannot become a crit (a low ceiling) still lands
        if (critsOn && !critWindow && CombatAssist.holdForCrit(player, true, onlyCrit.enabled())) {
            return;
        }

        // AimAssist link: while the assist is still sweeping the camera toward the target the hit
        // would be swung mid-turn — hold the fire and strike the tick the crosshair settles on
        // the target. This is what makes the pair work as one hand.
        if (aimAssistLink.enabled() && AimAssist.appliedYawDelta() > 2.5f) {
            return;
        }

        // ---- Shard Nano 2 (SpaceTime) / Vulcan window bypass: both read a rotation window
        // around the attack — delta yaw/pitch, attack_this_tick, ticks_since_attack,
        // yaw/pitch acceleration. The hit only ever lands in a ROTATION-QUIET tick: the turn is
        // finished and its acceleration has died BEFORE the attack tick. Judged on the PACKET
        // look (what the server recorded), not the camera — TriggerBot itself never rotates,
        // but a silent aura/AimAssist path can be turning the packet while the camera is still,
        // and the old camera-delta gate called that "quiet". Vulcan's version is coarser: a
        // smooth constant micro-follow is fine there, only acceleration spikes are held.
        String profile = CombatAssist.normalizeBypass(bypass.get());
        if ("ShardAC".equals(profile) || "Vulcan".equals(profile)) {
            float[] predicted = Rotations.lookThisTick();
            float stepYaw = Rotations.hasSent() ? MathHelper.wrapDegrees(predicted[0] - Rotations.sentYaw()) : deltaYaw;
            float stepPitch = Rotations.hasSent() ? predicted[1] - Rotations.sentPitch() : deltaPitch;
            float pAccelYaw = Math.abs(Math.abs(stepYaw) - Math.abs(Rotations.lastStepYaw()));
            float pAccelPitch = Math.abs(Math.abs(stepPitch) - Math.abs(Rotations.lastStepPitch()));
            boolean quiet = "ShardAC".equals(profile)
                    ? Math.abs(stepYaw) < 0.12f && Math.abs(stepPitch) < 0.12f
                            && pAccelYaw <= 0.10f && pAccelPitch <= 0.10f
                    : Math.abs(stepYaw) <= 1.5f && Math.abs(stepPitch) <= 1.5f
                            && pAccelYaw <= 1.2f && pAccelPitch <= 1.2f;
            if (!quiet || AimAssist.appliedYawDelta() > 0.15f) {
                return;
            }
        }

        if (player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0 && !critWindow) {
            return;
        }
        // the crosshair ray already proved the look passes through the target — that is exactly
        // the server's own validation; the movement packet this tick carries this very look

        // no look packet is sent — and the hit is gated on the ray the movement packet will
        // actually carry (this tick's predicted look): the server judges the attack against
        // exactly that packet, so a hit that would miss it is never thrown, whoever steers
        float[] packetLook = Rotations.lookThisTick();
        if (!CombatRay.hitsBox(player.getEyePos(), packetLook[0], packetLook[1],
                aimed.getBoundingBox(), 0.1)) {
            return;
        }
        // a sprinting hit cannot crit: release sprint (one STOP) so this falling strike crits
        if (critsOn && CombatAssist.critReleaseReady(player)) {
            CombatAssist.releaseSprintForCrit(player);
        }
        client.interactionManager.attackEntity(player, aimed);
        player.swingHand(Hand.MAIN_HAND);
        // vanilla drops sprint server-side on the hit itself; the reset is the human W-tap after it
        if (sprintReset.enabled()) {
            SprintReset.afterHit(player);
        }

        // ---- Shard cadence: the next interval is nudged away from every recent one, so
        // "ticks since attack" inside the 32-tick window never becomes a metronome the model
        // can lock onto. Grim/Polar just get a plain human delay.
        long interval = triggerDelay();
        if (("ShardAC".equals(profile) || "Vulcan".equals(profile)) && !recentIntervals.isEmpty()) {
            int guard = 0;
            while (guard++ < 4 && tooCloseToRecent(interval)) {
                interval += ThreadLocalRandom.current().nextLong(45, 110);
            }
        }
        if (lastAttackAt != 0L) {
            long actual = now - lastAttackAt;
            recentIntervals.addLast(actual);
            while (recentIntervals.size() > 4) {
                recentIntervals.removeFirst();
            }
        }
        lastAttackAt = now;
        aimedSince = now;
        delayMs = interval;
    }

    /** Shard: an interval that lands near a recent one is a pattern — push it away. */
    private boolean tooCloseToRecent(long interval) {
        for (long recent : recentIntervals) {
            if (Math.abs(interval - recent) < 35L) {
                return true;
            }
        }
        return false;
    }

    // ---------------------------------------------------------------- mace

    private static boolean holdingMace(ClientPlayerEntity player) {
        return player.getMainHandStack().isOf(Items.MACE);
    }

    private static boolean isSword(ItemStack stack) {
        return SWORDS.contains(stack.getItem());
    }

    /**
     * Smart mace strike from a fall, the same brain AttackAura's mace has: it understands whether
     * the fall is fast or slow, predicts the landing and picks the best moment on its own — and it
     * strikes even through the cooldown. The hit still passes the same attack ray gate: a smash
     * whose ray misses the target is exactly what the server flags.
     */
    private boolean tryMaceStrike(MinecraftClient client, ClientPlayerEntity player, LivingEntity victim, long now) {
        double fall = player.fallDistance;
        if (fall < maceMinFall.getFloat()) {
            return false; // not enough fall yet — the moment is coming
        }
        if (now < nextMaceAt) {
            return true;
        }
        double groundBelow = groundDistance(client, player);
        double fallSpeed = Math.max(0.05, -player.getVelocity().y);
        double ticksToLand = groundBelow / fallSpeed;
        double distanceToTarget = victim.getBoundingBox().squaredMagnitude(player.getEyePos());
        boolean targetEscaping = distanceToTarget > (range.get() - 0.35) * (range.get() - 0.35);
        boolean moment;
        switch (maceMoment.get()) {
            case "Быстро" -> moment = true;
            case "Макс. урон" -> moment = ticksToLand <= 2.0 || targetEscaping || fall >= 20.0;
            default -> moment = ticksToLand <= 3.0 || fallSpeed >= 0.35 || fall >= 6.0 || targetEscaping;
        }
        if (!moment) {
            return true; // wait — the moment is coming, the damage grows
        }
        if (!maceIgnoreCd.enabled() && player.getAttackCooldownProgress(0.5f) < 0.9f) {
            return true;
        }

        // the same ray gate as every other hit — the smash's ray must actually pass through
        // the victim's box in the movement packet this tick carries
        float[] packetLook = Rotations.lookThisTick();
        if (!CombatRay.hitsBox(player.getEyePos(), packetLook[0], packetLook[1],
                victim.getBoundingBox(), 0.1)) {
            return true; // the smash waits for the ray to line up
        }
        client.interactionManager.attackEntity(player, victim);
        player.swingHand(Hand.MAIN_HAND);
        if (sprintReset.enabled()) {
            SprintReset.afterHit(player);
        }
        nextMaceAt = now + ThreadLocalRandom.current().nextLong(220, 320);
        return true;
    }

    /** Distance from the player's feet straight down to the first solid block (capped). */
    private static double groundDistance(MinecraftClient client, ClientPlayerEntity player) {
        Vec3d from = new Vec3d(player.getX(), player.getY(), player.getZ());
        Vec3d to = from.subtract(0.0, 24.0, 0.0);
        var hit = client.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        if (hit.getType() == HitResult.Type.MISS) {
            return 24.0;
        }
        return Math.max(0.0, from.y - hit.getPos().y);
    }

    private long triggerDelay() {
        long[] range = Anticheat.triggerDelayMs(bypass.get());
        return range[0] + ThreadLocalRandom.current().nextLong(range[1] - range[0] + 1);
    }
}
