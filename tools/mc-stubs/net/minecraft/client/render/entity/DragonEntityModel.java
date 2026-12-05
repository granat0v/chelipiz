package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.EnderDragonEntityRenderState;
import net.minecraft.entity.boss.dragon.EnderDragonFrameTracker;
import net.minecraft.util.math.MathHelper;

public class DragonEntityModel extends EntityModel<EnderDragonEntityRenderState> {
	private static int NUM_NECK_PARTS;
	private static int NUM_TAIL_PARTS;
	private ModelPart head;
	private ModelPart[] neckParts;
	private ModelPart[] tailParts;
	private ModelPart jaw;
	private ModelPart body;
	private ModelPart leftWing;
	private ModelPart leftWingTip;
	private ModelPart leftFrontLeg;
	private ModelPart leftFrontLegTip;
	private ModelPart leftFrontFoot;
	private ModelPart leftHindLeg;
	private ModelPart leftHindLegTip;
	private ModelPart leftHindFoot;
	private ModelPart rightWing;
	private ModelPart rightWingTip;
	private ModelPart rightFrontLeg;
	private ModelPart rightFrontLegTip;
	private ModelPart rightFrontFoot;
	private ModelPart rightHindLeg;
	private ModelPart rightHindLegTip;
	private ModelPart rightHindFoot;
	private static String neck(int id) { throw new UnsupportedOperationException(); }
	private static String tail(int id) { throw new UnsupportedOperationException(); }
	public DragonEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData createTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(EnderDragonEntityRenderState enderDragonEntityRenderState) { throw new UnsupportedOperationException(); }
	private void setLegAngles(float offset, ModelPart frontLeg, ModelPart frontLegTip, ModelPart frontFoot, ModelPart hindLeg, ModelPart hindLegTip, ModelPart hindFoot) { throw new UnsupportedOperationException(); }
	public DragonEntityModel() {}
}
