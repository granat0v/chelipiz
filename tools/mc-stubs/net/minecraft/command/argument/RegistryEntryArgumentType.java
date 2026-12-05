package net.minecraft.command.argument;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionTypes;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtParsing;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.packrat.*;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class RegistryEntryArgumentType<T> implements ArgumentType<RegistryEntry<T>> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType FAILED_TO_PARSE_EXCEPTION;
	public static Dynamic2CommandExceptionType NO_SUCH_ELEMENT_EXCEPTION;
	public static DynamicOps<NbtElement> OPS;
	private RegistryWrapper.WrapperLookup registries;
	private Optional<? extends RegistryWrapper.Impl<T>> registry;
	private Codec<T> entryCodec;
	private PackratParser<RegistryEntryArgumentType.EntryParser<T, NbtElement>> parser;
	private RegistryKey<? extends Registry<T>> registryRef;
	public RegistryEntryArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registry, Codec<T> entryCodec) { throw new UnsupportedOperationException(); }
	public static <T, O>PackratParser<RegistryEntryArgumentType.EntryParser<T, O>> createParser(RegistryKey<? extends Registry<T>> key, DynamicOps<O> ops) { throw new UnsupportedOperationException(); }
	public static RegistryEntryArgumentType.LootTableArgumentType lootTable(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<LootTable> getLootTable(CommandContext<ServerCommandSource> context, String argument) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntryArgumentType.LootFunctionArgumentType lootFunction(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<LootFunction> getLootFunction(CommandContext<ServerCommandSource> context, String argument) { throw new UnsupportedOperationException(); }
	public static RegistryEntryArgumentType.LootConditionArgumentType lootCondition(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<LootCondition> getLootCondition(CommandContext<ServerCommandSource> context, String argument) { throw new UnsupportedOperationException(); }
	public static RegistryEntryArgumentType.DialogArgumentType dialog(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<Dialog> getDialog(CommandContext<ServerCommandSource> context, String argument) { throw new UnsupportedOperationException(); }
	private static <T>RegistryEntry<T> getArgument(CommandContext<ServerCommandSource> context, String argument) { throw new UnsupportedOperationException(); }
	public RegistryEntry<T> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private <O>RegistryEntry<T> parse(StringReader reader, PackratParser<RegistryEntryArgumentType.EntryParser<T, O>> parser, DynamicOps<O> ops) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder suggestionsBuilder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class DialogArgumentType extends RegistryEntryArgumentType<Dialog> {
		public DialogArgumentType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
		public DialogArgumentType() {}
	}
	public record DirectParser<T, O>(O value) implements RegistryEntryArgumentType.EntryParser<T, O> {
		public RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public interface EntryParser<T, O> {
		RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException;
	}
	public static class LootConditionArgumentType extends RegistryEntryArgumentType<LootCondition> {
		public LootConditionArgumentType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
		public LootConditionArgumentType() {}
	}
	public static class LootFunctionArgumentType extends RegistryEntryArgumentType<LootFunction> {
		public LootFunctionArgumentType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
		public LootFunctionArgumentType() {}
	}
	public static class LootTableArgumentType extends RegistryEntryArgumentType<LootTable> {
		public LootTableArgumentType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
		public LootTableArgumentType() {}
	}
	public record ReferenceParser<T, O>(RegistryKey<T> key) implements RegistryEntryArgumentType.EntryParser<T, O> {
		public RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public RegistryEntryArgumentType() {}
}
