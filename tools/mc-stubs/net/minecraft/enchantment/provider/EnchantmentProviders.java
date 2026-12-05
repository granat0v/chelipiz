package net.minecraft.enchantment.provider;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;

public interface EnchantmentProviders {
	public static final RegistryKey<EnchantmentProvider> MOB_SPAWN_EQUIPMENT = null;
	public static final RegistryKey<EnchantmentProvider> PILLAGER_SPAWN_CROSSBOW = null;
	public static final RegistryKey<EnchantmentProvider> PILLAGER_POST_WAVE_3_RAID = null;
	public static final RegistryKey<EnchantmentProvider> PILLAGER_POST_WAVE_5_RAID = null;
	public static final RegistryKey<EnchantmentProvider> VINDICATOR_RAID = null;
	public static final RegistryKey<EnchantmentProvider> VINDICATOR_POST_WAVE_5_RAID = null;
	public static final RegistryKey<EnchantmentProvider> ENDERMAN_LOOT_DROP = null;
	static void bootstrap(Registerable<EnchantmentProvider> registry) { throw new UnsupportedOperationException(); }
	static RegistryKey<EnchantmentProvider> of(String id) { throw new UnsupportedOperationException(); }
}
