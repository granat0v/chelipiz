package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Hand;

public class PlayerInteractItemC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerInteractItemC2SPacket> CODEC;
	private Hand hand;
	private int sequence;
	private float yaw;
	private float pitch;
	public PlayerInteractItemC2SPacket(Hand hand, int sequence, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public PlayerInteractItemC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerInteractItemC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Hand getHand() { throw new UnsupportedOperationException(); }
	public int getSequence() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public PlayerInteractItemC2SPacket() {}
}
