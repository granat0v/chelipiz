package net.minecraft.text;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import java.util.stream.Stream;

public record StorageNbtDataSource(Identifier id) implements NbtDataSource {
	public static MapCodec<StorageNbtDataSource> CODEC;
	public Stream<NbtCompound> get(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public MapCodec<StorageNbtDataSource> getCodec() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
