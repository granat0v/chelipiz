package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Vec3d;

public record TrailParticleEffect(Vec3d target, int color, int duration) implements ParticleEffect {
	public static MapCodec<TrailParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, TrailParticleEffect> PACKET_CODEC;
	public ParticleType<TrailParticleEffect> getType() { throw new UnsupportedOperationException(); }
}
