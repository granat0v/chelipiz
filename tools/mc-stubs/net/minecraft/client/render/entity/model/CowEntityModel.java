package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import java.util.Set;

public class CowEntityModel extends QuadrupedEntityModel<LivingEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static int UDDER_Y_OFFSET;
	public CowEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public CowEntityModel() {}
}
