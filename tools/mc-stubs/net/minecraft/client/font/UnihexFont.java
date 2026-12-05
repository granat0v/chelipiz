package net.minecraft.client.font;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.bytes.ByteList;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.FixedBufferInputStream;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class UnihexFont implements Font {
	static Logger LOGGER;
	private static int GLYPH_HEIGHT;
	private static int NARROW_BYTES_PER_ROW;
	private static int NARROW_GLYPH_WIDTH;
	private static int MEDIUM_GLYPH_WIDTH;
	private static int WIDE_GLYPH_WIDTH;
	private static int EXTRA_WIDE_GLYPH_WIDTH;
	private GlyphContainer<UnihexFont.UnicodeTextureGlyph> glyphs;
	public UnihexFont(GlyphContainer<UnihexFont.UnicodeTextureGlyph> glyphs) { throw new UnsupportedOperationException(); }
	public Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
	static void addRowPixels(IntBuffer pixelsOut, int row, int left, int right) { throw new UnsupportedOperationException(); }
	static void addGlyphPixels(IntBuffer pixelsOut, UnihexFont.BitmapGlyph glyph, int left, int right) { throw new UnsupportedOperationException(); }
	static void readLines(InputStream stream, UnihexFont.BitmapGlyphConsumer callback) throws IOException { throw new UnsupportedOperationException(); }
	static int getHexDigitValue(int lineNum, ByteList bytes, int index) { throw new UnsupportedOperationException(); }
	private static int getHexDigitValue(int lineNum, byte digit) { throw new UnsupportedOperationException(); }
	private static boolean readUntilDelimiter(InputStream stream, ByteList data, int delimiter) throws IOException { throw new UnsupportedOperationException(); }
	public interface BitmapGlyph {
		int getPixels(int y);
		int bitWidth();
		default int getNonemptyColumnBitmask() { throw new UnsupportedOperationException(); }
		default int getPackedDimensions() { throw new UnsupportedOperationException(); }
	}
	public interface BitmapGlyphConsumer {
		void accept(int codePoint, UnihexFont.BitmapGlyph glyph);
	}
	record DimensionOverride(int from, int to, UnihexFont.Dimensions dimensions) {
		private static Codec<UnihexFont.DimensionOverride> NON_VALIDATED_CODEC;
		public static Codec<UnihexFont.DimensionOverride> CODEC;
	}
	public record Dimensions(int left, int right) {
		public static MapCodec<UnihexFont.Dimensions> MAP_CODEC;
		public static Codec<UnihexFont.Dimensions> CODEC;
		public int packedValue() { throw new UnsupportedOperationException(); }
		public static int pack(int left, int right) { throw new UnsupportedOperationException(); }
		public static int getLeft(int packed) { throw new UnsupportedOperationException(); }
		public static int getRight(int packed) { throw new UnsupportedOperationException(); }
	}
	record FontImage16x16(short contents) implements UnihexFont.BitmapGlyph {
		public int getPixels(int y) { throw new UnsupportedOperationException(); }
		static UnihexFont.BitmapGlyph read(int lineNum, ByteList data) { throw new UnsupportedOperationException(); }
		public int bitWidth() { throw new UnsupportedOperationException(); }
	}
	record FontImage32x16(int contents, int bitWidth) implements UnihexFont.BitmapGlyph {
		private static int BUFFER_SIZE;
		public int getPixels(int y) { throw new UnsupportedOperationException(); }
		static UnihexFont.BitmapGlyph read24x16(int lineNum, ByteList data) { throw new UnsupportedOperationException(); }
		public static UnihexFont.BitmapGlyph read32x16(int lineNum, ByteList data) { throw new UnsupportedOperationException(); }
	}
	record FontImage8x16(byte contents) implements UnihexFont.BitmapGlyph {
		public int getPixels(int y) { throw new UnsupportedOperationException(); }
		static UnihexFont.BitmapGlyph read(int lineNum, ByteList data) { throw new UnsupportedOperationException(); }
		public int bitWidth() { throw new UnsupportedOperationException(); }
	}
	public static class Loader implements FontLoader {
		public static MapCodec<UnihexFont.Loader> CODEC;
		private Identifier sizes;
		private List<UnihexFont.DimensionOverride> overrides;
		public Loader(Identifier sizes, List<UnihexFont.DimensionOverride> overrides) { throw new UnsupportedOperationException(); }
		public FontType getType() { throw new UnsupportedOperationException(); }
		public Either<FontLoader.Loadable, FontLoader.Reference> build() { throw new UnsupportedOperationException(); }
		private Font load(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
		private UnihexFont loadHexFile(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
		public Loader() {}
	}
	record UnicodeTextureGlyph(UnihexFont.BitmapGlyph contents, int left, int right) implements Glyph {
		public int width() { throw new UnsupportedOperationException(); }
		public GlyphMetrics getMetrics() { throw new UnsupportedOperationException(); }
		public BakedGlyph bake(Glyph.AbstractGlyphBaker baker) { throw new UnsupportedOperationException(); }
	}
	public UnihexFont() {}
}
