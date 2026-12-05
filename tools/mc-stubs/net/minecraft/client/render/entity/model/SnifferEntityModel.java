package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.SnifferAnimations;
import net.minecraft.client.render.entity.state.SnifferEntityRenderState;

public class SnifferEntityModel extends EntityModel<SnifferEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static float LIMB_ANGLE_SCALE;
	private static float LIMB_DISTANCE_SCALE;
	private ModelPart head;
	private Animation searchingAnimation;
	private Animation walkingAnimation;
	private Animation diggingAnimation;
	private Animation sniffingAnimation;
	private Animation risingAnimation;
	private Animation feelingHappyAnimation;
	private Animation scentingAnimation;
	private Animation babyGrowthAnimation;
	public SnifferEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(SnifferEntityRenderState snifferEntityRenderState) { throw new UnsupportedOperationException(); }
	public SnifferEntityModel() {}
}
