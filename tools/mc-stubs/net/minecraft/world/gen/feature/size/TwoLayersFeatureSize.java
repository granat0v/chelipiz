package net.minecraft.world.gen.feature.size;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.OptionalInt;

public class TwoLayersFeatureSize extends FeatureSize {
	public static MapCodec<TwoLayersFeatureSize> CODEC;
	private int limit;
	private int lowerSize;
	private int upperSize;
	public TwoLayersFeatureSize(int limit, int lowerSize, int upperSize) { throw new UnsupportedOperationException(); }
	public TwoLayersFeatureSize(int limit, int lowerSize, int upperSize, OptionalInt minClippedHeight) { throw new UnsupportedOperationException(); }
	protected FeatureSizeType<?> getType() { throw new UnsupportedOperationException(); }
	public int getRadius(int height, int y) { throw new UnsupportedOperationException(); }
	public TwoLayersFeatureSize() {}
}
