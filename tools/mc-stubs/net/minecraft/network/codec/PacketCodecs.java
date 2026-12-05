package net.minecraft.network.codec;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import net.minecraft.nbt.*;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.encoding.StringEncoding;
import net.minecraft.network.encoding.VarInts;
import net.minecraft.network.encoding.VarLongs;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Uuids;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionfc;
import org.joml.Vector3fc;
import java.util.*;
import java.util.function.*;

public interface PacketCodecs {
	public static final int MAX_COLLECTION_SIZE = 0;
	public static final PacketCodec<ByteBuf, Boolean> BOOLEAN = null;
	public static final PacketCodec<ByteBuf, Byte> BYTE = null;
	public static final PacketCodec<ByteBuf, Float> DEGREES = null;
	public static final PacketCodec<ByteBuf, Short> SHORT = null;
	public static final PacketCodec<ByteBuf, Integer> UNSIGNED_SHORT = null;
	public static final PacketCodec<ByteBuf, Integer> INTEGER = null;
	public static final PacketCodec<ByteBuf, Integer> VAR_INT = null;
	public static final PacketCodec<ByteBuf, OptionalInt> OPTIONAL_INT = null;
	public static final PacketCodec<ByteBuf, Long> LONG = null;
	public static final PacketCodec<ByteBuf, Long> VAR_LONG = null;
	public static final PacketCodec<ByteBuf, Float> FLOAT = null;
	public static final PacketCodec<ByteBuf, Double> DOUBLE = null;
	public static final PacketCodec<ByteBuf, byte[]> BYTE_ARRAY = null;
	public static final PacketCodec<ByteBuf, long[]> LONG_ARRAY = null;
	public static final PacketCodec<ByteBuf, String> STRING = null;
	public static final PacketCodec<ByteBuf, NbtElement> NBT_ELEMENT = null;
	public static final PacketCodec<ByteBuf, NbtElement> UNLIMITED_NBT_ELEMENT = null;
	public static final PacketCodec<ByteBuf, NbtCompound> NBT_COMPOUND = null;
	public static final PacketCodec<ByteBuf, NbtCompound> UNLIMITED_NBT_COMPOUND = null;
	public static final PacketCodec<ByteBuf, Optional<NbtCompound>> OPTIONAL_NBT = null;
	public static final PacketCodec<ByteBuf, Vector3fc> VECTOR_3F = null;
	public static final PacketCodec<ByteBuf, Quaternionfc> QUATERNION_F = null;
	public static final PacketCodec<ByteBuf, Integer> SYNC_ID = null;
	public static final PacketCodec<ByteBuf, PropertyMap> PROPERTY_MAP = null;
	public static final PacketCodec<ByteBuf, String> PLAYER_NAME = null;
	public static final PacketCodec<ByteBuf, GameProfile> GAME_PROFILE = null;
	public static final PacketCodec<ByteBuf, Integer> RGB = null;
	static PacketCodec<ByteBuf, byte[]> byteArray(int maxLength) { throw new UnsupportedOperationException(); }
	static PacketCodec<ByteBuf, String> string(int maxLength) { throw new UnsupportedOperationException(); }
	static PacketCodec<ByteBuf, Optional<NbtElement>> nbtElement(Supplier<NbtSizeTracker> sizeTrackerSupplier) { throw new UnsupportedOperationException(); }
	static PacketCodec<ByteBuf, NbtElement> nbt(Supplier<NbtSizeTracker> sizeTracker) { throw new UnsupportedOperationException(); }
	static PacketCodec<ByteBuf, NbtCompound> nbtCompound(Supplier<NbtSizeTracker> sizeTracker) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<ByteBuf, T> unlimitedCodec(Codec<T> codec) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<ByteBuf, T> codec(Codec<T> codec) { throw new UnsupportedOperationException(); }
	static <T, B extends ByteBuf, V>PacketCodec.ResultFunction<B, T, V> fromCodec(DynamicOps<T> ops, Codec<V> codec) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<ByteBuf, T> codec(Codec<T> codec, Supplier<NbtSizeTracker> sizeTracker) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, T> unlimitedRegistryCodec(Codec<T> codec) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, T> registryCodec(Codec<T> codec) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, T> registryCodec(Codec<T> codec, Supplier<NbtSizeTracker> sizeTracker) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V>PacketCodec<B, Optional<V>> optional(PacketCodec<? super B, V> codec) { throw new UnsupportedOperationException(); }
	static int readCollectionSize(ByteBuf buf, int maxSize) { throw new UnsupportedOperationException(); }
	static void writeCollectionSize(ByteBuf buf, int size, int maxSize) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V, C extends Collection<V>>PacketCodec<B, C> collection(IntFunction<C> factory, PacketCodec<? super B, V> elementCodec) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V, C extends Collection<V>>PacketCodec<B, C> collection(IntFunction<C> factory, PacketCodec<? super B, V> elementCodec, int maxSize) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V, C extends Collection<V>>PacketCodec.ResultFunction<B, V, C> toCollection(IntFunction<C> collectionFactory) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V>PacketCodec.ResultFunction<B, V, List<V>> toList() { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V>PacketCodec.ResultFunction<B, V, List<V>> toList(int maxLength) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, K, V, M extends Map<K, V>>PacketCodec<B, M> map(IntFunction<? extends M> factory, PacketCodec<? super B, K> keyCodec, PacketCodec<? super B, V> valueCodec) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, K, V, M extends Map<K, V>>PacketCodec<B, M> map(IntFunction<? extends M> factory, PacketCodec<? super B, K> keyCodec, PacketCodec<? super B, V> valueCodec, int maxSize) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, L, R>PacketCodec<B, Either<L, R>> either(PacketCodec<? super B, L> left, PacketCodec<? super B, R> right) { throw new UnsupportedOperationException(); }
	static <B extends ByteBuf, V>PacketCodec.ResultFunction<B, V, V> lengthPrepended(int maxSize, BiFunction<B, ByteBuf, B> bufWrapper) { throw new UnsupportedOperationException(); }
	static <V>PacketCodec.ResultFunction<ByteBuf, V, V> lengthPrepended(int maxSize) { throw new UnsupportedOperationException(); }
	static <V>PacketCodec.ResultFunction<RegistryByteBuf, V, V> lengthPrependedRegistry(int maxSize) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<ByteBuf, T> indexed(IntFunction<T> indexToValue, ToIntFunction<T> valueToIndex) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<ByteBuf, T> entryOf(IndexedIterable<T> iterable) { throw new UnsupportedOperationException(); }
	private static <T, R>PacketCodec<RegistryByteBuf, R> registry(RegistryKey<? extends Registry<T>> registry, Function<Registry<T>, IndexedIterable<R>> registryTransformer) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, T> registryValue(RegistryKey<? extends Registry<T>> registry) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, RegistryEntry<T>> registryEntry(RegistryKey<? extends Registry<T>> registry) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, RegistryEntry<T>> registryEntry(RegistryKey<? extends Registry<T>> registry, PacketCodec<? super RegistryByteBuf, T> directCodec) { throw new UnsupportedOperationException(); }
	static <T>PacketCodec<RegistryByteBuf, RegistryEntryList<T>> registryEntryList(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	static PacketCodec<ByteBuf, JsonElement> lenientJson(int maxLength) { throw new UnsupportedOperationException(); }
}
