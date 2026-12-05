package net.minecraft.enchantment.effect.value;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

public record ExponentialEnchantmentEffect(EnchantmentLevelBasedValue base, EnchantmentLevelBasedValue exponent) implements EnchantmentValueEffect {
	public static MapCodec<ExponentialEnchantmentEffect> CODEC;
	public float apply(int level, Random random, float inputValue) { throw new UnsupportedOperationException(); }
	public MapCodec<ExponentialEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
}
