package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Esp;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ESP: the outline takes its color from the team color, so that is where the chosen color goes. */
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void aquamarine$espColor(CallbackInfoReturnable<Integer> cir) {
        int color = Esp.color((Entity) (Object) this);
        if (color >= 0) {
            cir.setReturnValue(color);
        }
    }
}
