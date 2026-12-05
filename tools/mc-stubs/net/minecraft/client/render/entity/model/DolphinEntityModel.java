package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.DolphinEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class DolphinEntityModel extends EntityModel<DolphinEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart body;
	private ModelPart tail;
	private ModelPart tailFin;
	public DolphinEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(DolphinEntityRenderState dolphinEntityRenderState) { throw new UnsupportedOperationException(); }
	public DolphinEntityModel() {}
}
