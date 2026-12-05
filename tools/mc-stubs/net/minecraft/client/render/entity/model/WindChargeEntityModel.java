package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.EntityRenderState;

public class WindChargeEntityModel extends EntityModel<EntityRenderState> {
	private static int TEXTURE_SIZE;
	private ModelPart bone;
	private ModelPart windCharge;
	private ModelPart wind;
	public WindChargeEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(EntityRenderState entityRenderState) { throw new UnsupportedOperationException(); }
	public WindChargeEntityModel() {}
}
