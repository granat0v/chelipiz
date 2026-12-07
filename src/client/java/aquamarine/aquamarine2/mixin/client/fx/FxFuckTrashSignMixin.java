package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.FuckTrash;
import net.minecraft.client.render.block.entity.AbstractSignBlockEntityRenderer;
import net.minecraft.client.render.block.entity.state.SignBlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** FuckTrash "Sign text": the boards stay, the writing goes. */
@Mixin(AbstractSignBlockEntityRenderer.class)
public abstract class FxFuckTrashSignMixin {
    @Inject(method = "renderText", at = @At("HEAD"), cancellable = true)
    private void aquamarine$noText(SignBlockEntityRenderState state, MatrixStack matrices,
                                   OrderedRenderCommandQueue queue, boolean front, CallbackInfo ci) {
        if (FuckTrash.hideSignText()) {
            ci.cancel();
        }
    }
}
