package net.minecraft.util.math.floatprovider;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.registry.Registries;

public abstract class FloatProvider implements FloatSupplier {
	private static Codec<Either<Float, FloatProvider>> FLOAT_CODEC;
	public static Codec<FloatProvider> VALUE_CODEC;
	public static Codec<FloatProvider> createValidatedCodec(float min, float max) { throw new UnsupportedOperationException(); }
	public abstract float getMin();
	public abstract float getMax();
	public abstract FloatProviderType<?> getType();
}
