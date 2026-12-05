package net.minecraft.recipe.display;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.SmithingTrimRecipe;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.stream.Stream;

public interface SlotDisplay {
	public static final Codec<SlotDisplay> CODEC = null;
	public static final PacketCodec<RegistryByteBuf, SlotDisplay> PACKET_CODEC = null;
	<T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory);
	Serializer<? extends SlotDisplay> serializer();
	default boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	default List<ItemStack> getStacks(ContextParameterMap parameters) { throw new UnsupportedOperationException(); }
	default ItemStack getFirst(ContextParameterMap context) { throw new UnsupportedOperationException(); }
	class AnyFuelSlotDisplay implements SlotDisplay {
		public static AnyFuelSlotDisplay INSTANCE;
		public static MapCodec<AnyFuelSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, AnyFuelSlotDisplay> PACKET_CODEC;
		public static Serializer<AnyFuelSlotDisplay> SERIALIZER;
		public AnyFuelSlotDisplay() { throw new UnsupportedOperationException(); }
		public Serializer<AnyFuelSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
	}
	record CompositeSlotDisplay(List<SlotDisplay> contents) implements SlotDisplay {
		public static MapCodec<CompositeSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, CompositeSlotDisplay> PACKET_CODEC;
		public static Serializer<CompositeSlotDisplay> SERIALIZER;
		public Serializer<CompositeSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
		public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	}
	class EmptySlotDisplay implements SlotDisplay {
		public static EmptySlotDisplay INSTANCE;
		public static MapCodec<EmptySlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, EmptySlotDisplay> PACKET_CODEC;
		public static Serializer<EmptySlotDisplay> SERIALIZER;
		public EmptySlotDisplay() { throw new UnsupportedOperationException(); }
		public Serializer<EmptySlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
	}
	record ItemSlotDisplay(RegistryEntry<Item> item) implements SlotDisplay {
		public static MapCodec<ItemSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, ItemSlotDisplay> PACKET_CODEC;
		public static Serializer<ItemSlotDisplay> SERIALIZER;
		public Serializer<ItemSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
		public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	}
	class NoopDisplayedItemFactory implements DisplayedItemFactory.FromStack<ItemStack> {
		public static NoopDisplayedItemFactory INSTANCE;
		public ItemStack toDisplayed(ItemStack stack) { throw new UnsupportedOperationException(); }
	}
	record Serializer<T>(MapCodec<T> codec, PacketCodec<RegistryByteBuf, T> streamCodec) {
	}
	record SmithingTrimSlotDisplay(SlotDisplay base, SlotDisplay material, RegistryEntry<ArmorTrimPattern> pattern) implements SlotDisplay {
		public static MapCodec<SmithingTrimSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, SmithingTrimSlotDisplay> PACKET_CODEC;
		public static Serializer<SmithingTrimSlotDisplay> SERIALIZER;
		private static int MAX_GENERATION_ATTEMPTS;
		private static int MAX_DISPLAY_RESULTS;
		public Serializer<SmithingTrimSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
	}
	record StackSlotDisplay(ItemStack stack) implements SlotDisplay {
		public static MapCodec<StackSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, StackSlotDisplay> PACKET_CODEC;
		public static Serializer<StackSlotDisplay> SERIALIZER;
		public Serializer<StackSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	}
	record TagSlotDisplay(TagKey<Item> tag) implements SlotDisplay {
		public static MapCodec<TagSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, TagSlotDisplay> PACKET_CODEC;
		public static Serializer<TagSlotDisplay> SERIALIZER;
		public Serializer<TagSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
	}
	record WithRemainderSlotDisplay(SlotDisplay input, SlotDisplay remainder) implements SlotDisplay {
		public static MapCodec<WithRemainderSlotDisplay> CODEC;
		public static PacketCodec<RegistryByteBuf, WithRemainderSlotDisplay> PACKET_CODEC;
		public static Serializer<WithRemainderSlotDisplay> SERIALIZER;
		public Serializer<WithRemainderSlotDisplay> serializer() { throw new UnsupportedOperationException(); }
		public <T>Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { throw new UnsupportedOperationException(); }
		public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	}
}
