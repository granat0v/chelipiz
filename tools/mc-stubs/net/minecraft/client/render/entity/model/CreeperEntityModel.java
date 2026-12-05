package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class CreeperEntityModel extends EntityModel<CreeperEntityRenderState> {
	private ModelPart head;
	private ModelPart leftHindLeg;
	private ModelPart rightHindLeg;
	private ModelPart leftFrontLeg;
	private ModelPart rightFrontLeg;
	private static int HEAD_AND_BODY_Y_PIVOT;
	public CreeperEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(CreeperEntityRenderState creeperEntityRenderState) { throw new UnsupportedOperationException(); }
	public CreeperEntityModel() {}
}
