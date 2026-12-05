package net.minecraft.loot.provider.number;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;

public record ConstantLootNumberProvider(float value) implements LootNumberProvider {
	public static MapCodec<ConstantLootNumberProvider> CODEC;
	public static Codec<ConstantLootNumberProvider> INLINE_CODEC;
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
	public static ConstantLootNumberProvider create(float value) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
}
