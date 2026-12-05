package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;

public abstract class StuckObjectsFeatureRenderer<M, S> extends FeatureRenderer<PlayerEntityRenderState, M> {
	private Model<S> model;
	private S stuckObjectState;
	private Identifier texture;
	private StuckObjectsFeatureRenderer.RenderPosition renderPosition;
	public StuckObjectsFeatureRenderer(LivingEntityRenderer<?, PlayerEntityRenderState, M> entityRenderer, Model<S> model, S stuckObjectState, Identifier texture, StuckObjectsFeatureRenderer.RenderPosition renderPosition) { throw new UnsupportedOperationException(); }
	protected abstract int getObjectCount(PlayerEntityRenderState playerRenderState);
	private void renderObject(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, float f, float directionX, float directionY, int color) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, PlayerEntityRenderState playerEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	private static float snapToSurfaceBoundary(float f) { throw new UnsupportedOperationException(); }
	public static enum RenderPosition {
		IN_CUBE, ON_SURFACE;
	}
	public StuckObjectsFeatureRenderer() {}
}
