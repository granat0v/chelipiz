package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.ArmorStandEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;

public class ArmorStandEntityModel extends ArmorStandArmorEntityModel {
	private static String RIGHT_BODY_STICK;
	private static String LEFT_BODY_STICK;
	private static String SHOULDER_STICK;
	private static String BASE_PLATE;
	private ModelPart rightBodyStick;
	private ModelPart leftBodyStick;
	private ModelPart shoulderStick;
	private ModelPart basePlate;
	public ArmorStandEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(ArmorStandEntityRenderState armorStandEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setArmAngle(ArmorStandEntityRenderState armorStandEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public ArmorStandEntityModel() {}
}
