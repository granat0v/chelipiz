package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.FoxEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class FoxEntityModel extends EntityModel<FoxEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	public ModelPart head;
	private ModelPart body;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart tail;
	private static int SLEEP_TAIL_ANGLE;
	private static float HEAD_Y_PIVOT;
	private static float LEG_Y_PIVOT;
	private float legPitchModifier;
	public FoxEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(FoxEntityRenderState foxEntityRenderState) { throw new UnsupportedOperationException(); }
	public FoxEntityModel() {}
}
