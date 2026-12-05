package net.minecraft.client.font;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.FixedGlyphProvider;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import org.joml.Matrix4f;
import java.util.function.Supplier;

public class PlayerHeadGlyphs {
	static GlyphMetrics EMPTY_SPRITE_METRICS;
	public PlayerSkinCache playerSkinCache;
	private LoadingCache<StyleSpriteSource.Player, GlyphProvider> fetchingCache;
	public PlayerHeadGlyphs(PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
	public GlyphProvider get(StyleSpriteSource.Player source) { throw new UnsupportedOperationException(); }
	record HeadGlyph(Supplier<PlayerSkinCache.Entry> skin, boolean hat, float x, float y, int color, int shadowColor, float shadowOffset, Style style) implements DrawnSpriteGlyph {
		public void draw(Matrix4f matrix, VertexConsumer vertexConsumer, int light, float x, float y, float z, int color) { throw new UnsupportedOperationException(); }
		private static void drawInternal(Matrix4f matrix, VertexConsumer vertexConsumer, int light, float xMin, float xMax, float yMin, float yMax, float z, int color, float regionTop, float regionLeft, int regionWidth, int regionHeight, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
		public RenderLayer getRenderLayer(TextRenderer.TextLayerType type) { throw new UnsupportedOperationException(); }
		public RenderPipeline getPipeline() { throw new UnsupportedOperationException(); }
		public GpuTextureView textureView() { throw new UnsupportedOperationException(); }
	}
	public PlayerHeadGlyphs() {}
}
