package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum ChestType implements StringIdentifiable {
	SINGLE, LEFT, RIGHT;
	ChestType() {}
	private String name;
	ChestType(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public ChestType getOpposite() { throw new UnsupportedOperationException(); }
}
