package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.CowEntityModel;
import net.minecraft.client.render.entity.state.MooshroomEntityRenderState;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class MooshroomMushroomFeatureRenderer extends FeatureRenderer<MooshroomEntityRenderState, CowEntityModel> {
	private BlockRenderManager blockRenderManager;
	public MooshroomMushroomFeatureRenderer(FeatureRendererContext<MooshroomEntityRenderState, CowEntityModel> context, BlockRenderManager blockRenderManager) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, MooshroomEntityRenderState mooshroomEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	private void renderMushroom(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, boolean renderAsModel, int i, BlockState blockState, int j, BlockStateModel blockStateModel) { throw new UnsupportedOperationException(); }
	public MooshroomMushroomFeatureRenderer() {}
}
