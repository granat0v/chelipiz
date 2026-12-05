package net.minecraft.util.math.floatprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.random.Random;

public class TrapezoidFloatProvider extends FloatProvider {
	public static MapCodec<TrapezoidFloatProvider> CODEC;
	private float min;
	private float max;
	private float plateau;
	public static TrapezoidFloatProvider create(float min, float max, float plateau) { throw new UnsupportedOperationException(); }
	public TrapezoidFloatProvider(float min, float max, float plateau) { throw new UnsupportedOperationException(); }
	public float get(Random random) { throw new UnsupportedOperationException(); }
	public float getMin() { throw new UnsupportedOperationException(); }
	public float getMax() { throw new UnsupportedOperationException(); }
	public FloatProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public TrapezoidFloatProvider() {}
}
