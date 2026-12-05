package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum EnchantmentEffectTarget implements StringIdentifiable {
	ATTACKER, DAMAGING_ENTITY, VICTIM;
	EnchantmentEffectTarget() {}
	public static Codec<EnchantmentEffectTarget> CODEC;
	private String id;
	EnchantmentEffectTarget(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
