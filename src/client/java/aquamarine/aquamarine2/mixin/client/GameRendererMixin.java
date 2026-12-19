package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.camera.CameraController;
import aquamarine.aquamarine2.client.dev.FxProfiler;
import aquamarine.aquamarine2.client.module.impl.render.AspectRatio;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.fx.MotionBlurPass;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.render.hand.HandChamsRenderer;
import aquamarine.aquamarine2.client.render.world.WetGroundRenderer;
import aquamarine.aquamarine2.mixin.client.fx.FxGameRendererInvoker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    /** Camera animations (zoom, free-look return) advance once per frame, before the camera update. */
    @Inject(method = "render", at = @At("HEAD"))
    private void aquamarine$cameraFrame(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        if (MinecraftClient.getInstance().world == null) {
            aquamarine.aquamarine2.client.render.world.WorldProjection.reset();
            MotionBlurPass.reset();
            CameraController.reset();
        }
        aquamarine.aquamarine2.client.dev.FxBench.frame();
        CameraController.frame();
    }

    /**
     * The 3D effects read the world's depth, so they run right before the depth is cleared for the hand:
     * WetGround first, then every effect of {@link WorldFx}, then the motion blur of the finished world.
     */
    @Inject(method = "renderWorld", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"))
    private void aquamarine$worldFx(RenderTickCounter tickCounter, CallbackInfo ci) {
        FxProfiler.begin(FxProfiler.WET);
        WetGroundRenderer.render();
        FxProfiler.end(FxProfiler.WET);
        FxProfiler.begin(FxProfiler.WORLD_FX);
        aquamarine.aquamarine2.client.render.fx.NightSkyPass.render();
        WorldFx.render();
        FxProfiler.end(FxProfiler.WORLD_FX);
        FxProfiler.begin(FxProfiler.MOTION_BLUR);
        MotionBlurPass.render();
        FxProfiler.end(FxProfiler.MOTION_BLUR);
    }

    /** AspectRatio: the world's projection drawn for another screen ratio, stretched over the real one. */
    @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"))
    private void aquamarine$aspect(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        float aspect = (float) client.getWindow().getFramebufferWidth()
                / Math.max(1, client.getWindow().getFramebufferHeight());
        AspectRatio.apply(cir.getReturnValue(), aspect);
    }

    /** Zoom narrows the world's field of view (the hand keeps its own fixed one). */
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void aquamarine$zoomFov(Camera camera, float tickProgress, boolean changingFov,
                                    CallbackInfoReturnable<Float> cir) {
        if (changingFov) {
            cir.setReturnValue(CameraController.fov(cir.getReturnValue()));
        }
    }

    /** No hand while zoomed. */
    @Inject(method = "renderHand", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        if (CameraController.hideHand()) {
            ci.cancel();
        }
    }

    /** HandChams: the world is copied once leftovers are flushed, right before the hand is drawn. */
    @Inject(method = "renderHand", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V",
            shift = At.Shift.AFTER, ordinal = 0))
    private void aquamarine$beforeHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        FxProfiler.begin(FxProfiler.HAND);
        HandChamsRenderer.beginHand();
    }

    /** HandChams: the hand has been drawn (and flushed); redraw it with the effect, then the untouched parts. */
    @Inject(method = "renderHand", at = @At("RETURN"))
    private void aquamarine$handChams(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        if (HandChamsRenderer.endHand()) {
            HandChamsRenderer.beginRest();
            try {
                ((FxGameRendererInvoker) (Object) this).aquamarine$renderHand(tickProgress, sleeping, positionMatrix);
            } finally {
                HandChamsRenderer.endRest();
            }
        }
        FxProfiler.end(FxProfiler.HAND);
    }

    /** Since 1.21.6 the GUI is drawn in one deferred pass; our layer goes right before and after it. */
    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"))
    private void aquamarine$renderUnderGui(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        FxProfiler.begin(FxProfiler.UI);
        AquaRenderer.renderUnderGui();
        FxProfiler.end(FxProfiler.UI);
    }

    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            shift = At.Shift.AFTER))
    private void aquamarine$renderUi(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        AquaRenderer.renderFrame();
    }
}
