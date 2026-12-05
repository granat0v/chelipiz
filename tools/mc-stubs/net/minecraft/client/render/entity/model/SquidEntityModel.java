package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.SquidEntityRenderState;
import java.util.Arrays;

public class SquidEntityModel extends EntityModel<SquidEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart[] tentacles;
	public SquidEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static String getTentacleName(int index) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(SquidEntityRenderState squidEntityRenderState) { throw new UnsupportedOperationException(); }
	public SquidEntityModel() {}
}
