package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public record PlayerRespawnS2CPacket(CommonPlayerSpawnInfo commonPlayerSpawnInfo, byte flag) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, PlayerRespawnS2CPacket> CODEC;
	public static byte KEEP_ATTRIBUTES;
	public static byte KEEP_TRACKED_DATA;
	public static byte KEEP_ALL;
	private void write(RegistryByteBuf registryByteBuf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerRespawnS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean hasFlag(byte flag) { throw new UnsupportedOperationException(); }
}
