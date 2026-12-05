package net.minecraft.client.font;

import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public class BlankFont implements Font {
	private static Glyph MISSING;
	public Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
}
