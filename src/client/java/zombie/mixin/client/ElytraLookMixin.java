package zombie.mixin.client;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.util.ElytraSilentLook;

/**
 * The silent elytra course: the rotation is swapped to the course for the physics tick — so the
 * flight actually flies it and the movement packets carry the same look — and the real camera is
 * put back right after. The player's view never moves; the flight does.
 */
@Mixin(ClientPlayerEntity.class)
public class ElytraLookMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void zombie$courseBefore(CallbackInfo ci) {
        ElytraSilentLook.beforeTick((ClientPlayerEntity) (Object) this);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void zombie$courseAfter(CallbackInfo ci) {
        ElytraSilentLook.afterTick((ClientPlayerEntity) (Object) this);
    }
}
