package net.minecraft.entity.ai.pathing;

import net.minecraft.network.PacketByteBuf;

public class TargetPathNode extends PathNode {
	private float nearestNodeDistance;
	private PathNode nearestNode;
	private boolean reached;
	public TargetPathNode(PathNode node) { throw new UnsupportedOperationException(); }
	public TargetPathNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void updateNearestNode(float distance, PathNode node) { throw new UnsupportedOperationException(); }
	public PathNode getNearestNode() { throw new UnsupportedOperationException(); }
	public void markReached() { throw new UnsupportedOperationException(); }
	public boolean isReached() { throw new UnsupportedOperationException(); }
	public static TargetPathNode fromBuffer(PacketByteBuf buffer) { throw new UnsupportedOperationException(); }
	public TargetPathNode() {}
}
