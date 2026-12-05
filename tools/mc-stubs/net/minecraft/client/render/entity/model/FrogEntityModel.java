package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.FrogAnimations;
import net.minecraft.client.render.entity.state.FrogEntityRenderState;

public class FrogEntityModel extends EntityModel<FrogEntityRenderState> {
	private static float WALKING_LIMB_ANGLE_SCALE;
	private static float SWIMMING_LIMB_ANGLE_SCALE;
	private static float LIMB_DISTANCE_SCALE;
	private ModelPart body;
	private ModelPart head;
	private ModelPart eyes;
	private ModelPart tongue;
	private ModelPart leftArm;
	private ModelPart rightArm;
	private ModelPart leftLeg;
	private ModelPart rightLeg;
	private ModelPart croakingBody;
	private Animation longJumpingAnimation;
	private Animation croakingAnimation;
	private Animation usingTongueAnimation;
	private Animation swimmingAnimation;
	private Animation walkingAnimation;
	private Animation idlingInWaterAnimation;
	public FrogEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(FrogEntityRenderState frogEntityRenderState) { throw new UnsupportedOperationException(); }
	public FrogEntityModel() {}
}
