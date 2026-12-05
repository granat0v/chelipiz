package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public class DragonBreathParticleEffect implements ParticleEffect {
	private ParticleType<DragonBreathParticleEffect> type;
	private float power;
	public DragonBreathParticleEffect(ParticleType<DragonBreathParticleEffect> type, float power) { throw new UnsupportedOperationException(); }
	public static MapCodec<DragonBreathParticleEffect> createCodec(ParticleType<DragonBreathParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static PacketCodec<? super ByteBuf, DragonBreathParticleEffect> createPacketCodec(ParticleType<DragonBreathParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static DragonBreathParticleEffect of(ParticleType<DragonBreathParticleEffect> type, float power) { throw new UnsupportedOperationException(); }
	public ParticleType<DragonBreathParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public float getPower() { throw new UnsupportedOperationException(); }
	public DragonBreathParticleEffect() {}
}
