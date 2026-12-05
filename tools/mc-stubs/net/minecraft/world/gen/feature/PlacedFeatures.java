package net.minecraft.world.gen.feature;

import net.minecraft.block.Block;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.placementmodifier.*;
import java.util.List;

public class PlacedFeatures {
	public static PlacementModifier MOTION_BLOCKING_HEIGHTMAP;
	public static PlacementModifier MOTION_BLOCKING_NO_LEAVES_HEIGHTMAP;
	public static PlacementModifier OCEAN_FLOOR_WG_HEIGHTMAP;
	public static PlacementModifier WORLD_SURFACE_WG_HEIGHTMAP;
	public static PlacementModifier OCEAN_FLOOR_HEIGHTMAP;
	public static PlacementModifier BOTTOM_TO_TOP_RANGE;
	public static PlacementModifier TEN_ABOVE_AND_BELOW_RANGE;
	public static PlacementModifier EIGHT_ABOVE_AND_BELOW_RANGE;
	public static PlacementModifier FOUR_ABOVE_AND_BELOW_RANGE;
	public static PlacementModifier BOTTOM_TO_120_RANGE;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
	public static RegistryKey<PlacedFeature> of(String id) { throw new UnsupportedOperationException(); }
	public static void register(Registerable<PlacedFeature> featureRegisterable, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) { throw new UnsupportedOperationException(); }
	public static void register(Registerable<PlacedFeature> featureRegisterable, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) { throw new UnsupportedOperationException(); }
	public static PlacementModifier createCountExtraModifier(int count, float extraChance, int extraCount) { throw new UnsupportedOperationException(); }
	public static AbstractConditionalPlacementModifier isAir() { throw new UnsupportedOperationException(); }
	public static BlockFilterPlacementModifier wouldSurvive(Block block) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<PlacedFeature> createEntry(RegistryEntry<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig, PlacementModifier... modifiers) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig, BlockPredicate predicate) { throw new UnsupportedOperationException(); }
}
