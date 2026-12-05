package net.minecraft.loot.provider.number;

import com.google.common.collect.Sets;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.random.Random;
import java.util.Set;

public record BinomialLootNumberProvider(LootNumberProvider n, LootNumberProvider p) implements LootNumberProvider {
	public static MapCodec<BinomialLootNumberProvider> CODEC;
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	public int nextInt(LootContext context) { throw new UnsupportedOperationException(); }
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
	public static BinomialLootNumberProvider create(int n, float p) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
}
