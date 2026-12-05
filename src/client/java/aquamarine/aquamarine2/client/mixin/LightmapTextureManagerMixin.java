package aquamarine.aquamarine2.client.mixin;

import aquamarine.aquamarine2.client.modules.render.FullBright;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.profiler.Profiler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @Shadow
    @Final
    private com.mojang.blaze3d.textures.GpuTexture glTexture;

    @Inject(
        method = "update",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/util/profiler/Profiler;push(Ljava/lang/String;)V",
            shift = At.Shift.AFTER
        ),
        cancellable = true
    )
    private void onUpdate(float tickProgress, CallbackInfo ci, @Local Profiler profiler) {
        if (FullBright.get() != null && FullBright.get().isEnabled()) {
            RenderSystem.getDevice().createCommandEncoder()
                .clearColorTexture(glTexture, ColorHelper.getArgb(255, 255, 255, 255));
            profiler.pop();
            ci.cancel();
        }
    }
}
