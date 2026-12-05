package net.minecraft.client.font;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.function.IntFunction;

public class GlyphContainer<T> {
	private static int ROW_SHIFT;
	private static int ENTRIES_PER_ROW;
	private static int LAST_ENTRY_NUM_IN_ROW;
	private static int LAST_ROW_NUM;
	private static int NUM_ROWS;
	private T[] defaultRow;
	private T[][] rows;
	private IntFunction<T[]> makeRow;
	public GlyphContainer(IntFunction<T[]> makeRow, IntFunction<T[][]> makeScroll) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public T get(int codePoint) { throw new UnsupportedOperationException(); }
	public T put(int codePoint, T glyph) { throw new UnsupportedOperationException(); }
	public T computeIfAbsent(int codePoint, IntFunction<T> ifAbsent) { throw new UnsupportedOperationException(); }
	public T remove(int codePoint) { throw new UnsupportedOperationException(); }
	public void forEachGlyph(GlyphContainer.GlyphConsumer<T> glyphConsumer) { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
	public interface GlyphConsumer<T> {
		void accept(int codePoint, T glyph);
	}
	public GlyphContainer() {}
}
