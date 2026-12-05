package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public record DamageImmunityEnchantmentEffect() {
	public static DamageImmunityEnchantmentEffect INSTANCE;
	public static Codec<DamageImmunityEnchantmentEffect> CODEC;
}
