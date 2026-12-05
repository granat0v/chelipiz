package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum StairShape implements StringIdentifiable {
	STRAIGHT, INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT;
	StairShape() {}
	private String name;
	StairShape(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
