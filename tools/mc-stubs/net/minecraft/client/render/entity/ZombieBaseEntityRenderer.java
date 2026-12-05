package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.SwingAnimationComponent;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.SwingAnimationType;

public abstract class ZombieBaseEntityRenderer<T, S, M> extends BipedEntityRenderer<T, S, M> {
	private static Identifier TEXTURE;
	public ZombieBaseEntityRenderer(EntityRendererFactory.Context context, M mainModel, M babyMainModel, EquipmentModelData<M> equipmentModelData, EquipmentModelData<M> equipmentModelData2) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(S zombieEntityRenderState) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T zombieEntity, S zombieEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(S zombieEntityRenderState) { throw new UnsupportedOperationException(); }
	protected BipedEntityModel.ArmPose getArmPose(T zombieEntity, Arm arm) { throw new UnsupportedOperationException(); }
	public ZombieBaseEntityRenderer() {}
}
