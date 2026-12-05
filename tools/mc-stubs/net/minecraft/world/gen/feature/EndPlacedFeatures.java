package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.placementmodifier.*;

public class EndPlacedFeatures {
	public static RegistryKey<PlacedFeature> END_PLATFORM;
	public static RegistryKey<PlacedFeature> END_SPIKE;
	public static RegistryKey<PlacedFeature> END_GATEWAY_RETURN;
	public static RegistryKey<PlacedFeature> CHORUS_PLANT;
	public static RegistryKey<PlacedFeature> END_ISLAND_DECORATED;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
