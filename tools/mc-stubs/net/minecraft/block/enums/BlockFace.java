package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum BlockFace implements StringIdentifiable {
	FLOOR, WALL, CEILING;
	BlockFace() {}
	private String name;
	BlockFace(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
