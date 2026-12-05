package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SilverfishEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.util.Identifier;

public class SilverfishEntityRenderer extends MobEntityRenderer<SilverfishEntity, LivingEntityRenderState, SilverfishEntityModel> {
	private static Identifier TEXTURE;
	public SilverfishEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected float getLyingPositionRotationDegrees() { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public SilverfishEntityRenderer() {}
}
