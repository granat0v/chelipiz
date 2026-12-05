package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;

public class ParticleS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ParticleS2CPacket> CODEC;
	private double x;
	private double y;
	private double z;
	private float offsetX;
	private float offsetY;
	private float offsetZ;
	private float speed;
	private int count;
	private boolean forceSpawn;
	private boolean important;
	private ParticleEffect parameters;
	public <T extends ParticleEffect>ParticleS2CPacket(T parameters, boolean forceSpawn, boolean important, double x, double y, double z, float offsetX, float offsetY, float offsetZ, float speed, int count) { throw new UnsupportedOperationException(); }
	public ParticleS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ParticleS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean shouldForceSpawn() { throw new UnsupportedOperationException(); }
	public boolean isImportant() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public double getZ() { throw new UnsupportedOperationException(); }
	public float getOffsetX() { throw new UnsupportedOperationException(); }
	public float getOffsetY() { throw new UnsupportedOperationException(); }
	public float getOffsetZ() { throw new UnsupportedOperationException(); }
	public float getSpeed() { throw new UnsupportedOperationException(); }
	public int getCount() { throw new UnsupportedOperationException(); }
	public ParticleEffect getParameters() { throw new UnsupportedOperationException(); }
	public ParticleS2CPacket() {}
}
