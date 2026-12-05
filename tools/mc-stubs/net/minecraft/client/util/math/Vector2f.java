package net.minecraft.client.util.math;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public record Vector2f(float x, float y) {
	private static long UINT_MASK;
	public String toString() { throw new UnsupportedOperationException(); }
	public static long toLong(float x, float y) { throw new UnsupportedOperationException(); }
	public static float getX(long packed) { throw new UnsupportedOperationException(); }
	public static float getY(long packed) { throw new UnsupportedOperationException(); }
}
