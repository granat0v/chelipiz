package net.minecraft.client.model;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.ModelTransformer;
import java.util.function.UnaryOperator;

public class ModelData {
	private ModelPartData data;
	public ModelData() { throw new UnsupportedOperationException(); }
	public ModelData(ModelPartData data) { throw new UnsupportedOperationException(); }
	public ModelPartData getRoot() { throw new UnsupportedOperationException(); }
	public ModelData transform(UnaryOperator<ModelTransform> transformer) { throw new UnsupportedOperationException(); }
	public ModelData transform(ModelTransformer transformer) { throw new UnsupportedOperationException(); }
}
