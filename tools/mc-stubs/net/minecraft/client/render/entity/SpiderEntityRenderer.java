package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.SpiderEyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.Identifier;

public class SpiderEntityRenderer<T> extends MobEntityRenderer<T, LivingEntityRenderState, SpiderEntityModel> {
	private static Identifier TEXTURE;
	public SpiderEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public SpiderEntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	protected float getLyingPositionRotationDegrees() { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T spiderEntity, LivingEntityRenderState livingEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public SpiderEntityRenderer() {}
}
