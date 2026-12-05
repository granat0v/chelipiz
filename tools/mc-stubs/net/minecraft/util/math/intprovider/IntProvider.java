package net.minecraft.util.math.intprovider;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;

public abstract class IntProvider {
	private static Codec<Either<Integer, IntProvider>> INT_CODEC;
	public static Codec<IntProvider> VALUE_CODEC;
	public static Codec<IntProvider> NON_NEGATIVE_CODEC;
	public static Codec<IntProvider> POSITIVE_CODEC;
	public static Codec<IntProvider> createValidatingCodec(int min, int max) { throw new UnsupportedOperationException(); }
	public static <T extends IntProvider>Codec<T> createValidatingCodec(int min, int max, Codec<T> providerCodec) { throw new UnsupportedOperationException(); }
	private static <T extends IntProvider>DataResult<T> validateProvider(int min, int max, T provider) { throw new UnsupportedOperationException(); }
	public abstract int get(Random random);
	public abstract int getMin();
	public abstract int getMax();
	public abstract IntProviderType<?> getType();
}
