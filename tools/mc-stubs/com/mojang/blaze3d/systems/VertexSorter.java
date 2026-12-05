package com.mojang.blaze3d.systems;

import com.google.common.primitives.Floats;
import it.unimi.dsi.fastutil.ints.IntArrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.Vec3fArray;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public interface VertexSorter {
	public static final VertexSorter BY_DISTANCE = null;
	public static final VertexSorter BY_Z = null;
	static VertexSorter byDistance(float originX, float originY, float originZ) { throw new UnsupportedOperationException(); }
	static VertexSorter byDistance(Vector3fc origin) { throw new UnsupportedOperationException(); }
	static VertexSorter of(SortKeyMapper mapper) { throw new UnsupportedOperationException(); }
	int[] sort(Vec3fArray vectors);
	interface SortKeyMapper {
		float apply(Vector3f vec);
	}
}
