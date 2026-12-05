package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;

public record RepairableComponent(RegistryEntryList<Item> items) {
	public static Codec<RepairableComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, RepairableComponent> PACKET_CODEC;
	public boolean matches(ItemStack stack) { throw new UnsupportedOperationException(); }
}
