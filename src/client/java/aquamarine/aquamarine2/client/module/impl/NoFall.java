package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

/** Tells the server the player is on the ground while falling, so no fall damage accumulates. */
public final class NoFall extends Module {
    public NoFall() {
        super("NoFall", "Без урона от падения", Category.PLAYER);
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || player.isCreative() || player.isSpectator() || player.getAbilities().flying || player.isGliding()) {
            return;
        }
        if (player.fallDistance > 2.0 && player.getVelocity().y < 0) {
            player.networkHandler.sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(true, player.horizontalCollision));
        }
    }
}
