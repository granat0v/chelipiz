package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.BatAnimations;
import net.minecraft.client.render.entity.state.BatEntityRenderState;

public class BatEntityModel extends EntityModel<BatEntityRenderState> {
	private ModelPart head;
	private ModelPart body;
	private ModelPart rightWing;
	private ModelPart leftWing;
	private ModelPart rightWingTip;
	private ModelPart leftWingTip;
	private ModelPart feet;
	private Animation flyingAnimation;
	private Animation roostingAnimation;
	public BatEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BatEntityRenderState batEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setRoostingHeadAngles(float yaw) { throw new UnsupportedOperationException(); }
	public BatEntityModel() {}
}
