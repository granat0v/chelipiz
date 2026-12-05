package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onHasOutline(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (Aquamarine2Client.INSTANCE != null && Aquamarine2Client.INSTANCE.modules().entityEsp.shouldHighlight(entity)) {
            cir.setReturnValue(true);
        }
    }
}
