package zombie.mixin.client;

import zombie.client.util.Rotations;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Swaps the silent look in while {@code sendMovementPackets} builds this tick's packets, so
 * silent rotations ride the vanilla movement stream in vanilla order — never an extra packet.
 */
@Mixin(ClientPlayerEntity.class)
public class SilentRotationMixin {

    @Unique
    private float zombie$realYaw;
    @Unique
    private float zombie$realPitch;

    @Inject(method = "sendMovementPackets", at = @At("HEAD"))
    private void zombie$beforePackets(CallbackInfo ci) {
        ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
        zombie$realYaw = self.getYaw();
        zombie$realPitch = self.getPitch();
        Rotations.beginSend(self);
    }

    @Inject(method = "sendMovementPackets", at = @At("RETURN"))
    private void zombie$afterPackets(CallbackInfo ci) {
        ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
        Rotations.endSend(self, zombie$realYaw, zombie$realPitch);
    }
}
