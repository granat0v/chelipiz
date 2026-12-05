package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.IllagerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.IllagerEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public class IllagerEntityModel<S> extends EntityModel<S> implements ModelWithArms<S>, ModelWithHead {
	private ModelPart head;
	private ModelPart hat;
	private ModelPart arms;
	private ModelPart leftLeg;
	private ModelPart rightLeg;
	private ModelPart rightArm;
	private ModelPart leftArm;
	public IllagerEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(S illagerEntityRenderState) { throw new UnsupportedOperationException(); }
	private ModelPart getAttackingArm(Arm arm) { throw new UnsupportedOperationException(); }
	public ModelPart getHat() { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public void setArmAngle(IllagerEntityRenderState illagerEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public IllagerEntityModel() {}
}
