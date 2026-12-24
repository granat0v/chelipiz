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

    /** True when the player is in a state where a melee hit counts as a critical hit. */
    public static boolean canCrit(ClientPlayerEntity player) {
        return !player.isOnGround() && player.fallDistance > 0.35 && !player.isTouchingWater()
                && !player.isInLava() && !player.hasVehicle() && !player.getAbilities().flying
                && !player.isClimbing() && !player.hasStatusEffect(StatusEffects.BLINDNESS)
                && player.getVelocity().y < 0.1;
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
            case "Полар", "PolarAC" -> "PolarAC";
            case "Шард", "ShardAC" -> "ShardAC";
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
            case "GrimNew", "DonutSMP" -> airborne ? 3.1 : 3.0;
            case "PolarAC" -> airborne ? 3.15 : 3.05;
            case "ShardAC" -> airborne ? 3.1 : 3.0;
            default -> 6.0; // «Выкл» — the module's own range rules
        };
    }

    /** Block interaction reach per profile — Grim's own block range is 4.5, we stay under it. */
    public static double blockReach(String bypass) {
        return switch (normalizeBypass(bypass)) {
            case "GrimNew", "PolarAC", "ShardAC", "DonutSMP" -> 4.3;
            default -> 6.0;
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
            case "GrimNew", "DonutSMP" -> 120f;
            case "PolarAC" -> 90f;
            case "ShardAC" -> 70f;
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
            default -> 200f;
        };
    }
}
