package net.minecraft.network.codec;

public interface ValueFirstEncoder<O, T> {
	void encode(T value, O buf);
}
