package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public class SkeletonEntityModel<S> extends BipedEntityModel<S> {
	public SkeletonEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	protected static void addLimbs(ModelPartData data) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getParchedTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(S skeletonEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setArmAngle(SkeletonEntityRenderState skeletonEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public SkeletonEntityModel() {}
}
