package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.CamelAnimations;
import net.minecraft.client.render.entity.state.CamelEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class CamelEntityModel extends EntityModel<CamelEntityRenderState> {
	private static float LIMB_ANGLE_SCALE;
	private static float LIMB_DISTANCE_SCALE;
	public static ModelTransformer BABY_TRANSFORMER;
	protected ModelPart head;
	private Animation walkingAnimation;
	private Animation sittingTransitionAnimation;
	private Animation sittingAnimation;
	private Animation standingTransitionAnimation;
	private Animation idlingAnimation;
	private Animation dashingAnimation;
	public CamelEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	protected static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(CamelEntityRenderState camelEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setHeadAngles(CamelEntityRenderState state, float headYaw, float headPitch) { throw new UnsupportedOperationException(); }
	public CamelEntityModel() {}
}
