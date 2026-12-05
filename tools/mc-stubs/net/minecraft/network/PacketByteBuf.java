package net.minecraft.network;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.ByteProcessor;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.nbt.*;
import net.minecraft.network.codec.PacketDecoder;
import net.minecraft.network.codec.PacketEncoder;
import net.minecraft.network.encoding.StringEncoding;
import net.minecraft.network.encoding.VarInts;
import net.minecraft.network.encoding.VarLongs;
import net.minecraft.network.encoding.VelocityEncoding;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.security.PublicKey;
import java.time.Instant;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

public class PacketByteBuf extends ByteBuf {
	private static int MAX_PUBLIC_KEY_LENGTH;
	private static Gson GSON;
	public static short DEFAULT_MAX_STRING_LENGTH;
	public static int MAX_TEXT_LENGTH;
	private ByteBuf parent;
	public PacketByteBuf(ByteBuf parent) { throw new UnsupportedOperationException(); }
	public <T>T decode(DynamicOps<NbtElement> ops, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public <T>T decode(DynamicOps<NbtElement> ops, Codec<T> codec, NbtSizeTracker sizeTracker) { throw new UnsupportedOperationException(); }
	public <T>PacketByteBuf encode(DynamicOps<NbtElement> ops, Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>T decodeAsJson(Codec<T> codec) { throw new UnsupportedOperationException(); }
	public <T>void encodeAsJson(Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public static <T>IntFunction<T> getMaxValidator(IntFunction<T> applier, int max) { throw new UnsupportedOperationException(); }
	public <T, C extends Collection<T>>C readCollection(IntFunction<C> collectionFactory, PacketDecoder<? super PacketByteBuf, T> reader) { throw new UnsupportedOperationException(); }
	public <T>void writeCollection(Collection<T> collection, PacketEncoder<? super PacketByteBuf, T> writer) { throw new UnsupportedOperationException(); }
	public <T>List<T> readList(PacketDecoder<? super PacketByteBuf, T> reader) { throw new UnsupportedOperationException(); }
	public IntList readIntList() { throw new UnsupportedOperationException(); }
	public void writeIntList(IntList list) { throw new UnsupportedOperationException(); }
	public <K, V, M extends Map<K, V>>M readMap(IntFunction<M> mapFactory, PacketDecoder<? super PacketByteBuf, K> keyReader, PacketDecoder<? super PacketByteBuf, V> valueReader) { throw new UnsupportedOperationException(); }
	public <K, V>Map<K, V> readMap(PacketDecoder<? super PacketByteBuf, K> keyReader, PacketDecoder<? super PacketByteBuf, V> valueReader) { throw new UnsupportedOperationException(); }
	public <K, V>void writeMap(Map<K, V> map, PacketEncoder<? super PacketByteBuf, K> keyWriter, PacketEncoder<? super PacketByteBuf, V> valueWriter) { throw new UnsupportedOperationException(); }
	public void forEachInCollection(Consumer<PacketByteBuf> consumer) { throw new UnsupportedOperationException(); }
	public <E extends Enum<E>>void writeEnumSet(EnumSet<E> enumSet, Class<E> type) { throw new UnsupportedOperationException(); }
	public <E extends Enum<E>>EnumSet<E> readEnumSet(Class<E> type) { throw new UnsupportedOperationException(); }
	public <T>void writeOptional(Optional<T> value, PacketEncoder<? super PacketByteBuf, T> writer) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> readOptional(PacketDecoder<? super PacketByteBuf, T> reader) { throw new UnsupportedOperationException(); }
	public <L, R>void writeEither(Either<L, R> either, PacketEncoder<? super PacketByteBuf, L> leftEncoder, PacketEncoder<? super PacketByteBuf, R> rightEncoder) { throw new UnsupportedOperationException(); }
	public <L, R>Either<L, R> readEither(PacketDecoder<? super PacketByteBuf, L> leftDecoder, PacketDecoder<? super PacketByteBuf, R> rightDecoder) { throw new UnsupportedOperationException(); }
	public <T>T readNullable(PacketDecoder<? super PacketByteBuf, T> reader) { throw new UnsupportedOperationException(); }
	public static <T, B extends ByteBuf>T readNullable(B buf, PacketDecoder<? super B, T> reader) { throw new UnsupportedOperationException(); }
	public <T>void writeNullable(T value, PacketEncoder<? super PacketByteBuf, T> writer) { throw new UnsupportedOperationException(); }
	public static <T, B extends ByteBuf>void writeNullable(B buf, T value, PacketEncoder<? super B, T> writer) { throw new UnsupportedOperationException(); }
	public byte[] readByteArray() { throw new UnsupportedOperationException(); }
	public static byte[] readByteArray(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeByteArray(byte[] array) { throw new UnsupportedOperationException(); }
	public static void writeByteArray(ByteBuf buf, byte[] array) { throw new UnsupportedOperationException(); }
	public byte[] readByteArray(int maxSize) { throw new UnsupportedOperationException(); }
	public static byte[] readByteArray(ByteBuf buf, int maxSize) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeIntArray(int[] array) { throw new UnsupportedOperationException(); }
	public int[] readIntArray() { throw new UnsupportedOperationException(); }
	public int[] readIntArray(int maxSize) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeLongArray(long[] values) { throw new UnsupportedOperationException(); }
	public static void writeLongArray(ByteBuf buf, long[] values) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeFixedLengthLongArray(long[] values) { throw new UnsupportedOperationException(); }
	public static void writeFixedLengthLongArray(ByteBuf buf, long[] values) { throw new UnsupportedOperationException(); }
	public long[] readLongArray() { throw new UnsupportedOperationException(); }
	public long[] readFixedLengthLongArray(long[] values) { throw new UnsupportedOperationException(); }
	public static long[] readLongArray(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static long[] readFixedLengthLongArray(ByteBuf buf, long[] values) { throw new UnsupportedOperationException(); }
	public BlockPos readBlockPos() { throw new UnsupportedOperationException(); }
	public static BlockPos readBlockPos(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBlockPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void writeBlockPos(ByteBuf buf, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ChunkPos readChunkPos() { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeChunkPos(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public static ChunkPos readChunkPos(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static void writeChunkPos(ByteBuf buf, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public GlobalPos readGlobalPos() { throw new UnsupportedOperationException(); }
	public void writeGlobalPos(GlobalPos pos) { throw new UnsupportedOperationException(); }
	public Vector3f readVector3f() { throw new UnsupportedOperationException(); }
	public static Vector3f readVector3f(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public void writeVector3f(Vector3f vector) { throw new UnsupportedOperationException(); }
	public static void writeVector3f(ByteBuf buf, Vector3fc vec) { throw new UnsupportedOperationException(); }
	public Quaternionf readQuaternionf() { throw new UnsupportedOperationException(); }
	public static Quaternionf readQuaternionf(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public void writeQuaternionf(Quaternionf quaternion) { throw new UnsupportedOperationException(); }
	public static void writeQuaternionf(ByteBuf buf, Quaternionfc quaternion) { throw new UnsupportedOperationException(); }
	public static Vec3d readVec3d(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public Vec3d readVec3d() { throw new UnsupportedOperationException(); }
	public static void writeVec3d(ByteBuf buf, Vec3d vec) { throw new UnsupportedOperationException(); }
	public void writeVec3d(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d readVelocity() { throw new UnsupportedOperationException(); }
	public void writeVelocity(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public <T extends Enum<T>>T readEnumConstant(Class<T> enumClass) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeEnumConstant(Enum<?> instance) { throw new UnsupportedOperationException(); }
	public <T>T decode(IntFunction<T> idToValue) { throw new UnsupportedOperationException(); }
	public <T>PacketByteBuf encode(ToIntFunction<T> valueToId, T value) { throw new UnsupportedOperationException(); }
	public int readVarInt() { throw new UnsupportedOperationException(); }
	public long readVarLong() { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeUuid(UUID uuid) { throw new UnsupportedOperationException(); }
	public static void writeUuid(ByteBuf buf, UUID uuid) { throw new UnsupportedOperationException(); }
	public UUID readUuid() { throw new UnsupportedOperationException(); }
	public static UUID readUuid(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeVarInt(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeVarLong(long value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeNbt(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public static void writeNbt(ByteBuf buf, NbtElement nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound readNbt() { throw new UnsupportedOperationException(); }
	public static NbtCompound readNbt(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static NbtElement readNbt(ByteBuf buf, NbtSizeTracker sizeTracker) { throw new UnsupportedOperationException(); }
	public NbtElement readNbt(NbtSizeTracker sizeTracker) { throw new UnsupportedOperationException(); }
	public String readString() { throw new UnsupportedOperationException(); }
	public String readString(int maxLength) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeString(String string) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeString(String string, int maxLength) { throw new UnsupportedOperationException(); }
	public Identifier readIdentifier() { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeIdentifier(Identifier id) { throw new UnsupportedOperationException(); }
	public <T>RegistryKey<T> readRegistryKey(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public void writeRegistryKey(RegistryKey<?> key) { throw new UnsupportedOperationException(); }
	public <T>RegistryKey<? extends Registry<T>> readRegistryRefKey() { throw new UnsupportedOperationException(); }
	public Instant readInstant() { throw new UnsupportedOperationException(); }
	public void writeInstant(Instant instant) { throw new UnsupportedOperationException(); }
	public PublicKey readPublicKey() { throw new UnsupportedOperationException(); }
	public PacketByteBuf writePublicKey(PublicKey publicKey) { throw new UnsupportedOperationException(); }
	public BlockHitResult readBlockHitResult() { throw new UnsupportedOperationException(); }
	public void writeBlockHitResult(BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public BitSet readBitSet() { throw new UnsupportedOperationException(); }
	public void writeBitSet(BitSet bitSet) { throw new UnsupportedOperationException(); }
	public BitSet readBitSet(int size) { throw new UnsupportedOperationException(); }
	public void writeBitSet(BitSet bitSet, int size) { throw new UnsupportedOperationException(); }
	public static int readSyncId(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public int readSyncId() { throw new UnsupportedOperationException(); }
	public static void writeSyncId(ByteBuf buf, int syncId) { throw new UnsupportedOperationException(); }
	public void writeSyncId(int syncId) { throw new UnsupportedOperationException(); }
	public boolean isContiguous() { throw new UnsupportedOperationException(); }
	public int maxFastWritableBytes() { throw new UnsupportedOperationException(); }
	public int capacity() { throw new UnsupportedOperationException(); }
	public PacketByteBuf capacity(int capacity) { throw new UnsupportedOperationException(); }
	public int maxCapacity() { throw new UnsupportedOperationException(); }
	public ByteBufAllocator alloc() { throw new UnsupportedOperationException(); }
	public ByteOrder order() { throw new UnsupportedOperationException(); }
	public ByteBuf order(ByteOrder byteOrder) { throw new UnsupportedOperationException(); }
	public ByteBuf unwrap() { throw new UnsupportedOperationException(); }
	public boolean isDirect() { throw new UnsupportedOperationException(); }
	public boolean isReadOnly() { throw new UnsupportedOperationException(); }
	public ByteBuf asReadOnly() { throw new UnsupportedOperationException(); }
	public int readerIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf readerIndex(int index) { throw new UnsupportedOperationException(); }
	public int writerIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf writerIndex(int index) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setIndex(int readerIndex, int writerIndex) { throw new UnsupportedOperationException(); }
	public int readableBytes() { throw new UnsupportedOperationException(); }
	public int writableBytes() { throw new UnsupportedOperationException(); }
	public int maxWritableBytes() { throw new UnsupportedOperationException(); }
	public boolean isReadable() { throw new UnsupportedOperationException(); }
	public boolean isReadable(int size) { throw new UnsupportedOperationException(); }
	public boolean isWritable() { throw new UnsupportedOperationException(); }
	public boolean isWritable(int size) { throw new UnsupportedOperationException(); }
	public PacketByteBuf clear() { throw new UnsupportedOperationException(); }
	public PacketByteBuf markReaderIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf resetReaderIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf markWriterIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf resetWriterIndex() { throw new UnsupportedOperationException(); }
	public PacketByteBuf discardReadBytes() { throw new UnsupportedOperationException(); }
	public PacketByteBuf discardSomeReadBytes() { throw new UnsupportedOperationException(); }
	public PacketByteBuf ensureWritable(int minBytes) { throw new UnsupportedOperationException(); }
	public int ensureWritable(int minBytes, boolean force) { throw new UnsupportedOperationException(); }
	public boolean getBoolean(int index) { throw new UnsupportedOperationException(); }
	public byte getByte(int index) { throw new UnsupportedOperationException(); }
	public short getUnsignedByte(int index) { throw new UnsupportedOperationException(); }
	public short getShort(int index) { throw new UnsupportedOperationException(); }
	public short getShortLE(int index) { throw new UnsupportedOperationException(); }
	public int getUnsignedShort(int index) { throw new UnsupportedOperationException(); }
	public int getUnsignedShortLE(int index) { throw new UnsupportedOperationException(); }
	public int getMedium(int index) { throw new UnsupportedOperationException(); }
	public int getMediumLE(int index) { throw new UnsupportedOperationException(); }
	public int getUnsignedMedium(int index) { throw new UnsupportedOperationException(); }
	public int getUnsignedMediumLE(int index) { throw new UnsupportedOperationException(); }
	public int getInt(int index) { throw new UnsupportedOperationException(); }
	public int getIntLE(int index) { throw new UnsupportedOperationException(); }
	public long getUnsignedInt(int index) { throw new UnsupportedOperationException(); }
	public long getUnsignedIntLE(int index) { throw new UnsupportedOperationException(); }
	public long getLong(int index) { throw new UnsupportedOperationException(); }
	public long getLongLE(int index) { throw new UnsupportedOperationException(); }
	public char getChar(int index) { throw new UnsupportedOperationException(); }
	public float getFloat(int index) { throw new UnsupportedOperationException(); }
	public double getDouble(int index) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, ByteBuf dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, ByteBuf dst, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, ByteBuf dst, int dstIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, byte[] dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, byte[] dst, int dstIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, ByteBuffer dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf getBytes(int index, OutputStream out, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int getBytes(int index, GatheringByteChannel out, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int getBytes(int index, FileChannel out, long position, int length) throws IOException { throw new UnsupportedOperationException(); }
	public CharSequence getCharSequence(int index, int length, Charset charset) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBoolean(int index, boolean value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setByte(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setShort(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setShortLE(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setMedium(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setMediumLE(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setInt(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setIntLE(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setLong(int index, long value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setLongLE(int index, long value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setChar(int index, int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setFloat(int index, float value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setDouble(int index, double value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, ByteBuf src) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, ByteBuf src, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, ByteBuf src, int srcIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, byte[] src) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, byte[] src, int srcIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf setBytes(int index, ByteBuffer src) { throw new UnsupportedOperationException(); }
	public int setBytes(int index, InputStream src, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int setBytes(int index, ScatteringByteChannel src, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int setBytes(int index, FileChannel src, long position, int length) throws IOException { throw new UnsupportedOperationException(); }
	public PacketByteBuf setZero(int index, int length) { throw new UnsupportedOperationException(); }
	public int setCharSequence(int index, CharSequence sequence, Charset charset) { throw new UnsupportedOperationException(); }
	public boolean readBoolean() { throw new UnsupportedOperationException(); }
	public byte readByte() { throw new UnsupportedOperationException(); }
	public short readUnsignedByte() { throw new UnsupportedOperationException(); }
	public short readShort() { throw new UnsupportedOperationException(); }
	public short readShortLE() { throw new UnsupportedOperationException(); }
	public int readUnsignedShort() { throw new UnsupportedOperationException(); }
	public int readUnsignedShortLE() { throw new UnsupportedOperationException(); }
	public int readMedium() { throw new UnsupportedOperationException(); }
	public int readMediumLE() { throw new UnsupportedOperationException(); }
	public int readUnsignedMedium() { throw new UnsupportedOperationException(); }
	public int readUnsignedMediumLE() { throw new UnsupportedOperationException(); }
	public int readInt() { throw new UnsupportedOperationException(); }
	public int readIntLE() { throw new UnsupportedOperationException(); }
	public long readUnsignedInt() { throw new UnsupportedOperationException(); }
	public long readUnsignedIntLE() { throw new UnsupportedOperationException(); }
	public long readLong() { throw new UnsupportedOperationException(); }
	public long readLongLE() { throw new UnsupportedOperationException(); }
	public char readChar() { throw new UnsupportedOperationException(); }
	public float readFloat() { throw new UnsupportedOperationException(); }
	public double readDouble() { throw new UnsupportedOperationException(); }
	public ByteBuf readBytes(int length) { throw new UnsupportedOperationException(); }
	public ByteBuf readSlice(int length) { throw new UnsupportedOperationException(); }
	public ByteBuf readRetainedSlice(int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(ByteBuf dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(ByteBuf dst, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(ByteBuf dst, int dstIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(byte[] dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(byte[] dst, int dstIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(ByteBuffer dst) { throw new UnsupportedOperationException(); }
	public PacketByteBuf readBytes(OutputStream out, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int readBytes(GatheringByteChannel out, int length) throws IOException { throw new UnsupportedOperationException(); }
	public CharSequence readCharSequence(int length, Charset charset) { throw new UnsupportedOperationException(); }
	public String readString(int length, Charset charset) { throw new UnsupportedOperationException(); }
	public int readBytes(FileChannel out, long position, int length) throws IOException { throw new UnsupportedOperationException(); }
	public PacketByteBuf skipBytes(int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeByte(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeShort(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeShortLE(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeMedium(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeMediumLE(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeInt(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeIntLE(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeLong(long value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeLongLE(long value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeChar(int value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeFloat(float value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeDouble(double value) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(ByteBuf src) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(ByteBuf src, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(ByteBuf src, int srcIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(byte[] src) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(byte[] src, int srcIndex, int length) { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeBytes(ByteBuffer src) { throw new UnsupportedOperationException(); }
	public int writeBytes(InputStream src, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int writeBytes(ScatteringByteChannel src, int length) throws IOException { throw new UnsupportedOperationException(); }
	public int writeBytes(FileChannel src, long position, int length) throws IOException { throw new UnsupportedOperationException(); }
	public PacketByteBuf writeZero(int length) { throw new UnsupportedOperationException(); }
	public int writeCharSequence(CharSequence sequence, Charset charset) { throw new UnsupportedOperationException(); }
	public int indexOf(int from, int to, byte value) { throw new UnsupportedOperationException(); }
	public int bytesBefore(byte value) { throw new UnsupportedOperationException(); }
	public int bytesBefore(int length, byte value) { throw new UnsupportedOperationException(); }
	public int bytesBefore(int index, int length, byte value) { throw new UnsupportedOperationException(); }
	public int forEachByte(ByteProcessor processor) { throw new UnsupportedOperationException(); }
	public int forEachByte(int index, int length, ByteProcessor processor) { throw new UnsupportedOperationException(); }
	public int forEachByteDesc(ByteProcessor processor) { throw new UnsupportedOperationException(); }
	public int forEachByteDesc(int index, int length, ByteProcessor processor) { throw new UnsupportedOperationException(); }
	public ByteBuf copy() { throw new UnsupportedOperationException(); }
	public ByteBuf copy(int index, int length) { throw new UnsupportedOperationException(); }
	public ByteBuf slice() { throw new UnsupportedOperationException(); }
	public ByteBuf retainedSlice() { throw new UnsupportedOperationException(); }
	public ByteBuf slice(int index, int length) { throw new UnsupportedOperationException(); }
	public ByteBuf retainedSlice(int index, int length) { throw new UnsupportedOperationException(); }
	public ByteBuf duplicate() { throw new UnsupportedOperationException(); }
	public ByteBuf retainedDuplicate() { throw new UnsupportedOperationException(); }
	public int nioBufferCount() { throw new UnsupportedOperationException(); }
	public ByteBuffer nioBuffer() { throw new UnsupportedOperationException(); }
	public ByteBuffer nioBuffer(int index, int length) { throw new UnsupportedOperationException(); }
	public ByteBuffer internalNioBuffer(int index, int length) { throw new UnsupportedOperationException(); }
	public ByteBuffer[] nioBuffers() { throw new UnsupportedOperationException(); }
	public ByteBuffer[] nioBuffers(int index, int length) { throw new UnsupportedOperationException(); }
	public boolean hasArray() { throw new UnsupportedOperationException(); }
	public byte[] array() { throw new UnsupportedOperationException(); }
	public int arrayOffset() { throw new UnsupportedOperationException(); }
	public boolean hasMemoryAddress() { throw new UnsupportedOperationException(); }
	public long memoryAddress() { throw new UnsupportedOperationException(); }
	public String toString(Charset charset) { throw new UnsupportedOperationException(); }
	public String toString(int index, int length, Charset charset) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int compareTo(ByteBuf other) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public PacketByteBuf retain(int increment) { throw new UnsupportedOperationException(); }
	public PacketByteBuf retain() { throw new UnsupportedOperationException(); }
	public PacketByteBuf touch() { throw new UnsupportedOperationException(); }
	public PacketByteBuf touch(Object hint) { throw new UnsupportedOperationException(); }
	public int refCnt() { throw new UnsupportedOperationException(); }
	public boolean release() { throw new UnsupportedOperationException(); }
	public boolean release(int decrement) { throw new UnsupportedOperationException(); }
	public PacketByteBuf() {}
}
