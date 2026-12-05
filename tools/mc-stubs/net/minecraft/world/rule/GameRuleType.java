package net.minecraft.world.rule;

import net.minecraft.util.StringIdentifiable;

public enum GameRuleType implements StringIdentifiable {
	INT, BOOL;
	GameRuleType() {}
	private String name;
	GameRuleType(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
