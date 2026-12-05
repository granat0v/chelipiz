package net.minecraft.util.shape;

import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.Direction;
import java.util.BitSet;

public final class BitSetVoxelSet extends VoxelSet {
	private BitSet storage;
	private int minX;
	private int minY;
	private int minZ;
	private int maxX;
	private int maxY;
	private int maxZ;
	public BitSetVoxelSet(int i, int j, int k) { throw new UnsupportedOperationException(); }
	public static BitSetVoxelSet create(int sizeX, int sizeY, int sizeZ, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public BitSetVoxelSet(VoxelSet other) { throw new UnsupportedOperationException(); }
	protected int getIndex(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean contains(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private void set(int x, int y, int z, boolean updateBounds) { throw new UnsupportedOperationException(); }
	public void set(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public int getMin(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public int getMax(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	static BitSetVoxelSet combine(VoxelSet first, VoxelSet second, PairList xPoints, PairList yPoints, PairList zPoints, BooleanBiFunction function) { throw new UnsupportedOperationException(); }
	protected static void forEachBox(VoxelSet voxelSet, VoxelSet.PositionBiConsumer callback, boolean coalesce) { throw new UnsupportedOperationException(); }
	private boolean isColumnFull(int z1, int z2, int x, int y) { throw new UnsupportedOperationException(); }
	private boolean isXzSquareFull(int x1, int x2, int z1, int z2, int y) { throw new UnsupportedOperationException(); }
	private void clearColumn(int z1, int z2, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean surrounded(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BitSetVoxelSet() {}
}
