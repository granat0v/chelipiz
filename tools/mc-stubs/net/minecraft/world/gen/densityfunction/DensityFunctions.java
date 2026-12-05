package net.minecraft.world.gen.densityfunction;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
import net.minecraft.world.biome.source.util.VanillaTerrainParametersCreator;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.OreVeinSampler;
import net.minecraft.world.gen.chunk.GenerationShapeConfig;
import net.minecraft.world.gen.noise.NoiseParametersKeys;
import net.minecraft.world.gen.noise.NoiseRouter;
import java.util.stream.Stream;

public class DensityFunctions {
	public static float END_ISLAND_OFFSET;
	private static float ORE_VEIN_NOISE_SCALE;
	private static double WORLD_BOTTOM_NOISE_OFFSET;
	private static double WORLD_TOP_NOISE_OFFSET;
	private static double SLOPED_CHEESE_SCALE;
	private static double SLOPED_CHEESE_OFFSET;
	public static double BOTTOM_SLIDE_SCALE;
	public static int WORLD_BOTTOM_HEIGHT;
	public static long CELL_COUNT;
	private static int WORLD_BOTTOM_Y;
	private static int WORLD_TOP_HEIGHT;
	private static double WORLD_BOTTOM_OFFSET;
	private static double WORLD_TOP_OFFSET;
	private static int BOTTOM_RELATIVE_SLIDE_MAX_Y;
	private static double BOTTOM_SLIDE_FACTOR;
	private static DensityFunction TEN_FUNCTION;
	private static DensityFunction ZERO_FUNCTION;
	private static RegistryKey<DensityFunction> ZERO;
	private static RegistryKey<DensityFunction> Y;
	private static RegistryKey<DensityFunction> SHIFT_X;
	private static RegistryKey<DensityFunction> SHIFT_Z;
	private static RegistryKey<DensityFunction> BASE_3D_NOISE_OVERWORLD;
	private static RegistryKey<DensityFunction> BASE_3D_NOISE_NETHER;
	private static RegistryKey<DensityFunction> BASE_3D_NOISE_END;
	public static RegistryKey<DensityFunction> CONTINENTS_OVERWORLD;
	public static RegistryKey<DensityFunction> EROSION_OVERWORLD;
	public static RegistryKey<DensityFunction> RIDGES_OVERWORLD;
	public static RegistryKey<DensityFunction> RIDGES_FOLDED_OVERWORLD;
	public static RegistryKey<DensityFunction> OFFSET_OVERWORLD;
	public static RegistryKey<DensityFunction> FACTOR_OVERWORLD;
	public static RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD;
	public static RegistryKey<DensityFunction> DEPTH_OVERWORLD;
	private static RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD;
	public static RegistryKey<DensityFunction> CONTINENTS_OVERWORLD_LARGE_BIOME;
	public static RegistryKey<DensityFunction> EROSION_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> OFFSET_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> FACTOR_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> DEPTH_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD_LARGE_BIOME;
	private static RegistryKey<DensityFunction> OFFSET_OVERWORLD_AMPLIFIED;
	private static RegistryKey<DensityFunction> FACTOR_OVERWORLD_AMPLIFIED;
	private static RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD_AMPLIFIED;
	private static RegistryKey<DensityFunction> DEPTH_OVERWORLD_AMPLIFIED;
	private static RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD_AMPLIFIED;
	private static RegistryKey<DensityFunction> SLOPED_CHEESE_END;
	private static RegistryKey<DensityFunction> CAVES_SPAGHETTI_ROUGHNESS_FUNCTION_OVERWORLD;
	private static RegistryKey<DensityFunction> CAVES_ENTRANCES_OVERWORLD;
	private static RegistryKey<DensityFunction> CAVES_NOODLE_OVERWORLD;
	private static RegistryKey<DensityFunction> CAVES_PILLARS_OVERWORLD;
	private static RegistryKey<DensityFunction> CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR_OVERWORLD;
	private static RegistryKey<DensityFunction> CAVES_SPAGHETTI_2D_OVERWORLD;
	private static RegistryKey<DensityFunction> of(String id) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<? extends DensityFunction> bootstrap(Registerable<DensityFunction> densityFunctionRegisterable) { throw new UnsupportedOperationException(); }
	private static void registerSlopedCheeseFunction(Registerable<DensityFunction> densityFunctionRegisterable, RegistryEntryLookup<DensityFunction> densityFunctionLookup, DensityFunction jaggedNoise, RegistryEntry<DensityFunction> continents, RegistryEntry<DensityFunction> erosion, RegistryKey<DensityFunction> offsetKey, RegistryKey<DensityFunction> factorKey, RegistryKey<DensityFunction> jaggednessKey, RegistryKey<DensityFunction> depthKey, RegistryKey<DensityFunction> slopedCheeseKey, boolean amplified) { throw new UnsupportedOperationException(); }
	private static DensityFunction applyHeightGradient(DensityFunction function) { throw new UnsupportedOperationException(); }
	private static DensityFunction registerAndGetHolder(Registerable<DensityFunction> densityFunctionRegisterable, RegistryKey<DensityFunction> key, DensityFunction densityFunction) { throw new UnsupportedOperationException(); }
	private static DensityFunction entryHolder(RegistryEntryLookup<DensityFunction> densityFunctionRegisterable, RegistryKey<DensityFunction> key) { throw new UnsupportedOperationException(); }
	private static DensityFunction createRidgesFoldedOverworldFunction(DensityFunction input) { throw new UnsupportedOperationException(); }
	public static float getPeaksValleysNoise(float weirdness) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavesSpaghettiRoughnessOverworldFunction(RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavesEntrancesOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavesNoodleOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavePillarsOverworldFunction(RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavesSpaghetti2dOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction createCavesFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, DensityFunction slopedCheese) { throw new UnsupportedOperationException(); }
	private static DensityFunction applyBlendDensity(DensityFunction density) { throw new UnsupportedOperationException(); }
	private static DensityFunction estimateUpperBound(DensityFunction density, double bottomDensity, double topDensity, double bottomY, double topY) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createSurfaceNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, boolean largeBiomes, boolean amplified) { throw new UnsupportedOperationException(); }
	private static NoiseRouter createMultiNoiseDependentNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, DensityFunction density) { throw new UnsupportedOperationException(); }
	private static DensityFunction applySurfaceSlides(boolean amplified, DensityFunction density) { throw new UnsupportedOperationException(); }
	private static DensityFunction applyCavesSlides(RegistryEntryLookup<DensityFunction> densityFunctionLookup, int minY, int maxY) { throw new UnsupportedOperationException(); }
	private static DensityFunction applyFloatingIslandsSlides(DensityFunction function, int minY, int maxY) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createNetherNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createCavesNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createFloatingIslandsNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) { throw new UnsupportedOperationException(); }
	private static DensityFunction applyEndSlides(DensityFunction slopedCheese) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createEndNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup) { throw new UnsupportedOperationException(); }
	public static NoiseRouter createMissingNoiseRouter() { throw new UnsupportedOperationException(); }
	private static DensityFunction applyBlending(DensityFunction function, DensityFunction blendOffset) { throw new UnsupportedOperationException(); }
	private static DensityFunction createInitialDensityFunction(DensityFunction factor, DensityFunction depth) { throw new UnsupportedOperationException(); }
	private static DensityFunction findTopSurface(DensityFunction offset, DensityFunction factor, boolean amplified) { throw new UnsupportedOperationException(); }
	private static DensityFunction verticalRangeChoice(DensityFunction y, DensityFunction whenInRange, int minInclusive, int maxInclusive, int whenOutOfRange) { throw new UnsupportedOperationException(); }
	private static DensityFunction applySlides(DensityFunction density, int minY, int maxY, int topRelativeMinY, int topRelativeMaxY, double topDensity, int bottomRelativeMinY, int bottomRelativeMaxY, double bottomDensity) { throw new UnsupportedOperationException(); }
	protected static final class CaveScaler {
		protected static double scaleCaves(double value) { throw new UnsupportedOperationException(); }
		protected static double scaleTunnels(double value) { throw new UnsupportedOperationException(); }
	}
}
