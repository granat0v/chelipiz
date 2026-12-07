package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.KillPoses;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** KillEffect's acted-out deaths: the whole body sinks to its knees, falls, or is lifted onto the cross. */
@Mixin(LivingEntityRenderer.class)
public abstract class FxPosedRendererMixin {
    @Inject(method = "setupTransforms", at = @At("TAIL"))
    private void aquamarine$posedBody(LivingEntityRenderState state, MatrixStack matrices, float bodyYaw,
                                      float baseHeight, CallbackInfo ci) {
        KillPoses.Body body = KillPoses.posed(state);
        if (body != null) {
            KillPoses.applyBody(matrices, body);
        }
    }
}
