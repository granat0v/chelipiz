package net.minecraft.util.collection;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.SharedConstants;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import org.slf4j.Logger;
import java.util.function.Function;

public record Weighted<T>(T value, int weight) {
	private static Logger LOGGER;
	public static <E>Codec<Weighted<E>> createCodec(Codec<E> dataCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<Weighted<E>> createCodec(MapCodec<E> dataCodec) { throw new UnsupportedOperationException(); }
	public static <B extends ByteBuf, T>PacketCodec<B, Weighted<T>> createPacketCodec(PacketCodec<B, T> dataCodec) { throw new UnsupportedOperationException(); }
	public <U>Weighted<U> transform(Function<T, U> function) { throw new UnsupportedOperationException(); }
}
