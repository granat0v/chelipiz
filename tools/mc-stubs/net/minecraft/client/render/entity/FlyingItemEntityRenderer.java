package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.FlyingItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.BlockPos;

public class FlyingItemEntityRenderer<T> extends EntityRenderer<T, FlyingItemEntityRenderState> {
	private ItemModelManager itemModelManager;
	private float scale;
	private boolean lit;
	public FlyingItemEntityRenderer(EntityRendererFactory.Context ctx, float scale, boolean lit) { throw new UnsupportedOperationException(); }
	public FlyingItemEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(T entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void render(FlyingItemEntityRenderState flyingItemEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public FlyingItemEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T entity, FlyingItemEntityRenderState flyingItemEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public FlyingItemEntityRenderer() {}
}
