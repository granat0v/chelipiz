package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;
import net.minecraft.item.ItemStack;

public class CamelEntityRenderState extends LivingEntityRenderState {
	public ItemStack saddleStack;
	public boolean hasPassengers;
	public float jumpCooldown;
	public AnimationState sittingTransitionAnimationState;
	public AnimationState sittingAnimationState;
	public AnimationState standingTransitionAnimationState;
	public AnimationState idlingAnimationState;
	public AnimationState dashingAnimationState;
}
