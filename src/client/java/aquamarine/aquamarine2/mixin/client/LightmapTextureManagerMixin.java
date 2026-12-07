package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.render.FullBright;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** FullBright: the night-vision strength (4th value) and the gamma (7th value) of the light map uniforms. */
@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @ModifyArg(method = "update", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 3))
    private float aquamarine$nightVision(float value) {
        return FullBright.nightVision(value);
    }

    @ModifyArg(method = "update", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 6))
    private float aquamarine$gamma(float value) {
        return FullBright.gamma(value);
    }
}
