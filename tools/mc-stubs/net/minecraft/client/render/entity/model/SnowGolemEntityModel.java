package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class SnowGolemEntityModel extends EntityModel<LivingEntityRenderState> {
	private static String UPPER_BODY;
	private ModelPart upperBody;
	private ModelPart head;
	private ModelPart leftArm;
	private ModelPart rightArm;
	public SnowGolemEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(LivingEntityRenderState livingEntityRenderState) { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public SnowGolemEntityModel() {}
}
