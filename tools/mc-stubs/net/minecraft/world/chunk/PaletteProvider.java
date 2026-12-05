package net.minecraft.world.chunk;

import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.math.MathHelper;

public abstract class PaletteProvider<T> {
	private static Palette.Factory SINGULAR;
	private static Palette.Factory ARRAY;
	private static Palette.Factory BI_MAP;
	static PaletteType SINGULAR_TYPE;
	static PaletteType ARRAY_1_TYPE;
	static PaletteType ARRAY_2_TYPE;
	static PaletteType ARRAY_3_TYPE;
	static PaletteType ARRAY_4_TYPE;
	static PaletteType BI_MAP_5_TYPE;
	static PaletteType BI_MAP_6_TYPE;
	static PaletteType BI_MAP_7_TYPE;
	static PaletteType BI_MAP_8_TYPE;
	private IndexedIterable<T> idList;
	private IdListPalette<T> palette;
	protected int bitsInMemory;
	private int bitsPerAxis;
	private int size;
	public PaletteProvider(IndexedIterable<T> idList, int bitsPerAxis) { throw new UnsupportedOperationException(); }
	public static <T>PaletteProvider<T> forBlockStates(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public static <T>PaletteProvider<T> forBiomes(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public int computeIndex(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public IndexedIterable<T> getIdList() { throw new UnsupportedOperationException(); }
	public IdListPalette<T> getPalette() { throw new UnsupportedOperationException(); }
	protected abstract PaletteType createType(int bitsInStorage);
	protected PaletteType createTypeFromSize(int size) { throw new UnsupportedOperationException(); }
	private static int toBits(int size) { throw new UnsupportedOperationException(); }
	public PaletteProvider() {}
}
