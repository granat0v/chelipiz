package net.minecraft.util.math.floatprovider;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface FloatProviderType<P> {
	public static final FloatProviderType<ConstantFloatProvider> CONSTANT = null;
	public static final FloatProviderType<UniformFloatProvider> UNIFORM = null;
	public static final FloatProviderType<ClampedNormalFloatProvider> CLAMPED_NORMAL = null;
	public static final FloatProviderType<TrapezoidFloatProvider> TRAPEZOID = null;
	MapCodec<P> codec();
	static <P extends FloatProvider>FloatProviderType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
