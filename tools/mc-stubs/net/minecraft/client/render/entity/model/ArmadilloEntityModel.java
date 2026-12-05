package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.ArmadilloAnimations;
import net.minecraft.client.render.entity.state.ArmadilloEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class ArmadilloEntityModel extends EntityModel<ArmadilloEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static float MAX_HEAD_PITCH;
	private static float MIN_HEAD_PITCH;
	private static float WALK_ANIMATION_SPEED;
	private static float WALK_ANIMATION_AMPLITUDE;
	private static String HEAD_CUBE;
	private static String RIGHT_EAR_CUBE;
	private static String LEFT_EAR_CUBE;
	private ModelPart body;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart cube;
	private ModelPart head;
	private ModelPart tail;
	private Animation walkingAnimation;
	private Animation unrollingAnimation;
	private Animation rollingAnimation;
	private Animation scaredAnimation;
	public ArmadilloEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(ArmadilloEntityRenderState armadilloEntityRenderState) { throw new UnsupportedOperationException(); }
	public ArmadilloEntityModel() {}
}
