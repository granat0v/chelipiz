package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.KillPoses;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * KillEffect's acted-out deaths: the real model (and the armour on it, which is posed from the same state) takes the
 * pose of the animation instead of the vanilla one.
 */
@Mixin(BipedEntityModel.class)
public abstract class FxPosedModelMixin {
    @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V", at = @At("TAIL"))
    private void aquamarine$pose(BipedEntityRenderState state, CallbackInfo ci) {
        KillPoses.Body body = KillPoses.posed(state);
        if (body != null) {
            KillPoses.applyModel((BipedEntityModel<?>) (Object) this, body);
        }
    }
}
