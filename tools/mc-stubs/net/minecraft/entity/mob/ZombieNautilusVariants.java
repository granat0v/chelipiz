package net.minecraft.entity.mob;

import net.minecraft.entity.passive.AnimalTemperature;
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

public class ZombieNautilusVariants {
	public static RegistryKey<ZombieNautilusVariant> TEMPERATE;
	public static RegistryKey<ZombieNautilusVariant> WARM;
	public static RegistryKey<ZombieNautilusVariant> DEFAULT;
	private static RegistryKey<ZombieNautilusVariant> of(Identifier id) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<ZombieNautilusVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<ZombieNautilusVariant> registry, RegistryKey<ZombieNautilusVariant> key, ZombieNautilusVariant.Model model, String textureName, TagKey<Biome> biomes) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<ZombieNautilusVariant> registry, RegistryKey<ZombieNautilusVariant> key, ZombieNautilusVariant.Model model, String textureName, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
}
