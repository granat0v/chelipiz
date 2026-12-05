package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.state.property.Property;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class BlockPredicateArgumentType implements ArgumentType<BlockPredicateArgumentType.BlockPredicate> {
	private static Collection<String> EXAMPLES;
	private RegistryWrapper<Block> registryWrapper;
	public BlockPredicateArgumentType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static BlockPredicateArgumentType blockPredicate(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public BlockPredicateArgumentType.BlockPredicate parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static BlockPredicateArgumentType.BlockPredicate parse(RegistryWrapper<Block> registryWrapper, StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Predicate<CachedBlockPosition> getBlockPredicate(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public interface BlockPredicate extends Predicate<CachedBlockPosition> {
		boolean hasNbt();
	}
	static class StatePredicate implements BlockPredicateArgumentType.BlockPredicate {
		private BlockState state;
		private Set<Property<?>> properties;
		private NbtCompound nbt;
		public StatePredicate(BlockState state, Set<Property<?>> properties, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public boolean test(CachedBlockPosition cachedBlockPosition) { throw new UnsupportedOperationException(); }
		public boolean hasNbt() { throw new UnsupportedOperationException(); }
		public StatePredicate() {}
	}
	static class TagPredicate implements BlockPredicateArgumentType.BlockPredicate {
		private RegistryEntryList<Block> tag;
		private NbtCompound nbt;
		private Map<String, String> properties;
		public TagPredicate(RegistryEntryList<Block> tag, Map<String, String> properties, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public boolean test(CachedBlockPosition cachedBlockPosition) { throw new UnsupportedOperationException(); }
		public boolean hasNbt() { throw new UnsupportedOperationException(); }
		public TagPredicate() {}
	}
	public BlockPredicateArgumentType() {}
}
