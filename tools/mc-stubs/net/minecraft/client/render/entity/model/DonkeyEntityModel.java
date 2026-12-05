package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.DonkeyEntityRenderState;

public class DonkeyEntityModel extends AbstractHorseEntityModel<DonkeyEntityRenderState> {
	public static float CHEST_SCALE_X;
	public static float CHEST_SCALE_Y;
	private static ModelTransformer DONKEY_PARTS_ADDER;
	private ModelPart leftChest;
	private ModelPart rightChest;
	public DonkeyEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(float scale) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getBabyTexturedModelData(float scale) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getSaddleTexturedModelData(float scale, boolean baby) { throw new UnsupportedOperationException(); }
	private static void addDonkeyParts(ModelPartData root) { throw new UnsupportedOperationException(); }
	public void setAngles(DonkeyEntityRenderState donkeyEntityRenderState) { throw new UnsupportedOperationException(); }
	public DonkeyEntityModel() {}
}
