package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.placementmodifier.*;
import java.util.List;

public class OrePlacedFeatures {
	public static RegistryKey<PlacedFeature> ORE_MAGMA;
	public static RegistryKey<PlacedFeature> ORE_SOUL_SAND;
	public static RegistryKey<PlacedFeature> ORE_GOLD_DELTAS;
	public static RegistryKey<PlacedFeature> ORE_QUARTZ_DELTAS;
	public static RegistryKey<PlacedFeature> ORE_GOLD_NETHER;
	public static RegistryKey<PlacedFeature> ORE_QUARTZ_NETHER;
	public static RegistryKey<PlacedFeature> ORE_GRAVEL_NETHER;
	public static RegistryKey<PlacedFeature> ORE_BLACKSTONE;
	public static RegistryKey<PlacedFeature> ORE_DIRT;
	public static RegistryKey<PlacedFeature> ORE_GRAVEL;
	public static RegistryKey<PlacedFeature> ORE_GRANITE_UPPER;
	public static RegistryKey<PlacedFeature> ORE_GRANITE_LOWER;
	public static RegistryKey<PlacedFeature> ORE_DIORITE_UPPER;
	public static RegistryKey<PlacedFeature> ORE_DIORITE_LOWER;
	public static RegistryKey<PlacedFeature> ORE_ANDESITE_UPPER;
	public static RegistryKey<PlacedFeature> ORE_ANDESITE_LOWER;
	public static RegistryKey<PlacedFeature> ORE_TUFF;
	public static RegistryKey<PlacedFeature> ORE_COAL_UPPER;
	public static RegistryKey<PlacedFeature> ORE_COAL_LOWER;
	public static RegistryKey<PlacedFeature> ORE_IRON_UPPER;
	public static RegistryKey<PlacedFeature> ORE_IRON_MIDDLE;
	public static RegistryKey<PlacedFeature> ORE_IRON_SMALL;
	public static RegistryKey<PlacedFeature> ORE_GOLD_EXTRA;
	public static RegistryKey<PlacedFeature> ORE_GOLD;
	public static RegistryKey<PlacedFeature> ORE_GOLD_LOWER;
	public static RegistryKey<PlacedFeature> ORE_REDSTONE;
	public static RegistryKey<PlacedFeature> ORE_REDSTONE_LOWER;
	public static RegistryKey<PlacedFeature> ORE_DIAMOND;
	public static RegistryKey<PlacedFeature> ORE_DIAMOND_MEDIUM;
	public static RegistryKey<PlacedFeature> ORE_DIAMOND_LARGE;
	public static RegistryKey<PlacedFeature> ORE_DIAMOND_BURIED;
	public static RegistryKey<PlacedFeature> ORE_LAPIS;
	public static RegistryKey<PlacedFeature> ORE_LAPIS_BURIED;
	public static RegistryKey<PlacedFeature> ORE_INFESTED;
	public static RegistryKey<PlacedFeature> ORE_EMERALD;
	public static RegistryKey<PlacedFeature> ORE_ANCIENT_DEBRIS_LARGE;
	public static RegistryKey<PlacedFeature> ORE_DEBRIS_SMALL;
	public static RegistryKey<PlacedFeature> ORE_COPPER;
	public static RegistryKey<PlacedFeature> ORE_COPPER_LARGE;
	public static RegistryKey<PlacedFeature> ORE_CLAY;
	private static List<PlacementModifier> modifiers(PlacementModifier countModifier, PlacementModifier heightModifier) { throw new UnsupportedOperationException(); }
	private static List<PlacementModifier> modifiersWithCount(int count, PlacementModifier heightModifier) { throw new UnsupportedOperationException(); }
	private static List<PlacementModifier> modifiersWithRarity(int chance, PlacementModifier heightModifier) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
