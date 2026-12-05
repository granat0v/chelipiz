package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandRegistryAccess;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class ItemStackArgumentType implements ArgumentType<ItemStackArgument> {
	private static Collection<String> EXAMPLES;
	private ItemStringReader reader;
	public ItemStackArgumentType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static ItemStackArgumentType itemStack(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public ItemStackArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static <S>ItemStackArgument getItemStackArgument(CommandContext<S> context, String name) { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public ItemStackArgumentType() {}
}
