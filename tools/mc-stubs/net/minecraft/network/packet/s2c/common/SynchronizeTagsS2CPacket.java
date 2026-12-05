package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagPacketSerializer;
import java.util.Map;

public class SynchronizeTagsS2CPacket implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, SynchronizeTagsS2CPacket> CODEC;
	private Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> groups;
	public SynchronizeTagsS2CPacket(Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> groups) { throw new UnsupportedOperationException(); }
	public SynchronizeTagsS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SynchronizeTagsS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
	public Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> getGroups() { throw new UnsupportedOperationException(); }
	public SynchronizeTagsS2CPacket() {}
}
