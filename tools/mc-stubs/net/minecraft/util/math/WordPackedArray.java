package net.minecraft.util.math;

import org.apache.commons.lang3.Validate;

public class WordPackedArray {
	private static int BIT_TO_LONG_INDEX_SHIFT;
	private long[] array;
	private int unitSize;
	private long maxValue;
	private int length;
	public WordPackedArray(int unitSize, int length) { throw new UnsupportedOperationException(); }
	public WordPackedArray(int unitSize, int length, long[] array) { throw new UnsupportedOperationException(); }
	public void set(int index, int value) { throw new UnsupportedOperationException(); }
	public int get(int index) { throw new UnsupportedOperationException(); }
	public long[] getAlignedArray() { throw new UnsupportedOperationException(); }
	public int getUnitSize() { throw new UnsupportedOperationException(); }
	public WordPackedArray() {}
}
