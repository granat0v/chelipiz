package net.minecraft.network.packet.c2s.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import org.jspecify.annotations.Nullable;

public record LoginQueryResponseC2SPacket(int queryId, LoginQueryResponsePayload response) implements Packet<ServerLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginQueryResponseC2SPacket> CODEC;
	private static int MAX_PAYLOAD_SIZE;
	private static LoginQueryResponseC2SPacket read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private static LoginQueryResponsePayload readPayload(int queryId, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private static LoginQueryResponsePayload getVanillaPayload(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginQueryResponseC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerLoginPacketListener serverLoginPacketListener) { throw new UnsupportedOperationException(); }
}
