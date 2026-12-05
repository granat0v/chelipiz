package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LlamaEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Map.Entry;
import java.util.function.UnaryOperator;

public class LlamaEntityModel extends EntityModel<LlamaEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart head;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart rightChest;
	private ModelPart leftChest;
	public LlamaEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	private static ModelData transformBaby(ModelData modelData) { throw new UnsupportedOperationException(); }
	public void setAngles(LlamaEntityRenderState llamaEntityRenderState) { throw new UnsupportedOperationException(); }
	public LlamaEntityModel() {}
}
