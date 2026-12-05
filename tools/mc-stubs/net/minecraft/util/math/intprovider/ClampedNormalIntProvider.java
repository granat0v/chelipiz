package net.minecraft.util.math.intprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class ClampedNormalIntProvider extends IntProvider {
	public static MapCodec<ClampedNormalIntProvider> CODEC;
	private float mean;
	private float deviation;
	private int min;
	private int max;
	public static ClampedNormalIntProvider of(float mean, float deviation, int min, int max) { throw new UnsupportedOperationException(); }
	public ClampedNormalIntProvider(float mean, float deviation, int min, int max) { throw new UnsupportedOperationException(); }
	public int get(Random random) { throw new UnsupportedOperationException(); }
	public static int next(Random random, float mean, float deviation, float min, float max) { throw new UnsupportedOperationException(); }
	public int getMin() { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public IntProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ClampedNormalIntProvider() {}
}
