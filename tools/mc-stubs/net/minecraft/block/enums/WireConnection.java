package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum WireConnection implements StringIdentifiable {
	UP, SIDE, NONE;
	WireConnection() {}
	private String name;
	WireConnection(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean isConnected() { throw new UnsupportedOperationException(); }
}
