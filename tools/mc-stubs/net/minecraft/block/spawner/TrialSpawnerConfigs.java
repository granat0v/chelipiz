package net.minecraft.block.spawner;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentTable;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Consumer;

public class TrialSpawnerConfigs {
	private static TrialSpawnerConfigs.ConfigKeyPair BREEZE;
	private static TrialSpawnerConfigs.ConfigKeyPair MELEE_HUSK;
	private static TrialSpawnerConfigs.ConfigKeyPair MELEE_SPIDER;
	private static TrialSpawnerConfigs.ConfigKeyPair MELEE_ZOMBIE;
	private static TrialSpawnerConfigs.ConfigKeyPair RANGED_POISON_SKELETON;
	private static TrialSpawnerConfigs.ConfigKeyPair RANGED_SKELETON;
	private static TrialSpawnerConfigs.ConfigKeyPair RANGED_STRAY;
	private static TrialSpawnerConfigs.ConfigKeyPair SLOW_RANGED_POISON_SKELETON;
	private static TrialSpawnerConfigs.ConfigKeyPair SLOW_RANGED_SKELETON;
	private static TrialSpawnerConfigs.ConfigKeyPair SLOW_RANGED_STRAY;
	private static TrialSpawnerConfigs.ConfigKeyPair SMALL_MELEE_BABY_ZOMBIE;
	private static TrialSpawnerConfigs.ConfigKeyPair SMALL_MELEE_CAVE_SPIDER;
	private static TrialSpawnerConfigs.ConfigKeyPair SMALL_MELEE_SILVERFISH;
	private static TrialSpawnerConfigs.ConfigKeyPair SMALL_MELEE_SLIME;
	public static void bootstrap(Registerable<TrialSpawnerConfig> registry) { throw new UnsupportedOperationException(); }
	private static <T extends Entity>MobSpawnerEntry createEntry(EntityType<T> entityType) { throw new UnsupportedOperationException(); }
	private static <T extends Entity>MobSpawnerEntry createEntry(EntityType<T> entityType, Consumer<NbtCompound> nbtConsumer) { throw new UnsupportedOperationException(); }
	private static <T extends Entity>MobSpawnerEntry createEntry(EntityType<T> entityType, RegistryKey<LootTable> equipmentTable) { throw new UnsupportedOperationException(); }
	private static <T extends Entity>MobSpawnerEntry createEntry(EntityType<T> entityType, Consumer<NbtCompound> nbtConsumer, RegistryKey<LootTable> equipmentTable) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<TrialSpawnerConfig> registry, TrialSpawnerConfigs.ConfigKeyPair configPair, TrialSpawnerConfig normalConfig, TrialSpawnerConfig ominousConfig) { throw new UnsupportedOperationException(); }
	static RegistryKey<TrialSpawnerConfig> keyOf(String id) { throw new UnsupportedOperationException(); }
	private static TrialSpawnerConfig.Builder ominousMeleeBuilder() { throw new UnsupportedOperationException(); }
	private static TrialSpawnerConfig.Builder slowRangedBuilder() { throw new UnsupportedOperationException(); }
	private static TrialSpawnerConfig.Builder genericBuilder() { throw new UnsupportedOperationException(); }
	record ConfigKeyPair(RegistryKey<TrialSpawnerConfig> normal, RegistryKey<TrialSpawnerConfig> ominous) {
		public static TrialSpawnerConfigs.ConfigKeyPair of(String id) { throw new UnsupportedOperationException(); }
	}
}
