package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.WitchEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class WitchEntityModel extends EntityModel<WitchEntityRenderState> implements ModelWithHead, ModelWithHat<WitchEntityRenderState> {
	protected ModelPart nose;
	private ModelPart head;
	private ModelPart rightLeg;
	private ModelPart leftLeg;
	private ModelPart arms;
	public WitchEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(WitchEntityRenderState witchEntityRenderState) { throw new UnsupportedOperationException(); }
	public ModelPart getNose() { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public void rotateArms(WitchEntityRenderState witchEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public WitchEntityModel() {}
}
