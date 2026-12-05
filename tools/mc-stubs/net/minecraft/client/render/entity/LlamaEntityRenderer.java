package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.LlamaDecorFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.LlamaEntityModel;
import net.minecraft.client.render.entity.state.LlamaEntityRenderState;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.util.Identifier;

public class LlamaEntityRenderer extends AgeableMobEntityRenderer<LlamaEntity, LlamaEntityRenderState, LlamaEntityModel> {
	private static Identifier CREAMY_TEXTURE;
	private static Identifier WHITE_TEXTURE;
	private static Identifier BROWN_TEXTURE;
	private static Identifier GRAY_TEXTURE;
	public LlamaEntityRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, EntityModelLayer babyLayer) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LlamaEntityRenderState llamaEntityRenderState) { throw new UnsupportedOperationException(); }
	public LlamaEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(LlamaEntity llamaEntity, LlamaEntityRenderState llamaEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public LlamaEntityRenderer() {}
}
