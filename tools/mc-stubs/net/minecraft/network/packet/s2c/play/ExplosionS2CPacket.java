package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public record ExplosionS2CPacket(Vec3d center, float radius, int blockCount, Optional<Vec3d> playerKnockback, ParticleEffect explosionParticle, RegistryEntry<SoundEvent> explosionSound, Pool<BlockParticleEffect> blockParticles) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ExplosionS2CPacket> CODEC;
	public PacketType<ExplosionS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
