package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;

/**
 * Shared combat helpers, built from what the anticheats actually enforce:
 *
 * <p>Reach — Grim rewinds position history and flags ANY hit past 3.0 blocks on the ground
 * (3.1 in the air), so every bypass profile hard-caps its reach; block interactions cap at 4.3
 * (Grim's block range is 4.5 and the margin absorbs its 0.03/0.0002 movement threshold).
 *
 * <p>Reaction — an attack in the same tick the target was acquired is the first thing every
 * combat check looks for (rotation → attack in one tick); a real hand needs 120-280 ms to react,
 * per profile.
 *
 * <p>Sprint — Grim validates sprint blockage: sprinting while blind, hungry, sneaking or
 * colliding is an impossible state and gets flagged. The sprint reset itself (SprintReset) only
 * ever acts when sprint is legal, so it never creates an illegal state.
 */
public final class CombatAssist {

    private CombatAssist() {
    }

    /**
     * True when a melee hit RIGHT NOW counts as a critical hit under vanilla rules: falling
     * (negative vertical velocity, already fallen a little), attack cooldown essentially full
     * (vanilla requires the charged attack for crits/sweeps), NOT sprinting (a sprint hit is a
     * sprint-knockback hit instead — it cancels the crit), and none of the states that block
     * crits (climbing, flying, vehicle, blindness, fluids). The old version checked neither the
     * sprint state nor the cooldown, so "crit windows" while sprinting at half charge were
     * ordinary hits — smart-crit pacing around them was fiction.
     */
    public static boolean canCrit(ClientPlayerEntity player) {
        return !player.isOnGround() && player.fallDistance > 0.05 && player.getVelocity().y < 0.0
                && !player.isSprinting()
                && player.getAttackCooldownProgress(0.5f) > 0.9f
                && !player.isTouchingWater() && !player.isInLava() && !player.hasVehicle()
                && !player.getAbilities().flying && !player.isClimbing()
                && !player.hasStatusEffect(StatusEffects.BLINDNESS);
    }

    /**
     * Releases sprint (client + server, one explicit STOP packet) so the hit that follows in the
     * same tick can actually crit. Vanilla drops sprint only as part of the attack itself, which
     * is too late — the server judges the crit against the sprint state it already has. Sending
     * the one STOP before the attack, at head-of-tick, is the exact packet a player who lets go
     * of sprint before clicking produces; nothing goes out after the movement packet.
     */
    public static boolean releaseSprintForCrit(ClientPlayerEntity player) {
        if (player == null || !player.isSprinting()) {
            return false;
        }
        player.setSprinting(false);
        if (player.networkHandler != null) {
            player.networkHandler.sendPacket(new ClientCommandC2SPacket(
                    player, ClientCommandC2SPacket.Mode.STOP_SPRINTING));
        }
        return true;
    }

    /** Falling with a charged attack — the crit is one sprint-release away. */
    public static boolean critReleaseReady(ClientPlayerEntity player) {
        return !player.isOnGround() && player.fallDistance > 0.05 && player.getVelocity().y < 0.0
                && player.getAttackCooldownProgress(0.5f) > 0.9f
                && !player.isTouchingWater() && !player.isInLava() && !player.hasVehicle()
                && !player.getAbilities().flying && !player.isClimbing()
                && !player.hasStatusEffect(StatusEffects.BLINDNESS);
    }

    /** The crit setup: a small hop while fighting and moving makes the next hits crits. */
    public static void critAutoJump(ClientPlayerEntity player) {
        if (player.isOnGround() && !player.getAbilities().flying && !player.isUsingItem()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            player.jump();
        }
    }

    /**
     * True when a hit should wait for the crit window: «только криты» always holds, «умные
     * криты» holds a beat on the ground but never blocks a real crit while falling.
     */
    public static boolean holdForCrit(ClientPlayerEntity player, boolean smartCrit, boolean onlyCrit) {
        if (canCrit(player)) {
            return false; // the crit window is open — strike now
        }
        if (onlyCrit) {
            return true;
        }
        return smartCrit && player.isOnGround() && !player.isUsingItem()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3
                && player.getAttackCooldownProgress(0.5f) > 0.55f;
    }

    /** Vanilla sprint legality: Grim flags sprint in states where the game itself blocks it. */
    public static boolean sprintAllowed(ClientPlayerEntity player) {
        return !player.isSneaking() && !player.horizontalCollision && !player.isUsingItem()
                && player.getHungerManager().getFoodLevel() > 6
                && !player.hasStatusEffect(StatusEffects.BLINDNESS);
    }

    // Sprint resetting lives in SprintReset now — a real human W-tap after the hit, never the
    // old pre-hit STOP/START twitching (see SprintReset for the full mechanics).

    /**
     * The profile name in either spelling. Some modules carry localized profile names («Грим»,
     * «Полар») while others use the original ones — both mean the same anticheat, and every
     * limit below must hold regardless of how the module spells it.
     */
    public static String normalizeBypass(String bypass) {
        if (bypass == null) {
            return "Выкл";
        }
        return switch (bypass) {
            case "Грим", "GrimNew" -> "GrimNew";
            case "Полар", "PolarAC", "FunTime" -> "PolarAC";
            case "Шард", "ShardAC" -> "ShardAC";
            case "Вулкан", "Vulcan" -> "Vulcan";
            case "Матрикс", "Matrix" -> "Matrix";
            case "DonutSMP" -> "DonutSMP";
            default -> "Выкл";
        };
    }

    /**
     * The melee reach this profile may use, hard-capped to what the anticheat tolerates:
     * Grim flags anything past 3.0 on the ground (3.1 in the air) the moment it happens.
     */
    public static double entityReach(String bypass, boolean airborne) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> airborne ? 3.05 : 3.0;
            case "PolarAC" -> airborne ? 3.05 : 3.0;
            case "ShardAC" -> airborne ? 3.05 : 3.0;
            case "Vulcan" -> airborne ? 3.05 : 3.0;
            case "Matrix" -> airborne ? 3.05 : 3.0;
            default -> 6.0; // «Выкл» — the module's own range rules
        };
    }

    /** Block interaction reach per profile — Grim's own block range is 4.5, we stay under it. */
    public static double blockReach(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix", "DonutSMP" -> 4.3;
            default -> 6.0;
        };
    }

    /**
     * Per-tick turn cap for the silent layer, degrees. These are the top of what a fast human
     * hand produces in one tick at all (and what the stricter aim models tolerate): Vulcan's
     * AimA/AimB constant/snap heuristics are the tightest, Shard's transformer window next,
     * Grim's GCD-only aim check the loosest. «Выкл» is a human-speed flick, not a teleport.
     */
    public static float turnCapDeg(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> 62f;
            case "PolarAC" -> 58f;
            case "ShardAC" -> 52f;
            case "Vulcan" -> 44f;
            case "Matrix" -> 54f;
            default -> 140f;
        };
    }

    /** Per-tick PITCH turn cap — hands turn slower vertically; several aim models cap pitch separately. */
    public static float pitchCapDeg(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> 26f;
            case "PolarAC" -> 22f;
            case "ShardAC" -> 21f;
            case "Vulcan" -> 17f;
            case "Matrix" -> 22f;
            default -> 90f;
        };
    }

    /**
     * The largest knockback reduction (fraction of the horizontal push) a profile may even ask
     * for. Grim's KnockbackHandler compares the client's movement against the velocity the
     * server sent (confirmed via transactions) with a small offset budget that regenerates
     * slowly — a reduction past this cap is a guaranteed accumulating flag no packet trick can
     * hide, because the server KNOWS what it sent and the client provably received it. Vulcan
     * and Matrix measure the same thing with their own thresholds. On «Выкл» (no anticheat)
     * the cap is 100% — the module's slider rules there, which is the only place a full
     * cancel is honest.
     */
    public static double velocityReductionCap(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> 0.25;
            case "PolarAC" -> 0.35;
            case "ShardAC" -> 0.30;
            case "Vulcan" -> 0.45;
            case "Matrix" -> 0.35;
            default -> 1.0;
        };
    }

    /**
     * Human reaction to a newly appeared target, milliseconds. Attacking in the same tick the
     * target was acquired is exactly what combat rhythm checks (and every neural model's
     * "acquisition→attack" feature) score — a real hand needs this long.
     */
    public static long reactionDelayMs(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> ItemSwap.randomMs(130, 260);
            case "PolarAC" -> ItemSwap.randomMs(110, 240);
            case "ShardAC" -> ItemSwap.randomMs(140, 280);
            case "Vulcan" -> ItemSwap.randomMs(160, 310);
            case "Matrix" -> ItemSwap.randomMs(140, 280);
            default -> ItemSwap.randomMs(0, 30);
        };
    }

    /**
     * Pause after a hotbar slot change before an attack, milliseconds. Real hands scroll and
     * then hit; the server sees the slot packet and the hit in a vanilla-plausible order, and
     * nothing ever lands in the same instant as the switch.
     */
    public static long slotSwapGapMs(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> ItemSwap.randomMs(50, 110);
            case "PolarAC" -> ItemSwap.randomMs(40, 120);
            case "ShardAC" -> ItemSwap.randomMs(60, 130);
            case "Vulcan" -> ItemSwap.randomMs(70, 150);
            case "Matrix" -> ItemSwap.randomMs(60, 140);
            default -> 0L;
        };
    }

    /**
     * Whether the profile allows a snap flick on an action this tick, and its cap in degrees.
     * GrimNew allows only what a fast human hand does, GCD-quantized and capped — never a
     * teleporting snap, because a snap IS the AimModulo360/AimInvalid detection.
     */
    public static float flickCapDeg(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> 110f;
            case "PolarAC" -> 90f;
            case "ShardAC" -> 70f;
            case "Vulcan" -> 55f;
            case "Matrix" -> 75f;
            default -> 180f;
        };
    }

    /**
     * The sprint-guard angle for silent rotations, per profile: when the packet look diverges
     * from the movement direction past this angle, sprint is released so the walk stays
     * explainable by strafing alone. «Выкл» returns 200 — the guard is off, total freedom.
     */
    public static float sprintGuardDeg(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "DonutSMP" -> 40f;
            case "PolarAC" -> 50f;
            case "ShardAC" -> 35f;
            case "Vulcan" -> 30f;
            case "Matrix" -> 45f;
            default -> 200f;
        };
    }
}
