package net.minecraft.entity.passive;

import net.minecraft.entity.spawn.BiomeSpawnCondition;
import net.minecraft.entity.spawn.SpawnConditionSelectors;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public interface FrogVariants {
	public static final RegistryKey<FrogVariant> TEMPERATE = null;
	public static final RegistryKey<FrogVariant> WARM = null;
	public static final RegistryKey<FrogVariant> COLD = null;
	private static RegistryKey<FrogVariant> of(Identifier id) { throw new UnsupportedOperationException(); }
	static void bootstrap(Registerable<FrogVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<FrogVariant> registry, RegistryKey<FrogVariant> key, String assetId, TagKey<Biome> requiredBiomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<FrogVariant> registry, RegistryKey<FrogVariant> key, String assetId, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
}
