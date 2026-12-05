package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.WardenAnimations;
import net.minecraft.client.render.entity.state.WardenEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class WardenEntityModel extends EntityModel<WardenEntityRenderState> {
	private static float TENDRIL_ROTATION_SCALE;
	private static float TENDRIL_IDLE_ANGLE;
	protected ModelPart bone;
	protected ModelPart body;
	protected ModelPart head;
	protected ModelPart rightTendril;
	protected ModelPart leftTendril;
	protected ModelPart leftLeg;
	protected ModelPart leftArm;
	protected ModelPart leftRibcage;
	protected ModelPart rightArm;
	protected ModelPart rightLeg;
	protected ModelPart rightRibcage;
	private Animation attackingAnimation;
	private Animation chargingSonicBoomAnimation;
	private Animation diggingAnimation;
	private Animation emergingAnimation;
	private Animation roaringAnimation;
	private Animation sniffingAnimation;
	public WardenEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTendrilsTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getHeartTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getBioluminescentTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getPulsatingSpotsTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(WardenEntityRenderState wardenEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setHeadAngle(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	private void setHeadAndBodyAngles(float animationProgress) { throw new UnsupportedOperationException(); }
	private void setLimbAngles(float angle, float distance) { throw new UnsupportedOperationException(); }
	private void setArmPivots() { throw new UnsupportedOperationException(); }
	private void setTendrilPitches(WardenEntityRenderState state, float animationProgress) { throw new UnsupportedOperationException(); }
	public WardenEntityModel() {}
}
