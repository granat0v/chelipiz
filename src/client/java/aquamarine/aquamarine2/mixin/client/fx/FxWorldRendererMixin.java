package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.render.chams.PlayerChamsRenderer;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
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
    private void aquamarine$captureCamera(CallbackInfo ci,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) Camera camera,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true, ordinal = 0)
                                          Matrix4f positionMatrix,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true, ordinal = 1)
                                          Matrix4f projectionMatrix,
                                          @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) Vector4f fogColor) {
        WorldProjection.capture(camera, positionMatrix, projectionMatrix);
        WorldProjection.captureFog(fogColor);
    }

    /** Player chams: a copy of the frame before the entities are drawn (what glass shows behind a player). */
    @Inject(method = "pushEntityRenders", at = @At("HEAD"))
    private void aquamarine$beforeEntities(MatrixStack matrices, WorldRenderState state,
                                           net.minecraft.client.render.command.OrderedRenderCommandQueue queue,
                                           CallbackInfo ci) {
        aquamarine.aquamarine2.client.dev.FxProfiler.begin(aquamarine.aquamarine2.client.dev.FxProfiler.CHAMS_BEFORE);
        PlayerChamsRenderer.beforeEntities(state);
        aquamarine.aquamarine2.client.dev.FxProfiler.end(aquamarine.aquamarine2.client.dev.FxProfiler.CHAMS_BEFORE);
    }

    /**
     * Player chams: inside the main pass, after the entities were drawn and before the block-breaking overlay and
     * translucent blocks (this method is only called from there).
     */
    @Inject(method = "renderBlockDamage", at = @At("HEAD"))
    private void aquamarine$playerChams(MatrixStack matrices, VertexConsumerProvider.Immediate effects,
                                        WorldRenderState state, CallbackInfo ci) {
        aquamarine.aquamarine2.client.dev.FxProfiler.begin(aquamarine.aquamarine2.client.dev.FxProfiler.CHAMS_AFTER);
        if (aquamarine.aquamarine2.client.replay.ReplayRenderer.active()) {
            // a replay: only the recorded entities, none of the live effects on the hidden real ones
            aquamarine.aquamarine2.client.replay.ReplayRenderer.afterEntities(state, entityRenderManager,
                    entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
            aquamarine.aquamarine2.client.dev.FxProfiler.end(aquamarine.aquamarine2.client.dev.FxProfiler.CHAMS_AFTER);
            return;
        }
        aquamarine.aquamarine2.client.render.chams.PosedBodyRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        PlayerChamsRenderer.afterEntities(state, entityRenderManager, entityRenderCommandQueue,
                entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        aquamarine.aquamarine2.client.render.chams.EspModelRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        aquamarine.aquamarine2.client.render.chams.TargetScanRenderer.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        aquamarine.aquamarine2.client.module.impl.visual.Breadcrumbs.afterEntities(state, entityRenderManager,
                entityRenderCommandQueue, entityRenderDispatcher, bufferBuilders.getEntityVertexConsumers());
        aquamarine.aquamarine2.client.dev.FxProfiler.end(aquamarine.aquamarine2.client.dev.FxProfiler.CHAMS_AFTER);
    }

    /** BlockOutline replaces the vanilla black frame around the targeted block. */
    @Inject(method = "renderTargetBlockOutline", at = @At("HEAD"), cancellable = true)
    private void aquamarine$blockOutline(VertexConsumerProvider.Immediate immediate, MatrixStack matrices,
                                         boolean renderBlockOutline, WorldRenderState renderStates, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.module.impl.visual.BlockOutline.active() != null) {
            ci.cancel();
        }
    }
}
