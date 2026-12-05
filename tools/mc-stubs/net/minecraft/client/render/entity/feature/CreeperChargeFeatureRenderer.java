package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.CreeperEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.util.Identifier;

public class CreeperChargeFeatureRenderer extends EnergySwirlOverlayFeatureRenderer<CreeperEntityRenderState, CreeperEntityModel> {
	private static Identifier SKIN;
	private CreeperEntityModel model;
	public CreeperChargeFeatureRenderer(FeatureRendererContext<CreeperEntityRenderState, CreeperEntityModel> context, LoadedEntityModels loader) { throw new UnsupportedOperationException(); }
	protected boolean shouldRender(CreeperEntityRenderState creeperEntityRenderState) { throw new UnsupportedOperationException(); }
	protected float getEnergySwirlX(float partialAge) { throw new UnsupportedOperationException(); }
	protected Identifier getEnergySwirlTexture() { throw new UnsupportedOperationException(); }
	protected CreeperEntityModel getEnergySwirlModel() { throw new UnsupportedOperationException(); }
	public CreeperChargeFeatureRenderer() {}
}
