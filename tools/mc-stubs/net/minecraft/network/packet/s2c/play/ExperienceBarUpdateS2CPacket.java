package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ExperienceBarUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ExperienceBarUpdateS2CPacket> CODEC;
	private float barProgress;
	private int experienceLevel;
	private int experience;
	public ExperienceBarUpdateS2CPacket(float barProgress, int experienceLevel, int experience) { throw new UnsupportedOperationException(); }
	public ExperienceBarUpdateS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ExperienceBarUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public float getBarProgress() { throw new UnsupportedOperationException(); }
	public int getExperienceLevel() { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public ExperienceBarUpdateS2CPacket() {}
}
