package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.ModelTransformer;

public class TexturedModelData {
	private ModelData data;
	private TextureDimensions dimensions;
	public TexturedModelData(ModelData data, TextureDimensions dimensions) { throw new UnsupportedOperationException(); }
	public TexturedModelData transform(ModelTransformer transformer) { throw new UnsupportedOperationException(); }
	public ModelPart createModel() { throw new UnsupportedOperationException(); }
	public static TexturedModelData of(ModelData partData, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public TexturedModelData() {}
}
