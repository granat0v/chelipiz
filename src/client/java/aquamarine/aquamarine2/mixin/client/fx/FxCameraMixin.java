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
    @org.spongepowered.asm.mixin.Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @org.spongepowered.asm.mixin.Shadow
    protected abstract void setPos(double x, double y, double z);

    /** Replay: the camera of the player, not ours. */
    @org.spongepowered.asm.mixin.injection.Inject(method = "update", at = @At("TAIL"))
    private void aquamarine$replayCamera(net.minecraft.world.World area, Entity focusedEntity, boolean thirdPerson,
                                         boolean inverseView, float tickProgress,
                                         org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        double[] cam = aquamarine.aquamarine2.client.replay.ReplayCamera.compute();
        if (cam != null) {
            setRotation((float) cam[3], (float) cam[4]);
            setPos(cam[0], cam[1], cam[2]);
        }
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"))
    private float aquamarine$yaw(Entity entity, float tickProgress) {
        return CameraController.yaw(entity, entity.getYaw(tickProgress));
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"))
    private float aquamarine$pitch(Entity entity, float tickProgress) {
        return CameraController.pitch(entity, entity.getPitch(tickProgress));
    }
}
