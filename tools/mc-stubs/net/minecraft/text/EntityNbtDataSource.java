package net.minecraft.text;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.EntitySelectorReader;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.predicate.NbtPredicate;
import net.minecraft.server.command.ServerCommandSource;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Stream;

public record EntityNbtDataSource(String rawSelector, EntitySelector selector) implements NbtDataSource {
	public static MapCodec<EntityNbtDataSource> CODEC;
	private static EntitySelector parseSelector(String rawSelector) { throw new UnsupportedOperationException(); }
	public Stream<NbtCompound> get(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public MapCodec<EntityNbtDataSource> getCodec() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
}
