package net.minecraft.world.gen.feature.size;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class FeatureSizeType<P> {
	public static FeatureSizeType<TwoLayersFeatureSize> TWO_LAYERS_FEATURE_SIZE;
	public static FeatureSizeType<ThreeLayersFeatureSize> THREE_LAYERS_FEATURE_SIZE;
	private MapCodec<P> codec;
	private static <P extends FeatureSize>FeatureSizeType<P> register(String id, MapCodec<P> mapCodec) { throw new UnsupportedOperationException(); }
	public FeatureSizeType(MapCodec<P> mapCodec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public FeatureSizeType() {}
}
