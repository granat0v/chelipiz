package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum Thickness implements StringIdentifiable {
	TIP_MERGE, TIP, FRUSTUM, MIDDLE, BASE;
	Thickness() {}
	private String name;
	Thickness(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
