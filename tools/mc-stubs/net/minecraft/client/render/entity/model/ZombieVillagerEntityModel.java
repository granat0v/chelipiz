package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.ZombieVillagerRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;

public class ZombieVillagerEntityModel<S> extends BipedEntityModel<S> implements ModelWithHat<S> {
	public ZombieVillagerEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelDataWithoutHead() { throw new UnsupportedOperationException(); }
	public static EquipmentModelData<TexturedModelData> getEquipmentModelData(Dilation hatDilation, Dilation armorDilation) { throw new UnsupportedOperationException(); }
	private static ModelData getArmorTexturedModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(S zombieVillagerRenderState) { throw new UnsupportedOperationException(); }
	public void rotateArms(ZombieVillagerRenderState zombieVillagerRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public ZombieVillagerEntityModel() {}
}
