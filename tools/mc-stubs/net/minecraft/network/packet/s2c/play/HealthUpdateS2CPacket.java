package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class HealthUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, HealthUpdateS2CPacket> CODEC;
	private float health;
	private int food;
	private float saturation;
	public HealthUpdateS2CPacket(float health, int food, float saturation) { throw new UnsupportedOperationException(); }
	public HealthUpdateS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<HealthUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public float getHealth() { throw new UnsupportedOperationException(); }
	public int getFood() { throw new UnsupportedOperationException(); }
	public float getSaturation() { throw new UnsupportedOperationException(); }
	public HealthUpdateS2CPacket() {}
}
