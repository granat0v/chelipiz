package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class PiglinBaseEntityModel<S> extends BipedEntityModel<S> {
	private static String LEFT_SLEEVE;
	private static String RIGHT_SLEEVE;
	private static String LEFT_PANTS;
	private static String RIGHT_PANTS;
	public ModelPart leftSleeve;
	public ModelPart rightSleeve;
	public ModelPart leftPants;
	public ModelPart rightPants;
	public ModelPart jacket;
	public ModelPart rightEar;
	public ModelPart leftEar;
	public PiglinBaseEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public static EquipmentModelData<ModelData> createEquipmentModelData(Dilation hatDilation, Dilation armorDilation) { throw new UnsupportedOperationException(); }
	public static ModelPartData getModelPartData(Dilation dilation, ModelData playerModelData) { throw new UnsupportedOperationException(); }
	public void setAngles(S bipedEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public PiglinBaseEntityModel() {}
}
