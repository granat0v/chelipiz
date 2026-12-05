package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public interface BlockEntityRenderer<T, S> {
	S createRenderState();
	default void updateRenderState(T blockEntity, S state, float tickProgress, Vec3d cameraPos, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) { throw new UnsupportedOperationException(); }
	void render(S state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState);
	default boolean rendersOutsideBoundingBox() { throw new UnsupportedOperationException(); }
	default int getRenderDistance() { throw new UnsupportedOperationException(); }
	default boolean isInRenderDistance(T blockEntity, Vec3d pos) { throw new UnsupportedOperationException(); }
}
