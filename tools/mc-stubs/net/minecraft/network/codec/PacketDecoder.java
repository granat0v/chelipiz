package net.minecraft.network.codec;

public interface PacketDecoder<I, T> {
	T decode(I buf);
}
