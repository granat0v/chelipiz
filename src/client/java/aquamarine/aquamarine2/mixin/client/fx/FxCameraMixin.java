package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.camera.CameraController;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** FreeLook: the camera follows the free-look angles instead of the player's. */
@Mixin(Camera.class)
public abstract class FxCameraMixin {
    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"))
    private float aquamarine$yaw(Entity entity, float tickProgress) {
        return CameraController.yaw(entity, entity.getYaw(tickProgress));
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"))
    private float aquamarine$pitch(Entity entity, float tickProgress) {
        return CameraController.pitch(entity, entity.getPitch(tickProgress));
    }
}
