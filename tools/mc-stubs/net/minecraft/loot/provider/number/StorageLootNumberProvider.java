package net.minecraft.loot.provider.number;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.loot.context.LootContext;
import net.minecraft.nbt.AbstractNbtNumber;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.List;

public record StorageLootNumberProvider(Identifier storage, NbtPathArgumentType.NbtPath path) implements LootNumberProvider {
	private static Logger LOGGER;
	public static MapCodec<StorageLootNumberProvider> CODEC;
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	private Number readNumber(LootContext context, Number fallback) { throw new UnsupportedOperationException(); }
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
	public int nextInt(LootContext context) { throw new UnsupportedOperationException(); }
}
