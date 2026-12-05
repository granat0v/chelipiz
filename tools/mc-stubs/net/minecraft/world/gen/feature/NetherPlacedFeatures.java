package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.intprovider.BiasedToBottomIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.placementmodifier.*;
import java.util.List;

public class NetherPlacedFeatures {
	public static RegistryKey<PlacedFeature> DELTA;
	public static RegistryKey<PlacedFeature> SMALL_BASALT_COLUMNS;
	public static RegistryKey<PlacedFeature> LARGE_BASALT_COLUMNS;
	public static RegistryKey<PlacedFeature> BASALT_BLOBS;
	public static RegistryKey<PlacedFeature> BLACKSTONE_BLOBS;
	public static RegistryKey<PlacedFeature> GLOWSTONE_EXTRA;
	public static RegistryKey<PlacedFeature> GLOWSTONE;
	public static RegistryKey<PlacedFeature> CRIMSON_FOREST_VEGETATION;
	public static RegistryKey<PlacedFeature> WARPED_FOREST_VEGETATION;
	public static RegistryKey<PlacedFeature> NETHER_SPROUTS;
	public static RegistryKey<PlacedFeature> TWISTING_VINES;
	public static RegistryKey<PlacedFeature> WEEPING_VINES;
	public static RegistryKey<PlacedFeature> PATCH_CRIMSON_ROOTS;
	public static RegistryKey<PlacedFeature> BASALT_PILLAR;
	public static RegistryKey<PlacedFeature> SPRING_DELTA;
	public static RegistryKey<PlacedFeature> SPRING_CLOSED;
	public static RegistryKey<PlacedFeature> SPRING_CLOSED_DOUBLE;
	public static RegistryKey<PlacedFeature> SPRING_OPEN;
	public static RegistryKey<PlacedFeature> PATCH_SOUL_FIRE;
	public static RegistryKey<PlacedFeature> PATCH_FIRE;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
