package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.BreezeEyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.BreezeWindFeatureRenderer;
import net.minecraft.client.render.entity.model.BreezeEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BreezeEntityRenderState;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.util.Identifier;

public class BreezeEntityRenderer extends MobEntityRenderer<BreezeEntity, BreezeEntityRenderState, BreezeEntityModel> {
	private static Identifier TEXTURE;
	public BreezeEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(BreezeEntityRenderState breezeEntityRenderState) { throw new UnsupportedOperationException(); }
	public BreezeEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BreezeEntity breezeEntity, BreezeEntityRenderState breezeEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public BreezeEntityRenderer() {}
}
