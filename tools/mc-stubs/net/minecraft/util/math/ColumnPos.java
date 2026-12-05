package net.minecraft.util.math;

public record ColumnPos(int x, int z) {
	private static long COLUMN_COORD_BITS;
	private static long COLUMN_COORD_MASK;
	public ChunkPos toChunkPos() { throw new UnsupportedOperationException(); }
	public long pack() { throw new UnsupportedOperationException(); }
	public static long pack(int x, int z) { throw new UnsupportedOperationException(); }
	public static int getX(long packed) { throw new UnsupportedOperationException(); }
	public static int getZ(long packed) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
}
