package net.minecraft.world.gen.feature.size;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.OptionalInt;

public class ThreeLayersFeatureSize extends FeatureSize {
	public static MapCodec<ThreeLayersFeatureSize> CODEC;
	private int limit;
	private int upperLimit;
	private int lowerSize;
	private int middleSize;
	private int upperSize;
	public ThreeLayersFeatureSize(int limit, int upperLimit, int lowerSize, int middleSize, int upperSize, OptionalInt minClippedHeight) { throw new UnsupportedOperationException(); }
	protected FeatureSizeType<?> getType() { throw new UnsupportedOperationException(); }
	public int getRadius(int height, int y) { throw new UnsupportedOperationException(); }
	public ThreeLayersFeatureSize() {}
}
