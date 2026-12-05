package net.minecraft.screen.sync;

import com.mojang.datafixers.DataFixUtils;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.Optional;

public interface ItemStackHash {
	public static final ItemStackHash EMPTY = null;
	public static final PacketCodec<RegistryByteBuf, ItemStackHash> PACKET_CODEC = null;
	boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher);
	static ItemStackHash fromItemStack(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) { throw new UnsupportedOperationException(); }
	record Impl(RegistryEntry<Item> item, int count, ComponentChangesHash components) implements ItemStackHash {
		public static PacketCodec<RegistryByteBuf, Impl> PACKET_CODEC;
		public boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) { throw new UnsupportedOperationException(); }
	}
}
