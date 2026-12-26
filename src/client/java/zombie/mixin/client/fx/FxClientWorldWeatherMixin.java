package zombie.mixin.client.fx;

import zombie.client.module.impl.render.FuckTrash;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** FuckTrash: suppresses vanilla lightning sky flashes when weather effects are removed. */
@Mixin(ClientWorld.class)
public abstract class FxClientWorldWeatherMixin {
    @Inject(method = "getLightningTicksLeft", at = @At("HEAD"), cancellable = true)
    private void zombie$hideLightningFlash(CallbackInfoReturnable<Integer> cir) {
        if (FuckTrash.hideVanillaWeather()) {
            cir.setReturnValue(0);
        }
    }
}
