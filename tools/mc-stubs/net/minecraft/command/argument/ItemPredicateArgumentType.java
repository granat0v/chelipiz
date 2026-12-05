package net.minecraft.command.argument;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Dynamic;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.component.ComponentType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.component.ComponentPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemPredicateArgumentType extends ParserBackedArgumentType<ItemPredicateArgumentType.ItemStackPredicateArgument> {
	private static Collection<String> EXAMPLES;
	static DynamicCommandExceptionType INVALID_ITEM_ID_EXCEPTION;
	static DynamicCommandExceptionType UNKNOWN_ITEM_TAG_EXCEPTION;
	static DynamicCommandExceptionType UNKNOWN_ITEM_COMPONENT_EXCEPTION;
	static Dynamic2CommandExceptionType MALFORMED_ITEM_COMPONENT_EXCEPTION;
	static DynamicCommandExceptionType UNKNOWN_ITEM_PREDICATE_EXCEPTION;
	static Dynamic2CommandExceptionType MALFORMED_ITEM_PREDICATE_EXCEPTION;
	private static Identifier COUNT_ID;
	static Map<Identifier, ItemPredicateArgumentType.ComponentCheck> SPECIAL_COMPONENT_CHECKS;
	static Map<Identifier, ItemPredicateArgumentType.SubPredicateCheck> SPECIAL_SUB_PREDICATE_CHECKS;
	private static ItemPredicateArgumentType.SubPredicateCheck hasComponentCheck(RegistryEntry.Reference<ComponentType<?>> type) { throw new UnsupportedOperationException(); }
	public ItemPredicateArgumentType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static ItemPredicateArgumentType itemPredicate(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static ItemPredicateArgumentType.ItemStackPredicateArgument getItemStackPredicate(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	record ComponentCheck(Identifier id, Predicate<ItemStack> presenceChecker, Decoder<? extends Predicate<ItemStack>> valueChecker) {
		public static <T>ItemPredicateArgumentType.ComponentCheck read(ImmutableStringReader reader, Identifier id, ComponentType<T> type) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> createPredicate(ImmutableStringReader reader, Dynamic<?> value) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	static class Context implements ItemPredicateParsing.Callbacks<Predicate<ItemStack>, ItemPredicateArgumentType.ComponentCheck, ItemPredicateArgumentType.SubPredicateCheck> {
		private RegistryWrapper.WrapperLookup registries;
		private RegistryWrapper.Impl<Item> itemRegistryWrapper;
		private RegistryWrapper.Impl<ComponentType<?>> dataComponentTypeRegistryWrapper;
		private RegistryWrapper.Impl<ComponentPredicate.Type<?>> itemSubPredicateTypeRegistryWrapper;
		public Context(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> itemMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> tagMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public ItemPredicateArgumentType.ComponentCheck componentCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> componentMatchPredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck, Dynamic<?> dynamic) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> componentPresencePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck) { throw new UnsupportedOperationException(); }
		public ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> subPredicatePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck, Dynamic<?> dynamic) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Stream<Identifier> streamItemIds() { throw new UnsupportedOperationException(); }
		public Stream<Identifier> streamTags() { throw new UnsupportedOperationException(); }
		public Stream<Identifier> streamComponentIds() { throw new UnsupportedOperationException(); }
		public Stream<Identifier> streamSubPredicateIds() { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> negate(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
		public Predicate<ItemStack> anyOf(List<Predicate<ItemStack>> list) { throw new UnsupportedOperationException(); }
		public Context() {}
	}
	public interface ItemStackPredicateArgument extends Predicate<ItemStack> {
	}
	record SubPredicateCheck(Identifier id, Decoder<? extends Predicate<ItemStack>> type) {
		public Predicate<ItemStack> createPredicate(ImmutableStringReader reader, Dynamic<?> value) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public ItemPredicateArgumentType() {}
}
