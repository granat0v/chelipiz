package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.Properties.class)
public abstract class ClientWorldPropertiesMixin {
    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void aquamarine$overrideTimeOfDay(CallbackInfoReturnable<Long> cir) {
        if (Aquamarine2Client.INSTANCE == null) return;
        VisualModules.TimeChangerModule tc = Aquamarine2Client.INSTANCE.modules().timeChanger;
        if (tc.isEnabled()) {
            cir.setReturnValue(tc.targetTime());
        }
    }
}
