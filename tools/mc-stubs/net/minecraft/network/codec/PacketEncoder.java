package net.minecraft.network.codec;

public interface PacketEncoder<O, T> {
	void encode(O buf, T value);
}
