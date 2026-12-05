package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public abstract class ParticleType<T> {
	private boolean alwaysShow;
	public ParticleType(boolean alwaysShow) { throw new UnsupportedOperationException(); }
	public boolean shouldAlwaysSpawn() { throw new UnsupportedOperationException(); }
	public abstract MapCodec<T> getCodec();
	public abstract PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
	public ParticleType() {}
}
