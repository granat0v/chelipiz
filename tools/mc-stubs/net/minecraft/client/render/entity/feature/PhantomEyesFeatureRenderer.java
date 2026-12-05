package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.model.PhantomEntityModel;
import net.minecraft.client.render.entity.state.PhantomEntityRenderState;
import net.minecraft.util.Identifier;

public class PhantomEyesFeatureRenderer extends EyesFeatureRenderer<PhantomEntityRenderState, PhantomEntityModel> {
	private static RenderLayer SKIN;
	public PhantomEyesFeatureRenderer(FeatureRendererContext<PhantomEntityRenderState, PhantomEntityModel> featureRendererContext) { throw new UnsupportedOperationException(); }
	public RenderLayer getEyesTexture() { throw new UnsupportedOperationException(); }
	public PhantomEyesFeatureRenderer() {}
}
