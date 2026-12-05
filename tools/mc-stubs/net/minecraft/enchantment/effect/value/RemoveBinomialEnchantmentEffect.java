package net.minecraft.enchantment.effect.value;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

public record RemoveBinomialEnchantmentEffect(EnchantmentLevelBasedValue chance) implements EnchantmentValueEffect {
	public static MapCodec<RemoveBinomialEnchantmentEffect> CODEC;
	public float apply(int level, Random random, float inputValue) { throw new UnsupportedOperationException(); }
	private int computeRemovedCount(float inputValue, float probability, Random random) { throw new UnsupportedOperationException(); }
	public MapCodec<RemoveBinomialEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
}
