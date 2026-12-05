package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class HexColorArgumentType implements ArgumentType<Integer> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType INVALID_HEX_COLOR_EXCEPTION;
	public HexColorArgumentType() { throw new UnsupportedOperationException(); }
	public static HexColorArgumentType hexColor() { throw new UnsupportedOperationException(); }
	public static Integer getArgbColor(CommandContext<ServerCommandSource> context, String hex) { throw new UnsupportedOperationException(); }
	public Integer parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int expand(int digit) { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
