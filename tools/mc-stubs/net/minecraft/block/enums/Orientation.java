package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;

public enum Orientation implements StringIdentifiable {
	DOWN_EAST, DOWN_NORTH, DOWN_SOUTH, DOWN_WEST, UP_EAST, UP_NORTH, UP_SOUTH, UP_WEST, WEST_UP, EAST_UP, NORTH_UP, SOUTH_UP;
	Orientation() {}
	private static int DIRECTIONS;
	private static Orientation[] VALUES;
	private String name;
	private Direction rotation;
	private Direction facing;
	Orientation(String name, Direction facing, Direction rotation) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public static Orientation byDirections(Direction facing, Direction rotation) { throw new UnsupportedOperationException(); }
	public Direction getFacing() { throw new UnsupportedOperationException(); }
	public Direction getRotation() { throw new UnsupportedOperationException(); }
	private static int getIndex(Direction facing, Direction rotation) { throw new UnsupportedOperationException(); }
}
