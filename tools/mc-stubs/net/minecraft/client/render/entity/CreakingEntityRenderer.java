package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.feature.EmissiveFeatureRenderer;
import net.minecraft.client.render.entity.model.CreakingEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CreakingEntityRenderState;
import net.minecraft.entity.mob.CreakingEntity;
import net.minecraft.util.Identifier;

public class CreakingEntityRenderer<T> extends MobEntityRenderer<T, CreakingEntityRenderState, CreakingEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier EYES_TEXTURE;
	public CreakingEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(CreakingEntityRenderState creakingEntityRenderState) { throw new UnsupportedOperationException(); }
	public CreakingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T creakingEntity, CreakingEntityRenderState creakingEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public CreakingEntityRenderer() {}
}
