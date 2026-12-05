package net.minecraft.util.math.floatprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.random.Random;

public class ConstantFloatProvider extends FloatProvider {
	public static ConstantFloatProvider ZERO;
	public static MapCodec<ConstantFloatProvider> CODEC;
	private float value;
	public static ConstantFloatProvider create(float value) { throw new UnsupportedOperationException(); }
	public ConstantFloatProvider(float value) { throw new UnsupportedOperationException(); }
	public float getValue() { throw new UnsupportedOperationException(); }
	public float get(Random random) { throw new UnsupportedOperationException(); }
	public float getMin() { throw new UnsupportedOperationException(); }
	public float getMax() { throw new UnsupportedOperationException(); }
	public FloatProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ConstantFloatProvider() {}
}
