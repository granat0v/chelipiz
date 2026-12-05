package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PolarBearEntityModel;
import net.minecraft.client.render.entity.state.PolarBearEntityRenderState;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.util.Identifier;

public class PolarBearEntityRenderer extends AgeableMobEntityRenderer<PolarBearEntity, PolarBearEntityRenderState, PolarBearEntityModel> {
	private static Identifier TEXTURE;
	public PolarBearEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PolarBearEntityRenderState polarBearEntityRenderState) { throw new UnsupportedOperationException(); }
	public PolarBearEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(PolarBearEntity polarBearEntity, PolarBearEntityRenderState polarBearEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public PolarBearEntityRenderer() {}
}
