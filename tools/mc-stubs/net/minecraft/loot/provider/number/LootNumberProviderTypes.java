package net.minecraft.loot.provider.number;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LootNumberProviderTypes {
	private static Codec<LootNumberProvider> BASE_CODEC;
	public static Codec<LootNumberProvider> CODEC;
	public static LootNumberProviderType CONSTANT;
	public static LootNumberProviderType UNIFORM;
	public static LootNumberProviderType BINOMIAL;
	public static LootNumberProviderType SCORE;
	public static LootNumberProviderType STORAGE;
	public static LootNumberProviderType ENCHANTMENT_LEVEL;
	private static LootNumberProviderType register(String id, MapCodec<? extends LootNumberProvider> codec) { throw new UnsupportedOperationException(); }
}
