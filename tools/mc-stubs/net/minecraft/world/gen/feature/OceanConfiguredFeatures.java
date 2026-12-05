package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.gen.CountConfig;
import net.minecraft.world.gen.ProbabilityConfig;

public class OceanConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> SEAGRASS_SHORT;
	public static RegistryKey<ConfiguredFeature<?, ?>> SEAGRASS_SLIGHTLY_LESS_SHORT;
	public static RegistryKey<ConfiguredFeature<?, ?>> SEAGRASS_MID;
	public static RegistryKey<ConfiguredFeature<?, ?>> SEAGRASS_TALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> SEA_PICKLE;
	public static RegistryKey<ConfiguredFeature<?, ?>> KELP;
	public static RegistryKey<ConfiguredFeature<?, ?>> WARM_OCEAN_VEGETATION;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
