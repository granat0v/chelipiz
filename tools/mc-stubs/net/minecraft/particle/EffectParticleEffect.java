package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;

public class EffectParticleEffect implements ParticleEffect {
	private static float COLOR_CHANNEL_MAX;
	private static int NO_COLOR;
	private static float DEFAULT_POWER;
	private ParticleType<EffectParticleEffect> type;
	private int color;
	private float power;
	public static MapCodec<EffectParticleEffect> createCodec(ParticleType<EffectParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static PacketCodec<? super ByteBuf, EffectParticleEffect> createPacketCodec(ParticleType<EffectParticleEffect> type) { throw new UnsupportedOperationException(); }
	public EffectParticleEffect(ParticleType<EffectParticleEffect> type, int color, float power) { throw new UnsupportedOperationException(); }
	public ParticleType<EffectParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public float getRed() { throw new UnsupportedOperationException(); }
	public float getGreen() { throw new UnsupportedOperationException(); }
	public float getBlue() { throw new UnsupportedOperationException(); }
	public float getPower() { throw new UnsupportedOperationException(); }
	public static EffectParticleEffect of(ParticleType<EffectParticleEffect> type, int color, float power) { throw new UnsupportedOperationException(); }
	public static EffectParticleEffect of(ParticleType<EffectParticleEffect> type, float r, float g, float b, float power) { throw new UnsupportedOperationException(); }
	public EffectParticleEffect() {}
}
