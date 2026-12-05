package net.minecraft.util.math.intprovider;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface IntProviderType<P> {
	public static final IntProviderType<ConstantIntProvider> CONSTANT = null;
	public static final IntProviderType<UniformIntProvider> UNIFORM = null;
	public static final IntProviderType<BiasedToBottomIntProvider> BIASED_TO_BOTTOM = null;
	public static final IntProviderType<ClampedIntProvider> CLAMPED = null;
	public static final IntProviderType<WeightedListIntProvider> WEIGHTED_LIST = null;
	public static final IntProviderType<ClampedNormalIntProvider> CLAMPED_NORMAL = null;
	MapCodec<P> codec();
	static <P extends IntProvider>IntProviderType<P> register(String id, MapCodec<P> mapCodec) { throw new UnsupportedOperationException(); }
}
