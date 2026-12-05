package net.minecraft.client.font;

import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public interface Font extends AutoCloseable {
	public static final float DEFAULT_ASCENT = 0f;
	default void close() { throw new UnsupportedOperationException(); }
	default Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	IntSet getProvidedGlyphs();
	public record FontFilterPair(Font provider, FontFilterType.FilterMap filter) implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
	}
}
