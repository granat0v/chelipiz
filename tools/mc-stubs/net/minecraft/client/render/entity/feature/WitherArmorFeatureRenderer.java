package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.entity.model.WitherEntityModel;
import net.minecraft.client.render.entity.state.WitherEntityRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class WitherArmorFeatureRenderer extends EnergySwirlOverlayFeatureRenderer<WitherEntityRenderState, WitherEntityModel> {
	private static Identifier SKIN;
	private WitherEntityModel model;
	public WitherArmorFeatureRenderer(FeatureRendererContext<WitherEntityRenderState, WitherEntityModel> context, LoadedEntityModels loader) { throw new UnsupportedOperationException(); }
	protected boolean shouldRender(WitherEntityRenderState witherEntityRenderState) { throw new UnsupportedOperationException(); }
	protected float getEnergySwirlX(float partialAge) { throw new UnsupportedOperationException(); }
	protected Identifier getEnergySwirlTexture() { throw new UnsupportedOperationException(); }
	protected WitherEntityModel getEnergySwirlModel() { throw new UnsupportedOperationException(); }
	public WitherArmorFeatureRenderer() {}
}
