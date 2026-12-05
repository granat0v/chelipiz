package net.minecraft.world.tick;

import com.mojang.serialization.Codec;

public enum TickPriority {
	EXTREMELY_HIGH, VERY_HIGH, HIGH, NORMAL, LOW, VERY_LOW, EXTREMELY_LOW;
	TickPriority() {}
	public static Codec<TickPriority> CODEC;
	private int index;
	TickPriority(int index) { throw new UnsupportedOperationException(); }
	public static TickPriority byIndex(int index) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
}
