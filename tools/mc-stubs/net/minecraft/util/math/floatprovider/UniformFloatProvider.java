package net.minecraft.util.math.floatprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class UniformFloatProvider extends FloatProvider {
	public static MapCodec<UniformFloatProvider> CODEC;
	private float min;
	private float max;
	public UniformFloatProvider(float min, float max) { throw new UnsupportedOperationException(); }
	public static UniformFloatProvider create(float min, float max) { throw new UnsupportedOperationException(); }
	public float get(Random random) { throw new UnsupportedOperationException(); }
	public float getMin() { throw new UnsupportedOperationException(); }
	public float getMax() { throw new UnsupportedOperationException(); }
	public FloatProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public UniformFloatProvider() {}
}
