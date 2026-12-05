package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.BeeEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class BeeEntityModel extends EntityModel<BeeEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static String BONE;
	private static String STINGER;
	private static String LEFT_ANTENNA;
	private static String RIGHT_ANTENNA;
	private static String FRONT_LEGS;
	private static String MIDDLE_LEGS;
	private static String BACK_LEGS;
	private ModelPart bone;
	private ModelPart rightWing;
	private ModelPart leftWing;
	private ModelPart frontLegs;
	private ModelPart middleLegs;
	private ModelPart backLegs;
	private ModelPart stinger;
	private ModelPart leftAntenna;
	private ModelPart rightAntenna;
	private float bodyPitch;
	public BeeEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BeeEntityRenderState beeEntityRenderState) { throw new UnsupportedOperationException(); }
	public BeeEntityModel() {}
}
