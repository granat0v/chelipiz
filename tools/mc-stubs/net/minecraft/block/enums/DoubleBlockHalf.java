package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.Direction;

public enum DoubleBlockHalf implements StringIdentifiable {
	UPPER, LOWER;
	DoubleBlockHalf() {}
	private Direction oppositeDirection;
	DoubleBlockHalf(Direction oppositeDirection) { throw new UnsupportedOperationException(); }
	public Direction getOppositeDirection() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public DoubleBlockHalf getOtherHalf() { throw new UnsupportedOperationException(); }
}
