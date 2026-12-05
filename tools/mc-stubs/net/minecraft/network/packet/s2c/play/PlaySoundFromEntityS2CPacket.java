package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;

public class PlaySoundFromEntityS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, PlaySoundFromEntityS2CPacket> CODEC;
	private RegistryEntry<SoundEvent> sound;
	private SoundCategory category;
	private int entityId;
	private float volume;
	private float pitch;
	private long seed;
	public PlaySoundFromEntityS2CPacket(RegistryEntry<SoundEvent> sound, SoundCategory category, Entity entity, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public PlaySoundFromEntityS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlaySoundFromEntityS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public RegistryEntry<SoundEvent> getSound() { throw new UnsupportedOperationException(); }
	public SoundCategory getCategory() { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public float getVolume() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public PlaySoundFromEntityS2CPacket() {}
}
