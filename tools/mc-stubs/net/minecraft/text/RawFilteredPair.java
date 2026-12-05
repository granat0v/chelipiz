package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.filter.FilteredMessage;
import java.util.Optional;
import java.util.function.Function;

public record RawFilteredPair<T>(T raw, Optional<T> filtered) {
	public static <T>Codec<RawFilteredPair<T>> createCodec(Codec<T> baseCodec) { throw new UnsupportedOperationException(); }
	public static <B extends ByteBuf, T>PacketCodec<B, RawFilteredPair<T>> createPacketCodec(PacketCodec<B, T> basePacketCodec) { throw new UnsupportedOperationException(); }
	public static <T>RawFilteredPair<T> of(T raw) { throw new UnsupportedOperationException(); }
	public static RawFilteredPair<String> of(FilteredMessage message) { throw new UnsupportedOperationException(); }
	public T get(boolean shouldFilter) { throw new UnsupportedOperationException(); }
	public <U>RawFilteredPair<U> map(Function<T, U> mapper) { throw new UnsupportedOperationException(); }
	public <U>Optional<RawFilteredPair<U>> resolve(Function<T, Optional<U>> resolver) { throw new UnsupportedOperationException(); }
}
