package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class BatEntityRenderState extends LivingEntityRenderState {
	public boolean roosting;
	public AnimationState flyingAnimationState;
	public AnimationState roostingAnimationState;
}
