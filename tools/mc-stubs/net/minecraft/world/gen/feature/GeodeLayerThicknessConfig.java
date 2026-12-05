package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class GeodeLayerThicknessConfig {
	private static Codec<Double> RANGE;
	public static Codec<GeodeLayerThicknessConfig> CODEC;
	public double filling;
	public double innerLayer;
	public double middleLayer;
	public double outerLayer;
	public GeodeLayerThicknessConfig(double filling, double innerLayer, double middleLayer, double outerLayer) { throw new UnsupportedOperationException(); }
	public GeodeLayerThicknessConfig() {}
}
