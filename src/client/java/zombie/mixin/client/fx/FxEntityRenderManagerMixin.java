package zombie.mixin.client.fx;

import zombie.client.module.impl.render.FuckTrash;
import zombie.client.module.impl.visual.KillEffect;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LightningEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** KillEffect & FuckTrash: hides replaced corpses and vanilla lightning bolts. */
@Mixin(EntityRenderManager.class)
public abstract class FxEntityRenderManagerMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void zombie$hideKilled(Entity entity, Frustum frustum, double x, double y, double z,
                                       CallbackInfoReturnable<Boolean> cir) {
        if ((entity instanceof LightningEntity && FuckTrash.hideVanillaWeather())
                || KillEffect.hides(entity) || zombie.client.replay.ReplayRenderer.hides(entity)
                || zombie.client.module.impl.Optimazer.cullEntity(entity)) {
            cir.setReturnValue(false);
        }
    }
}
