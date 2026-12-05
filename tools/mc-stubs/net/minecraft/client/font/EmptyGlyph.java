package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Style;
import org.jspecify.annotations.Nullable;

public class EmptyGlyph implements Glyph {
	public GlyphMetrics glyph;
	public EmptyGlyph(float advance) { throw new UnsupportedOperationException(); }
	public GlyphMetrics getMetrics() { throw new UnsupportedOperationException(); }
	public BakedGlyph bake(Glyph.AbstractGlyphBaker baker) { throw new UnsupportedOperationException(); }
	public EmptyGlyph() {}
}
