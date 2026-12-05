package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.RabbitEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class RabbitEntityModel extends EntityModel<RabbitEntityRenderState> {
	private static float HAUNCH_JUMP_PITCH_MULTIPLIER;
	private static float FRONT_LEGS_JUMP_PITCH_MULTIPLIER;
	private static float SCALE;
	private static ModelTransformer ADULT_TRANSFORMER;
	private static ModelTransformer BABY_TRANSFORMER;
	private static String LEFT_HAUNCH;
	private static String RIGHT_HAUNCH;
	private ModelPart leftHaunch;
	private ModelPart rightHaunch;
	private ModelPart leftFrontLeg;
	private ModelPart rightFrontLeg;
	private ModelPart head;
	public RabbitEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(boolean baby) { throw new UnsupportedOperationException(); }
	public void setAngles(RabbitEntityRenderState rabbitEntityRenderState) { throw new UnsupportedOperationException(); }
	public RabbitEntityModel() {}
}
