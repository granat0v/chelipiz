package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.SheepEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class SheepWoolUndercoatFeatureRenderer extends FeatureRenderer<SheepEntityRenderState, SheepEntityModel> {
	private static Identifier TEXTURE;
	private EntityModel<SheepEntityRenderState> model;
	private EntityModel<SheepEntityRenderState> babyModel;
	public SheepWoolUndercoatFeatureRenderer(FeatureRendererContext<SheepEntityRenderState, SheepEntityModel> context, LoadedEntityModels loader) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, SheepEntityRenderState sheepEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	public SheepWoolUndercoatFeatureRenderer() {}
}
