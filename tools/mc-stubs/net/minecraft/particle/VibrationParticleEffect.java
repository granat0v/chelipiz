package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.world.event.EntityPositionSource;
import net.minecraft.world.event.PositionSource;

public class VibrationParticleEffect implements ParticleEffect {
	private static Codec<PositionSource> POSITION_SOURCE_CODEC;
	public static MapCodec<VibrationParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, VibrationParticleEffect> PACKET_CODEC;
	private PositionSource destination;
	private int arrivalInTicks;
	public VibrationParticleEffect(PositionSource destination, int arrivalInTicks) { throw new UnsupportedOperationException(); }
	public ParticleType<VibrationParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public PositionSource getVibration() { throw new UnsupportedOperationException(); }
	public int getArrivalInTicks() { throw new UnsupportedOperationException(); }
	public VibrationParticleEffect() {}
}
