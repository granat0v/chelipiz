package net.minecraft.util.shape;

import net.minecraft.util.math.AxisCycleDirection;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.DirectionTransformation;
import org.joml.Vector3i;

public abstract class VoxelSet {
	private static Direction.Axis[] AXES;
	protected int sizeX;
	protected int sizeY;
	protected int sizeZ;
	public VoxelSet(int sizeX, int sizeY, int sizeZ) { throw new UnsupportedOperationException(); }
	public VoxelSet transform(DirectionTransformation transformation) { throw new UnsupportedOperationException(); }
	private static int normalizeComponent(Vector3i vector3i, int i) { throw new UnsupportedOperationException(); }
	public boolean inBoundsAndContains(AxisCycleDirection cycle, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean inBoundsAndContains(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean contains(AxisCycleDirection cycle, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public abstract boolean contains(int x, int y, int z);
	public abstract void set(int x, int y, int z);
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public abstract int getMin(Direction.Axis axis);
	public abstract int getMax(Direction.Axis axis);
	public int getStartingAxisCoord(Direction.Axis axis, int from, int to) { throw new UnsupportedOperationException(); }
	public int getEndingAxisCoord(Direction.Axis axis, int from, int to) { throw new UnsupportedOperationException(); }
	public int getSize(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public int getXSize() { throw new UnsupportedOperationException(); }
	public int getYSize() { throw new UnsupportedOperationException(); }
	public int getZSize() { throw new UnsupportedOperationException(); }
	public void forEachEdge(VoxelSet.PositionBiConsumer callback, boolean coalesce) { throw new UnsupportedOperationException(); }
	private void forEachEdge(VoxelSet.PositionBiConsumer callback, AxisCycleDirection direction, boolean coalesce) { throw new UnsupportedOperationException(); }
	public void forEachBox(VoxelSet.PositionBiConsumer consumer, boolean coalesce) { throw new UnsupportedOperationException(); }
	public void forEachDirection(VoxelSet.PositionConsumer consumer) { throw new UnsupportedOperationException(); }
	private void forEachDirection(VoxelSet.PositionConsumer consumer, AxisCycleDirection direction) { throw new UnsupportedOperationException(); }
	public interface PositionBiConsumer {
		void consume(int x1, int y1, int z1, int x2, int y2, int z2);
	}
	public interface PositionConsumer {
		void consume(Direction direction, int x, int y, int z);
	}
	public VoxelSet() {}
}
