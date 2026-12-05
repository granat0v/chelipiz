package net.minecraft.util.math.intprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.random.Random;

public class ConstantIntProvider extends IntProvider {
	public static ConstantIntProvider ZERO;
	public static MapCodec<ConstantIntProvider> CODEC;
	private int value;
	public static ConstantIntProvider create(int value) { throw new UnsupportedOperationException(); }
	public ConstantIntProvider(int value) { throw new UnsupportedOperationException(); }
	public int getValue() { throw new UnsupportedOperationException(); }
	public int get(Random random) { throw new UnsupportedOperationException(); }
	public int getMin() { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public IntProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ConstantIntProvider() {}
}
