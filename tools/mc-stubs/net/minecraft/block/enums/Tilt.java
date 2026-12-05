package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum Tilt implements StringIdentifiable {
	NONE, UNSTABLE, PARTIAL, FULL;
	Tilt() {}
	private String name;
	private boolean stable;
	Tilt(String name, boolean stable) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean isStable() { throw new UnsupportedOperationException(); }
}
