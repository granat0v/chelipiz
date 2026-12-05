package net.minecraft.util.math.floatprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class ClampedNormalFloatProvider extends FloatProvider {
	public static MapCodec<ClampedNormalFloatProvider> CODEC;
	private float mean;
	private float deviation;
	private float min;
	private float max;
	public static ClampedNormalFloatProvider create(float mean, float deviation, float min, float max) { throw new UnsupportedOperationException(); }
	public ClampedNormalFloatProvider(float mean, float deviation, float min, float max) { throw new UnsupportedOperationException(); }
	public float get(Random random) { throw new UnsupportedOperationException(); }
	public static float get(Random random, float mean, float deviation, float min, float max) { throw new UnsupportedOperationException(); }
	public float getMin() { throw new UnsupportedOperationException(); }
	public float getMax() { throw new UnsupportedOperationException(); }
	public FloatProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ClampedNormalFloatProvider() {}
}
