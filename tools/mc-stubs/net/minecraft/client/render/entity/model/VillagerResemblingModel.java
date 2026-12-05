package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.VillagerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class VillagerResemblingModel extends EntityModel<VillagerEntityRenderState> implements ModelWithHead, ModelWithHat<VillagerEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart head;
	private ModelPart rightLeg;
	private ModelPart leftLeg;
	private ModelPart arms;
	public VillagerResemblingModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public static ModelData getNoHatModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(VillagerEntityRenderState villagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public void rotateArms(VillagerEntityRenderState villagerEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public VillagerResemblingModel() {}
}
