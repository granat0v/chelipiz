package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.gen.placementmodifier.*;
import java.util.List;

public class OceanPlacedFeatures {
	public static RegistryKey<PlacedFeature> SEAGRASS_WARM;
	public static RegistryKey<PlacedFeature> SEAGRASS_NORMAL;
	public static RegistryKey<PlacedFeature> SEAGRASS_COLD;
	public static RegistryKey<PlacedFeature> SEAGRASS_RIVER;
	public static RegistryKey<PlacedFeature> SEAGRASS_SWAMP;
	public static RegistryKey<PlacedFeature> SEAGRASS_DEEP_WARM;
	public static RegistryKey<PlacedFeature> SEAGRASS_DEEP;
	public static RegistryKey<PlacedFeature> SEAGRASS_DEEP_COLD;
	public static RegistryKey<PlacedFeature> SEA_PICKLE;
	public static RegistryKey<PlacedFeature> KELP_COLD;
	public static RegistryKey<PlacedFeature> KELP_WARM;
	public static RegistryKey<PlacedFeature> WARM_OCEAN_VEGETATION;
	private static List<PlacementModifier> seagrassModifiers(int count) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
