package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;

public class ElytraEntityModel extends EntityModel<BipedEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart rightWing;
	private ModelPart leftWing;
	public ElytraEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BipedEntityRenderState bipedEntityRenderState) { throw new UnsupportedOperationException(); }
	public ElytraEntityModel() {}
}
