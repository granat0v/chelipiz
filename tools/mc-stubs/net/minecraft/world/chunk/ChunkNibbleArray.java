package net.minecraft.world.chunk;

import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;

public class ChunkNibbleArray {
	public static int COPY_TIMES;
	public static int COPY_BLOCK_SIZE;
	public static int BYTES_LENGTH;
	private static int NIBBLE_BITS;
	private static int NIBBLE_MASK;
	private static int TOTAL_ENTRIES;
	private static int BOTTOM_LAYER_ENTRIES;
	private static int ROW_SIZE;
	protected byte [] bytes;
	private int defaultValue;
	public ChunkNibbleArray() { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray(int defaultValue) { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray(byte[] bytes) { throw new UnsupportedOperationException(); }
	public int get(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void set(int x, int y, int z, int value) { throw new UnsupportedOperationException(); }
	private static int getIndex(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private int get(int index) { throw new UnsupportedOperationException(); }
	private void set(int index, int value) { throw new UnsupportedOperationException(); }
	private static int occupiesSmallerBits(int index) { throw new UnsupportedOperationException(); }
	private static int getArrayIndex(int index) { throw new UnsupportedOperationException(); }
	public void clear(int defaultValue) { throw new UnsupportedOperationException(); }
	private static byte pack(int value) { throw new UnsupportedOperationException(); }
	public byte[] asByteArray() { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray copy() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String bottomToString(int unused) { throw new UnsupportedOperationException(); }
	public boolean isArrayUninitialized() { throw new UnsupportedOperationException(); }
	public boolean isUninitialized(int expectedDefaultValue) { throw new UnsupportedOperationException(); }
	public boolean isUninitialized() { throw new UnsupportedOperationException(); }
}
