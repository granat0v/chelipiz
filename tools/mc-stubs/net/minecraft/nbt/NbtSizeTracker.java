package net.minecraft.nbt;

import com.google.common.annotations.VisibleForTesting;

public class NbtSizeTracker {
	public static int PACKET_MAX_SIZE;
	public static int LEVEL_MAX_SIZE;
	private static int DEFAULT_MAX_DEPTH;
	private long maxBytes;
	private long allocatedBytes;
	private int maxDepth;
	private int depth;
	public NbtSizeTracker(long maxBytes, int maxDepth) { throw new UnsupportedOperationException(); }
	public static NbtSizeTracker of(long maxBytes) { throw new UnsupportedOperationException(); }
	public static NbtSizeTracker forPacket() { throw new UnsupportedOperationException(); }
	public static NbtSizeTracker forLevel() { throw new UnsupportedOperationException(); }
	public static NbtSizeTracker ofUnlimitedBytes() { throw new UnsupportedOperationException(); }
	public void add(long multiplier, long bytes) { throw new UnsupportedOperationException(); }
	public void add(long bytes) { throw new UnsupportedOperationException(); }
	public void pushStack() { throw new UnsupportedOperationException(); }
	public void popStack() { throw new UnsupportedOperationException(); }
	public long getAllocatedBytes() { throw new UnsupportedOperationException(); }
	public int getDepth() { throw new UnsupportedOperationException(); }
	public NbtSizeTracker() {}
}
