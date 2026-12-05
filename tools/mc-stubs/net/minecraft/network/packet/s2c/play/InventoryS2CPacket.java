package net.minecraft.network.packet.s2c.play;

import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import java.util.List;

public record InventoryS2CPacket(int syncId, int revision, List<ItemStack> contents, ItemStack cursorStack) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, InventoryS2CPacket> CODEC;
	public PacketType<InventoryS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
