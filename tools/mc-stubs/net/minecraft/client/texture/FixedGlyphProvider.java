package net.minecraft.client.texture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.BakedGlyph;
import net.minecraft.client.font.GlyphProvider;
import net.minecraft.util.math.random.Random;

public record FixedGlyphProvider(BakedGlyph glyph) implements GlyphProvider {
	public BakedGlyph get(int codePoint) { throw new UnsupportedOperationException(); }
	public BakedGlyph getObfuscated(Random random, int width) { throw new UnsupportedOperationException(); }
}
