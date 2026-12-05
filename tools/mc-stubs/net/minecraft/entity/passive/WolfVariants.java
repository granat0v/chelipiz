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
import net.minecraft.world.biome.BiomeKeys;

public class WolfVariants {
	public static RegistryKey<WolfVariant> PALE;
	public static RegistryKey<WolfVariant> SPOTTED;
	public static RegistryKey<WolfVariant> SNOWY;
	public static RegistryKey<WolfVariant> BLACK;
	public static RegistryKey<WolfVariant> ASHEN;
	public static RegistryKey<WolfVariant> RUSTY;
	public static RegistryKey<WolfVariant> WOODS;
	public static RegistryKey<WolfVariant> CHESTNUT;
	public static RegistryKey<WolfVariant> STRIPED;
	public static RegistryKey<WolfVariant> DEFAULT;
	private static RegistryKey<WolfVariant> of(String id) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, RegistryKey<Biome> biome) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, TagKey<Biome> biomeTag) { throw new UnsupportedOperationException(); }
	private static SpawnConditionSelectors createSpawnConditions(RegistryEntryList<Biome> requiredBiomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<WolfVariant> registry) { throw new UnsupportedOperationException(); }
}
