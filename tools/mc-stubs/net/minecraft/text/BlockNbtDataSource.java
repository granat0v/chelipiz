package net.minecraft.text;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.command.argument.PosArgument;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public record BlockNbtDataSource(String rawPos, PosArgument pos) implements NbtDataSource {
	public static MapCodec<BlockNbtDataSource> CODEC;
	private static PosArgument parsePos(String rawPos) { throw new UnsupportedOperationException(); }
	public Stream<NbtCompound> get(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public MapCodec<BlockNbtDataSource> getCodec() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
}
