package net.minecraft.client.render.entity.model;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.TexturedModelData;
import java.util.Map;

public class LoadedEntityModels {
	public static LoadedEntityModels EMPTY;
	private Map<EntityModelLayer, TexturedModelData> modelParts;
	public LoadedEntityModels(Map<EntityModelLayer, TexturedModelData> modelParts) { throw new UnsupportedOperationException(); }
	public ModelPart getModelPart(EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	public static LoadedEntityModels copy() { throw new UnsupportedOperationException(); }
	public LoadedEntityModels() {}
}
