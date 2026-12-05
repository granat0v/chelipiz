package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class SpiderEyesFeatureRenderer<M> extends EyesFeatureRenderer<LivingEntityRenderState, M> {
	private static RenderLayer SKIN;
	public SpiderEyesFeatureRenderer(FeatureRendererContext<LivingEntityRenderState, M> featureRendererContext) { throw new UnsupportedOperationException(); }
	public RenderLayer getEyesTexture() { throw new UnsupportedOperationException(); }
	public SpiderEyesFeatureRenderer() {}
}
