package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public abstract class InGameOverlayRendererMixin {
    @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$onFireOverlay(
            MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci
    ) {
        if (Aquamarine2Client.INSTANCE == null) return;
        VisualModules.CleanOverlayModule co = Aquamarine2Client.INSTANCE.modules().cleanOverlay;
        if (!co.isEnabled()) return;
        if (co.hideFire.get()) {
            ci.cancel();
        } else {
            matrices.translate(0.0f, co.fireOffset.floatValue(), 0.0f);
        }
    }

    @Inject(method = "renderUnderwaterOverlay", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$onUnderwaterOverlay(
            MinecraftClient client, MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci
    ) {
        if (Aquamarine2Client.INSTANCE == null) return;
        VisualModules.CleanOverlayModule co = Aquamarine2Client.INSTANCE.modules().cleanOverlay;
        if (co.isEnabled() && co.hideUnderwater.get()) {
            ci.cancel();
        }
    }
}
