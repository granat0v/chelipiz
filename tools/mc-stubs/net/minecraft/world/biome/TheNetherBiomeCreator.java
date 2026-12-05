package net.minecraft.world.biome;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.sound.BiomeAdditionsSound;
import net.minecraft.sound.BiomeMoodSound;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.AmbientSounds;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.carver.ConfiguredCarvers;
import net.minecraft.world.gen.feature.*;
import java.util.List;
import java.util.Optional;

public class TheNetherBiomeCreator {
	private static int NETHER_WATER_COLOR;
	private static float NETHER_TEMPERATURE;
	private static float NETHER_DOWNFALL;
	private static int NETHER_WASTES_FOG_COLOR;
	private static int SOUL_SAND_VALLEY_FOG_COLOR;
	private static int BASALT_DELTAS_FOG_COLOR;
	private static int CRIMSON_FOREST_FOG_COLOR;
	private static int WARPED_FOREST_FOG_COLOR;
	private static double SOUL_SAND_VALLEY_SPAWN_ENERGY_BUDGET;
	private static double SOUL_SAND_VALLEY_SPAWN_CHARGE;
	private static double WARPED_FOREST_ENDERMAN_ENERGY_BUDGET;
	private static double WARPED_FOREST_ENDERMAN_CHARGE;
	private static int MOOD_SOUND_DELAY;
	private static int MOOD_SOUND_BLOCK_SEARCH_EXTENT;
	private static double MOOD_SOUND_OFFSET;
	private static double ADDITIONS_SOUND_CHANCE;
	public static Biome.Builder biome() { throw new UnsupportedOperationException(); }
	public static Biome createNetherWastes(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createSoulSandValley(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createBasaltDeltas(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createCrimsonForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
	public static Biome createWarpedForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) { throw new UnsupportedOperationException(); }
}
