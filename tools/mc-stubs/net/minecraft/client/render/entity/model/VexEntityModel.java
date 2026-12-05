package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.VexEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public class VexEntityModel extends EntityModel<VexEntityRenderState> implements ModelWithArms<VexEntityRenderState> {
	private ModelPart body;
	private ModelPart rightArm;
	private ModelPart leftArm;
	private ModelPart rightWing;
	private ModelPart leftWing;
	private ModelPart head;
	public VexEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(VexEntityRenderState vexEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setChargingArmAngles(boolean bl, boolean bl2, float f) { throw new UnsupportedOperationException(); }
	public void setArmAngle(VexEntityRenderState vexEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	private void translateForHand(MatrixStack matrices, boolean mainHand) { throw new UnsupportedOperationException(); }
	public VexEntityModel() {}
}
