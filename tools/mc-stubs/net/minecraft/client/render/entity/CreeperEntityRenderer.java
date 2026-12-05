package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.CreeperChargeFeatureRenderer;
import net.minecraft.client.render.entity.model.CreeperEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class CreeperEntityRenderer extends MobEntityRenderer<CreeperEntity, CreeperEntityRenderState, CreeperEntityModel> {
	private static Identifier TEXTURE;
	public CreeperEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected void scale(CreeperEntityRenderState creeperEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	protected float getAnimationCounter(CreeperEntityRenderState creeperEntityRenderState) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(CreeperEntityRenderState creeperEntityRenderState) { throw new UnsupportedOperationException(); }
	public CreeperEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(CreeperEntity creeperEntity, CreeperEntityRenderState creeperEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public CreeperEntityRenderer() {}
}
