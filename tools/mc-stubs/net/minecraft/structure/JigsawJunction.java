package net.minecraft.structure;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.structure.pool.StructurePool;

public class JigsawJunction {
	private int sourceX;
	private int sourceGroundY;
	private int sourceZ;
	private int deltaY;
	private StructurePool.Projection destProjection;
	public JigsawJunction(int sourceX, int sourceGroundY, int sourceZ, int deltaY, StructurePool.Projection destProjection) { throw new UnsupportedOperationException(); }
	public int getSourceX() { throw new UnsupportedOperationException(); }
	public int getSourceGroundY() { throw new UnsupportedOperationException(); }
	public int getSourceZ() { throw new UnsupportedOperationException(); }
	public int getDeltaY() { throw new UnsupportedOperationException(); }
	public StructurePool.Projection getDestProjection() { throw new UnsupportedOperationException(); }
	public <T>Dynamic<T> serialize(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	public static <T>JigsawJunction deserialize(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public JigsawJunction() {}
}
