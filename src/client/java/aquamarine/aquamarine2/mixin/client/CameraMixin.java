package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.PlayerModules;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Inject(
            method = "update",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V",
                    ordinal = 0,
                    shift = At.Shift.AFTER
            )
    )
    private void aquamarine$applyFreelookOrbit(
            BlockView area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci
    ) {
        if (Aquamarine2Client.INSTANCE == null) return;
        PlayerModules.FreelookModule freelook = Aquamarine2Client.INSTANCE.modules().freelook;
        if (freelook.isEnabled()) {
            this.setRotation(freelook.cameraYaw(), freelook.cameraPitch());
        }
    }
}
