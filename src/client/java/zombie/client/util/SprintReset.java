package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;

/**
 * Sprint reset the way a real player actually does it — smooth, rare and human, never jerky.
 *
 * <p>Vanilla itself already does half the work: every attack while sprinting switches sprint OFF
 * server-side (that is the 1.9+ sprint-reset mechanic), so nothing needs to be sent before the hit —
 * the old "STOP_SPRINTING before every hit" was both redundant and visible. What a real player does
 * AFTER the hit is a W-tap: release forward for a moment, then press it again — sprint comes back on
 * and the next hit carries the sprint bonus again. This module reproduces exactly that, with human
 * timing: it happens after the hit, not before; it never happens twice within a humanly-impossible
 * interval; it is skipped on some hits entirely (real players don't reset on every single swing); and
 * forward is "released" for a brief random moment before it is "pressed" again — so the FOV eases down
 * and back up gently, the movement slows for a split second like a real released key, and the server
 * sees an ordinary human W-tap. No twitching, no stuttering, nothing for Grim's sprint checks to catch.
 */
public final class SprintReset {

    private static long lastTapAt;
    private static long restoreAt;
    private static long restoreWindowUntil;
    private static boolean pendingRestore;

    private SprintReset() {
    }

    /**
     * Call right AFTER a hit while sprinting. Schedules a human W-tap — released forward now, pressed
     * again a moment later. Does nothing when sprint is not legal, the player is not moving, or the
     * last tap was too recent (a hand cannot tap faster than this).
     */
    public static void afterHit(ClientPlayerEntity player) {
        if (player == null || !player.isSprinting() || !CombatAssist.sprintAllowed(player)
                || player.getVelocity().horizontalLengthSquared() <= 1.0e-3) {
            return;
        }
        long now = System.currentTimeMillis();
        ThreadLocalRandom dice = ThreadLocalRandom.current();
        // a real hand cannot W-tap faster than roughly once per third of a second — and it does not
        // reset on literally every hit either
        if (now - lastTapAt < 300L + (long) (dice.nextDouble() * 400.0)) {
            return;
        }
        if (dice.nextDouble() > 0.85) {
            return; // real players skip the tap sometimes — so do we
        }
        // release "W": vanilla physics drops to a walk for a split second and the server hears it
        player.setSprinting(false);
        player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                ClientCommandC2SPacket.Mode.STOP_SPRINTING));
        lastTapAt = now;
        // press "W" again a human moment later — not in the same instant
        restoreAt = now + (long) (60 + dice.nextDouble() * 110);
        pendingRestore = true;
    }

    /** Ticks the pending W-tap back in — the "hand" presses forward again. Call every tick. */
    public static void tick(MinecraftClient client) {
        if (!pendingRestore) {
            return;
        }
        ClientPlayerEntity player = client.player;
        if (player == null || !player.isAlive()) {
            pendingRestore = false;
            return;
        }
        if (System.currentTimeMillis() < restoreAt) {
            return;
        }
        pendingRestore = false;
        // forward is pressed again — sprint comes back, legally and smoothly
        if (!player.isSprinting() && CombatAssist.sprintAllowed(player)
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            restoreWindowUntil = System.currentTimeMillis() + 150L;
            player.setSprinting(true);
            player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                    ClientCommandC2SPacket.Mode.START_SPRINTING));
        }
    }

    /** True while another module may be owning the W-tap release/restore window. */
    public static boolean isResetting() {
        return pendingRestore || System.currentTimeMillis() < restoreWindowUntil;
    }

    /** Cancels any pending tap (module switched off) — sprint state is left as vanilla has it. */
    public static void cancel() {
        pendingRestore = false;
        restoreWindowUntil = 0L;
    }

    /** Restores sprint if it was interrupted and the player is moving — used when a module turns off. */
    public static void restore(MinecraftClient client) {
        pendingRestore = false;
        restoreWindowUntil = 0L;
        ClientPlayerEntity player = client.player;
        if (player != null && !player.isSprinting() && CombatAssist.sprintAllowed(player)
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            player.setSprinting(true);
            player.networkHandler.sendPacket(new ClientCommandC2SPacket(player,
                    ClientCommandC2SPacket.Mode.START_SPRINTING));
        }
    }
}
