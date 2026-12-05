package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.RavagerEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class RavagerEntityModel extends EntityModel<RavagerEntityRenderState> {
	private ModelPart head;
	private ModelPart jaw;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart neck;
	public RavagerEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(RavagerEntityRenderState ravagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public RavagerEntityModel() {}
}
