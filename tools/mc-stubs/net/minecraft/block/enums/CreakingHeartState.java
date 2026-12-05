package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum CreakingHeartState implements StringIdentifiable {
	UPROOTED, DORMANT, AWAKE;
	CreakingHeartState() {}
	private String id;
	CreakingHeartState(String id) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
