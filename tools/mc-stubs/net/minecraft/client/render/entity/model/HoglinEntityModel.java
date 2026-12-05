package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.HoglinEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class HoglinEntityModel extends EntityModel<HoglinEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static float HEAD_PITCH_START;
	private static float HEAD_PITCH_END;
	private ModelPart head;
	private ModelPart rightEar;
	private ModelPart leftEar;
	private ModelPart body;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart mane;
	public HoglinEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getBabyTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(HoglinEntityRenderState hoglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public HoglinEntityModel() {}
}
