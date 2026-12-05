package net.minecraft.world.gen.heightprovider;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface HeightProviderType<P> {
	public static final HeightProviderType<ConstantHeightProvider> CONSTANT = null;
	public static final HeightProviderType<UniformHeightProvider> UNIFORM = null;
	public static final HeightProviderType<BiasedToBottomHeightProvider> BIASED_TO_BOTTOM = null;
	public static final HeightProviderType<VeryBiasedToBottomHeightProvider> VERY_BIASED_TO_BOTTOM = null;
	public static final HeightProviderType<TrapezoidHeightProvider> TRAPEZOID = null;
	public static final HeightProviderType<WeightedListHeightProvider> WEIGHTED_LIST = null;
	MapCodec<P> codec();
	private static <P extends HeightProvider>HeightProviderType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
