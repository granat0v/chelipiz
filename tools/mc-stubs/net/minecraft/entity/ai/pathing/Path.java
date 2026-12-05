package net.minecraft.entity.ai.pathing;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class Path {
	public static PacketCodec<PacketByteBuf, Path> PACKET_CODEC;
	private List<PathNode> nodes;
	private Path.DebugNodeInfo debugNodeInfos;
	private int currentNodeIndex;
	private BlockPos target;
	private float manhattanDistanceFromTarget;
	private boolean reachesTarget;
	public Path(List<PathNode> nodes, BlockPos target, boolean reachesTarget) { throw new UnsupportedOperationException(); }
	public void next() { throw new UnsupportedOperationException(); }
	public boolean isStart() { throw new UnsupportedOperationException(); }
	public boolean isFinished() { throw new UnsupportedOperationException(); }
	public PathNode getEnd() { throw new UnsupportedOperationException(); }
	public PathNode getNode(int index) { throw new UnsupportedOperationException(); }
	public void setLength(int length) { throw new UnsupportedOperationException(); }
	public void setNode(int index, PathNode node) { throw new UnsupportedOperationException(); }
	public int getLength() { throw new UnsupportedOperationException(); }
	public int getCurrentNodeIndex() { throw new UnsupportedOperationException(); }
	public void setCurrentNodeIndex(int nodeIndex) { throw new UnsupportedOperationException(); }
	public Vec3d getNodePosition(Entity entity, int index) { throw new UnsupportedOperationException(); }
	public BlockPos getNodePos(int index) { throw new UnsupportedOperationException(); }
	public Vec3d getNodePosition(Entity entity) { throw new UnsupportedOperationException(); }
	public BlockPos getCurrentNodePos() { throw new UnsupportedOperationException(); }
	public PathNode getCurrentNode() { throw new UnsupportedOperationException(); }
	public PathNode getLastNode() { throw new UnsupportedOperationException(); }
	public boolean equalsPath(Path path) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public boolean reachesTarget() { throw new UnsupportedOperationException(); }
	void setDebugInfo(PathNode[] debugNodes, PathNode[] debugSecondNodes, Set<TargetPathNode> debugTargetNodes) { throw new UnsupportedOperationException(); }
	public Path.DebugNodeInfo getDebugNodeInfos() { throw new UnsupportedOperationException(); }
	public void toBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static Path fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public BlockPos getTarget() { throw new UnsupportedOperationException(); }
	public float getManhattanDistanceFromTarget() { throw new UnsupportedOperationException(); }
	static PathNode[] nodesFromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	static void write(PacketByteBuf buf, PathNode[] nodes) { throw new UnsupportedOperationException(); }
	public Path copy() { throw new UnsupportedOperationException(); }
	public record DebugNodeInfo(PathNode openSet, PathNode closedSet, Set<TargetPathNode> targetNodes) {
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public static Path.DebugNodeInfo fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	}
	public Path() {}
}
