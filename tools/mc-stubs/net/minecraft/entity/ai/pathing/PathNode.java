package net.minecraft.entity.ai.pathing;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class PathNode {
	public int x;
	public int y;
	public int z;
	private int hashCode;
	public int heapIndex;
	public float penalizedPathLength;
	public float distanceToNearestTarget;
	public float heapWeight;
	public PathNode previous;
	public boolean visited;
	public float pathLength;
	public float penalty;
	public PathNodeType type;
	public PathNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public PathNode copyWithNewPosition(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static int hash(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public float getDistance(PathNode node) { throw new UnsupportedOperationException(); }
	public float getHorizontalDistance(PathNode node) { throw new UnsupportedOperationException(); }
	public float getDistance(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getSquaredDistance(PathNode node) { throw new UnsupportedOperationException(); }
	public float getSquaredDistance(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getManhattanDistance(PathNode node) { throw new UnsupportedOperationException(); }
	public float getManhattanDistance(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public boolean isInHeap() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static PathNode fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	protected static void readFromBuf(PacketByteBuf buf, PathNode target) { throw new UnsupportedOperationException(); }
	public PathNode() {}
}
