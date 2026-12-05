package net.minecraft.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketDecoder;
import net.minecraft.network.codec.ValueFirstEncoder;
import net.minecraft.network.listener.PacketListener;

public interface Packet<T> {
	PacketType<? extends Packet<T>> getPacketType();
	void apply(T listener);
	default boolean isWritingErrorSkippable() { throw new UnsupportedOperationException(); }
	default boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, T extends Packet<?>>PacketCodec<B, T> createCodec(ValueFirstEncoder<B, T> encoder, PacketDecoder<B, T> decoder) { throw new UnsupportedOperationException(); }
}
