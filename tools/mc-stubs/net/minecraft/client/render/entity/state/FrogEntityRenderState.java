package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.Identifier;

public class FrogEntityRenderState extends LivingEntityRenderState {
	private static Identifier DEFAULT_TEXTURE;
	public boolean insideWaterOrBubbleColumn;
	public AnimationState longJumpingAnimationState;
	public AnimationState croakingAnimationState;
	public AnimationState usingTongueAnimationState;
	public AnimationState idlingInWaterAnimationState;
	public Identifier texture;
}
