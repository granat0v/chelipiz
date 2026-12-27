package zombie.client.module.impl.combat;

import zombie.client.combat.BypassProfile;
import zombie.client.combat.CritLogic;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.Friends;
import zombie.client.module.impl.combat.fake.DamageMath;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Rotations;
import zombie.mixin.client.CombatInputAccessor;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.lwjgl.glfw.GLFW;

/**
 * AttackAura, written from scratch on the silent-rotation stack ({@link Rotations},
 * {@link BypassProfile}, {@link CritLogic}). Everything runs in {@link #onTickStart()} —
 * the head of the client tick, before this tick's movement packet leaves — so a strike and
 * the look that carries it always travel in the vanilla order (click, then movement).
 *
 * <p>Distance split: inside <em>Extra aim distance</em> the client has already silently
 * turned onto the target (pre-aim), but strikes only happen inside <em>Range</em>; under
 * Grim the strike itself never leaves past the vanilla 3.0 survival reach.
 *
 * <p>The hand never spams: strikes leave at the profile's charge windows — crits inside the
 * falling window, sweeping full-charge hits on the ground (sprint released for the strike
 * tick so the sweep actually triggers, crowd or not), and an early normal hit only when
 * the target is about to walk out of reach. Crits are automatic and predicted: the jump is
 * timed so the apex and the full charge land together, using both players' velocities and
 * the attack speed of the weapon actually in hand. The mace is scored with the vanilla
 * smash bonus, so a falling smash is thrown even on weapon cooldown when the fall beats
 * the charge — directly, or via the auto-swap state machine.
 *
 * <p>Every number that an anticheat could judge — rotation steps, flicks, GCD quantization,
 * sprint releases, charge windows, swap and hit spacing — comes from the bypass profile,
 * never from constants in this class.
 */
public final class AttackAura extends Module {

    private final NumberSetting range = add(new NumberSetting("Range", 3.0, 2.0, 6.0, 0.1)
            .suffix(" bl")
            .describe("Hit distance to the target's bounding box; under Grim the strike distance clamps to the vanilla 3.0"));
    private final NumberSetting extraRange = add(new NumberSetting("Extra aim distance", 1.5, 0.0, 4.0, 0.1)
            .suffix(" bl")
            .describe("The client silently aims at Range + this distance, while hits stay inside Range"));
    private final ModeSetting bypass = add(new ModeSetting("Bypass", "Grim", "None", "Grim")
            .describe("One Grim profile (new/v2/v3) tuned to the strictest generation; rotations, crit/sweep timing, sprint resets and swaps all read their timings from it"));
    private final ModeSetting moveCorrection = add(new ModeSetting("Move correction", "Free", "Free", "Targeted")
            .describe("Free: movement is untouched, sprint is simply released past the profile's guard angle. "
                    + "Targeted: the input is remapped onto the packet look, so your movement targets the player"));
    private final ModeSetting sprintReset = add(new ModeSetting("Sprint reset", "Legit", "Legit", "Rage")
            .describe("Legit: a human W-tap after every hit (forward and sprint released for a few ticks). "
                    + "Rage: sprint is already released on the strike tick and restored right after"));
    private final BoolSetting hitWhileEating = add(new BoolSetting("Hit while eating", false)
            .describe("Pause eating for the strike tick and resume right after"));
    private final BoolSetting hitInContainers = add(new BoolSetting("Hit in containers", false)
            .describe("Keep hitting while a container/inventory screen is open"));
    private final BoolSetting throughWalls = add(new BoolSetting("Through walls", false)
            .describe("Strike targets with no line of sight (the look still has to be on them)"));
    private final BoolSetting onlyCrits = add(new BoolSetting("Only crits", false)
            .describe("Never strike outside a critical window, not even when the target is about to escape"));
    private final BoolSetting onlyWeapon = add(new BoolSetting("Only with weapon", false)
            .describe("Swords, axes, tridents and maces only — no striking with a bare hand or a tool"));
    private final BoolSetting smartMace = add(new BoolSetting("Smart mace", true)
            .describe("With a mace in hand, ride the fall onto the target and strike at the moment the "
                    + "smash beats waiting — even while the mace charge is still on cooldown"));
    private final BoolSetting autoMaceSwap = add(new BoolSetting("Auto mace swap", false)
            .describe("Falling onto a player with no mace in hand: swap the mace in from the hotbar or the "
                    + "inventory, smash, and swap back"));

    private enum StrikeKind {CRIT, SWEEP, NORMAL, MACE}

    private enum SwapPhase {NONE, DELAY, BACK}

    private static AttackAura instance;

    private LivingEntity target;
    private int tickCounter;
    private long nextHitAtMs;

    // crit jump: the key is pressed for exactly the ticks vanilla needs to leave the ground
    private boolean jumpHeldByAura;
    private int jumpPressedTick;

    // sprint reset state machine (legit W-tap / rage)
    private boolean sprintResetActive;
    private int sprintHoldTicks;
    private boolean forwardSuppressed;

    // eating pause: use is released for the strike tick and resumed on the next one
    private boolean resumeUsePending;

    // mace auto-swap state machine
    private SwapPhase phase = SwapPhase.NONE;
    private int phaseTicks;
    private int phaseAge;
    private int swapCooldownUntilTick;
    private int swapPrevSlot;
    private boolean swapViaInventory;
    private int swapFromInvSlot;

    // movement correction ("Targeted" mode): the raw input is restored before vanilla reads the next one
    private PlayerInput savedRawKeys;
    private PlayerInput savedCorrectedKeys;
    private Vec2f savedRawVector;
    private boolean inputEdited;

    public AttackAura() {
        super("AttackAura", "Hits the nearest valid player: smart crits, sweeping strikes, mace smash and Grim-adapted timing",
                Category.COMBAT);
        instance = this;
    }

    @Override
    public String getSuffix() {
        return bypass.get();
    }

    /** The current target, or null while the aura is off / has none. */
    public static LivingEntity currentTarget() {
        AttackAura self = instance;
        return self != null && self.isEnabled() ? self.target : null;
    }

    /** The running aura, or null — for other combat modules that share the tick and the look. */
    public static AttackAura active() {
        AttackAura self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    private BypassProfile profile() {
        return BypassProfile.of(bypass.get());
    }

    /**
     * Strike distance actually used: under Grim it never exceeds the vanilla survival reach
     * (3.0 to the bounding box) — a longer slider value would flag Reach there. The None
     * profile honours the slider as-is. Pre-aim still uses the raw range.
     */
    private float effRange() {
        return bypass.is("Grim") ? Math.min(3.0f, range.getFloat()) : range.getFloat();
    }

    @Override
    protected void onDisable() {
        ClientPlayerEntity player = mc.player;
        target = null;
        if (player != null) {
            restoreEditedInput(player);
            if (phase != SwapPhase.NONE) {
                restoreSwap(player);
            }
            if (sprintResetActive) {
                endSprintReset(player);
            }
            if (resumeUsePending && physicalPressed(mc.options.useKey)) {
                mc.options.useKey.setPressed(true);
            }
            if (jumpHeldByAura && !physicalPressed(mc.options.jumpKey)) {
                mc.options.jumpKey.setPressed(false);
            }
        }
        sprintResetActive = false;
        resumeUsePending = false;
        jumpHeldByAura = false;
        phase = SwapPhase.NONE;
        Rotations.dropAim();
    }

    @Override
    public void onTickStart() {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null || mc.interactionManager == null) {
            target = null;
            Rotations.dropAim();
            return;
        }
        tickCounter++;
        BypassProfile profile = profile();
        serviceTimers(player);

        target = acquireTarget(player);
        if (target == null) {
            if (phase != SwapPhase.NONE) {
                restoreSwap(player);
            }
            Rotations.dropAim();
            return;
        }

        double closest = closestDistance(player, target);
        double aimRange = range.getFloat() + extraRange.getFloat();
        if (closest > aimRange) {
            if (phase != SwapPhase.NONE) {
                restoreSwap(player);
            }
            Rotations.dropAim();
            return;
        }

        // Pre-aim: from extra range on, the packet look already tracks the target.
        // Skipped when another combat module already acted this tick: it owns the look
        // the following movement packet will carry, and both actions are judged against it.
        if (!Rotations.actedThisTick()) {
            Vec3d aim = aimPoint(target);
            Rotations.aimAt(aim.x, aim.y, aim.z, profile.rotMaxStepDeg, profile.gcdSnap,
                    profile.sprintGuardDeg, profile.momentum, profile.aimJitterDeg);
        }

        if (phase != SwapPhase.NONE) {
            serviceSwapPhase(player, profile, closest);
            return;
        }
        if (closest > effRange()) {
            return;
        }
        if (!screenAllows()) {
            return;
        }
        if (player.isUsingItem() && !hitWhileEating.enabled()) {
            return;
        }
        if (System.currentTimeMillis() < nextHitAtMs) {
            return;
        }
        if (autoMaceSwap.enabled() && tickCounter >= swapCooldownUntilTick && tryStartMaceSwap(player)) {
            return;
        }
        if (smartMace.enabled() && isMace(player.getMainHandStack()) && handleSmartMace(player, profile)) {
            return;
        }
        if (onlyWeapon.enabled() && !isWeapon(player.getMainHandStack())) {
            return;
        }
        handleNormalHit(player, profile);
    }

    // ------------------------------------------------------------------ targeting

    private LivingEntity acquireTarget(ClientPlayerEntity player) {
        double aimRange = range.getFloat() + extraRange.getFloat();
        float[] look = Rotations.silentActive()
                ? Rotations.lookThisTick()
                : new float[]{player.getYaw(), player.getPitch()};
        LivingEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (PlayerEntity candidate : mc.world.getPlayers()) {
            if (!validTarget(player, candidate)) {
                continue;
            }
            double dist = closestDistance(player, candidate);
            if (dist > aimRange) {
                continue;
            }
            Vec3d center = candidate.getBoundingBox().getCenter();
            float[] ang = Rotations.anglesTo(center.x, center.y, center.z);
            double err = Math.max(
                    Math.abs(MathHelper.wrapDegrees(ang[0] - look[0])),
                    Math.abs(ang[1] - look[1]));
            double score = err * 2.0 + dist;
            if (candidate == target) {
                score -= 1.5; // sticky: the current target wins ties, no flickering between two players
            }
            if (score < bestScore) {
                bestScore = score;
                best = candidate;
            }
        }
        return best;
    }

    private static boolean validTarget(ClientPlayerEntity player, PlayerEntity candidate) {
        return candidate != player
                && candidate.isAlive()
                && candidate.getHealth() > 0f
                && !candidate.isSpectator()
                && !candidate.isCreative()
                && !Friends.protects(candidate)
                && !FakePlayer.isDummy(candidate);
    }

    private static Vec3d aimPoint(LivingEntity entity) {
        return entity.getBoundingBox().getCenter();
    }

    /** Eye-to-bounding-box distance: what the server's reach check actually measures. */
    private static double closestDistance(ClientPlayerEntity player, LivingEntity entity) {
        Box box = entity.getBoundingBox();
        Vec3d eye = player.getEyePos();
        Vec3d clamped = new Vec3d(
                clamp(eye.x, box.minX, box.maxX),
                clamp(eye.y, box.minY, box.maxY),
                clamp(eye.z, box.minZ, box.maxZ));
        return eye.distanceTo(clamped);
    }

    private boolean screenAllows() {
        if (mc.currentScreen == null) {
            return true;
        }
        return hitInContainers.enabled() && mc.currentScreen instanceof HandledScreen;
    }

    /** Predicted eye-to-target gap {@code ticks} ahead, both players keeping their velocity. */
    private boolean predictedInRange(ClientPlayerEntity player, LivingEntity entity, int ticks, double limit) {
        Vec3d pp = new Vec3d(player.getX(), player.getY(), player.getZ()).add(player.getVelocity().multiply(ticks));
        Vec3d tp = new Vec3d(entity.getX(), entity.getY(), entity.getZ()).add(entity.getVelocity().multiply(ticks));
        return Math.max(0.0, pp.distanceTo(tp) - 0.9) <= limit;
    }

    /** Another valid player close enough to the target that a sweeping strike splashes onto them. */
    private boolean hasCrowd(ClientPlayerEntity player) {
        Vec3d center = target.getBoundingBox().getCenter();
        for (PlayerEntity other : mc.world.getPlayers()) {
            if (other != target && validTarget(player, other)
                    && other.getBoundingBox().getCenter().distanceTo(center) <= 2.0) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ normal hits, smart crits, sweeps

    /**
     * The strike decision for this tick. Priority: an in-window crit; on the ground a
     * sweeping full-charge hit into a crowd, else the timed jump for a crit, else the
     * sweeping hit itself; airborne, wait out the rise when the crit window is imminent.
     * An undercharged early hit leaves only when the target is about to escape — the aura
     * never spams clicks at partial charge.
     */
    private void handleNormalHit(ClientPlayerEntity player, BypassProfile profile) {
        float charge = player.getAttackCooldownProgress(0f);
        float perTick = attackSpeedPerTick(player);
        boolean onGround = player.isOnGround();
        boolean critNow = CritLogic.canCritNow(onGround, player.getVelocity().y, player.fallDistance,
                player.isGliding(), player.isTouchingWater(), player.isClimbing(), player.hasVehicle());

        if (onlyCrits.enabled()) {
            if (critNow && CritLogic.cooldownReady(charge, profile.critCooldownMin)) {
                tryStrike(player, profile, StrikeKind.CRIT);
            } else if (onGround && shouldJumpForCrit(player, profile, charge, perTick)) {
                pressJump(player);
            }
            return;
        }

        if (critNow) {
            if (CritLogic.cooldownReady(charge, profile.critCooldownMin)) {
                tryStrike(player, profile, StrikeKind.CRIT);
                return;
            }
            // Falling but undercharged: spend the hit now only if the target leaves before the charge peaks.
            if (CritLogic.cooldownReady(charge, profile.attackCooldownMin)) {
                int ticks = CritLogic.ticksToReach(charge, perTick, profile.critCooldownMin);
                if (!predictedInRange(player, target, ticks, effRange())) {
                    tryStrike(player, profile, StrikeKind.NORMAL);
                }
            }
            return;
        }

        if (onGround) {
            boolean sweepReady = CritLogic.cooldownReady(charge, profile.sweepCooldownMin)
                    && !player.isGliding() && !player.getAbilities().flying;
            // A crowd next to the target makes the sweeping hit worth more than the crit jump.
            if (sweepReady && hasCrowd(player)) {
                tryStrike(player, profile, StrikeKind.SWEEP);
                return;
            }
            if (shouldJumpForCrit(player, profile, charge, perTick)) {
                pressJump(player);
                return;
            }
            if (sweepReady) {
                tryStrike(player, profile, StrikeKind.SWEEP);
                return;
            }
            if (CritLogic.cooldownReady(charge, profile.attackCooldownMin)) {
                tryStrike(player, profile, StrikeKind.NORMAL);
            }
            return;
        }

        // Airborne but rising/flat: a crit window is a few ticks away — wait for it while the target stays.
        if (CritLogic.cooldownReady(charge, profile.critCooldownMin)) {
            int toFall = CritLogic.ticksUntilFalling(player.getVelocity().y);
            if (toFall > 0 && toFall <= 3 && predictedInRange(player, target, toFall, effRange())) {
                return;
            }
        }
        if (CritLogic.cooldownReady(charge, profile.attackCooldownMin)) {
            tryStrike(player, profile, StrikeKind.NORMAL);
        }
    }

    /**
     * Jump for the crit only when both peaks coincide: the target is still in reach at the
     * apex (predicted with both velocities) and the charge reaches the crit minimum by the
     * falling window.
     */
    private boolean shouldJumpForCrit(ClientPlayerEntity player, BypassProfile profile, float charge, float perTick) {
        if (player.isGliding() || player.isTouchingWater() || player.isClimbing()
                || player.hasVehicle() || player.horizontalCollision) {
            return false;
        }
        int lead = profile.jumpLeadTicks;
        if (!predictedInRange(player, target, lead, effRange() + 0.3)) {
            return false;
        }
        return CritLogic.willBeReadyIn(charge, perTick, lead + 2, profile.critCooldownMin);
    }

    private void pressJump(ClientPlayerEntity player) {
        if (jumpHeldByAura || !player.isOnGround()) {
            return;
        }
        mc.options.jumpKey.setPressed(true);
        jumpHeldByAura = true;
        jumpPressedTick = tickCounter;
    }

    // ------------------------------------------------------------------ the strike itself

    /**
     * One strike, in vanilla order: claim the tick's action window, flick the packet look
     * onto the target, verify the look the packet will carry (and the line of sight, unless
     * through walls), then attack. Returns false while still turning — the caller retries
     * next tick. A sweeping strike releases sprint on this tick so the sweep triggers; the
     * rage reset does the same for every strike.
     */
    private boolean tryStrike(ClientPlayerEntity player, BypassProfile profile, StrikeKind kind) {
        if (!Rotations.markAction()) {
            return false; // another combat module already used this tick's action window
        }
        Vec3d aim = aimPoint(target);
        float[] ang = Rotations.anglesTo(aim.x, aim.y, aim.z);
        Rotations.setFlickLook(ang[0], ang[1], profile.flickCapDeg, profile.gcdSnap);
        if (!readyToHit(player, profile)) {
            return false;
        }

        if (player.isUsingItem()) {
            resumeUsePending = true;
            mc.options.useKey.setPressed(false);
            player.stopUsingItem();
        }
        if (sprintReset.is("Rage") || kind == StrikeKind.SWEEP) {
            holdSprintDown(player, false); // the strike itself must land unsprinted (sweep + knockback)
        }
        mc.interactionManager.attackEntity(player, target);
        player.swingHand(Hand.MAIN_HAND);
        startPostHitSprintReset(player, profile);
        nextHitAtMs = System.currentTimeMillis() + profile.randHitDelayMs();
        return true;
    }

    private boolean readyToHit(ClientPlayerEntity player, BypassProfile profile) {
        Vec3d aim = aimPoint(target);
        float[] look = Rotations.lookThisTick();
        float[] want = Rotations.anglesTo(aim.x, aim.y, aim.z);
        double err = Math.max(
                Math.abs(MathHelper.wrapDegrees(want[0] - look[0])),
                Math.abs(want[1] - look[1]));
        if (err > profile.hitToleranceDeg) {
            return false;
        }
        return throughWalls.enabled() || hasLineOfSight(player, target);
    }

    private boolean hasLineOfSight(ClientPlayerEntity player, LivingEntity entity) {
        Box box = entity.getBoundingBox();
        Vec3d eye = player.getEyePos();
        Vec3d clamped = new Vec3d(
                clamp(eye.x, box.minX, box.maxX),
                clamp(eye.y, box.minY, box.maxY),
                clamp(eye.z, box.minZ, box.maxZ));
        double dist = eye.distanceTo(clamped);
        if (dist < 1.0e-4) {
            return true;
        }
        BlockHitResult hit = mc.world.raycast(new RaycastContext(eye, clamped,
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, player));
        return hit.getType() == HitResult.Type.MISS || eye.distanceTo(hit.getPos()) >= dist - 0.05;
    }

    // ------------------------------------------------------------------ smart mace (in hand)

    /**
     * Mace already in hand and the player is falling onto the target: strike at the fall
     * moment where the smash stops beating a flat hit — including while the mace charge is
     * on cooldown, because the smash bonus is not charge-scaled. Returns true when the fall
     * owned this tick (struck, or deliberately waiting for a better fall).
     */
    private boolean handleSmartMace(ClientPlayerEntity player, BypassProfile profile) {
        if (player.isOnGround() || player.getVelocity().y >= -0.001 || player.isGliding()) {
            return false;
        }
        if (!isUnderTarget(player, target)) {
            return false;
        }
        double fall = player.fallDistance;
        double feetAboveTarget = player.getY() - target.getBoundingBox().maxY;
        if (fall + Math.max(0.0, feetAboveTarget) < profile.maceMinFall) {
            return false; // this fall can never smash — let the crit logic have the tick
        }

        float charge = player.getAttackCooldownProgress(0f);
        int density = level(player.getMainHandStack(), Enchantments.DENSITY);
        float base = attackDamage(player);
        boolean smashNow = DamageMath.maceSmash(fall, false);
        float expectedNow = CritLogic.maceExpectedDamage(base, charge, fall, density, smashNow);
        double fallNext = fall + Math.abs(player.getVelocity().y);
        boolean smashNext = DamageMath.maceSmash(fallNext, false);
        float expectedNext = CritLogic.maceExpectedDamage(base,
                Math.min(1f, charge + attackSpeedPerTick(player)), fallNext, density, smashNext);

        if (CritLogic.maceHitNow(expectedNow, expectedNext, fall, profile, 0.85f)) {
            tryStrike(player, profile, StrikeKind.MACE);
            return true;
        }
        // About to leave reach: a slightly early smash still beats no hit at all.
        if (!predictedInRange(player, target, 1, effRange() + 0.5)
                && CritLogic.cooldownReady(charge, profile.attackCooldownMin)) {
            tryStrike(player, profile, StrikeKind.MACE);
        }
        return true;
    }

    /** The target is (nearly) under the player's feet: falling onto him smashes. */
    private static boolean isUnderTarget(ClientPlayerEntity player, LivingEntity entity) {
        Vec3d center = entity.getBoundingBox().getCenter();
        double dx = player.getX() - center.x;
        double dz = player.getZ() - center.z;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        return horizontal < 1.5 && player.getY() >= entity.getBoundingBox().maxY - 0.4;
    }

    // ------------------------------------------------------------------ auto mace swap

    /**
     * Falling onto a player with no mace in hand: swap the mace in (hotbar select, or an
     * inventory SWAP click when it is stored in the main inventory), smash during the swap
     * window, then put everything back the way it was.
     */
    private boolean tryStartMaceSwap(ClientPlayerEntity player) {
        if (isMace(player.getMainHandStack()) || player.isOnGround() || player.isGliding()) {
            return false;
        }
        if (player.getVelocity().y >= 0.25 || !isUnderTarget(player, target)) {
            return false;
        }
        var inventory = player.getInventory();
        int selected = inventory.getSelectedSlot();
        int hotbarMace = -1;
        for (int slot = 0; slot < 9; slot++) {
            if (slot != selected && isMace(inventory.getStack(slot))) {
                hotbarMace = slot;
                break;
            }
        }
        BypassProfile profile = profile();
        if (hotbarMace >= 0) {
            swapPrevSlot = selected;
            swapViaInventory = false;
            selectSlot(player, hotbarMace);
        } else {
            if (player.currentScreenHandler != player.playerScreenHandler) {
                return false; // inventory clicks only make sense against the player's own handler
            }
            int invSlot = -1;
            for (int slot = 9; slot < 36; slot++) {
                if (isMace(inventory.getStack(slot))) {
                    invSlot = slot;
                    break;
                }
            }
            if (invSlot < 0) {
                return false;
            }
            swapPrevSlot = selected;
            swapViaInventory = true;
            swapFromInvSlot = invSlot;
            mc.interactionManager.clickSlot(player.playerScreenHandler.syncId, invSlot, selected,
                    SlotActionType.SWAP, player);
        }
        phase = SwapPhase.DELAY;
        phaseTicks = profile.randSwapDelayTicks();
        phaseAge = 0;
        return true;
    }

    private void serviceSwapPhase(ClientPlayerEntity player, BypassProfile profile, double closest) {
        phaseAge++;
        if (phase == SwapPhase.DELAY) {
            if (phaseTicks > 0) {
                phaseTicks--;
                return;
            }
            boolean ready = isMace(player.getMainHandStack())
                    && player.getVelocity().y < -0.001
                    && isUnderTarget(player, target)
                    && closest <= effRange() + 0.5;
            if (ready) {
                if (tryStrike(player, profile, StrikeKind.MACE)) {
                    phase = SwapPhase.BACK;
                    phaseTicks = 1;
                    swapCooldownUntilTick = tickCounter + 14;
                } else if (phaseAge > 10) {
                    restoreSwap(player);
                }
                return;
            }
            if (player.isOnGround() || phaseAge > 12) {
                restoreSwap(player);
            }
            return;
        }
        // BACK: the smash landed; one tick of grace, then everything goes back where it was.
        if (phaseTicks > 0) {
            phaseTicks--;
        }
        if (phaseTicks <= 0) {
            restoreSwap(player);
        }
    }

    private void restoreSwap(ClientPlayerEntity player) {
        if (phase == SwapPhase.NONE || player == null) {
            phase = SwapPhase.NONE;
            return;
        }
        if (swapViaInventory) {
            int selected = player.getInventory().getSelectedSlot();
            mc.interactionManager.clickSlot(player.playerScreenHandler.syncId, swapFromInvSlot, selected,
                    SlotActionType.SWAP, player);
        } else {
            selectSlot(player, swapPrevSlot);
        }
        phase = SwapPhase.NONE;
        phaseAge = 0;
        phaseTicks = 0;
    }

    /** Hotbar select the way a real keypress does it: client slot + the slot packet. */
    private static void selectSlot(ClientPlayerEntity player, int slot) {
        if (player.getInventory().getSelectedSlot() != slot) {
            player.getInventory().setSelectedSlot(slot);
            if (player.networkHandler != null) {
                player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            }
        }
    }

    // ------------------------------------------------------------------ sprint reset

    private void startPostHitSprintReset(ClientPlayerEntity player, BypassProfile profile) {
        if (sprintReset.is("Legit")) {
            if (!sprintResetWorthwhile(player)) {
                return;
            }
            sprintHoldTicks = profile.randSprintHoldTicks();
            sprintResetActive = true;
            forwardSuppressed = true;
            holdSprintDown(player, true);
        } else if (sprintReset.is("Rage")) {
            // Sprint was already released for the strike tick; keep it down until the next tick starts.
            sprintHoldTicks = 1;
            sprintResetActive = true;
            forwardSuppressed = false;
        }
    }

    private static boolean sprintResetWorthwhile(ClientPlayerEntity player) {
        return (player.isSprinting() || mc.options.sprintKey.isPressed() || physicalPressed(mc.options.sprintKey))
                && player.input.getMovementInput().y > 0.1f
                && !player.isGliding()
                && !player.getAbilities().flying
                && !player.horizontalCollision;
    }

    private void holdSprintDown(ClientPlayerEntity player, boolean forwardToo) {
        mc.options.sprintKey.setPressed(false);
        player.setSprinting(false);
        if (forwardToo) {
            mc.options.forwardKey.setPressed(false);
        }
    }

    private void endSprintReset(ClientPlayerEntity player) {
        sprintResetActive = false;
        forwardSuppressed = false;
        sprintHoldTicks = 0;
        if (physicalPressed(mc.options.sprintKey)) {
            mc.options.sprintKey.setPressed(true);
        }
        if (physicalPressed(mc.options.forwardKey)) {
            mc.options.forwardKey.setPressed(true);
        }
    }

    // ------------------------------------------------------------------ per-tick timers

    private void serviceTimers(ClientPlayerEntity player) {
        if (resumeUsePending) {
            resumeUsePending = false;
            if (!player.isUsingItem() && physicalPressed(mc.options.useKey)) {
                mc.options.useKey.setPressed(true);
            }
        }
        if (sprintResetActive) {
            if (sprintHoldTicks > 0) {
                sprintHoldTicks--;
                holdSprintDown(player, forwardSuppressed);
            }
            if (sprintHoldTicks <= 0) {
                endSprintReset(player);
            }
        }
        if (jumpHeldByAura && (!player.isOnGround() || tickCounter - jumpPressedTick >= 2)) {
            if (!physicalPressed(mc.options.jumpKey)) {
                mc.options.jumpKey.setPressed(false);
            }
            jumpHeldByAura = false;
        }
    }

    // ------------------------------------------------------------------ movement correction ("Targeted")

    /** Mixin hook, head of the player tick: undo last tick's correction before vanilla reads input. */
    public static void beforeTick(ClientPlayerEntity player) {
        AttackAura self = instance;
        if (self != null) {
            self.restoreEditedInput(player);
        }
        Rotations.setGuardSuppressed(false);
    }

    /** Mixin hook, right after {@code Input.tick()}: remap the input onto the packet look. */
    public static void beforeMovementInput(ClientPlayerEntity player) {
        AttackAura self = instance;
        if (self == null) {
            return;
        }
        self.correctInput(player);
    }

    private void correctInput(ClientPlayerEntity player) {
        restoreEditedInput(player);
        if (!isEnabled() || !moveCorrection.is("Targeted") || sprintResetActive) {
            return; // a running W-tap owns the input; the correction never fights it
        }
        if (target == null || !Rotations.silentActive() || !canCorrect(player)) {
            return;
        }
        BypassProfile profile = profile();
        float cone = profile.sprintGuardDeg > 0f ? profile.sprintGuardDeg : 55f;
        float[] look = Rotations.lookThisTick();
        float delta = MathHelper.wrapDegrees(look[0] - player.getYaw());
        if (Math.abs(delta) <= cone) {
            return; // inside the guard cone the movement is already explainable: leave it alone
        }
        PlayerInput raw = player.input.playerInput;
        // Strafe toward the packet look: under that look the sideways key IS forward, so sprint
        // stays legal and the movement visibly targets the player.
        boolean strafeRight = delta >= 0f;
        PlayerInput corrected = new PlayerInput(false, false, !strafeRight, strafeRight,
                raw.jump(), raw.sneak(), raw.sprint());
        if (corrected.equals(raw)) {
            return;
        }
        savedRawKeys = raw;
        savedCorrectedKeys = corrected;
        savedRawVector = player.input.getMovementInput();
        ((CombatInputAccessor) (Object) player.input).zombie$setMovementVector(vectorFor(corrected));
        player.input.playerInput = corrected;
        inputEdited = true;
        Rotations.setGuardSuppressed(true);
    }

    private void restoreEditedInput(ClientPlayerEntity player) {
        if (!inputEdited) {
            return;
        }
        if (player != null && player.input.playerInput == savedCorrectedKeys) {
            player.input.playerInput = savedRawKeys;
            ((CombatInputAccessor) (Object) player.input).zombie$setMovementVector(savedRawVector);
        }
        inputEdited = false;
        savedCorrectedKeys = null;
    }

    private static boolean canCorrect(ClientPlayerEntity player) {
        return player.isAlive()
                && !player.isSpectator()
                && !player.hasVehicle()
                && !player.isGliding()
                && !player.getAbilities().flying
                && !player.isClimbing()
                && !player.isTouchingWater()
                && !player.isInLava()
                && !player.isSneaking()
                && !player.isUsingItem()
                && !player.horizontalCollision;
    }

    private static Vec2f vectorFor(PlayerInput keys) {
        float forward = keys.forward() == keys.backward() ? 0.0f : (keys.forward() ? 1.0f : -1.0f);
        float side = keys.left() == keys.right() ? 0.0f : (keys.left() ? 1.0f : -1.0f);
        return new Vec2f(side, forward).normalize();
    }

    // ------------------------------------------------------------------ small helpers

    private static boolean isWeapon(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (stack.isIn(ItemTags.SWORDS) || stack.isOf(Items.TRIDENT) || isMace(stack)) {
            return true;
        }
        String path = Registries.ITEM.getId(stack.getItem()).getPath();
        return path.endsWith("_axe");
    }

    private static boolean isMace(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.isOf(Items.MACE);
    }

    private static int level(ItemStack stack, RegistryKey<Enchantment> key) {
        if (stack == null || stack.isEmpty()) {
            return 0;
        }
        int level = 0;
        for (var entry : stack.getEnchantments().getEnchantmentEntries()) {
            if (entry.getKey().matchesKey(key)) {
                level += entry.getIntValue();
            }
        }
        return level;
    }

    private static float attackSpeedPerTick(ClientPlayerEntity player) {
        var attr = player.getAttributeInstance(EntityAttributes.ATTACK_SPEED);
        float value = attr == null ? 4.0f : (float) attr.getValue();
        return Math.max(0.01f, value) / 20.0f;
    }

    private static float attackDamage(ClientPlayerEntity player) {
        var attr = player.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        return attr == null ? 1.0f : (float) attr.getValue();
    }

    /** Is the physical key (real keyboard state) behind this binding held right now? */
    private static boolean physicalPressed(KeyBinding binding) {
        try {
            InputUtil.Key key = InputUtil.fromTranslationKey(binding.getBoundKeyTranslationKey());
            long handle = mc.getWindow().getHandle();
            if (key.getCategory() == InputUtil.Type.MOUSE) {
                return GLFW.glfwGetMouseButton(handle, key.getCode()) == GLFW.GLFW_PRESS;
            }
            return GLFW.glfwGetKey(handle, key.getCode()) == GLFW.GLFW_PRESS;
        } catch (Exception ignored) {
            return binding.isPressed();
        }
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
