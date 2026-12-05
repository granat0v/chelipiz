package net.minecraft.enchantment.provider;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registry;

public interface EnchantmentProviderType {
	static MapCodec<? extends EnchantmentProvider> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentProvider>> registry) { throw new UnsupportedOperationException(); }
}
