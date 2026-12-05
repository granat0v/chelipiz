package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class ArmadilloEntityRenderState extends LivingEntityRenderState {
	public boolean rolledUp;
	public AnimationState unrollingAnimationState;
	public AnimationState rollingAnimationState;
	public AnimationState scaredAnimationState;
}
