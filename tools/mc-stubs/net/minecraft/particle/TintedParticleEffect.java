package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;

public class TintedParticleEffect implements ParticleEffect {
	private static float COLOR_CHANNEL_MAX;
	private ParticleType<TintedParticleEffect> type;
	private int color;
	public static MapCodec<TintedParticleEffect> createCodec(ParticleType<TintedParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static PacketCodec<? super ByteBuf, TintedParticleEffect> createPacketCodec(ParticleType<TintedParticleEffect> type) { throw new UnsupportedOperationException(); }
	public TintedParticleEffect(ParticleType<TintedParticleEffect> type, int color) { throw new UnsupportedOperationException(); }
	public ParticleType<TintedParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public float getRed() { throw new UnsupportedOperationException(); }
	public float getGreen() { throw new UnsupportedOperationException(); }
	public float getBlue() { throw new UnsupportedOperationException(); }
	public float getAlpha() { throw new UnsupportedOperationException(); }
	public static TintedParticleEffect create(ParticleType<TintedParticleEffect> type, int color) { throw new UnsupportedOperationException(); }
	public static TintedParticleEffect create(ParticleType<TintedParticleEffect> type, float r, float g, float b) { throw new UnsupportedOperationException(); }
	public TintedParticleEffect() {}
}
