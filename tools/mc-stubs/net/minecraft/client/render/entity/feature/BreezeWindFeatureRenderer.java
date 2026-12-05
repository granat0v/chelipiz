package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.BreezeEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.entity.state.BreezeEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class BreezeWindFeatureRenderer extends FeatureRenderer<BreezeEntityRenderState, BreezeEntityModel> {
	private static Identifier TEXTURE;
	private BreezeEntityModel model;
	public BreezeWindFeatureRenderer(FeatureRendererContext<BreezeEntityRenderState, BreezeEntityModel> featureRendererContext, LoadedEntityModels loadedEntityModels) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, BreezeEntityRenderState breezeEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	private float getXOffset(float tickProgress) { throw new UnsupportedOperationException(); }
	public BreezeWindFeatureRenderer() {}
}
