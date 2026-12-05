package net.minecraft.util.collection;

import org.apache.commons.lang3.Validate;
import java.util.Arrays;
import java.util.function.IntConsumer;

public class EmptyPaletteStorage implements PaletteStorage {
	public static long[] EMPTY_DATA;
	private int size;
	public EmptyPaletteStorage(int size) { throw new UnsupportedOperationException(); }
	public int swap(int index, int value) { throw new UnsupportedOperationException(); }
	public void set(int index, int value) { throw new UnsupportedOperationException(); }
	public int get(int index) { throw new UnsupportedOperationException(); }
	public long[] getData() { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public int getElementBits() { throw new UnsupportedOperationException(); }
	public void forEach(IntConsumer action) { throw new UnsupportedOperationException(); }
	public void writePaletteIndices(int[] out) { throw new UnsupportedOperationException(); }
	public PaletteStorage copy() { throw new UnsupportedOperationException(); }
	public EmptyPaletteStorage() {}
}
