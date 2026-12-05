package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.state.LancerEntityRenderState;
import net.minecraft.util.Arm;
import net.minecraft.util.SwingAnimationType;
import net.minecraft.util.math.MathHelper;

public class ArmPosing {
	public static void hold(ModelPart holdingArm, ModelPart otherArm, ModelPart head, boolean rightArm) { throw new UnsupportedOperationException(); }
	public static void charge(ModelPart holdingArm, ModelPart pullingArm, float crossbowPullTime, float pullProgress, boolean rightArm) { throw new UnsupportedOperationException(); }
	public static void meleeAttack(ModelPart rightArm, ModelPart leftArm, Arm mainArm, float swingProgress, float animationProgress) { throw new UnsupportedOperationException(); }
	public static void swingArm(ModelPart arm, float animationProgress, float sigma) { throw new UnsupportedOperationException(); }
	public static void swingArms(ModelPart rightArm, ModelPart leftArm, float animationProgress) { throw new UnsupportedOperationException(); }
	public static <T extends LancerEntityRenderState>void zombieArms(ModelPart leftArm, ModelPart rightArm, boolean attacking, T lancerEntityRenderState) { throw new UnsupportedOperationException(); }
}
