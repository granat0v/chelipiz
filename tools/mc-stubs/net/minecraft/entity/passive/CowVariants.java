package net.minecraft.entity.passive;

import net.minecraft.entity.spawn.BiomeSpawnCondition;
import net.minecraft.entity.spawn.SpawnConditionSelectors;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.ModelAndTexture;
import net.minecraft.world.biome.Biome;

public class CowVariants {
	public static RegistryKey<CowVariant> TEMPERATE;
	public static RegistryKey<CowVariant> WARM;
	public static RegistryKey<CowVariant> COLD;
	public static RegistryKey<CowVariant> DEFAULT;
	public static void bootstrap(Registerable<CowVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<CowVariant> registry, RegistryKey<CowVariant> key, CowVariant.Model model, String textureName, TagKey<Biome> biomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<CowVariant> registry, RegistryKey<CowVariant> key, CowVariant.Model model, String textureName, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
	private static RegistryKey<CowVariant> of(Identifier id) { throw new UnsupportedOperationException(); }
}
