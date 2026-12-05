package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.SwingAnimationType;

public class ArmedEntityRenderState extends LivingEntityRenderState {
	public Arm mainArm;
	public BipedEntityModel.ArmPose rightArmPose;
	public ItemRenderState rightHandItemState;
	public ItemStack rightHandItem;
	public BipedEntityModel.ArmPose leftArmPose;
	public ItemRenderState leftHandItemState;
	public ItemStack leftHandItem;
	public SwingAnimationType swingAnimationType;
	public float handSwingProgress;
	public ItemRenderState getMainHandItemState() { throw new UnsupportedOperationException(); }
	public ItemStack getMainHandItemStack() { throw new UnsupportedOperationException(); }
	public ItemStack getItemStackForArm(Arm arm) { throw new UnsupportedOperationException(); }
	public float getItemUseTime(Arm arm) { throw new UnsupportedOperationException(); }
	public static void updateRenderState(LivingEntity entity, ArmedEntityRenderState state, ItemModelManager itemModelManager, float tickProgress) { throw new UnsupportedOperationException(); }
}
