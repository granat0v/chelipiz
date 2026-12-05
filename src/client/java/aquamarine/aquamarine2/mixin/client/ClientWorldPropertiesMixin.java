package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.module.TimeChangerModule;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Client-side time-of-day override for TimeChangerModule; restores real server sky time immediately on disable.
 */
@Mixin(ClientWorld.Properties.class)
public class ClientWorldPropertiesMixin {

    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$overrideTimeOfDay(CallbackInfoReturnable<Long> cir) {
        Aquamarine aq = Aquamarine.peek();
        if (aq == null || !aq.isInitialized()) return;
        TimeChangerModule tc = aq.modules().get(TimeChangerModule.class);
        if (tc != null && tc.enabled) {
            cir.setReturnValue(tc.targetTime());
        }
    }
}
