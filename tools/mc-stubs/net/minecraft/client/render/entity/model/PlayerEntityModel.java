package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class PlayerEntityModel extends BipedEntityModel<PlayerEntityRenderState> {
	protected static String LEFT_SLEEVE;
	protected static String RIGHT_SLEEVE;
	protected static String LEFT_PANTS;
	protected static String RIGHT_PANTS;
	private List<ModelPart> parts;
	public ModelPart leftSleeve;
	public ModelPart rightSleeve;
	public ModelPart leftPants;
	public ModelPart rightPants;
	public ModelPart jacket;
	private boolean thinArms;
	public PlayerEntityModel(ModelPart root, boolean thinArms) { throw new UnsupportedOperationException(); }
	public static ModelData getTexturedModelData(Dilation dilation, boolean slim) { throw new UnsupportedOperationException(); }
	public static EquipmentModelData<ModelData> createEquipmentModelData(Dilation hatDilation, Dilation armorDilation) { throw new UnsupportedOperationException(); }
	public void setAngles(PlayerEntityRenderState playerEntityRenderState) { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public void setArmAngle(PlayerEntityRenderState playerEntityRenderState, Arm arm, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public ModelPart getRandomPart(Random random) { throw new UnsupportedOperationException(); }
	public PlayerEntityModel() {}
}
