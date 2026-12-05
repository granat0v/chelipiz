package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class CreakingEntityRenderState extends LivingEntityRenderState {
	public AnimationState invulnerableAnimationState;
	public AnimationState attackAnimationState;
	public AnimationState crumblingAnimationState;
	public boolean glowingEyes;
	public boolean unrooted;
}
