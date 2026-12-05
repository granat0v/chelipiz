package net.minecraft.world;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum MoonPhase implements StringIdentifiable {
	FULL_MOON, WANING_GIBBOUS, THIRD_QUARTER, WANING_CRESCENT, NEW_MOON, WAXING_CRESCENT, FIRST_QUARTER, WAXING_GIBBOUS;
	MoonPhase() {}
	public static Codec<MoonPhase> CODEC;
	public static int COUNT;
	public static int TICKS_PER_DAY;
	private int index;
	private String name;
	MoonPhase(int index, String name) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public int phaseTicks() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
