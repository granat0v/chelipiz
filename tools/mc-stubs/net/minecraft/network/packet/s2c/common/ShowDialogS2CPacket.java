package net.minecraft.network.packet.s2c.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.entry.RegistryEntry;

public record ShowDialogS2CPacket(RegistryEntry<Dialog> dialog) implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<RegistryByteBuf, ShowDialogS2CPacket> REGISTRY_CODEC;
	public static PacketCodec<ByteBuf, ShowDialogS2CPacket> CODEC;
	public PacketType<ShowDialogS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
