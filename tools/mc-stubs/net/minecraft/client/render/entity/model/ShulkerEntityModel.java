package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.ShulkerEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class ShulkerEntityModel extends EntityModel<ShulkerEntityRenderState> {
	public static String LID;
	private static String BASE;
	private ModelPart lid;
	private ModelPart head;
	public ShulkerEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getShulkerBoxTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(ShulkerEntityRenderState shulkerEntityRenderState) { throw new UnsupportedOperationException(); }
	public ShulkerEntityModel() {}
}
