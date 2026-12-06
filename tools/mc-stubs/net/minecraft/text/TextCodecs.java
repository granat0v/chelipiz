package net.minecraft.text;

import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryOps;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.dynamic.Codecs;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

public class TextCodecs {
	public static Codec<Text> CODEC;
	public static PacketCodec<RegistryByteBuf, Text> REGISTRY_PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Optional<Text>> OPTIONAL_PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Text> UNLIMITED_REGISTRY_PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Optional<Text>> OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC;
	public static PacketCodec<ByteBuf, Text> PACKET_CODEC;
	public static Codec<Text> withJsonLengthLimit(int maxLength) { throw new UnsupportedOperationException(); }
	private static MutableText combine(List<Text> texts) { throw new UnsupportedOperationException(); }
	public static <T>MapCodec<T> dispatchingCodec(Codecs.IdMapper<String, MapCodec<? extends T>> idMapper, Function<T, MapCodec<? extends T>> typeToCodec, String typeKey) { throw new UnsupportedOperationException(); }
	private static Codec<Text> createCodec(Codec<Text> selfCodec) { throw new UnsupportedOperationException(); }
	private static void registerTypes(Codecs.IdMapper<String, MapCodec<? extends TextContent>> idMapper) { throw new UnsupportedOperationException(); }
	static class DispatchingCodec<T> extends MapCodec<T> {
		private String dispatchingKey;
		private MapCodec<T> withKeyCodec;
		private MapCodec<T> withoutKeyCodec;
		public DispatchingCodec(String dispatchingKey, MapCodec<T> withKeyCodec, MapCodec<T> withoutKeyCodec) { throw new UnsupportedOperationException(); }
		public <O>DataResult<T> decode(DynamicOps<O> ops, MapLike<O> input) { throw new UnsupportedOperationException(); }
		public <O>RecordBuilder<O> encode(T input, DynamicOps<O> ops, RecordBuilder<O> prefix) { throw new UnsupportedOperationException(); }
		public <T1>Stream<T1> keys(DynamicOps<T1> ops) { throw new UnsupportedOperationException(); }
		public DispatchingCodec() {}
	}
	static class FuzzyCodec<T> extends MapCodec<T> {
		private Collection<MapCodec<? extends T>> codecs;
		private Function<T, ? extends MapEncoder<? extends T>> codecGetter;
		public FuzzyCodec(Collection<MapCodec<? extends T>> codecs, Function<T, ? extends MapEncoder<? extends T>> codecGetter) { throw new UnsupportedOperationException(); }
		public <S>DataResult<T> decode(DynamicOps<S> ops, MapLike<S> input) { throw new UnsupportedOperationException(); }
		public <S>RecordBuilder<S> encode(T input, DynamicOps<S> ops, RecordBuilder<S> prefix) { throw new UnsupportedOperationException(); }
		public <S>Stream<S> keys(DynamicOps<S> ops) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public FuzzyCodec() {}
	}
}
