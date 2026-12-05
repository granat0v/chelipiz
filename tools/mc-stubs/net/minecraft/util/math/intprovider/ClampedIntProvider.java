package net.minecraft.util.math.intprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class ClampedIntProvider extends IntProvider {
	public static MapCodec<ClampedIntProvider> CODEC;
	private IntProvider source;
	private int min;
	private int max;
	public static ClampedIntProvider create(IntProvider source, int min, int max) { throw new UnsupportedOperationException(); }
	public ClampedIntProvider(IntProvider source, int min, int max) { throw new UnsupportedOperationException(); }
	public int get(Random random) { throw new UnsupportedOperationException(); }
	public int getMin() { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public IntProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public ClampedIntProvider() {}
}
