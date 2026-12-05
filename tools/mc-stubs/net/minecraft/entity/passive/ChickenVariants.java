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

public class ChickenVariants {
	public static RegistryKey<ChickenVariant> TEMPERATE;
	public static RegistryKey<ChickenVariant> WARM;
	public static RegistryKey<ChickenVariant> COLD;
	public static RegistryKey<ChickenVariant> DEFAULT;
	public static void bootstrap(Registerable<ChickenVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<ChickenVariant> registry, RegistryKey<ChickenVariant> key, ChickenVariant.Model model, String textureName, TagKey<Biome> biomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<ChickenVariant> registry, RegistryKey<ChickenVariant> key, ChickenVariant.Model model, String textureName, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
	private static RegistryKey<ChickenVariant> of(Identifier id) { throw new UnsupportedOperationException(); }
}
