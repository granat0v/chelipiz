package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.FreeLook;
import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Mouse look of the local player: slower while zoomed, turns only the camera during free look. */
@Mixin(Entity.class)
public abstract class FxEntityMixin {
    @ModifyVariable(method = "changeLookDirection", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private double aquamarine$zoomX(double cursorDeltaX) {
        return (Object) this == MinecraftClient.getInstance().player ? cursorDeltaX * Zoom.sensitivity() : cursorDeltaX;
    }

    @ModifyVariable(method = "changeLookDirection", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private double aquamarine$zoomY(double cursorDeltaY) {
        return (Object) this == MinecraftClient.getInstance().player ? cursorDeltaY * Zoom.sensitivity() : cursorDeltaY;
    }

    @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
    private void aquamarine$freeLook(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if ((Object) this == MinecraftClient.getInstance().player && FreeLook.capturing()) {
            FreeLook.look(cursorDeltaX, cursorDeltaY);
            ci.cancel();
        }
    }
}
