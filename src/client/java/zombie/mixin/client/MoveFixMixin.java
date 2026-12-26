package zombie.mixin.client;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.module.impl.MoveFix;

/** Applies MoveFix before vanilla turns the input into this tick's movement speeds. */
@Mixin(ClientPlayerEntity.class)
public class MoveFixMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void zombie$moveFixBeforeTick(CallbackInfo ci) {
        MoveFix.beforeTick((ClientPlayerEntity) (Object) this);
    }

    @Inject(method = "tickMovement", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/input/Input;tick()V", shift = At.Shift.AFTER))
    private void zombie$moveFixBeforeInput(CallbackInfo ci) {
        MoveFix.beforeMovementInput((ClientPlayerEntity) (Object) this);
    }
}
