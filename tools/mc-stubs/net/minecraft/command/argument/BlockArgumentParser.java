package net.minecraft.command.argument;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.*;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.datafixers.util.Either;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.command.CommandSource;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class BlockArgumentParser {
	public static SimpleCommandExceptionType DISALLOWED_TAG_EXCEPTION;
	public static DynamicCommandExceptionType INVALID_BLOCK_ID_EXCEPTION;
	public static Dynamic2CommandExceptionType UNKNOWN_PROPERTY_EXCEPTION;
	public static Dynamic2CommandExceptionType DUPLICATE_PROPERTY_EXCEPTION;
	public static Dynamic3CommandExceptionType INVALID_PROPERTY_EXCEPTION;
	public static Dynamic2CommandExceptionType EMPTY_PROPERTY_EXCEPTION;
	public static SimpleCommandExceptionType UNCLOSED_PROPERTIES_EXCEPTION;
	public static DynamicCommandExceptionType UNKNOWN_BLOCK_TAG_EXCEPTION;
	private static char PROPERTIES_OPENING;
	private static char NBT_OPENING;
	private static char PROPERTIES_CLOSING;
	private static char PROPERTY_DEFINER;
	private static char PROPERTY_SEPARATOR;
	private static char TAG_PREFIX;
	private static Function<SuggestionsBuilder, CompletableFuture<Suggestions>> SUGGEST_DEFAULT;
	private RegistryWrapper<Block> registryWrapper;
	private StringReader reader;
	private boolean allowTag;
	private boolean allowSnbt;
	private Map<Property<?>, Comparable<?>> blockProperties;
	private Map<String, String> tagProperties;
	private Identifier blockId;
	private StateManager<Block, BlockState> stateFactory;
	private BlockState blockState;
	private NbtCompound data;
	private RegistryEntryList<Block> tagId;
	private Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestions;
	public BlockArgumentParser(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowTag, boolean allowSnbt) { throw new UnsupportedOperationException(); }
	public static BlockArgumentParser.BlockResult block(RegistryWrapper<Block> registryWrapper, String string, boolean allowSnbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static BlockArgumentParser.BlockResult block(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowSnbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Either<BlockArgumentParser.BlockResult, BlockArgumentParser.TagResult> blockOrTag(RegistryWrapper<Block> registryWrapper, String string, boolean allowSnbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Either<BlockArgumentParser.BlockResult, BlockArgumentParser.TagResult> blockOrTag(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowSnbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static CompletableFuture<Suggestions> getSuggestions(RegistryWrapper<Block> registryWrapper, SuggestionsBuilder builder, boolean allowTag, boolean allowSnbt) { throw new UnsupportedOperationException(); }
	private void parse() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestBlockPropertiesOrEnd(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestTagPropertiesOrEnd(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestBlockProperties(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestTagProperties(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestSnbt(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private boolean hasBlockEntity() { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestEqualsCharacter(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestCommaOrEnd(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>SuggestionsBuilder suggestPropertyValues(SuggestionsBuilder builder, Property<T> property) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestTagPropertyValues(SuggestionsBuilder builder, String name) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestSnbtOrTagProperties(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestSnbtOrBlockProperties(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestIdentifiers(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestBlockId(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestBlockOrTagId(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private void parseBlockId() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private void parseTagId() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private void parseBlockProperties() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private void parseTagProperties() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private void parseSnbt() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private <T extends Comparable<T>>void parsePropertyValue(Property<T> property, String value, int cursor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static String stringifyBlockState(BlockState state) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>void stringifyProperty(StringBuilder builder, Property<T> property, Comparable<?> value) { throw new UnsupportedOperationException(); }
	public record BlockResult(BlockState blockState, Map<Property<?>, Comparable<?>> properties, NbtCompound nbt) {
	}
	public record TagResult(RegistryEntryList<Block> tag, Map<String, String> vagueProperties, NbtCompound nbt) {
	}
	public BlockArgumentParser() {}
}
