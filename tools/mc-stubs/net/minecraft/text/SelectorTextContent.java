package net.minecraft.text;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.ServerCommandSource;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record SelectorTextContent(ParsedSelector selector, Optional<Text> separator) implements TextContent {
	public static MapCodec<SelectorTextContent> CODEC;
	public MapCodec<SelectorTextContent> getCodec() { throw new UnsupportedOperationException(); }
	public MutableText parse(ServerCommandSource source, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
