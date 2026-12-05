package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.module.FullbrightModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Clean gamma override for FullbrightModule without triggering SimpleOption slider range errors
 * or adding visible Night Vision potion icons.
 */
@Mixin(SimpleOption.class)
public class SimpleOptionMixin<T> {

    @SuppressWarnings("unchecked")
    @Inject(method = "getValue", at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$overrideGamma(CallbackInfoReturnable<T> cir) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;
        if ((Object) this == mc.options.getGamma()) {
            Aquamarine aq = Aquamarine.peek();
            if (aq != null && aq.isInitialized()) {
                FullbrightModule fb = aq.modules().get(FullbrightModule.class);
                if (fb != null && fb.enabled) {
                    cir.setReturnValue((T) Double.valueOf(fb.strength.getFloat()));
                }
            }
        }
    }
}
