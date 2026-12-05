package aquamarine.aquamarine2.client.mixin;

import aquamarine.aquamarine2.client.modules.hud.HudStats;
import aquamarine.aquamarine2.client.render.MeshUniforms;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderSystem.class)
public abstract class RenderSystemMixin {
    @Inject(method = "flipFrame", at = @At("TAIL"))
    private static void aq$flipFrame(CallbackInfo ci) {
        MeshUniforms.flipFrame();
        HudStats.onFrame();
    }
}
