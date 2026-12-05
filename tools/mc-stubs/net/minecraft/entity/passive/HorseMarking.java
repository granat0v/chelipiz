package net.minecraft.entity.passive;

import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum HorseMarking {
	NONE, WHITE, WHITE_FIELD, WHITE_DOTS, BLACK_DOTS;
	HorseMarking() {}
	private static IntFunction<HorseMarking> INDEX_MAPPER;
	private int index;
	HorseMarking(int index) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public static HorseMarking byIndex(int index) { throw new UnsupportedOperationException(); }
}
