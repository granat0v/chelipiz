package net.minecraft.world.gen.feature;

import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.BlockMatchRuleTest;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import java.util.List;

public class OreConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_MAGMA;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_SOUL_SAND;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_NETHER_GOLD;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_QUARTZ;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_GRAVEL_NETHER;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_BLACKSTONE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIRT;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_GRAVEL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_GRANITE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIORITE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_ANDESITE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_TUFF;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_COAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_COAL_BURIED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_IRON;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_IRON_SMALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_GOLD;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_GOLD_BURIED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_REDSTONE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_SMALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_MEDIUM;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_LARGE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_BURIED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_LAPIS;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_LAPIS_BURIED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_INFESTED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_EMERALD;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_ANCIENT_DEBRIS_LARGE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_ANCIENT_DEBRIS_SMALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_COPPER_SMALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_COPPER_LARGE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ORE_CLAY;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
