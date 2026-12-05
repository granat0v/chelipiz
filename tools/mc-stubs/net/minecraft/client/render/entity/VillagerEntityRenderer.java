package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.feature.VillagerClothingFeatureRenderer;
import net.minecraft.client.render.entity.feature.VillagerHeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.VillagerResemblingModel;
import net.minecraft.client.render.entity.state.ItemHolderEntityRenderState;
import net.minecraft.client.render.entity.state.VillagerEntityRenderState;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.util.Identifier;

public class VillagerEntityRenderer extends AgeableMobEntityRenderer<VillagerEntity, VillagerEntityRenderState, VillagerResemblingModel> {
	private static Identifier TEXTURE;
	public static HeadFeatureRenderer.HeadTransformation HEAD_TRANSFORMATION;
	public VillagerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(VillagerEntityRenderState villagerEntityRenderState) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(VillagerEntityRenderState villagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public VillagerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(VillagerEntity villagerEntity, VillagerEntityRenderState villagerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public VillagerEntityRenderer() {}
}
