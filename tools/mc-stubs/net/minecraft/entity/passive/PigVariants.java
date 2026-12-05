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

public class PigVariants {
	public static RegistryKey<PigVariant> TEMPERATE;
	public static RegistryKey<PigVariant> WARM;
	public static RegistryKey<PigVariant> COLD;
	public static RegistryKey<PigVariant> DEFAULT;
	public static void bootstrap(Registerable<PigVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<PigVariant> registry, RegistryKey<PigVariant> key, PigVariant.Model model, String textureName, TagKey<Biome> biomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<PigVariant> registry, RegistryKey<PigVariant> key, PigVariant.Model model, String textureName, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
	private static RegistryKey<PigVariant> of(Identifier id) { throw new UnsupportedOperationException(); }
}
