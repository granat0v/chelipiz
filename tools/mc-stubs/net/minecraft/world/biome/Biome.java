package net.minecraft.world.biome;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.OctaveSimplexNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.LightType;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributeModifier;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public final class Biome {
	public static Codec<Biome> CODEC;
	public static Codec<Biome> NETWORK_CODEC;
	public static Codec<RegistryEntry<Biome>> REGISTRY_CODEC;
	public static Codec<RegistryEntryList<Biome>> REGISTRY_ENTRY_LIST_CODEC;
	private static OctaveSimplexNoiseSampler TEMPERATURE_NOISE;
	static OctaveSimplexNoiseSampler FROZEN_OCEAN_NOISE;
	public static OctaveSimplexNoiseSampler FOLIAGE_NOISE;
	private static int MAX_TEMPERATURE_CACHE_SIZE;
	private static float SNOW_TEMPERATURE_THRESHOLD;
	private static float FROZEN_OCEAN_SURFACE_THRESHOLD;
	private static int MAX_LIGHT_FOR_ICE;
	private static int SEA_LEVEL_TEMPERATURE_OFFSET;
	private static float TEMPERATURE_HEIGHT_FACTOR;
	private Biome.Weather weather;
	private GenerationSettings generationSettings;
	private SpawnSettings spawnSettings;
	private EnvironmentAttributeMap environmentAttributes;
	private BiomeEffects effects;
	private ThreadLocal<Long2FloatLinkedOpenHashMap> temperatureCache;
	public Biome(Biome.Weather weather, EnvironmentAttributeMap environmentAttributes, BiomeEffects effects, GenerationSettings generationSettings, SpawnSettings spawnSettings) { throw new UnsupportedOperationException(); }
	public SpawnSettings getSpawnSettings() { throw new UnsupportedOperationException(); }
	public boolean hasPrecipitation() { throw new UnsupportedOperationException(); }
	public Biome.Precipitation getPrecipitation(BlockPos pos, int seaLevel) { throw new UnsupportedOperationException(); }
	private float computeTemperature(BlockPos pos, int seaLevel) { throw new UnsupportedOperationException(); }
	private float getTemperature(BlockPos blockPos, int seaLevel) { throw new UnsupportedOperationException(); }
	public boolean canSetIce(WorldView world, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public boolean canSetIce(WorldView world, BlockPos pos, boolean doWaterCheck) { throw new UnsupportedOperationException(); }
	public boolean isCold(BlockPos pos, int seaLevel) { throw new UnsupportedOperationException(); }
	public boolean doesNotSnow(BlockPos pos, int seaLevel) { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateLowerFrozenOceanSurface(BlockPos pos, int seaLevel) { throw new UnsupportedOperationException(); }
	public boolean canSetSnow(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public GenerationSettings getGenerationSettings() { throw new UnsupportedOperationException(); }
	public int getGrassColorAt(double x, double z) { throw new UnsupportedOperationException(); }
	private int getGrassColor() { throw new UnsupportedOperationException(); }
	private int getDefaultGrassColor() { throw new UnsupportedOperationException(); }
	public int getFoliageColor() { throw new UnsupportedOperationException(); }
	private int getDefaultFoliageColor() { throw new UnsupportedOperationException(); }
	public int getDryFoliageColor() { throw new UnsupportedOperationException(); }
	private int getDefaultDryFoliageColor() { throw new UnsupportedOperationException(); }
	public float getTemperature() { throw new UnsupportedOperationException(); }
	public EnvironmentAttributeMap getEnvironmentAttributes() { throw new UnsupportedOperationException(); }
	public BiomeEffects getEffects() { throw new UnsupportedOperationException(); }
	public int getWaterColor() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private boolean precipitation;
		private Float temperature;
		private Biome.TemperatureModifier temperatureModifier;
		private Float downfall;
		private EnvironmentAttributeMap.Builder environmentAttributeBuilder;
		private BiomeEffects specialEffects;
		private SpawnSettings spawnSettings;
		private GenerationSettings generationSettings;
		public Biome.Builder precipitation(boolean precipitation) { throw new UnsupportedOperationException(); }
		public Biome.Builder temperature(float temperature) { throw new UnsupportedOperationException(); }
		public Biome.Builder downfall(float downfall) { throw new UnsupportedOperationException(); }
		public Biome.Builder addEnvironmentAttributes(EnvironmentAttributeMap map) { throw new UnsupportedOperationException(); }
		public Biome.Builder addEnvironmentAttributes(EnvironmentAttributeMap.Builder builder) { throw new UnsupportedOperationException(); }
		public <Value>Biome.Builder setEnvironmentAttribute(EnvironmentAttribute<Value> attribute, Value value) { throw new UnsupportedOperationException(); }
		public <Value, Parameter>Biome.Builder setEnvironmentAttributeModifier(EnvironmentAttribute<Value> attribute, EnvironmentAttributeModifier<Value, Parameter> modifier, Parameter value) { throw new UnsupportedOperationException(); }
		public Biome.Builder effects(BiomeEffects effects) { throw new UnsupportedOperationException(); }
		public Biome.Builder spawnSettings(SpawnSettings spawnSettings) { throw new UnsupportedOperationException(); }
		public Biome.Builder generationSettings(GenerationSettings generationSettings) { throw new UnsupportedOperationException(); }
		public Biome.Builder temperatureModifier(Biome.TemperatureModifier temperatureModifier) { throw new UnsupportedOperationException(); }
		public Biome build() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public enum Precipitation implements StringIdentifiable {
		NONE, RAIN, SNOW;
		Precipitation() {}
		public static Codec<Biome.Precipitation> CODEC;
		private String name;
		Precipitation(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public enum TemperatureModifier implements StringIdentifiable {
		NONE, FROZEN;
		TemperatureModifier() {}
		public static Codec<Biome.TemperatureModifier> CODEC;
		private String name;
		TemperatureModifier(String name) { throw new UnsupportedOperationException(); }
		public float getModifiedTemperature(BlockPos pos, float temperature) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	record Weather(boolean hasPrecipitation, float temperature, Biome.TemperatureModifier temperatureModifier, float downfall) {
		public static MapCodec<Biome.Weather> CODEC;
	}
	public Biome() {}
}
