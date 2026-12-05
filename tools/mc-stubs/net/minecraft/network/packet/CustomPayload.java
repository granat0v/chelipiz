package net.minecraft.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketDecoder;
import net.minecraft.network.codec.ValueFirstEncoder;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public interface CustomPayload {
	CustomPayload.Id<? extends CustomPayload> getId();
	static <B extends ByteBuf, T extends CustomPayload>PacketCodec<B, T> codecOf(ValueFirstEncoder<B, T> encoder, PacketDecoder<B, T> decoder) { throw new UnsupportedOperationException(); }
	static <T extends CustomPayload>CustomPayload.Id<T> id(String id) { throw new UnsupportedOperationException(); }
	static <B extends PacketByteBuf>PacketCodec<B, CustomPayload> createCodec(CustomPayload.CodecFactory<B> unknownCodecFactory, List<CustomPayload.Type<? super B, ?>> types) { throw new UnsupportedOperationException(); }
	interface CodecFactory<B> {
		PacketCodec<B, ? extends CustomPayload> create(Identifier id);
	}
	record Id<T>(Identifier id) {
	}
	record Type<B, T>(CustomPayload.Id<T> id, PacketCodec<B, T> codec) {
	}
}
