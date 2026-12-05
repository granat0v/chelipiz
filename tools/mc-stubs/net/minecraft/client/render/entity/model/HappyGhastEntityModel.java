package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.HappyGhastEntityRenderState;

public class HappyGhastEntityModel extends EntityModel<HappyGhastEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static float HARNESSED_SCALE;
	private ModelPart[] tentacles;
	private ModelPart body;
	public HappyGhastEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(boolean baby, Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(HappyGhastEntityRenderState happyGhastEntityRenderState) { throw new UnsupportedOperationException(); }
	public HappyGhastEntityModel() {}
}
