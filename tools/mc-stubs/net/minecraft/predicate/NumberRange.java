package net.minecraft.predicate;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public interface NumberRange<T> {
	public static final SimpleCommandExceptionType EXCEPTION_EMPTY = null;
	public static final SimpleCommandExceptionType EXCEPTION_SWAPPED = null;
	NumberRange.Bounds<T> bounds();
	default Optional<T> getMin() { throw new UnsupportedOperationException(); }
	default Optional<T> getMax() { throw new UnsupportedOperationException(); }
	default boolean isDummy() { throw new UnsupportedOperationException(); }
	public record AngleRange(NumberRange.Bounds<Float> bounds) implements NumberRange<Float> {
		public static NumberRange.AngleRange ANY;
		public static Codec<NumberRange.AngleRange> CODEC;
		public static PacketCodec<ByteBuf, NumberRange.AngleRange> PACKET_CODEC;
		public static NumberRange.AngleRange parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public record Bounds<T>(Optional<T> min, Optional<T> max) {
		public boolean isAny() { throw new UnsupportedOperationException(); }
		public DataResult<NumberRange.Bounds<T>> validate() { throw new UnsupportedOperationException(); }
		public boolean isSwapped() { throw new UnsupportedOperationException(); }
		public Optional<T> getPoint() { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> any() { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> exactly(T value) { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> between(T min, T max) { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> atLeast(T value) { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> atMost(T value) { throw new UnsupportedOperationException(); }
		public <U extends Number & Comparable<U>>NumberRange.Bounds<U> map(Function<T, U> mappingFunction) { throw new UnsupportedOperationException(); }
		static <T extends Number & Comparable<T>>Codec<NumberRange.Bounds<T>> createCodec(Codec<T> valueCodec) { throw new UnsupportedOperationException(); }
		static <B extends ByteBuf, T extends Number & Comparable<T>>PacketCodec<B, NumberRange.Bounds<T>> createPacketCodec(PacketCodec<B, T> valuePacketCodec) { throw new UnsupportedOperationException(); }
		public static <T extends Number & Comparable<T>>NumberRange.Bounds<T> parse(StringReader reader, Function<String, T> parsingFunction, Supplier<DynamicCommandExceptionType> exceptionSupplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private static <T extends Number>Optional<T> parseNumber(StringReader reader, Function<String, T> parsingFunction, Supplier<DynamicCommandExceptionType> exceptionSupplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private static boolean shouldSkip(StringReader reader) { throw new UnsupportedOperationException(); }
	}
	public record DoubleRange(NumberRange.Bounds<Double> bounds, NumberRange.Bounds<Double> boundsSqr) implements NumberRange<Double> {
		public static NumberRange.DoubleRange ANY;
		public static Codec<NumberRange.DoubleRange> CODEC;
		public static PacketCodec<ByteBuf, NumberRange.DoubleRange> PACKET_CODEC;
		public static NumberRange.DoubleRange exactly(double value) { throw new UnsupportedOperationException(); }
		public static NumberRange.DoubleRange between(double min, double max) { throw new UnsupportedOperationException(); }
		public static NumberRange.DoubleRange atLeast(double value) { throw new UnsupportedOperationException(); }
		public static NumberRange.DoubleRange atMost(double value) { throw new UnsupportedOperationException(); }
		public boolean test(double value) { throw new UnsupportedOperationException(); }
		public boolean testSqrt(double value) { throw new UnsupportedOperationException(); }
		public static NumberRange.DoubleRange parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public record IntRange(NumberRange.Bounds<Integer> bounds, NumberRange.Bounds<Long> boundsSqr) implements NumberRange<Integer> {
		public static NumberRange.IntRange ANY;
		public static Codec<NumberRange.IntRange> CODEC;
		public static PacketCodec<ByteBuf, NumberRange.IntRange> PACKET_CODEC;
		public static NumberRange.IntRange exactly(int value) { throw new UnsupportedOperationException(); }
		public static NumberRange.IntRange between(int min, int max) { throw new UnsupportedOperationException(); }
		public static NumberRange.IntRange atLeast(int value) { throw new UnsupportedOperationException(); }
		public static NumberRange.IntRange atMost(int value) { throw new UnsupportedOperationException(); }
		public boolean test(int value) { throw new UnsupportedOperationException(); }
		public boolean testSqrt(long value) { throw new UnsupportedOperationException(); }
		public static NumberRange.IntRange parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
}
