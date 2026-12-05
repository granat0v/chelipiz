package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.block.Block;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.ServerCommandSource;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class BlockStateArgumentType implements ArgumentType<BlockStateArgument> {
	private static Collection<String> EXAMPLES;
	private RegistryWrapper<Block> registryWrapper;
	public BlockStateArgumentType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static BlockStateArgumentType blockState(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public BlockStateArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static BlockStateArgument getBlockState(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public BlockStateArgumentType() {}
}
