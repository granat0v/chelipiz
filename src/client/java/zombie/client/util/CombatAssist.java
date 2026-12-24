package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;

/**
 * Shared combat helpers: proper sprint resets and crit timing, used by AttackAura and TriggerBot.
 *
 * <p>The sprint reset is a real W-tap, not a client-side flag flip: the server is told
 * (STOP_SPRINTING) before the hit and told to sprint again (START_SPRINTING) after it, so the
 * hit lands with the sprint off — more knockback dealt, less taken — and sprint is never lost.
 */
public final class CombatAssist {

    private CombatAssist() {
    }

    /** True when the player is in a state where a melee hit counts as a critical hit. */
    public static boolean canCrit(ClientPlayerEntity player) {
        return !player.isOnGround() && player.fallDistance > 0.35 && !player.isTouchingWater()
                && !player.isInLava() && !player.hasVehicle() && !player.getAbilities().flying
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
     * True when a hit should wait for the crit window: "только криты" always holds, "умные криты"
     * holds a beat on the ground but never blocks a real crit while falling.
     */
    public static boolean holdForCrit(ClientPlayerEntity player, boolean smartCrit, boolean onlyCrit) {
        if (canCrit(player)) {
            return false; // the crit window is open — strike now
        }
        if (onlyCrit) {
            return true;
        }
        // smart crits: on the ground with a jump coming up, hold a beat for the better hit
        return smartCrit && player.isOnGround() && !player.isUsingItem()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3
                && player.getAttackCooldownProgress(0.5f) > 0.55f;
    }

    /** W-tap: tell the server sprint is off, so the coming hit is a sprint-reset hit. */
    public static void sprintBefore(ClientPlayerEntity player) {
        if (!player.isSprinting()) {
            return;
        }
        player.setSprinting(false);
        player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                ClientCommandC2SPacket.Mode.STOP_SPRINTING));
    }

    /** Back to sprinting right after the hit — the reset must never leave you walking. */
    public static void sprintAfter(ClientPlayerEntity player) {
        if (player.isSprinting() || player.getVelocity().horizontalLengthSquared() <= 1.0e-3
                || player.isUsingItem() || player.horizontalCollision) {
            return;
        }
        player.setSprinting(true);
        player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                ClientCommandC2SPacket.Mode.START_SPRINTING));
    }

    /** Restore sprint after any interruption (module off, screen opened). */
    public static void restoreSprint(MinecraftClient client) {
        ClientPlayerEntity player = client.player;
        if (player != null && !player.isSprinting() && !player.isUsingItem()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            player.setSprinting(true);
            player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                    ClientCommandC2SPacket.Mode.START_SPRINTING));
        }
    }
}
