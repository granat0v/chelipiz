package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.ItemStack;

public class LivingHorseEntityRenderState extends LivingEntityRenderState {
	public ItemStack saddleStack;
	public ItemStack armorStack;
	public boolean hasPassengers;
	public boolean waggingTail;
	public float eatingGrassAnimationProgress;
	public float angryAnimationProgress;
	public float eatingAnimationProgress;
}
