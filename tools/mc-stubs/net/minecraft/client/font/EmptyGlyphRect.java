package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Style;

public record EmptyGlyphRect(float x, float y, float advance, float ascent, float height, Style style) implements GlyphRect {
	public static float DEFAULT_HEIGHT;
	public static float DEFAULT_ASCENT;
	public float getLeft() { throw new UnsupportedOperationException(); }
	public float getTop() { throw new UnsupportedOperationException(); }
	public float getRight() { throw new UnsupportedOperationException(); }
	public float getBottom() { throw new UnsupportedOperationException(); }
}
