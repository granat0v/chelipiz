package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.camera.CameraController;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** FreeLook and BetterMinecraft: the camera follows the free-look angles, the smoothed third-person view and the
 *  trailing position instead of the vanilla values. */
@Mixin(Camera.class)
public abstract class FxCameraMixin {
    @org.spongepowered.asm.mixin.Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @org.spongepowered.asm.mixin.Shadow
    protected abstract void setPos(double x, double y, double z);

    /** Replay: the camera of the player, not ours. */
    @Inject(method = "update", at = @At("TAIL"))
    private void aquamarine$replayCamera(net.minecraft.world.World area, Entity focusedEntity, boolean thirdPerson,
                                         boolean inverseView, float tickProgress, CallbackInfo ci) {
        double[] cam = aquamarine.aquamarine2.client.replay.ReplayCamera.compute();
        if (cam != null) {
            setRotation((float) cam[3], (float) cam[4]);
            setPos(cam[0], cam[1], cam[2]);
        }
    }

    /**
     * BetterMinecraft: remember the vanilla angles and the player position so the smoothing can ease toward them.
     * Runs before the redirects below take effect, so the target is always the real view.
     */
    @Inject(method = "update", at = @At("HEAD"))
    private void aquamarine$smoothTarget(net.minecraft.world.World area, Entity focusedEntity, boolean thirdPerson,
                                         boolean inverseView, float tickProgress, CallbackInfo ci) {
        if (focusedEntity == null || aquamarine.aquamarine2.client.replay.ReplayRenderer.active()) {
            CameraController.reset();
            return;
        }
        net.minecraft.util.math.Vec3d playerPos = focusedEntity.getLerpedPos(tickProgress);
        CameraController.smooth(focusedEntity, focusedEntity.getYaw(tickProgress), focusedEntity.getPitch(tickProgress),
                playerPos.x, playerPos.y, playerPos.z);
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"))
    private float aquamarine$yaw(Entity entity, float tickProgress) {
        return CameraController.yaw(entity, entity.getYaw(tickProgress));
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"))
    private float aquamarine$pitch(Entity entity, float tickProgress) {
        return CameraController.pitch(entity, entity.getPitch(tickProgress));
    }

    /** Apply the small player-motion lag after vanilla has calculated the eye height and F5 collision offset. */
    @Inject(method = "update", at = @At("TAIL"))
    private void aquamarine$smoothPosition(net.minecraft.world.World area, Entity focusedEntity, boolean thirdPerson,
                                           boolean inverseView, float tickProgress, CallbackInfo ci) {
        if (focusedEntity == null || !CameraController.positionTrailing()
                || aquamarine.aquamarine2.client.replay.ReplayRenderer.active()) {
            return;
        }
        net.minecraft.util.math.Vec3d pos = ((Camera) (Object) this).getCameraPos();
        double[] eased = CameraController.position(pos.x, pos.y, pos.z);
        setPos(eased[0], eased[1], eased[2]);
    }
}
