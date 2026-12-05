package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum Attachment implements StringIdentifiable {
	FLOOR, CEILING, SINGLE_WALL, DOUBLE_WALL;
	Attachment() {}
	private String name;
	Attachment(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
