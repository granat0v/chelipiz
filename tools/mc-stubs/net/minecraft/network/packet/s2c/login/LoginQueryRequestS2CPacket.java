package net.minecraft.network.packet.s2c.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.Identifier;

public record LoginQueryRequestS2CPacket(int queryId, LoginQueryRequestPayload payload) implements Packet<ClientLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginQueryRequestS2CPacket> CODEC;
	private static int MAX_PAYLOAD_SIZE;
	private static LoginQueryRequestPayload readPayload(Identifier id, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private static UnknownLoginQueryRequestPayload readUnknownPayload(Identifier id, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginQueryRequestS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientLoginPacketListener clientLoginPacketListener) { throw new UnsupportedOperationException(); }
}
