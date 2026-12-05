package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum BedPart implements StringIdentifiable {
	HEAD, FOOT;
	BedPart() {}
	private String name;
	BedPart(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
