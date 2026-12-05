package net.minecraft.loot.provider.number;

import com.google.common.collect.Sets;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public record UniformLootNumberProvider(LootNumberProvider min, LootNumberProvider max) implements LootNumberProvider {
	public static MapCodec<UniformLootNumberProvider> CODEC;
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	public static UniformLootNumberProvider create(float min, float max) { throw new UnsupportedOperationException(); }
	public int nextInt(LootContext context) { throw new UnsupportedOperationException(); }
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
}
