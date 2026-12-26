package zombie.mixin.client;

import zombie.client.camera.CameraController;
import zombie.client.dev.FxProfiler;
import zombie.client.module.impl.render.AspectRatio;
import zombie.client.render.AquaRenderer;
import zombie.client.render.fx.MotionBlurPass;
import zombie.client.render.fx.WorldFx;
import zombie.client.render.hand.HandChamsRenderer;
import zombie.client.render.world.WetGroundRenderer;
import zombie.mixin.client.fx.FxGameRendererInvoker;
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
    private void zombie$cameraFrame(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        zombie.client.render.fx.CrashBreadcrumb.mark("head0");
        if (!zombie.client.dev.DebugSwitches.headOff()) {
            zombie.client.module.impl.Optimazer.onFrame();
        }
        zombie.client.render.fx.FrameGovernor.update();
        if (MinecraftClient.getInstance().world == null) {
            zombie.client.render.world.WorldProjection.reset();
            MotionBlurPass.reset();
            CameraController.reset();
        }
        zombie.client.dev.FxBench.frame();
        CameraController.frame();
        zombie.client.module.impl.combat.AimAssist.frame(); // the aim hand turns per rendered frame
        zombie.client.render.fx.CrashBreadcrumb.mark("head1");
    }

    /**
     * The 3D effects read the world's depth, so they run right before the depth is cleared for the hand:
     * WetGround first, then every effect of {@link WorldFx}, then the motion blur of the finished world.
     */
    @Inject(method = "renderWorld", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"))
    private void zombie$worldFx(RenderTickCounter tickCounter, CallbackInfo ci) {
        // Phase breadcrumbs (also echoed to the console) pinpoint the last pass before a
        // native driver crash. The settled gate keeps every custom pass out of the first
        // world frames, when chunk streaming and UBO growth coincide with the crashes.
        zombie.client.render.fx.CrashBreadcrumb.mark("wet");
        if (zombie.client.dev.DebugSwitches.passesOff()) {
            return;
        }
        if (!zombie.client.render.world.WorldProjection.settled()) {
            return;
        }
        FxProfiler.begin(FxProfiler.WET);
        WetGroundRenderer.render();
        FxProfiler.end(FxProfiler.WET);
        FxProfiler.begin(FxProfiler.WORLD_FX);
        zombie.client.render.fx.CrashBreadcrumb.mark("skyfx");
        if (!zombie.client.dev.DebugSwitches.skyOff()) {
            zombie.client.render.fx.AmbienceSkyPass.render();
        }
        zombie.client.render.fx.CrashBreadcrumb.mark("night");
        zombie.client.render.fx.NightSkyPass.render();
        zombie.client.render.fx.CrashBreadcrumb.mark("snowsurf");
        zombie.client.render.fx.SnowSurfacePass.render();
        zombie.client.render.fx.CrashBreadcrumb.mark("blood");
        zombie.client.render.fx.BloodFlowersPass.render();
        zombie.client.render.fx.CrashBreadcrumb.mark("fog");
        zombie.client.render.fx.AmbienceFogPass.render();
        zombie.client.render.fx.CrashBreadcrumb.mark("snow3d");
        zombie.client.render.fx.Snow3DPass.render();
        zombie.client.render.fx.CrashBreadcrumb.mark("worldfx");
        WorldFx.render();
        FxProfiler.end(FxProfiler.WORLD_FX);
        FxProfiler.begin(FxProfiler.MOTION_BLUR);
        zombie.client.render.fx.CrashBreadcrumb.mark("mb");
        if (!zombie.client.dev.DebugSwitches.mbOff()) {
            MotionBlurPass.render();
        }
        zombie.client.render.fx.CrashBreadcrumb.mark("mbRet");
        FxProfiler.end(FxProfiler.MOTION_BLUR);
    }

    /** AspectRatio: the world's projection drawn for another screen ratio, stretched over the real one. */
    @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"))
    private void zombie$aspect(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        float aspect = (float) client.getWindow().getFramebufferWidth()
                / Math.max(1, client.getWindow().getFramebufferHeight());
        AspectRatio.apply(cir.getReturnValue(), aspect);
    }

    /** Zoom narrows the world's field of view (the hand keeps its own fixed one). */
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void zombie$zoomFov(Camera camera, float tickProgress, boolean changingFov,
                                    CallbackInfoReturnable<Float> cir) {
        if (changingFov) {
            cir.setReturnValue(CameraController.fov(cir.getReturnValue()));
        }
    }

    /** No hand while zoomed or while Replay renders its own recorded POV hands. */
    @Inject(method = "renderHand", at = @At("HEAD"), cancellable = true)
    private void zombie$hideHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        if (CameraController.hideHand() || zombie.client.replay.ReplayRenderer.povHandActive()) {
            ci.cancel();
        }
    }

    /**
     * Sky composite, right before the hand pass: in 1.21.11 Minecraft draws its own
     * sky+clouds after the depth-clear point (where AmbienceSkyPass pass 1 runs), so
     * the dome blend must happen here or vanilla repaints straight over it. The depth
     * mask comes from the snapshot taken in pass 1 (main depth is cleared by now).
     */
    @Inject(method = "renderWorld", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V"))
    private void zombie$skyComposite(RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!zombie.client.dev.DebugSwitches.skyOff()) {
            zombie.client.render.fx.AmbienceSkyPass.compositeSky();
        }
    }

    /** HandChams: the world is copied once leftovers are flushed, right before the hand is drawn. */
    @Inject(method = "renderHand", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V",
            shift = At.Shift.AFTER, ordinal = 0))
    private void zombie$beforeHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        FxProfiler.begin(FxProfiler.HAND);
        zombie.client.render.fx.CrashBreadcrumb.mark("hand");
        if (zombie.client.render.world.WorldProjection.settled()) {
            HandChamsRenderer.beginHand();
            zombie.client.render.fx.CrashBreadcrumb.mark("bh");
        }
    }

    /** HandChams: the hand has been drawn (and flushed); redraw it with the effect, then the untouched parts. */
    @Inject(method = "renderHand", at = @At("RETURN"))
    private void zombie$handChams(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
        zombie.client.render.fx.CrashBreadcrumb.mark("hand2");
        if (HandChamsRenderer.endHand()) {
            HandChamsRenderer.beginRest();
            try {
                ((FxGameRendererInvoker) (Object) this).zombie$renderHand(tickProgress, sleeping, positionMatrix);
            } finally {
                HandChamsRenderer.endRest();
            }
        }
        FxProfiler.end(FxProfiler.HAND);
    }

    /** Since 1.21.6 the GUI is drawn in one deferred pass; our layer goes right before and after it. */
    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"))
    private void zombie$renderUnderGui(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        FxProfiler.begin(FxProfiler.UI);
        AquaRenderer.renderUnderGui();
        FxProfiler.end(FxProfiler.UI);
    }

    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            shift = At.Shift.AFTER))
    private void zombie$renderUi(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        AquaRenderer.renderFrame();
    }
}
