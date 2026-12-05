package net.minecraft.world.gen.feature.util;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.apache.commons.lang3.mutable.MutableInt;
import org.slf4j.Logger;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class FeatureDebugLogger {
	private static Logger LOGGER;
	private static LoadingCache<ServerWorld, FeatureDebugLogger.Features> FEATURES;
	public static void incrementTotalChunksCount(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static void incrementFeatureCount(ServerWorld world, ConfiguredFeature<?, ?> configuredFeature, Optional<PlacedFeature> placedFeature) { throw new UnsupportedOperationException(); }
	public static void clear() { throw new UnsupportedOperationException(); }
	public static void dump() { throw new UnsupportedOperationException(); }
	record FeatureData(ConfiguredFeature<?, ?> feature, Optional<PlacedFeature> topFeature) {
	}
	record Features(Object2IntMap<FeatureDebugLogger.FeatureData> featureData, MutableInt chunksWithFeatures) {
	}
}
