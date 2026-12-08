package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.KillEffect;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** KillEffect: a body replaced by leaves, cubes or a posed copy is not drawn by the game. */
@Mixin(EntityRenderManager.class)
public abstract class FxEntityRenderManagerMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideKilled(Entity entity, Frustum frustum, double x, double y, double z,
                                       CallbackInfoReturnable<Boolean> cir) {
        if (KillEffect.hides(entity) || aquamarine.aquamarine2.client.replay.ReplayRenderer.hides(entity)) {
            cir.setReturnValue(false);
        }
    }
}
