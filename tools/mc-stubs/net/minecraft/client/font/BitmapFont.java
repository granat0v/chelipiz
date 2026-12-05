package net.minecraft.client.font;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class BitmapFont implements Font {
	static Logger LOGGER;
	private NativeImage image;
	private GlyphContainer<BitmapFont.BitmapFontGlyph> glyphs;
	public BitmapFont(NativeImage image, GlyphContainer<BitmapFont.BitmapFontGlyph> glyphs) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
	record BitmapFontGlyph(float scaleFactor, NativeImage image, int x, int y, int width, int height, int advance, int ascent) implements Glyph {
		public GlyphMetrics getMetrics() { throw new UnsupportedOperationException(); }
		public BakedGlyph bake(Glyph.AbstractGlyphBaker baker) { throw new UnsupportedOperationException(); }
	}
	public record Loader(Identifier file, int height, int ascent, int codepointGrid) implements FontLoader {
		private static Codec<int[][]> CODE_POINT_GRID_CODEC;
		public static MapCodec<BitmapFont.Loader> CODEC;
		private static DataResult<int[][]> validateCodePointGrid(int[][] codePointGrid) { throw new UnsupportedOperationException(); }
		private static DataResult<BitmapFont.Loader> validate(BitmapFont.Loader loader) { throw new UnsupportedOperationException(); }
		public FontType getType() { throw new UnsupportedOperationException(); }
		public Either<FontLoader.Loadable, FontLoader.Reference> build() { throw new UnsupportedOperationException(); }
		private Font load(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
		private int findCharacterStartX(NativeImage image, int characterWidth, int characterHeight, int charPosX, int charPosY) { throw new UnsupportedOperationException(); }
	}
	public BitmapFont() {}
}
