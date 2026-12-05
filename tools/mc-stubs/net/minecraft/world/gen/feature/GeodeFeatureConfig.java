package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class GeodeFeatureConfig implements FeatureConfig {
	public static Codec<Double> RANGE;
	public static Codec<GeodeFeatureConfig> CODEC;
	public GeodeLayerConfig layerConfig;
	public GeodeLayerThicknessConfig layerThicknessConfig;
	public GeodeCrackConfig crackConfig;
	public double usePotentialPlacementsChance;
	public double useAlternateLayer0Chance;
	public boolean placementsRequireLayer0Alternate;
	public IntProvider outerWallDistance;
	public IntProvider distributionPoints;
	public IntProvider pointOffset;
	public int minGenOffset;
	public int maxGenOffset;
	public double noiseMultiplier;
	public int invalidBlocksThreshold;
	public GeodeFeatureConfig(GeodeLayerConfig layerConfig, GeodeLayerThicknessConfig layerThicknessConfig, GeodeCrackConfig crackConfig, double usePotentialPlacementsChance, double useAlternateLayer0Chance, boolean placementsRequireLayer0Alternate, IntProvider outerWallDistance, IntProvider distributionPoints, IntProvider pointOffset, int maxDistributionPoints, int minPointOffset, double noiseMultiplier, int maxGenOffset) { throw new UnsupportedOperationException(); }
	public GeodeFeatureConfig() {}
}
