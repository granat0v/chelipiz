package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.AllayEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class AllayEntityModel extends EntityModel<AllayEntityRenderState> implements ModelWithArms<AllayEntityRenderState> {
	private ModelPart head;
	private ModelPart body;
	private ModelPart rightArm;
	private ModelPart leftArm;
	private ModelPart rightWing;
	private ModelPart leftWing;
	private static float WING_ANGLE;
	private static float WING_FOLD_ANGLE;
	private static float ARM_ANGLE;
	public AllayEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(AllayEntityRenderState allayEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setArmAngle(AllayEntityRenderState allayEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public AllayEntityModel() {}
}
