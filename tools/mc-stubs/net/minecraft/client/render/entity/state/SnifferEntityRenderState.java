package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class SnifferEntityRenderState extends LivingEntityRenderState {
	public boolean searching;
	public AnimationState diggingAnimationState;
	public AnimationState sniffingAnimationState;
	public AnimationState risingAnimationState;
	public AnimationState feelingHappyAnimationState;
	public AnimationState scentingAnimationState;
}
