package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record BlockParticleEffect(ParticleEffect particle, float scaling, float speed) {
	public static MapCodec<BlockParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, BlockParticleEffect> PACKET_CODEC;
}
