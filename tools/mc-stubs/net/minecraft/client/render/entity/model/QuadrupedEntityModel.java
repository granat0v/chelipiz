package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class QuadrupedEntityModel<T> extends EntityModel<T> {
	protected ModelPart head;
	protected ModelPart body;
	protected ModelPart rightHindLeg;
	protected ModelPart leftHindLeg;
	protected ModelPart rightFrontLeg;
	protected ModelPart leftFrontLeg;
	public QuadrupedEntityModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData(int stanceWidth, boolean leftMirrored, boolean rightMirrored, Dilation dilation) { throw new UnsupportedOperationException(); }
	static void addLegs(ModelPartData root, boolean leftMirrored, boolean rightMirrored, int stanceWidth, Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(T livingEntityRenderState) { throw new UnsupportedOperationException(); }
	public QuadrupedEntityModel() {}
}
