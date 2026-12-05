package net.minecraft.client.font;

import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Style;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class FontStorage implements AutoCloseable {
	private static float MAX_ADVANCE;
	private static BakedGlyph MISSING_GLYPH;
	public GlyphBaker glyphBaker;
	public Glyph.AbstractGlyphBaker abstractBaker;
	private List<Font.FontFilterPair> allFonts;
	private List<Font> availableFonts;
	private Int2ObjectMap<IntList> charactersByWidth;
	private GlyphContainer<FontStorage.GlyphPair> bakedGlyphCache;
	private IntFunction<FontStorage.GlyphPair> findGlyph;
	public BakedGlyph blankBakedGlyph;
	private Supplier<BakedGlyph> blankGlyphSupplier;
	private FontStorage.GlyphPair blankBakedGlyphPair;
	private EffectGlyph whiteRectangleBakedGlyph;
	private GlyphProvider anyGlyphs;
	private GlyphProvider advanceValidatingGlyphs;
	public FontStorage(GlyphBaker baker) { throw new UnsupportedOperationException(); }
	public void setFonts(List<Font.FontFilterPair> allFonts, Set<FontFilterType> activeFilters) { throw new UnsupportedOperationException(); }
	public void setActiveFilters(Set<FontFilterType> activeFilters) { throw new UnsupportedOperationException(); }
	private void clear() { throw new UnsupportedOperationException(); }
	private List<Font> applyFilters(List<Font.FontFilterPair> allFonts, Set<FontFilterType> activeFilters) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private static boolean isAdvanceInvalid(GlyphMetrics glyph) { throw new UnsupportedOperationException(); }
	private FontStorage.GlyphPair findGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	FontStorage.GlyphPair getBaked(int codePoint) { throw new UnsupportedOperationException(); }
	public BakedGlyph getObfuscatedBakedGlyph(Random random, int width) { throw new UnsupportedOperationException(); }
	public EffectGlyph getRectangleBakedGlyph() { throw new UnsupportedOperationException(); }
	public GlyphProvider getGlyphs(boolean advanceValidating) { throw new UnsupportedOperationException(); }
	record GlyphPair(Supplier<BakedGlyph> any, Supplier<BakedGlyph> advanceValidating) {
		Supplier<BakedGlyph> get(boolean advanceValidating) { throw new UnsupportedOperationException(); }
	}
	public class Glyphs implements GlyphProvider {
		private boolean advanceValidating;
		public Glyphs(boolean advanceValidating) { throw new UnsupportedOperationException(); }
		public BakedGlyph get(int codePoint) { throw new UnsupportedOperationException(); }
		public BakedGlyph getObfuscated(Random random, int width) { throw new UnsupportedOperationException(); }
		public Glyphs() {}
	}
	class LazyBakedGlyph implements Supplier<BakedGlyph> {
		public Glyph glyph;
		private BakedGlyph baked;
		public LazyBakedGlyph(Glyph glyph) { throw new UnsupportedOperationException(); }
		public BakedGlyph get() { throw new UnsupportedOperationException(); }
		public LazyBakedGlyph() {}
	}
	public FontStorage() {}
}
