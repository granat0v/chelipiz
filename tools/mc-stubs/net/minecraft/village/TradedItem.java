package net.minecraft.village;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.predicate.component.ComponentMapPredicate;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;
import java.util.function.UnaryOperator;

public record TradedItem(RegistryEntry<Item> item, int count, ComponentMapPredicate components, ItemStack itemStack) {
	public static Codec<TradedItem> CODEC;
	public static PacketCodec<RegistryByteBuf, TradedItem> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Optional<TradedItem>> OPTIONAL_PACKET_CODEC;
	public TradedItem withComponents(UnaryOperator<ComponentMapPredicate.Builder> builderCallback) { throw new UnsupportedOperationException(); }
	public boolean matches(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ItemStack createDisplayStack(RegistryEntry<Item> item, int count, ComponentMapPredicate components) { throw new UnsupportedOperationException(); }
}
