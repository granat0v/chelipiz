package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Glyph {
	GlyphMetrics getMetrics();
	BakedGlyph bake(Glyph.AbstractGlyphBaker baker);
	interface AbstractGlyphBaker {
		BakedGlyph bake(GlyphMetrics metrics, UploadableGlyph renderable);
		BakedGlyph getBlankGlyph();
	}
}
