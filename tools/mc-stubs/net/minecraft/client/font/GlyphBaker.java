package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class GlyphBaker implements AutoCloseable {
	private TextureManager textureManager;
	private Identifier fontId;
	private List<GlyphAtlasTexture> glyphAtlases;
	public GlyphBaker(TextureManager textureManager, Identifier fontId) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public BakedGlyphImpl bake(GlyphMetrics metrics, UploadableGlyph glyph) { throw new UnsupportedOperationException(); }
	private Identifier getAtlasId(int atlasIndex) { throw new UnsupportedOperationException(); }
	public GlyphBaker() {}
}
