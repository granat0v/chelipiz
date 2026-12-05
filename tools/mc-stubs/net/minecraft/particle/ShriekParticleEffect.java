package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public class ShriekParticleEffect implements ParticleEffect {
	public static MapCodec<ShriekParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, ShriekParticleEffect> PACKET_CODEC;
	private int delay;
	public ShriekParticleEffect(int delay) { throw new UnsupportedOperationException(); }
	public ParticleType<ShriekParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public int getDelay() { throw new UnsupportedOperationException(); }
	public ShriekParticleEffect() {}
}
