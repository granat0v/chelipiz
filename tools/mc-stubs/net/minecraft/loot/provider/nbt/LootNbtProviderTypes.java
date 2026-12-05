package net.minecraft.loot.provider.nbt;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LootNbtProviderTypes {
	private static Codec<LootNbtProvider> BASE_CODEC;
	public static Codec<LootNbtProvider> CODEC;
	public static LootNbtProviderType STORAGE;
	public static LootNbtProviderType CONTEXT;
	private static LootNbtProviderType register(String id, MapCodec<? extends LootNbtProvider> codec) { throw new UnsupportedOperationException(); }
}
