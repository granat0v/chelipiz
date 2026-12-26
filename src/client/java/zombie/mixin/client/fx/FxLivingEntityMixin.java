package zombie.mixin.client.fx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import zombie.client.module.impl.render.SwingAnimation;

/** Scales local player hand swing duration for {@link SwingAnimation}. */
@Mixin(LivingEntity.class)
public abstract class FxLivingEntityMixin {
    @Inject(method = "getHandSwingDuration", at = @At("RETURN"), cancellable = true)
    private void zombie$swingDuration(CallbackInfoReturnable<Integer> cir) {
        if ((Object) this == MinecraftClient.getInstance().player) {
            cir.setReturnValue(SwingAnimation.adjustDuration(cir.getReturnValue()));
        }
    }
}
