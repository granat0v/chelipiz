package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.FuckTrash;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** FuckTrash: the liquid, in-block and fire overlays. */
@Mixin(InGameOverlayRenderer.class)
public abstract class FxInGameOverlayRendererMixin {
    /** FuckTrash "Liquid overlays": no underwater texture. */
    @Inject(method = "renderUnderwaterOverlay", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$noUnderwater(MinecraftClient client, MatrixStack matrices,
                                                VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        if (FuckTrash.hideUnderwater()) {
            ci.cancel();
        }
    }

    /** FuckTrash "In-block overlay": no block texture when the camera is inside a block. */
    @Inject(method = "renderInWallOverlay", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$noInWall(Sprite sprite, MatrixStack matrices, VertexConsumerProvider vertexConsumers,
                                            CallbackInfo ci) {
        if (FuckTrash.hideInWall()) {
            ci.cancel();
        }
    }

    /** FuckTrash "Fire overlay": no flames over the screen while burning. */
    @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$noFire(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite,
                                          CallbackInfo ci) {
        if (FuckTrash.hideFire()) {
            ci.cancel();
        }
    }
}
