package zombie.mixin.client.fx;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import zombie.client.render.chams.PlayerChamsRenderer;
import zombie.client.render.fx.AmbienceSkyPass;
import zombie.client.render.world.WorldProjection;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.FramePass;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.WorldRenderer;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class FxWorldRendererMixin {
    @Shadow
    @Final
    private EntityRenderManager entityRenderManager;
    @Shadow
    @Final
    private OrderedRenderCommandQueueImpl entityRenderCommandQueue;
    @Shadow
    @Final
    private RenderDispatcher entityRenderDispatcher;
    @Shadow
    @Final
    private BufferBuilderStorage bufferBuilders;

    /** Remembers the camera of this frame, so the UI can draw over world positions (name and item tags). */
    // the arguments are picked by type (MixinExtras @Local), so the handler does not name the frame allocator: its
    // class moved between yarn builds (client.util.ObjectAllocator -> client.util.memory.ObjectAllocator)
    @Inject(method = "render", at = @At("HEAD"))
    private void zombie$captureCamera(CallbackInfo ci,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) Camera camera,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true, ordinal = 0)
                                          Matrix4f positionMatrix,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true, ordinal = 1)
                                          Matrix4f projectionMatrix,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) Vector4f fogColor) {
        zombie.client.render.fx.CrashBreadcrumb.mark("cap");
        if (zombie.client.dev.DebugSwitches.worldOff()) {
            return;
        }
        WorldProjection.capture(camera, positionMatrix, projectionMatrix);
        WorldProjection.captureFog(fogColor);
    }

    /**
     * True sky replacement: the vanilla sky frame-graph pass keeps its place,
     * dependencies and transfers, but its renderer Runnable is swapped for the
     * procedural dome, which draws into the main framebuffer before terrain
     * (see AmbienceSkyPass.drawSky). Falls back to the vanilla renderer for
     * the frame whenever the dome cannot draw.
     */
    @WrapOperation(method = "renderSky(Lnet/minecraft/client/render/FrameGraphBuilder;Lnet/minecraft/client/render/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/render/FramePass;setRenderer(Ljava/lang/Runnable;)V"))
    private void zombie$replaceSkyRenderer(FramePass pass, Runnable vanilla, Operation<Void> original) {
        if (!AmbienceSkyPass.replacesSky()) {
            original.call(pass, vanilla);
            return;
        }
        original.call(pass, (Runnable) () -> {
            if (!AmbienceSkyPass.drawSky()) {
                vanilla.run();
            }
        });
    }

    /** No clouds while the dome owns the sky: neither procedural nor vanilla ones. */
    @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true)
    private void zombie$noClouds(CallbackInfo ci) {
        if (AmbienceSkyPass.replacesSky()) {
            ci.cancel();
        }
    }

    /** Player chams: a copy of the frame before the entities are drawn (what glass shows behind a player). */
    @Inject(method = "pushEntityRenders", at = @At("HEAD"))
    private void zombie$beforeEntities(MatrixStack matrices, WorldRenderState state,
                                           net.minecraft.client.render.command.OrderedRenderCommandQueue queue,
                                           CallbackInfo ci) {
        zombie.client.render.fx.CrashBreadcrumb.mark("beforeEnt");
        if (zombie.client.dev.DebugSwitches.worldOff()) {
            return;
        }
        zombie.client.dev.FxProfiler.begin(zombie.client.dev.FxProfiler.CHAMS_BEFORE);
        PlayerChamsRenderer.beforeEntities(state);
        zombie.client.dev.FxProfiler.end(zombie.client.dev.FxProfiler.CHAMS_BEFORE);
    }

    /**
     * Player chams: inside the main pass, after the entities were drawn and before the block-breaking overlay and
     * translucent blocks (this method is only called from there).
     */
    @Inject(method = "renderBlockDamage", at = @At("HEAD"))
    private void zombie$playerChams(MatrixStack matrices, VertexConsumerProvider.Immediate effects,
                                        WorldRenderState state, CallbackInfo ci) {
        zombie.client.render.fx.CrashBreadcrumb.mark("afterEnt");
        if (zombie.client.dev.DebugSwitches.worldOff()) {
            return;
        }
        zombie.client.dev.FxProfiler.begin(zombie.client.dev.FxProfiler.CHAMS_AFTER);
        if (zombie.client.dev.DebugSwitches.afterOff()) {
            zombie.client.dev.FxProfiler.end(zombie.client.dev.FxProfiler.CHAMS_AFTER);
            return;
        }
        if (zombie.client.replay.ReplayRenderer.active()) {
            // a replay: only the recorded entities, none of the live effects on the hidden real ones
            zombie.client.replay.ReplayRenderer.afterEntities(state, entityRenderManager,
                    entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
            zombie.client.dev.FxProfiler.end(zombie.client.dev.FxProfiler.CHAMS_AFTER);
            return;
        }
        zombie.client.render.fx.CrashBreadcrumb.mark("ae-posed");
        zombie.client.render.chams.PosedBodyRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        zombie.client.render.fx.CrashBreadcrumb.mark("ae-chams");
        PlayerChamsRenderer.afterEntities(state, entityRenderManager, entityRenderCommandQueue,
                entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        zombie.client.render.fx.CrashBreadcrumb.mark("ae-esp");
        zombie.client.render.chams.EspModelRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        zombie.client.render.fx.CrashBreadcrumb.mark("ae-scan");
        zombie.client.render.chams.TargetScanRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        zombie.client.render.fx.CrashBreadcrumb.mark("ae-crumbs");
        zombie.client.module.impl.visual.Breadcrumbs.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        zombie.client.dev.FxProfiler.end(zombie.client.dev.FxProfiler.CHAMS_AFTER);
    }

    /** BlockOutline replaces the vanilla black frame around the targeted block. */
    @Inject(method = "renderTargetBlockOutline", at = @At("HEAD"), cancellable = true)
    private void zombie$blockOutline(VertexConsumerProvider.Immediate immediate, MatrixStack matrices,
                                         boolean renderBlockOutline, WorldRenderState renderStates, CallbackInfo ci) {
        if (zombie.client.module.impl.visual.BlockOutline.active() != null) {
            ci.cancel();
        }
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void zombie$worldRendered(CallbackInfo ci) {
        zombie.client.render.fx.CrashBreadcrumb.mark("wrRet");
    }
}
