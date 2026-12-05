package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Geometry {
	public static final Geometry EMPTY = null;
	BakedGeometry bake(ModelTextures textures, Baker baker, ModelBakeSettings settings, SimpleModel model);
}
