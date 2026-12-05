package net.minecraft.world.gen.chunk.placement;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.random.Random;

public enum SpreadType implements StringIdentifiable {
	LINEAR, TRIANGULAR;
	SpreadType() {}
	public static Codec<SpreadType> CODEC;
	private String name;
	SpreadType(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public int get(Random random, int bound) { throw new UnsupportedOperationException(); }
}
