package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

/**
 * Before a melee hit on the ground, reports a tiny hop to the server, so the hit counts as
 * a falling (critical) one without actually jumping.
 */
public final class Criticals extends Module {
    public Criticals() {
        super("Criticals", "Критический удар с земли без прыжка", Category.COMBAT);
    }

    /** Called right before the attack packet is sent. */
    public static void beforeAttack(Entity target) {
        Criticals module = ModuleManager.get(Criticals.class);
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (!module.isEnabled() || player == null || !(target instanceof LivingEntity)) {
            return;
        }
        if (!player.isOnGround() || player.isTouchingWater() || player.isInLava() || player.isClimbing()
                || player.hasVehicle() || player.getAbilities().flying) {
            return;
        }
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        boolean collision = player.horizontalCollision;
        player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y + 0.0625, z, false, collision));
        player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, false, collision));
    }
}
