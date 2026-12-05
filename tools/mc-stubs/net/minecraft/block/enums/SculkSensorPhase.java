package net.minecraft.block.enums;

import net.minecraft.util.StringIdentifiable;

public enum SculkSensorPhase implements StringIdentifiable {
	INACTIVE, ACTIVE, COOLDOWN;
	SculkSensorPhase() {}
	private String name;
	SculkSensorPhase(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
