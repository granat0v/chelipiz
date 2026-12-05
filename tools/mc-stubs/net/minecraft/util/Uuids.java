package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import com.mojang.util.UndashedUuid;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;

public final class Uuids {
	public static int BYTE_ARRAY_SIZE;
	private static int INT_ARRAY_SIZE;
	private static int INT_MASK;
	private static String OFFLINE_PLAYER_UUID_PREFIX;
	public static Codec<UUID> INT_STREAM_CODEC;
	public static Codec<Set<UUID>> SET_CODEC;
	public static Codec<Set<UUID>> LINKED_SET_CODEC;
	public static Codec<UUID> STRING_CODEC;
	public static Codec<UUID> CODEC;
	public static Codec<UUID> STRICT_CODEC;
	public static PacketCodec<ByteBuf, UUID> PACKET_CODEC;
	public Uuids() { throw new UnsupportedOperationException(); }
	public static UUID toUuid(int[] array) { throw new UnsupportedOperationException(); }
	public static int[] toIntArray(UUID uuid) { throw new UnsupportedOperationException(); }
	public static byte[] toByteArray(UUID uuid) { throw new UnsupportedOperationException(); }
	public static UUID toUuid(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static UUID getOfflinePlayerUuid(String nickname) { throw new UnsupportedOperationException(); }
	public static GameProfile getOfflinePlayerProfile(String nickname) { throw new UnsupportedOperationException(); }
}
