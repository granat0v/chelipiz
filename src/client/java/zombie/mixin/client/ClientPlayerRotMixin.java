package zombie.mixin.client;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.util.Rotations;

/**
 * Swaps the look while {@code sendMovementPackets} builds its packets so silent
 * rotations ride the vanilla movement stream in a vanilla order.
 */
@Mixin(ClientPlayerEntity.class)
public class ClientPlayerRotMixin {

    @Unique
    private float zombie$realYaw;
    @Unique
    private float zombie$realPitch;

    @Inject(method = "sendMovementPackets", at = @At("HEAD"))
    private void zombie$beforePackets(CallbackInfo ci) {
        ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
        zombie$realYaw = self.getYaw();
        zombie$realPitch = self.getPitch();
        zombie.client.module.impl.Velocity.beforeMoveSend(self);
        Rotations.beginSend(self);
    }

    @Inject(method = "sendMovementPackets", at = @At("RETURN"))
    private void zombie$afterPackets(CallbackInfo ci) {
        ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
        Rotations.endSend(self, zombie$realYaw, zombie$realPitch);
        zombie.client.module.impl.Velocity.afterMoveSend(self);
    }
}
