package net.minecraft.world.biome;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.sound.MusicType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.FloatModifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.carver.ConfiguredCarvers;
import net.minecraft.world.gen.feature.*;

public class OverworldBiomeCreator {
	protected static int DEFAULT_WATER_COLOR;
	private static int DEFAULT_DRY_FOLIAGE_COLOR;
	public static int SWAMP_SKELETON_WEIGHT;
	private static int COLD_WATER_COLOR;
	private static int FROZEN_WATER_COLOR;
	private static int LUKEWARM_OCEAN_WATER_COLOR;
	private static int LUKEWARM_OCEAN_WATER_FOG_COLOR;
	private static int WARM_OCEAN_WATER_COLOR;
	private static int WARM_OCEAN_WATER_FOG_COLOR;
	private static int BADLANDS_FOLIAGE_COLOR;
	private static int BADLANDS_GRASS_COLOR;
	private static int DARK_FOREST_SKY_COLOR;
	private static int DARK_FOREST_FOG_COLOR;
	private static int DARK_FOREST_WATER_FOG_COLOR;
	private static int SWAMP_WATER_COLOR;
	private static int SWAMP_FOLIAGE_COLOR;
	private static int SWAMP_WATER_FOG_COLOR;
	private static int MANGROVE_FOG_COLOR;
	private static int MANGROVE_WATER_COLOR;
	private static int MANGROVE_FOLIAGE_COLOR;
	private static int MANGROVE_WATER_FOG_COLOR;
	private static int CHERRY_GROVE_WATER_COLOR;
	private static int CHERRY_GROVE_GRASS_COLOR;
	private static int CHERRY_GROVE_WATER_FOG_COLOR;
	private static int MEADOW_WATER_COLOR;
	private static int PALE_GARDEN_WATER_COLOR;
	private static int PALE_GARDEN_GRASS_COLOR;
	private static int PALE_GARDEN_FOLIAGE_COLOR;
	private static int PALE_GARDEN_DRY_FOLIAGE_COLOR;
	private static float SKY_HUE_BASE;
	private static float SKY_HUE_DELTA;
	private static float SKY_SATURATION_BASE;
	private static float SKY_SATURATION_DELTA;
	public static int getSkyColor(float temperature) { throw new UnsupportedOperationException(); }
	public static Biome.Builder biome(float temperature, float downfall) { throw new UnsupportedOperationException(); }
	public static void addBasicFeatures(GenerationSettings.LookupBackedBuilder generationSettings) { throw new UnsupportedOperationException(); }
	public static Biome createOldGrowthTaiga(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean spruce) { throw new UnsupportedOperationException(); }
	public static Biome createSparseJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createNormalBambooJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome.Builder createJungleFeatures(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, float depth, boolean bamboo, boolean sparse, boolean unmodified) { throw new UnsupportedOperationException(); }
	public static Biome createWindsweptHills(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean forest) { throw new UnsupportedOperationException(); }
	public static Biome createDesert(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createPlains(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean sunflower, boolean snowy, boolean iceSpikes) { throw new UnsupportedOperationException(); }
	public static Biome createMushroomFields(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createSavanna(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean windswept, boolean plateau) { throw new UnsupportedOperationException(); }
	public static Biome createBadlands(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean plateau) { throw new UnsupportedOperationException(); }
	public static Biome.Builder createOcean() { throw new UnsupportedOperationException(); }
	public static GenerationSettings.LookupBackedBuilder createOceanGenerationSettings(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createColdOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) { throw new UnsupportedOperationException(); }
	public static Biome createNormalOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) { throw new UnsupportedOperationException(); }
	public static Biome createLukewarmOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) { throw new UnsupportedOperationException(); }
	public static Biome createWarmOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createFrozenOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) { throw new UnsupportedOperationException(); }
	public static Biome createNormalForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean birch, boolean oldGrowth, boolean flower) { throw new UnsupportedOperationException(); }
	public static Biome createTaiga(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean snowy) { throw new UnsupportedOperationException(); }
	public static Biome createDenseForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean paleGarden) { throw new UnsupportedOperationException(); }
	public static Biome createSwamp(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createMangroveSwamp(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createRiver(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean frozen) { throw new UnsupportedOperationException(); }
	public static Biome createBeach(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean snowy, boolean stony) { throw new UnsupportedOperationException(); }
	public static Biome createTheVoid(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createMeadow(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean cherryGrove) { throw new UnsupportedOperationException(); }
	private static Biome.Builder createPeaksBiomeBuilder(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createFrozenPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createJaggedPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createStonyPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createSnowySlopes(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createGrove(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createLushCaves(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createDripstoneCaves(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createDeepDark(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
}
