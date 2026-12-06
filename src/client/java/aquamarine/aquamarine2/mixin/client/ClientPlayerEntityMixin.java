package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.NoSlow;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** NoSlow: movement input is not scaled down and sprinting is kept while the chosen items are in use. */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    @Redirect(method = "applyMovementSpeedFactors", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
    private boolean aquamarine$noSlow(ClientPlayerEntity player) {
        return player.isUsingItem() && !NoSlow.ignores(player);
    }

    @Inject(method = "isBlockedFromSprinting", at = @At("HEAD"), cancellable = true)
    private void aquamarine$keepSprint(CallbackInfoReturnable<Boolean> cir) {
        if (NoSlow.ignores((ClientPlayerEntity) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
