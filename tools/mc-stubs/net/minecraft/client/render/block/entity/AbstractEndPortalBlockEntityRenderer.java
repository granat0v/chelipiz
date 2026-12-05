package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.EndPortalBlockEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.state.EndPortalBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public abstract class AbstractEndPortalBlockEntityRenderer<T, S> implements BlockEntityRenderer<T, S> {
	public static Identifier SKY_TEXTURE;
	public static Identifier PORTAL_TEXTURE;
	public void updateRenderState(T endPortalBlockEntity, S endPortalBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(S endPortalBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private void renderSides(EnumSet<Direction> sides, Matrix4f matrix, VertexConsumer vertexConsumer) { throw new UnsupportedOperationException(); }
	private void renderSide(EnumSet<Direction> sides, Matrix4f model, VertexConsumer vertices, float x1, float x2, float y1, float y2, float z1, float z2, float z3, float z4, Direction side) { throw new UnsupportedOperationException(); }
	protected float getTopYOffset() { throw new UnsupportedOperationException(); }
	protected float getBottomYOffset() { throw new UnsupportedOperationException(); }
	protected RenderLayer getLayer() { throw new UnsupportedOperationException(); }
}
