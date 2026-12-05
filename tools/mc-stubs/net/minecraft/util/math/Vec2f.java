package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import net.minecraft.util.Util;
import java.util.List;

public class Vec2f {
	public static Vec2f ZERO;
	public static Vec2f SOUTH_EAST_UNIT;
	public static Vec2f EAST_UNIT;
	public static Vec2f WEST_UNIT;
	public static Vec2f SOUTH_UNIT;
	public static Vec2f NORTH_UNIT;
	public static Vec2f MAX_SOUTH_EAST;
	public static Vec2f MIN_SOUTH_EAST;
	public static Codec<Vec2f> CODEC;
	public float x;
	public float y;
	public Vec2f(float x, float y) { throw new UnsupportedOperationException(); }
	public Vec2f multiply(float value) { throw new UnsupportedOperationException(); }
	public float dot(Vec2f vec) { throw new UnsupportedOperationException(); }
	public Vec2f add(Vec2f vec) { throw new UnsupportedOperationException(); }
	public Vec2f add(float value) { throw new UnsupportedOperationException(); }
	public boolean equals(Vec2f other) { throw new UnsupportedOperationException(); }
	public Vec2f normalize() { throw new UnsupportedOperationException(); }
	public float length() { throw new UnsupportedOperationException(); }
	public float lengthSquared() { throw new UnsupportedOperationException(); }
	public float distanceSquared(Vec2f vec) { throw new UnsupportedOperationException(); }
	public Vec2f negate() { throw new UnsupportedOperationException(); }
	public Vec2f() {}
}
