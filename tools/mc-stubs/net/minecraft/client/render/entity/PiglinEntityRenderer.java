package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.model.PiglinEntityModel;
import net.minecraft.client.render.entity.state.PiglinEntityRenderState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.AbstractPiglinEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.util.Identifier;

public class PiglinEntityRenderer extends BipedEntityRenderer<AbstractPiglinEntity, PiglinEntityRenderState, PiglinEntityModel> {
	private static Identifier PIGLIN_TEXTURE;
	private static Identifier PIGLIN_BRUTE_TEXTURE;
	public static HeadFeatureRenderer.HeadTransformation HEAD_TRANSFORMATION;
	public PiglinEntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer mainLayer, EntityModelLayer babyMainLayer, EquipmentModelData<EntityModelLayer> equipmentModelData, EquipmentModelData<EntityModelLayer> equipmentModelData2) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PiglinEntityRenderState piglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public PiglinEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(AbstractPiglinEntity abstractPiglinEntity, PiglinEntityRenderState piglinEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(PiglinEntityRenderState piglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public PiglinEntityRenderer() {}
}
