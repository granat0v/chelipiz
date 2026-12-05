package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class BoatPaddleStateC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, BoatPaddleStateC2SPacket> CODEC;
	private boolean leftPaddling;
	private boolean rightPaddling;
	public BoatPaddleStateC2SPacket(boolean leftPaddling, boolean rightPaddling) { throw new UnsupportedOperationException(); }
	public BoatPaddleStateC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public PacketType<BoatPaddleStateC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public boolean isLeftPaddling() { throw new UnsupportedOperationException(); }
	public boolean isRightPaddling() { throw new UnsupportedOperationException(); }
	public BoatPaddleStateC2SPacket() {}
}
