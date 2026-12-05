package net.minecraft.block.spawner;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.collection.Pool;
import java.util.Optional;

public record TrialSpawnerConfig(int spawnRange, float totalMobs, float simultaneousMobs, float totalMobsAddedPerPlayer, float simultaneousMobsAddedPerPlayer, int ticksBetweenSpawn, Pool<MobSpawnerEntry> spawnPotentials, Pool<RegistryKey<LootTable>> lootTablesToEject, RegistryKey<LootTable> itemsToDropWhenOminous) {
	private static long COOLDOWN_LENGTH;
	public static TrialSpawnerConfig DEFAULT;
	public static Codec<TrialSpawnerConfig> CODEC;
	public static Codec<RegistryEntry<TrialSpawnerConfig>> ENTRY_CODEC;
	public int getTotalMobs(int additionalPlayers) { throw new UnsupportedOperationException(); }
	public int getSimultaneousMobs(int additionalPlayers) { throw new UnsupportedOperationException(); }
	public long getCooldownLength() { throw new UnsupportedOperationException(); }
	public static TrialSpawnerConfig.Builder builder() { throw new UnsupportedOperationException(); }
	public TrialSpawnerConfig withSpawnPotential(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int spawnRange;
		private float totalMobs;
		private float simultaneousMobs;
		private float totalMobsAddedPerPlayer;
		private float simultaneousMobsAddedPerPlayer;
		private int ticksBetweenSpawn;
		private Pool<MobSpawnerEntry> spawnPotentials;
		private Pool<RegistryKey<LootTable>> lootTablesToEject;
		private RegistryKey<LootTable> itemsToDropWhenOminous;
		public TrialSpawnerConfig.Builder spawnRange(int spawnRange) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder totalMobs(float totalMobs) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder simultaneousMobs(float simultaneousMobs) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder totalMobsAddedPerPlayer(float totalMobsAddedPerPlayer) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder simultaneousMobsAddedPerPlayer(float simultaneousMobsAddedPerPlayer) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder ticksBetweenSpawn(int ticksBetweenSpawn) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder spawnPotentials(Pool<MobSpawnerEntry> spawnPotentials) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder lootTablesToEject(Pool<RegistryKey<LootTable>> lootTablesToEject) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig.Builder itemsToDropWhenOminous(RegistryKey<LootTable> itemsToDropWhenOminous) { throw new UnsupportedOperationException(); }
		public TrialSpawnerConfig build() { throw new UnsupportedOperationException(); }
	}
}
