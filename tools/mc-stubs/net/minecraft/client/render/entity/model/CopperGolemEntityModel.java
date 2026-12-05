package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.CopperGolemAnimations;
import net.minecraft.client.render.entity.state.CopperGolemEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CopperGolemState;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;
import java.util.Set;
import java.util.function.UnaryOperator;

public class CopperGolemEntityModel extends EntityModel<CopperGolemEntityRenderState> implements ModelWithArms<CopperGolemEntityRenderState>, ModelWithHead {
	private static float BODY_SCALE_X;
	private static float BODY_SCALE_Y;
	private static float ANIMATION_SPEED;
	private ModelPart head;
	private ModelPart body;
	private ModelPart rightArm;
	private ModelPart leftArm;
	private Animation walkingWithoutItemAnimation;
	private Animation walkingWithItemAnimation;
	private Animation spinHeadAnimation;
	private Animation gettingItemAnimation;
	private Animation gettingNoItemAnimation;
	private Animation droppingItemAnimation;
	private Animation droppingNoItemAnimation;
	public CopperGolemEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getRunningTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getSittingTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getStarTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getEyesTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(CopperGolemEntityRenderState copperGolemEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setArmAngle(CopperGolemEntityRenderState copperGolemEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public void applyTransform(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public void transformMatricesForBlock(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private void clampArmRotations() { throw new UnsupportedOperationException(); }
	public CopperGolemEntityModel() {}
}
