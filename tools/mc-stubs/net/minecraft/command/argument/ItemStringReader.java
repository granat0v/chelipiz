package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
import net.minecraft.command.CommandSource;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.MergedComponentMap;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import org.apache.commons.lang3.mutable.MutableObject;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class ItemStringReader {
	static DynamicCommandExceptionType INVALID_ITEM_ID_EXCEPTION;
	static DynamicCommandExceptionType UNKNOWN_COMPONENT_EXCEPTION;
	static Dynamic2CommandExceptionType MALFORMED_COMPONENT_EXCEPTION;
	static SimpleCommandExceptionType COMPONENT_EXPECTED_EXCEPTION;
	static DynamicCommandExceptionType REPEATED_COMPONENT_EXCEPTION;
	private static DynamicCommandExceptionType MALFORMED_ITEM_EXCEPTION;
	public static char OPEN_SQUARE_BRACKET;
	public static char CLOSED_SQUARE_BRACKET;
	public static char COMMA;
	public static char EQUAL_SIGN;
	public static char EXCLAMATION_MARK;
	static Function<SuggestionsBuilder, CompletableFuture<Suggestions>> SUGGEST_DEFAULT;
	public RegistryWrapper.Impl<Item> itemRegistry;
	public RegistryOps<NbtElement> ops;
	public StringNbtReader<NbtElement> snbtReader;
	public ItemStringReader(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public ItemStringReader.ItemResult consume(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void validate(StringReader reader, RegistryEntry<Item> item, ComponentChanges components) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public void consume(StringReader reader, ItemStringReader.Callbacks callbacks) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> getSuggestions(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public interface Callbacks {
		default void onItem(RegistryEntry<Item> item) { throw new UnsupportedOperationException(); }
		default <T>void onComponentAdded(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
		default <T>void onComponentRemoved(ComponentType<T> type) { throw new UnsupportedOperationException(); }
		default void setSuggestor(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor) { throw new UnsupportedOperationException(); }
	}
	public record ItemResult(RegistryEntry<Item> item, ComponentChanges components) {
	}
	class Reader {
		private StringReader reader;
		private ItemStringReader.Callbacks callbacks;
		public Reader(StringReader reader, ItemStringReader.Callbacks callbacks) { throw new UnsupportedOperationException(); }
		public void read() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private void readItem() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private void readComponents() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public static ComponentType<?> readComponentType(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private <T, O>void readComponentValue(StringNbtReader<O> snbtReader, RegistryOps<O> registryOps, ComponentType<T> type) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestBracket(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestEndOfComponent(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestEqual(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestItems(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestComponentsToRemove(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
		private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder, String suffix) { throw new UnsupportedOperationException(); }
		public Reader() {}
	}
	static class SuggestionCallbacks implements ItemStringReader.Callbacks {
		private Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor;
		public void setSuggestor(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor) { throw new UnsupportedOperationException(); }
		public CompletableFuture<Suggestions> getSuggestions(SuggestionsBuilder builder, StringReader reader) { throw new UnsupportedOperationException(); }
	}
	public ItemStringReader() {}
}
