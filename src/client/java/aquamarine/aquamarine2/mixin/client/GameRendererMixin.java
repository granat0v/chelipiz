package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.render.AquaRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    /** Since 1.21.6 the GUI is drawn in one deferred pass; our layer goes right after it. */
    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"))
    private void aquamarine$renderUnderGui(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        AquaRenderer.renderUnderGui();
    }

    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            shift = At.Shift.AFTER))
    private void aquamarine$renderUi(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        AquaRenderer.renderFrame();
    }
}
