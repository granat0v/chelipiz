package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.AxolotlEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class AxolotlEntityModel extends EntityModel<AxolotlEntityRenderState> {
	public static float MOVING_IN_WATER_LEG_PITCH;
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart tail;
	private ModelPart leftHindLeg;
	private ModelPart rightHindLeg;
	private ModelPart leftFrontLeg;
	private ModelPart rightFrontLeg;
	private ModelPart body;
	private ModelPart head;
	private ModelPart topGills;
	private ModelPart leftGills;
	private ModelPart rightGills;
	public AxolotlEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(AxolotlEntityRenderState axolotlEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setStandingOnGroundAngles(float animationProgress, float headYaw) { throw new UnsupportedOperationException(); }
	private void setMovingOnGroundAngles(float animationProgress, float headYaw) { throw new UnsupportedOperationException(); }
	private void setStandingInWaterAngles(float f, float g) { throw new UnsupportedOperationException(); }
	private void setMovingInWaterAngles(float f, float headPitch, float g) { throw new UnsupportedOperationException(); }
	private void setPlayingDeadAngles(float headYaw) { throw new UnsupportedOperationException(); }
	private void copyLegAngles(float f) { throw new UnsupportedOperationException(); }
	public AxolotlEntityModel() {}
}
