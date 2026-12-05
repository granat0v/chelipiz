package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;

public class EndConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> END_PLATFORM;
	public static RegistryKey<ConfiguredFeature<?, ?>> END_SPIKE;
	public static RegistryKey<ConfiguredFeature<?, ?>> END_GATEWAY_RETURN;
	public static RegistryKey<ConfiguredFeature<?, ?>> END_GATEWAY_DELAYED;
	public static RegistryKey<ConfiguredFeature<?, ?>> CHORUS_PLANT;
	public static RegistryKey<ConfiguredFeature<?, ?>> END_ISLAND;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
