package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum VerticalSurfaceType implements StringIdentifiable {
	CEILING, FLOOR;
	VerticalSurfaceType() {}
	public static Codec<VerticalSurfaceType> CODEC;
	private Direction direction;
	private int offset;
	private String name;
	VerticalSurfaceType(Direction direction, int offset, String name) { throw new UnsupportedOperationException(); }
	public Direction getDirection() { throw new UnsupportedOperationException(); }
	public int getOffset() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
