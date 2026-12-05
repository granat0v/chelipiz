package net.minecraft.data.tag.rebalance;

import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.SimpleTagProvider;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.EnchantmentTags;
import java.util.concurrent.CompletableFuture;

public class TradeRebalanceEnchantmentTagProvider extends SimpleTagProvider<Enchantment> {
	public TradeRebalanceEnchantmentTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public TradeRebalanceEnchantmentTagProvider() {}
}
