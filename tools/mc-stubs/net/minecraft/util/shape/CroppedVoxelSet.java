package net.minecraft.util.shape;

import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public final class CroppedVoxelSet extends VoxelSet {
	private VoxelSet parent;
	private int minX;
	private int minY;
	private int minZ;
	private int maxX;
	private int maxY;
	private int maxZ;
	public CroppedVoxelSet(VoxelSet parent, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public boolean contains(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void set(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public int getMin(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public int getMax(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	private int clamp(Direction.Axis axis, int value) { throw new UnsupportedOperationException(); }
	public CroppedVoxelSet() {}
}
