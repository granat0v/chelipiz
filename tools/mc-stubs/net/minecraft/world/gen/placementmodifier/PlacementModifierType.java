package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface PlacementModifierType<P> {
	public static final PlacementModifierType<BlockFilterPlacementModifier> BLOCK_PREDICATE_FILTER = null;
	public static final PlacementModifierType<RarityFilterPlacementModifier> RARITY_FILTER = null;
	public static final PlacementModifierType<SurfaceThresholdFilterPlacementModifier> SURFACE_RELATIVE_THRESHOLD_FILTER = null;
	public static final PlacementModifierType<SurfaceWaterDepthFilterPlacementModifier> SURFACE_WATER_DEPTH_FILTER = null;
	public static final PlacementModifierType<BiomePlacementModifier> BIOME = null;
	public static final PlacementModifierType<CountPlacementModifier> COUNT = null;
	public static final PlacementModifierType<NoiseBasedCountPlacementModifier> NOISE_BASED_COUNT = null;
	public static final PlacementModifierType<NoiseThresholdCountPlacementModifier> NOISE_THRESHOLD_COUNT = null;
	public static final PlacementModifierType<CountMultilayerPlacementModifier> COUNT_ON_EVERY_LAYER = null;
	public static final PlacementModifierType<EnvironmentScanPlacementModifier> ENVIRONMENT_SCAN = null;
	public static final PlacementModifierType<HeightmapPlacementModifier> HEIGHTMAP = null;
	public static final PlacementModifierType<HeightRangePlacementModifier> HEIGHT_RANGE = null;
	public static final PlacementModifierType<SquarePlacementModifier> IN_SQUARE = null;
	public static final PlacementModifierType<RandomOffsetPlacementModifier> RANDOM_OFFSET = null;
	public static final PlacementModifierType<FixedPlacementModifier> FIXED_PLACEMENT = null;
	MapCodec<P> codec();
	private static <P extends PlacementModifier>PlacementModifierType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
