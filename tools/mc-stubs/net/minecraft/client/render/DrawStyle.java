package net.minecraft.client.render;

import net.minecraft.util.math.ColorHelper;

public record DrawStyle(int stroke, float strokeWidth, int fill) {
	private static float DEFAULT_STROKE_WIDTH;
	public static DrawStyle stroked(int stroke) { throw new UnsupportedOperationException(); }
	public static DrawStyle stroked(int stroke, float strokeWidth) { throw new UnsupportedOperationException(); }
	public static DrawStyle filled(int fill) { throw new UnsupportedOperationException(); }
	public static DrawStyle filledAndStroked(int stroke, float strokeWidth, int fill) { throw new UnsupportedOperationException(); }
	public boolean hasFill() { throw new UnsupportedOperationException(); }
	public boolean hasStroke() { throw new UnsupportedOperationException(); }
	public int stroke(float opacity) { throw new UnsupportedOperationException(); }
	public int fill(float opacity) { throw new UnsupportedOperationException(); }
}
