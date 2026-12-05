package net.minecraft.entity.player;

import net.minecraft.util.math.BlockPos;

public class BlockBreakingInfo implements Comparable<BlockBreakingInfo> {
	private static int MAX_STAGE;
	private int actorNetworkId;
	private BlockPos pos;
	private int stage;
	private int lastUpdateTick;
	public BlockBreakingInfo(int actorNetworkId, BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getActorId() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public void setStage(int stage) { throw new UnsupportedOperationException(); }
	public int getStage() { throw new UnsupportedOperationException(); }
	public void setLastUpdateTick(int lastUpdateTick) { throw new UnsupportedOperationException(); }
	public int getLastUpdateTick() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int compareTo(BlockBreakingInfo other) { throw new UnsupportedOperationException(); }
	public BlockBreakingInfo() {}
}
