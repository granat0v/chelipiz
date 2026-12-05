package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.recipe.v1.ingredient.FabricIngredient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryEntryListCodec;
import net.minecraft.util.dynamic.Codecs;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class Ingredient implements RecipeMatcher.RawIngredient<RegistryEntry<Item>>, Predicate<ItemStack>, FabricIngredient {
	public static PacketCodec<RegistryByteBuf, Ingredient> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Optional<Ingredient>> OPTIONAL_PACKET_CODEC;
	public static Codec<RegistryEntryList<Item>> ENTRIES_CODEC;
	public static Codec<Ingredient> CODEC;
	private RegistryEntryList<Item> entries;
	public Ingredient(RegistryEntryList<Item> entries) { throw new UnsupportedOperationException(); }
	public static boolean matches(Optional<Ingredient> ingredient, ItemStack stack) { throw new UnsupportedOperationException(); }
	public Stream<RegistryEntry<Item>> getMatchingItems() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean test(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean acceptsItem(RegistryEntry<Item> registryEntry) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public static Ingredient ofItem(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public static Ingredient ofItems(ItemConvertible... items) { throw new UnsupportedOperationException(); }
	public static Ingredient ofItems(Stream<? extends ItemConvertible> items) { throw new UnsupportedOperationException(); }
	public static Ingredient ofTag(RegistryEntryList<Item> tag) { throw new UnsupportedOperationException(); }
	public SlotDisplay toDisplay() { throw new UnsupportedOperationException(); }
	public static SlotDisplay toDisplay(Optional<Ingredient> ingredient) { throw new UnsupportedOperationException(); }
	private static SlotDisplay createDisplayWithRemainder(RegistryEntry<Item> displayedItem) { throw new UnsupportedOperationException(); }
	public Ingredient() {}
}
