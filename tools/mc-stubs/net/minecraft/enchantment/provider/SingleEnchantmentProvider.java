package net.minecraft.enchantment.provider;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;

public record SingleEnchantmentProvider(RegistryEntry<Enchantment> enchantment, IntProvider level) implements EnchantmentProvider {
	public static MapCodec<SingleEnchantmentProvider> CODEC;
	public void provideEnchantments(ItemStack stack, ItemEnchantmentsComponent.Builder componentBuilder, Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	public MapCodec<SingleEnchantmentProvider> getCodec() { throw new UnsupportedOperationException(); }
}
