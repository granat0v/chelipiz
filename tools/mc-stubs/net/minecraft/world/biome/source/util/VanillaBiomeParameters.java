package net.minecraft.world.biome.source.util;

import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.SharedConstants;
import net.minecraft.registry.*;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.function.ToFloatFunction;
import net.minecraft.util.math.Spline;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
import java.util.List;
import java.util.function.Consumer;

public final class VanillaBiomeParameters {
	private static float MAX_VALLEY_WEIRDNESS;
	private static float MAX_LOW_WEIRDNESS;
	public static float MAX_MID_WEIRDNESS;
	private static float MAX_SECOND_HIGH_WEIRDNESS;
	private static float PEAK_WEIRDNESS_THRESHOLD;
	public static float MAX_HIGH_WEIRDNESS;
	private static float MAX_PEAK_WEIRDNESS;
	public static float EROSION_LOW_THRESHOLD;
	public static float EROSION_HIGH_THRESHOLD;
	public static float HUMIDITY_THRESHOLD;
	public static float EROSION_LOWER_BOUND;
	public static float EROSION_UPPER_BOUND;
	private static float EROSION_CAVE_THRESHOLD;
	private static float WEIRDNESS_CAVE_THRESHOLD;
	private MultiNoiseUtil.ParameterRange defaultParameter;
	private MultiNoiseUtil.ParameterRange[] temperatureParameters;
	private MultiNoiseUtil.ParameterRange[] humidityParameters;
	private MultiNoiseUtil.ParameterRange[] erosionParameters;
	private MultiNoiseUtil.ParameterRange frozenTemperature;
	private MultiNoiseUtil.ParameterRange nonFrozenTemperatureParameters;
	private MultiNoiseUtil.ParameterRange mushroomFieldsContinentalness;
	private MultiNoiseUtil.ParameterRange deepOceanContinentalness;
	private MultiNoiseUtil.ParameterRange oceanContinentalness;
	private MultiNoiseUtil.ParameterRange coastContinentalness;
	private MultiNoiseUtil.ParameterRange riverContinentalness;
	private MultiNoiseUtil.ParameterRange nearInlandContinentalness;
	private MultiNoiseUtil.ParameterRange midInlandContinentalness;
	private MultiNoiseUtil.ParameterRange farInlandContinentalness;
	private RegistryKey<Biome>[][] oceanBiomes;
	private RegistryKey<Biome>[][] commonBiomes;
	private RegistryKey<Biome>[][] uncommonBiomes;
	private RegistryKey<Biome>[][] nearMountainBiomes;
	private RegistryKey<Biome>[][] specialNearMountainBiomes;
	private RegistryKey<Biome>[][] windsweptBiomes;
	public List<MultiNoiseUtil.NoiseHypercube> getSpawnSuitabilityNoises() { throw new UnsupportedOperationException(); }
	public void writeOverworldBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) { throw new UnsupportedOperationException(); }
	private void writeDebug(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) { throw new UnsupportedOperationException(); }
	private void writeOceanBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) { throw new UnsupportedOperationException(); }
	private void writeLandBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) { throw new UnsupportedOperationException(); }
	private void writePeakBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeHighBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeMidBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeLowBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeValleyBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeCaveBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getBadlandsOrRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getMountainStartBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getBiomeOrWindsweptSavanna(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness, RegistryKey<Biome> biomeKey) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getErodedShoreBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getShoreBiome(int temperature, int humidity) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getBadlandsBiome(int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getNearMountainBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getPeakBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getMountainSlopeBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private RegistryKey<Biome> getWindsweptOrRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) { throw new UnsupportedOperationException(); }
	private void writeBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) { throw new UnsupportedOperationException(); }
	private void writeCaveBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) { throw new UnsupportedOperationException(); }
	private void writeDeepDarkParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) { throw new UnsupportedOperationException(); }
	public static boolean inDeepDarkParameters(DensityFunction erosion, DensityFunction depth, DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
	public static String getPeaksValleysDescription(double weirdness) { throw new UnsupportedOperationException(); }
	public String getContinentalnessDescription(double continentalness) { throw new UnsupportedOperationException(); }
	public String getErosionDescription(double erosion) { throw new UnsupportedOperationException(); }
	public String getTemperatureDescription(double temperature) { throw new UnsupportedOperationException(); }
	public String getHumidityDescription(double humidity) { throw new UnsupportedOperationException(); }
	private static String getNoiseRangeIndex(double noisePoint, MultiNoiseUtil.ParameterRange[] noiseRanges) { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getTemperatureParameters() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getHumidityParameters() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getErosionParameters() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getContinentalnessParameters() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getPeaksValleysParameters() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.ParameterRange[] getWeirdnessParameters() { throw new UnsupportedOperationException(); }
}
