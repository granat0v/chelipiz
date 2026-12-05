package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelElement;
import net.minecraft.client.render.model.json.ModelElementFace;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import org.joml.Vector3fc;
import java.util.List;
import java.util.Map.Entry;

public record UnbakedGeometry(List<ModelElement> elements) implements Geometry {
	public BakedGeometry bake(ModelTextures modelTextures, Baker baker, ModelBakeSettings modelBakeSettings, SimpleModel simpleModel) { throw new UnsupportedOperationException(); }
	public static BakedGeometry bakeGeometry(List<ModelElement> elements, ModelTextures modelTextures, Baker baker, ModelBakeSettings settings, SimpleModel simpleModel) { throw new UnsupportedOperationException(); }
}
