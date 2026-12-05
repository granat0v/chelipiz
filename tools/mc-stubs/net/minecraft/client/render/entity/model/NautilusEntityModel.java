package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.NautilusAnimations;
import net.minecraft.client.render.entity.state.NautilusEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class NautilusEntityModel extends EntityModel<NautilusEntityRenderState> {
	private static float WALK_ANIMATION_SPEED;
	private static float WALK_ANIMATION_AMPLITUDE;
	private static float WALK_AMPLITUDE_OFFSET;
	private static float AGE_ANIMATION_DIVISOR;
	protected ModelPart body;
	protected ModelPart nautilusRoot;
	private Animation animation;
	public NautilusEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getBabyTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(NautilusEntityRenderState nautilusEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setHeadAngles(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public NautilusEntityModel() {}
}
