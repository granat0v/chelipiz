package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.encoding.VarInts;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class PacketCodecDispatcher<B, V, T> implements PacketCodec<B, V> {
	private static int UNKNOWN_PACKET_INDEX;
	private Function<V, ? extends T> packetIdGetter;
	private List<PacketCodecDispatcher.PacketType<B, V, T>> packetTypes;
	private Object2IntMap<T> typeToIndex;
	public PacketCodecDispatcher(Function<V, ? extends T> packetIdGetter, List<PacketCodecDispatcher.PacketType<B, V, T>> packetTypes, Object2IntMap<T> typeToIndex) { throw new UnsupportedOperationException(); }
	public V decode(B buf) { throw new UnsupportedOperationException(); }
	public void encode(B buf, V value) { throw new UnsupportedOperationException(); }
	public static <B extends ByteBuf, V, T>PacketCodecDispatcher.Builder<B, V, T> builder(Function<V, ? extends T> packetIdGetter) { throw new UnsupportedOperationException(); }
	public static class Builder<B, V, T> {
		private List<PacketCodecDispatcher.PacketType<B, V, T>> packetTypes;
		private Function<V, ? extends T> packetIdGetter;
		public Builder(Function<V, ? extends T> packetIdGetter) { throw new UnsupportedOperationException(); }
		public PacketCodecDispatcher.Builder<B, V, T> add(T id, PacketCodec<? super B, ? extends V> codec) { throw new UnsupportedOperationException(); }
		public PacketCodecDispatcher<B, V, T> build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record PacketType<B, V, T>(PacketCodec<? super B, ? extends V> codec, T id) {
	}
	interface UndecoratedException {
	}
	public PacketCodecDispatcher() {}
}
