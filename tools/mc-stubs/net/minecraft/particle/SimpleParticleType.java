package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public class SimpleParticleType extends ParticleType<SimpleParticleType> implements ParticleEffect {
	private MapCodec<SimpleParticleType> codec;
	private PacketCodec<RegistryByteBuf, SimpleParticleType> packetCodec;
	public SimpleParticleType(boolean alwaysShow) { throw new UnsupportedOperationException(); }
	public SimpleParticleType getType() { throw new UnsupportedOperationException(); }
	public MapCodec<SimpleParticleType> getCodec() { throw new UnsupportedOperationException(); }
	public PacketCodec<RegistryByteBuf, SimpleParticleType> getPacketCodec() { throw new UnsupportedOperationException(); }
	public SimpleParticleType() {}
}
