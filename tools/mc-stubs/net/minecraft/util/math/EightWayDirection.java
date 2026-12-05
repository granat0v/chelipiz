package net.minecraft.util.math;

import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Set;

public enum EightWayDirection {
	NORTH, NORTH_EAST, EAST, SOUTH_EAST, SOUTH, SOUTH_WEST, WEST, NORTH_WEST;
	EightWayDirection() {}
	private Set<Direction> directions;
	private Vec3i offset;
	EightWayDirection(Direction... directions) { throw new UnsupportedOperationException(); }
	public Set<Direction> getDirections() { throw new UnsupportedOperationException(); }
	public int getOffsetX() { throw new UnsupportedOperationException(); }
	public int getOffsetZ() { throw new UnsupportedOperationException(); }
}
