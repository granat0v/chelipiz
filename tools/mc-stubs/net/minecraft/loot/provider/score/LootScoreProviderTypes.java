package net.minecraft.loot.provider.score;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LootScoreProviderTypes {
	private static Codec<LootScoreProvider> BASE_CODEC;
	public static Codec<LootScoreProvider> CODEC;
	public static LootScoreProviderType FIXED;
	public static LootScoreProviderType CONTEXT;
	private static LootScoreProviderType register(String id, MapCodec<? extends LootScoreProvider> codec) { throw new UnsupportedOperationException(); }
}
