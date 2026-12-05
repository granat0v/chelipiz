package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.SwingAnimationComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.SwingAnimationType;

public abstract class BipedEntityRenderer<T, S, M> extends AgeableMobEntityRenderer<T, S, M> {
	public BipedEntityRenderer(EntityRendererFactory.Context context, M model, float shadowRadius) { throw new UnsupportedOperationException(); }
	public BipedEntityRenderer(EntityRendererFactory.Context context, M model, M babyModel, float scale) { throw new UnsupportedOperationException(); }
	public BipedEntityRenderer(EntityRendererFactory.Context context, M model, M babyModel, float scale, HeadFeatureRenderer.HeadTransformation headTransformation) { throw new UnsupportedOperationException(); }
	protected BipedEntityModel.ArmPose getArmPose(T entity, Arm arm) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T mobEntity, S bipedEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public static void updateBipedRenderState(LivingEntity entity, BipedEntityRenderState state, float tickProgress, ItemModelManager itemModelResolver) { throw new UnsupportedOperationException(); }
	private static ItemStack getEquippedStack(LivingEntity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private static Arm getPreferredArm(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public BipedEntityRenderer() {}
}
