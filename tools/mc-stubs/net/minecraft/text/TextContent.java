package net.minecraft.text;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.ServerCommandSource;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public interface TextContent {
	default <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
	default <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	default MutableText parse(ServerCommandSource source, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	MapCodec<? extends TextContent> getCodec();
}
