package net.minecraft.resource;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;

public record DataConfiguration(DataPackSettings dataPacks, FeatureSet enabledFeatures) {
	public static String ENABLED_FEATURES_KEY;
	public static MapCodec<DataConfiguration> MAP_CODEC;
	public static Codec<DataConfiguration> CODEC;
	public static DataConfiguration SAFE_MODE;
	public DataConfiguration withFeaturesAdded(FeatureSet features) { throw new UnsupportedOperationException(); }
}
