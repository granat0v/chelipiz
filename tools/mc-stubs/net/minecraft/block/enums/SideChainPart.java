package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum SideChainPart implements StringIdentifiable {
	UNCONNECTED, RIGHT, CENTER, LEFT;
	SideChainPart() {}
	private String id;
	SideChainPart(String id) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean isConnected() { throw new UnsupportedOperationException(); }
	public boolean isCenterOr(SideChainPart sideChainPart) { throw new UnsupportedOperationException(); }
	public boolean isNotCenter() { throw new UnsupportedOperationException(); }
	public SideChainPart connectToRight() { throw new UnsupportedOperationException(); }
	public SideChainPart connectToLeft() { throw new UnsupportedOperationException(); }
	public SideChainPart disconnectFromRight() { throw new UnsupportedOperationException(); }
	public SideChainPart disconnectFromLeft() { throw new UnsupportedOperationException(); }
}
