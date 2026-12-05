package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public interface DrawnSpriteGlyph extends TextDrawable.DrawnGlyphRect {
	public static final float GLYPH_WIDTH = 0f;
	public static final float GLYPH_HEIGHT = 0f;
	public static final float GLYPH_ADVANCE = 0f;
	public static final float SHADOW_Z_STEP = 0f;
	default void render(Matrix4f matrix4f, VertexConsumer consumer, int light, boolean noDepth) { throw new UnsupportedOperationException(); }
	void draw(Matrix4f matrix, VertexConsumer vertexConsumer, int light, float x, float y, float z, int color);
	float x();
	float y();
	int color();
	int shadowColor();
	float shadowOffset();
	default float getWidth() { throw new UnsupportedOperationException(); }
	default float getHeight() { throw new UnsupportedOperationException(); }
	default float getAscent() { throw new UnsupportedOperationException(); }
	default float getEffectiveMinX() { throw new UnsupportedOperationException(); }
	default float getEffectiveMaxX() { throw new UnsupportedOperationException(); }
	default float getEffectiveMinY() { throw new UnsupportedOperationException(); }
	default float getEffectiveMaxY() { throw new UnsupportedOperationException(); }
}
