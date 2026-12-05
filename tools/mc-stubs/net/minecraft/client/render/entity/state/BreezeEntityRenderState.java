package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class BreezeEntityRenderState extends LivingEntityRenderState {
	public AnimationState idleAnimationState;
	public AnimationState shootingAnimationState;
	public AnimationState slidingAnimationState;
	public AnimationState slidingBackAnimationState;
	public AnimationState inhalingAnimationState;
	public AnimationState longJumpingAnimationState;
}
