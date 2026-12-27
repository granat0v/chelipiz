package zombie.mixin.client;

import zombie.client.module.impl.combat.AttackAura;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * AttackAura's "Target" movement correction: restores the edited input at the head of the
 * player tick, and remaps the input right after vanilla has read the keys for this tick.
 */
@Mixin(ClientPlayerEntity.class)
public class AuraMovementMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void zombie$beforeTick(CallbackInfo ci) {
        AttackAura.beforeTick((ClientPlayerEntity) (Object) this);
    }

    @Inject(method = "tickMovement", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/input/Input;tick()V", shift = At.Shift.AFTER))
    private void zombie$beforeMovementInput(CallbackInfo ci) {
        AttackAura.beforeMovementInput((ClientPlayerEntity) (Object) this);
    }
}
