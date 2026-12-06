package net.minecraft.util.dynamic;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.codecs.BaseMapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import org.joml.AxisAngle4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector2fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import java.time.Instant;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.net.URI;
import java.util.Arrays;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Codecs {
	private static int MAX_PROFILE_PROPERTIES_LENGTH;
	public static Codec<Vector2fc> VECTOR_2F;
	public static Codec<Vector3fc> VECTOR_3F;
	public static Codec<Vector3ic> VECTOR_3I;
	public static Codec<Vector4fc> VECTOR_4F;
	public static Codec<Quaternionfc> QUATERNION_F;
	public static Codec<AxisAngle4f> AXIS_ANGLE_4F;
	public static Codec<Matrix4fc> MATRIX_4F;
	public static Codec<Integer> ARGB;
	public static Codec<Integer> RGB;
	public static Codec<Integer> HEX_RGB;
	public static Codec<Integer> HEX_ARGB;
	public static Codec<Float> NON_NEGATIVE_FLOAT;
	public static Codec<Float> POSITIVE_FLOAT;
	public static Codec<Quaternionfc> ROTATION;
	public static Codec<BitSet> BIT_SET;
	public static Codec<Instant> INSTANT;
	public static Codec<String> NON_EMPTY_STRING;
	public static Codec<Integer> UNSIGNED_BYTE;
	public static Codec<Integer> NON_NEGATIVE_INT;
	public static Codec<Integer> POSITIVE_INT;
	public static Codec<Long> POSITIVE_LONG;
	public static Codec<Float> UNIT_FLOAT;
	public static Codec<Pattern> REGULAR_EXPRESSION;
	public static Codec<byte[]> BASE_64;
	public static Codec<String> ESCAPED_STRING;
	public static Codec<TagEntryId> TAG_ENTRY_ID;
	public static Function<Optional<Long>, OptionalLong> OPTIONAL_OF_LONG_TO_OPTIONAL_LONG;
	public static Function<OptionalLong, Optional<Long>> OPTIONAL_LONG_TO_OPTIONAL_OF_LONG;
	private static Codec<Property> GAME_PROFILE_PROPERTY;
	public static Codec<PropertyMap> GAME_PROFILE_PROPERTY_MAP;
	public static Codec<String> PLAYER_NAME;
	private static MapCodec<GameProfile> createGameProfileCodec(Codec<UUID> uuidCodec) { throw new UnsupportedOperationException(); }
	public static Codec<GameProfile> GAME_PROFILE;
	public static MapCodec<GameProfile> INT_STREAM_UUID_GAME_PROFILE_CODEC;
	public static Codec<Integer> CODEPOINT;
	public static Codec<String> IDENTIFIER_PATH;
	public static Codec<URI> URI;
	public static Codec<String> CHAT_TEXT;
	private static Codec<Integer> hexColor(int hexDigits) { throw new UnsupportedOperationException(); }
	public static <P, I>Codec<I> createCodecForPairObject(Codec<P> codec, String leftFieldName, String rightFieldName, BiFunction<P, P, DataResult<I>> combineFunction, Function<I, P> leftFunction, Function<I, P> rightFunction) { throw new UnsupportedOperationException(); }
	public static <A>Codec.ResultFunction<A> orElsePartial(A object) { throw new UnsupportedOperationException(); }
	public static <E>Codec<E> rawIdChecked(ToIntFunction<E> elementToId, java.util.function.IntFunction<E> idToElement, int errorId) { throw new UnsupportedOperationException(); }
	public static <E>Codec<E> rawIdChecked(Function<Integer, Optional<E>> idToElement, Function<E, Integer> elementToId, int errorId) { throw new UnsupportedOperationException(); }
	public static <I, E>Codec<E> idChecked(Codec<I> idCodec, Function<I, E> idToElement, Function<E, I> elementToId) { throw new UnsupportedOperationException(); }
	public static <E>Codec<E> orCompressed(Codec<E> uncompressedCodec, Codec<E> compressedCodec) { throw new UnsupportedOperationException(); }
	public static <E>MapCodec<E> orCompressed(MapCodec<E> uncompressedCodec, MapCodec<E> compressedCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<E> withLifecycle(Codec<E> originalCodec, Function<E, Lifecycle> decodeLifecycle, Function<E, Lifecycle> encodeLifecycle) { throw new UnsupportedOperationException(); }
	public static <K, V>StrictUnboundedMapCodec<K, V> strictUnboundedMap(Codec<K> keyCodec, Codec<V> elementCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<List<E>> listOrSingle(Codec<E> entryCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<List<E>> listOrSingle(Codec<E> entryCodec, Codec<List<E>> listCodec) { throw new UnsupportedOperationException(); }
	private static Codec<Integer> rangedInt(int min, int max, Function<Integer, String> messageFactory) { throw new UnsupportedOperationException(); }
	private static Codec<Long> rangedLong(long min, long max, Function<Long, String> messageFactory) { throw new UnsupportedOperationException(); }
	private static Codec<Float> rangedInclusiveFloatInternal(float min, float max) { throw new UnsupportedOperationException(); }
	private static Codec<Float> rangedFloat(float min, float max) { throw new UnsupportedOperationException(); }
	public static Codec<Integer> rangedInt(int minInclusive, int maxInclusive) { throw new UnsupportedOperationException(); }
	public static Codec<Long> rangedLong(long minInclusive, long maxInclusive) { throw new UnsupportedOperationException(); }
	public static Codec<Float> rangedInclusiveFloat(float minInclusive, float maxInclusive) { throw new UnsupportedOperationException(); }
	public static <T>Codec<List<T>> nonEmptyList(Codec<List<T>> originalCodec) { throw new UnsupportedOperationException(); }
	public static <T>Codec<RegistryEntryList<T>> nonEmptyEntryList(Codec<RegistryEntryList<T>> originalCodec) { throw new UnsupportedOperationException(); }
	public static <M extends Map<?, ?>>Codec<M> nonEmptyMap(Codec<M> originalCodec) { throw new UnsupportedOperationException(); }
	public static <E>MapCodec<E> createContextRetrievalCodec(Function<DynamicOps<?>, DataResult<E>> retriever) { throw new UnsupportedOperationException(); }
	public static <E, L extends Collection<E>, T>Function<L, DataResult<L>> createEqualTypeChecker(Function<E, T> typeGetter) { throw new UnsupportedOperationException(); }
	public static <A>Codec<A> exceptionCatching(Codec<A> codec) { throw new UnsupportedOperationException(); }
	public static Codec<TemporalAccessor> formattedTime(DateTimeFormatter formatter) { throw new UnsupportedOperationException(); }
	public static MapCodec<OptionalLong> optionalLong(MapCodec<Optional<Long>> codec) { throw new UnsupportedOperationException(); }
	public static <K, V>Codec<Map<K, V>> map(Codec<Map<K, V>> codec, int maxLength) { throw new UnsupportedOperationException(); }
	public static <T>Codec<Object2BooleanMap<T>> object2BooleanMap(Codec<T> keyCodec) { throw new UnsupportedOperationException(); }
	public static <K, V>MapCodec<V> parameters(String typeKey, String parametersKey, Codec<K> typeCodec, Function<? super V, ? extends K> typeGetter, Function<? super K, ? extends Codec<? extends V>> parametersCodecGetter) { throw new UnsupportedOperationException(); }
	public static <A>Codec<Optional<A>> optional(Codec<A> codec) { throw new UnsupportedOperationException(); }
	public static <E extends Enum<E>>Codec<E> enumByName(Function<String, E> valueOf) { throw new UnsupportedOperationException(); }
	public static class IdMapper<I, V> {
		private com.google.common.collect.BiMap<I, V> values;
		public Codec<V> getCodec(Codec<I> idCodec) { throw new UnsupportedOperationException(); }
		public IdMapper<I, V> put(I id, V value) { throw new UnsupportedOperationException(); }
		public Set<V> values() { throw new UnsupportedOperationException(); }
	}
	public record StrictUnboundedMapCodec<K, V>(Codec<K> keyCodec, Codec<V> elementCodec) implements Codec<Map<K, V>>, BaseMapCodec<K, V> {
		public <T>DataResult<Map<K, V>> decode(DynamicOps<T> ops, MapLike<T> input) { throw new UnsupportedOperationException(); }
		public <T>DataResult<Pair<Map<K, V>, T>> decode(DynamicOps<T> ops, T input) { throw new UnsupportedOperationException(); }
		public <T>DataResult<T> encode(Map<K, V> map, DynamicOps<T> dynamicOps, T object) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public record TagEntryId(Identifier id, boolean tag) {
		public String toString() { throw new UnsupportedOperationException(); }
		private String asString() { throw new UnsupportedOperationException(); }
	}
}
