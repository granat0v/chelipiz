package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelData;

public interface ModelTransformer {
	public static final ModelTransformer NO_OP = null;
	static ModelTransformer scaling(float scale) { throw new UnsupportedOperationException(); }
	ModelData apply(ModelData modelData);
}
