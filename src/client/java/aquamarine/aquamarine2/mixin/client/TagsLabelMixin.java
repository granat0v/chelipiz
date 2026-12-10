package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.visual.Tags;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Entities that get one of our tags lose their vanilla name label (and the score under it). */
@Mixin(EntityRenderer.class)
public abstract class TagsLabelMixin {
    @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
    private void aquamarine$hideLabel(Entity entity, float tickProgress, CallbackInfoReturnable<EntityRenderState> cir) {
        if (!Tags.handles(entity)) {
            return;
        }
        EntityRenderState state = cir.getReturnValue();
        if (state == null) {
            return;
        }
        // the label (and the score line under a player's name) is only drawn while the display name is set
        state.displayName = null;
    }
}
