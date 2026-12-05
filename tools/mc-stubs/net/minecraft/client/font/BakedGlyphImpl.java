package net.minecraft.client.font;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.text.Style;
import org.joml.Matrix4f;

public class BakedGlyphImpl implements BakedGlyph, EffectGlyph {
	public static float Z_OFFSET;
	private static float SHADOW_Z_STEP;
	private static float ITALIC_SLOPE;
	private static float BOLD_EXPANSION;
	public GlyphMetrics glyph;
	public TextRenderLayerSet textRenderLayers;
	public GpuTextureView textureView;
	private float minU;
	private float maxU;
	private float minV;
	private float maxV;
	private float minX;
	private float maxX;
	private float minY;
	private float maxY;
	public BakedGlyphImpl(GlyphMetrics glyph, TextRenderLayerSet textRenderLayers, GpuTextureView textureView, float minU, float maxU, float minV, float maxV, float minX, float maxX, float minY, float maxY) { throw new UnsupportedOperationException(); }
	float getEffectiveMinX(BakedGlyphImpl.BakedGlyphRect rect) { throw new UnsupportedOperationException(); }
	float getEffectiveMinY(BakedGlyphImpl.BakedGlyphRect rect) { throw new UnsupportedOperationException(); }
	float getEffectiveMaxX(BakedGlyphImpl.BakedGlyphRect rect) { throw new UnsupportedOperationException(); }
	float getEffectiveMaxY(BakedGlyphImpl.BakedGlyphRect rect) { throw new UnsupportedOperationException(); }
	void draw(BakedGlyphImpl.BakedGlyphRect rect, Matrix4f matrix, VertexConsumer vertexConsumer, int light, boolean fixedZ) { throw new UnsupportedOperationException(); }
	private void drawLayer(boolean italic, float x, float y, float z, Matrix4f matrix, VertexConsumer vertexConsumer, int color, boolean bold, int light) { throw new UnsupportedOperationException(); }
	private static float getXExpansion(boolean bold) { throw new UnsupportedOperationException(); }
	private float getItalicOffsetAtMaxY() { throw new UnsupportedOperationException(); }
	private float getItalicOffsetAtMinY() { throw new UnsupportedOperationException(); }
	void drawRectangle(BakedGlyphImpl.Rectangle rectangle, Matrix4f matrix, VertexConsumer vertexConsumer, int light, boolean fixedZ) { throw new UnsupportedOperationException(); }
	private void drawRectangleLayer(BakedGlyphImpl.Rectangle rectangle, float shadowOffset, float zOffset, int color, VertexConsumer vertexConsumer, int light, Matrix4f matrix) { throw new UnsupportedOperationException(); }
	public GlyphMetrics getMetrics() { throw new UnsupportedOperationException(); }
	public TextDrawable.DrawnGlyphRect create(float x, float y, int color, int shadowColor, Style style, float boldOffset, float shadowOffset) { throw new UnsupportedOperationException(); }
	public TextDrawable create(float minX, float minY, float maxX, float maxY, float depth, int color, int shadowColor, float shadowOffset) { throw new UnsupportedOperationException(); }
	record BakedGlyphRect(float x, float y, int color, int shadowColor, BakedGlyphImpl glyph, Style style, float boldOffset, float shadowOffset) implements TextDrawable.DrawnGlyphRect {
		public float getEffectiveMinX() { throw new UnsupportedOperationException(); }
		public float getEffectiveMinY() { throw new UnsupportedOperationException(); }
		public float getEffectiveMaxX() { throw new UnsupportedOperationException(); }
		public float getRight() { throw new UnsupportedOperationException(); }
		public float getEffectiveMaxY() { throw new UnsupportedOperationException(); }
		boolean hasShadow() { throw new UnsupportedOperationException(); }
		public void render(Matrix4f matrix4f, VertexConsumer consumer, int light, boolean noDepth) { throw new UnsupportedOperationException(); }
		public RenderLayer getRenderLayer(TextRenderer.TextLayerType type) { throw new UnsupportedOperationException(); }
		public GpuTextureView textureView() { throw new UnsupportedOperationException(); }
		public RenderPipeline getPipeline() { throw new UnsupportedOperationException(); }
	}
	record Rectangle(BakedGlyphImpl glyph, float minX, float minY, float maxX, float maxY, float zIndex, int color, int shadowColor, float shadowOffset) implements TextDrawable {
		public float getEffectiveMinX() { throw new UnsupportedOperationException(); }
		public float getEffectiveMinY() { throw new UnsupportedOperationException(); }
		public float getEffectiveMaxX() { throw new UnsupportedOperationException(); }
		public float getEffectiveMaxY() { throw new UnsupportedOperationException(); }
		boolean hasShadow() { throw new UnsupportedOperationException(); }
		public void render(Matrix4f matrix4f, VertexConsumer consumer, int light, boolean noDepth) { throw new UnsupportedOperationException(); }
		public RenderLayer getRenderLayer(TextRenderer.TextLayerType type) { throw new UnsupportedOperationException(); }
		public GpuTextureView textureView() { throw new UnsupportedOperationException(); }
		public RenderPipeline getPipeline() { throw new UnsupportedOperationException(); }
	}
	public BakedGlyphImpl() {}
}
