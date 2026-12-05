package net.minecraft.network.packet.c2s.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import java.util.UUID;

public record LoginHelloC2SPacket(String name, UUID profileId) implements Packet<ServerLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginHelloC2SPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginHelloC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerLoginPacketListener serverLoginPacketListener) { throw new UnsupportedOperationException(); }
}
