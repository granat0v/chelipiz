package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @Inject(method = "getBrightness(Lnet/minecraft/world/dimension/DimensionType;I)F", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$onGetBrightness(DimensionType type, int lightLevel, CallbackInfoReturnable<Float> cir) {
        if (Aquamarine2Client.INSTANCE != null && Aquamarine2Client.INSTANCE.modules().fullbright.isGammaBoostActive()) {
            cir.setReturnValue(1.0f);
        }
    }

    @Inject(method = "getBrightness(FI)F", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$onGetBrightnessAmbient(float ambientLight, int lightLevel, CallbackInfoReturnable<Float> cir) {
        if (Aquamarine2Client.INSTANCE != null && Aquamarine2Client.INSTANCE.modules().fullbright.isGammaBoostActive()) {
            cir.setReturnValue(1.0f);
        }
    }
}
