package net.minecraft.util.collection;

import org.apache.commons.lang3.Validate;
import org.jspecify.annotations.Nullable;
import java.util.function.IntConsumer;

public class PackedIntegerArray implements PaletteStorage {
	private static int[] INDEX_PARAMETERS;
	private long[] data;
	private int elementBits;
	private long maxValue;
	private int size;
	private int elementsPerLong;
	private int indexScale;
	private int indexOffset;
	private int indexShift;
	public PackedIntegerArray(int elementBits, int size, int[] data) { throw new UnsupportedOperationException(); }
	public PackedIntegerArray(int elementBits, int size) { throw new UnsupportedOperationException(); }
	public PackedIntegerArray(int elementBits, int size, long [] data) { throw new UnsupportedOperationException(); }
	private int getStorageIndex(int index) { throw new UnsupportedOperationException(); }
	public int swap(int index, int value) { throw new UnsupportedOperationException(); }
	public void set(int index, int value) { throw new UnsupportedOperationException(); }
	public int get(int index) { throw new UnsupportedOperationException(); }
	public long[] getData() { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public int getElementBits() { throw new UnsupportedOperationException(); }
	public void forEach(IntConsumer action) { throw new UnsupportedOperationException(); }
	public void writePaletteIndices(int[] out) { throw new UnsupportedOperationException(); }
	public PaletteStorage copy() { throw new UnsupportedOperationException(); }
	public static class InvalidLengthException extends RuntimeException {
		public InvalidLengthException(String message) { throw new UnsupportedOperationException(); }
		public InvalidLengthException() {}
	}
	public PackedIntegerArray() {}
}
