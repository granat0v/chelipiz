package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record SculkChargeParticleEffect(float roll) implements ParticleEffect {
	public static MapCodec<SculkChargeParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, SculkChargeParticleEffect> PACKET_CODEC;
	public ParticleType<SculkChargeParticleEffect> getType() { throw new UnsupportedOperationException(); }
}
