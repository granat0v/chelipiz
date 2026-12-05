package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.SalmonEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class SalmonEntityModel extends EntityModel<SalmonEntityRenderState> {
	public static ModelTransformer SMALL_TRANSFORMER;
	public static ModelTransformer LARGE_TRANSFORMER;
	private static String BODY_FRONT;
	private static String BODY_BACK;
	private static float BODY_Y_OFFSET;
	private ModelPart tail;
	public SalmonEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(SalmonEntityRenderState salmonEntityRenderState) { throw new UnsupportedOperationException(); }
	public SalmonEntityModel() {}
}
