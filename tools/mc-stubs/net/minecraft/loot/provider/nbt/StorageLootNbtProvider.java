package net.minecraft.loot.provider.nbt;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.nbt.NbtElement;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public record StorageLootNbtProvider(Identifier source) implements LootNbtProvider {
	public static MapCodec<StorageLootNbtProvider> CODEC;
	public LootNbtProviderType getType() { throw new UnsupportedOperationException(); }
	public NbtElement getNbt(LootContext context) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getRequiredParameters() { throw new UnsupportedOperationException(); }
}
