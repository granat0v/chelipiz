package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Esp;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ESP: entities it highlights get the vanilla glowing outline. */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void aquamarine$outline(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (Esp.color(entity) >= 0) {
            cir.setReturnValue(true);
        }
    }
}
