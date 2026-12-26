package zombie.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.util.SprintReset;

/**
 * W-tap as a standalone trigger for {@link SprintReset}.
 *
 * <p>The old implementation ran its own timer and called {@code setSprinting(false)} every tick
 * while resetting — which fought AttackAura's/TriggerBot's SprintReset over the same sprint
 * state (one module releasing, the other restoring, packets interleaving) and never produced the
 * smooth human release-press pair SprintReset models. There is now exactly one owner of the
 * W-tap: this module only DETECTS your hit (swing start while the crosshair is on an entity, or
 * the attack cooldown being consumed by a landed swing) and hands it to
 * {@link SprintReset#afterHit}, which does the rare, gentle, human-timed tap. The "Hold" setting
 * is kept for config compatibility but no longer drives a raw sprint override — the tap length
 * is SprintReset's human window.
 */
public final class WTap extends Module {
    private static WTap instance;

    private boolean wasSwinging;

    public WTap() {
        super("WTap", "W-tap после вашего удара: спринт мягко отпускается и возвращается (общий SprintReset с аурой)", Category.MOVEMENT);
        instance = this;
    }

    /** True while a SprintReset W-tap (whoever triggered it) owns the sprint release. */
    public static boolean isResetting() {
        return SprintReset.isResetting();
    }

    @Override
    protected void onDisable() {
        wasSwinging = false;
        SprintReset.cancel();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null) {
            return;
        }
        // the tap's own scheduled restore still has to run even if the swing detection below
        // stays quiet this tick
        SprintReset.tick(client);
        boolean swinging = player.handSwinging;
        if (swinging && !wasSwinging && client.crosshairTarget instanceof EntityHitResult) {
            SprintReset.afterHit(player);
        }
        wasSwinging = swinging;
    }
}
