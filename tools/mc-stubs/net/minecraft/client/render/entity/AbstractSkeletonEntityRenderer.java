package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;

public abstract class AbstractSkeletonEntityRenderer<T, S> extends BipedEntityRenderer<T, S, SkeletonEntityModel<S>> {
	public AbstractSkeletonEntityRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, EquipmentModelData<EntityModelLayer> equipmentModelData) { throw new UnsupportedOperationException(); }
	public AbstractSkeletonEntityRenderer(EntityRendererFactory.Context context, EquipmentModelData<EntityModelLayer> equipmentModelData, SkeletonEntityModel<S> skeletonEntityModel) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T abstractSkeletonEntity, S skeletonEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(S skeletonEntityRenderState) { throw new UnsupportedOperationException(); }
	protected BipedEntityModel.ArmPose getArmPose(T abstractSkeletonEntity, Arm arm) { throw new UnsupportedOperationException(); }
	public AbstractSkeletonEntityRenderer() {}
}
