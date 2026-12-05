package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public interface Baker {
	BakedSimpleModel getModel(Identifier id);
	BlockModelPart getMissingBlockPart();
	ErrorCollectingSpriteGetter getSpriteGetter();
	Baker.VertexInterner getVertexInterner();
	<T>T compute(Baker.ResolvableCacheKey<T> key);
	interface ResolvableCacheKey<T> {
		T compute(Baker baker);
	}
	interface VertexInterner {
		default Vector3fc intern(float x, float y, float z) { throw new UnsupportedOperationException(); }
		Vector3fc internVector(Vector3fc vector);
	}
}
