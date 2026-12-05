package net.minecraft.world.biome;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;
import java.util.Map.Entry;

public class SpawnSettings {
	private static Logger LOGGER;
	private static float DEFAULT_CREATURE_SPAWN_PROBABILITY;
	public static Pool<SpawnSettings.SpawnEntry> EMPTY_ENTRY_POOL;
	public static SpawnSettings INSTANCE;
	public static MapCodec<SpawnSettings> CODEC;
	private float creatureSpawnProbability;
	private Map<SpawnGroup, Pool<SpawnSettings.SpawnEntry>> spawners;
	private Map<EntityType<?>, SpawnSettings.SpawnDensity> spawnCosts;
	public SpawnSettings(float creatureSpawnProbability, Map<SpawnGroup, Pool<SpawnSettings.SpawnEntry>> spawners, Map<EntityType<?>, SpawnSettings.SpawnDensity> spawnCosts) { throw new UnsupportedOperationException(); }
	public Pool<SpawnSettings.SpawnEntry> getSpawnEntries(SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
	public SpawnSettings.SpawnDensity getSpawnDensity(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public float getCreatureSpawnProbability() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<SpawnGroup, Pool.Builder<SpawnSettings.SpawnEntry>> spawners;
		private Map<EntityType<?>, SpawnSettings.SpawnDensity> spawnCosts;
		private float creatureSpawnProbability;
		public SpawnSettings.Builder spawn(SpawnGroup spawnGroup, int weight, SpawnSettings.SpawnEntry entry) { throw new UnsupportedOperationException(); }
		public SpawnSettings.Builder spawnCost(EntityType<?> entityType, double mass, double gravityLimit) { throw new UnsupportedOperationException(); }
		public SpawnSettings.Builder creatureSpawnProbability(float probability) { throw new UnsupportedOperationException(); }
		public SpawnSettings build() { throw new UnsupportedOperationException(); }
	}
	public record SpawnDensity(double gravityLimit, double mass) {
		public static Codec<SpawnSettings.SpawnDensity> CODEC;
	}
	public record SpawnEntry(EntityType<?> type, int minGroupSize, int maxGroupSize) {
		public static MapCodec<SpawnSettings.SpawnEntry> CODEC;
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public SpawnSettings() {}
}
