package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.TntMinecartEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.util.math.MathHelper;

public class TntMinecartEntityRenderer extends AbstractMinecartEntityRenderer<TntMinecartEntity, TntMinecartEntityRenderState> {
	public TntMinecartEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected void renderBlock(TntMinecartEntityRenderState tntMinecartEntityRenderState, BlockState blockState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i) { throw new UnsupportedOperationException(); }
	public static void renderFlashingBlock(BlockState state, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, boolean bl, int j) { throw new UnsupportedOperationException(); }
	public TntMinecartEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(TntMinecartEntity tntMinecartEntity, TntMinecartEntityRenderState tntMinecartEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public TntMinecartEntityRenderer() {}
}
