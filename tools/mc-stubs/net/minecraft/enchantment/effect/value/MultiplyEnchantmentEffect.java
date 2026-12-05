package net.minecraft.enchantment.effect.value;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

public record MultiplyEnchantmentEffect(EnchantmentLevelBasedValue factor) implements EnchantmentValueEffect {
	public static MapCodec<MultiplyEnchantmentEffect> CODEC;
	public float apply(int level, Random random, float inputValue) { throw new UnsupportedOperationException(); }
	public MapCodec<MultiplyEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
}
