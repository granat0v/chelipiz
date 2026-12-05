package net.minecraft.client.texture;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.text.Style;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class SpriteAtlasGlyphs {
	static GlyphMetrics EMPTY_SPRITE_METRICS;
	public SpriteAtlasTexture atlasTexture;
	public TextRenderLayerSet renderLayerSet;
	private GlyphProvider missingGlyphProvider;
	private Map<Identifier, GlyphProvider> cachedGlyphs;
	private Function<Identifier, GlyphProvider> computeSprite;
	public SpriteAtlasGlyphs(SpriteAtlasTexture atlasTexture) { throw new UnsupportedOperationException(); }
	public GlyphProvider getGlyphProvider(Identifier id) { throw new UnsupportedOperationException(); }
	private GlyphProvider createFixedGlyphProvider(Sprite sprite) { throw new UnsupportedOperationException(); }
	record AtlasGlyph(TextRenderLayerSet renderTypes, GpuTextureView textureView, Sprite sprite, float x, float y, int color, int shadowColor, float shadowOffset, Style style) implements DrawnSpriteGlyph {
		public void draw(Matrix4f matrix, VertexConsumer vertexConsumer, int light, float x, float y, float z, int color) { throw new UnsupportedOperationException(); }
		public RenderLayer getRenderLayer(TextRenderer.TextLayerType type) { throw new UnsupportedOperationException(); }
		public RenderPipeline getPipeline() { throw new UnsupportedOperationException(); }
	}
	public SpriteAtlasGlyphs() {}
}
