package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.value.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.math.random.Random;
import java.util.function.Function;

public interface EnchantmentValueEffect {
	public static final Codec<EnchantmentValueEffect> CODEC = null;
	static MapCodec<? extends EnchantmentValueEffect> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentValueEffect>> registry) { throw new UnsupportedOperationException(); }
	float apply(int level, Random random, float inputValue);
	MapCodec<? extends EnchantmentValueEffect> getCodec();
}
