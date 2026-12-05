package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;

public class WardenEntityRenderState extends LivingEntityRenderState {
	public float tendrilAlpha;
	public float heartAlpha;
	public AnimationState roaringAnimationState;
	public AnimationState sniffingAnimationState;
	public AnimationState emergingAnimationState;
	public AnimationState diggingAnimationState;
	public AnimationState attackingAnimationState;
	public AnimationState chargingSonicBoomAnimationState;
}
