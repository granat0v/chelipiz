package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import java.util.Optional;
import java.util.function.Predicate;

public record ItemPredicate(Optional<RegistryEntryList<Item>> items, NumberRange.IntRange count, ComponentsPredicate components) implements Predicate<ItemStack> {
	public static Codec<ItemPredicate> CODEC;
	public boolean test(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<RegistryEntryList<Item>> item;
		private NumberRange.IntRange count;
		private ComponentsPredicate components;
		public static ItemPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public ItemPredicate.Builder items(RegistryEntryLookup<Item> itemRegistry, ItemConvertible... items) { throw new UnsupportedOperationException(); }
		public ItemPredicate.Builder tag(RegistryEntryLookup<Item> itemRegistry, TagKey<Item> tag) { throw new UnsupportedOperationException(); }
		public ItemPredicate.Builder count(NumberRange.IntRange count) { throw new UnsupportedOperationException(); }
		public ItemPredicate.Builder components(ComponentsPredicate components) { throw new UnsupportedOperationException(); }
		public ItemPredicate build() { throw new UnsupportedOperationException(); }
	}
}
