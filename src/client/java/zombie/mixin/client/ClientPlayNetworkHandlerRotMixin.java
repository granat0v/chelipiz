package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.module.impl.NoRotate;

/**
 * NoRotate: the position part of a server teleport is accepted, but the look part is dropped
 * so the camera (and the silent rotation state) keeps its orientation.
 */
@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerRotMixin {
    @Unique
    private float zombie$prevYaw;
    @Unique
    private float zombie$prevPitch;

    @Inject(method = "onPlayerPositionLook", at = @At("HEAD"))
    private void zombie$captureLook(PlayerPositionLookS2CPacket packet, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            zombie$prevYaw = client.player.getYaw();
            zombie$prevPitch = client.player.getPitch();
        }
    }

    @Inject(method = "onPlayerPositionLook", at = @At("RETURN"))
    private void zombie$restoreLook(PlayerPositionLookS2CPacket packet, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        if (NoRotate.isActive()) {
            client.player.setYaw(zombie$prevYaw);
            client.player.setPitch(zombie$prevPitch);
            // keep the silent look: it steps back toward the camera under the per-tick cap,
            // so the packet stream never jumps by the teleport delta in one tick
        } else {
            // vanilla accepted the server's yaw — re-base the continuous sent yaw onto it.
            // This is the one legal rebase (the server just redefined the facing), and it
            // stops the next movement packet from stepping from a stale pre-teleport look.
            zombie.client.util.Rotations.resyncAfterTeleport(client.player);
        }
    }
}
