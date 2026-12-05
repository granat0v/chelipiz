package net.minecraft.client.font;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FT_Vector;
import org.lwjgl.util.freetype.FreeType;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Locale;

public class TrueTypeFont implements Font {
	private ByteBuffer buffer;
	private FT_Face face;
	public float oversample;
	private GlyphContainer<TrueTypeFont.LazyGlyph> container;
	public TrueTypeFont(ByteBuffer buffer, FT_Face face, float size, float oversample, float shiftX, float shiftY, String excludedCharacters) { throw new UnsupportedOperationException(); }
	public Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	private Glyph getOrLoadGlyph(int codePoint, TrueTypeFont.LazyGlyph lazy) { throw new UnsupportedOperationException(); }
	private Glyph loadGlyph(int codePoint, FT_Face ftFace, int glyphIndex) { throw new UnsupportedOperationException(); }
	FT_Face getInfo() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
	static class LazyGlyph {
		public int index;
		public Glyph glyph;
		public LazyGlyph(int index) { throw new UnsupportedOperationException(); }
		public LazyGlyph() {}
	}
	class TtfGlyph implements Glyph {
		public int width;
		public int height;
		public float bearingX;
		public float ascent;
		private GlyphMetrics metrics;
		public int glyphIndex;
		public TtfGlyph(int bearingX, int ascent, int width, int height, float advance, int glyphIndex) { throw new UnsupportedOperationException(); }
		public GlyphMetrics getMetrics() { throw new UnsupportedOperationException(); }
		public BakedGlyph bake(Glyph.AbstractGlyphBaker baker) { throw new UnsupportedOperationException(); }
		public TtfGlyph() {}
	}
	public TrueTypeFont() {}
}
