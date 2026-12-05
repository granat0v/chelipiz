package net.minecraft.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;

public enum Unit {
	INSTANCE;
	public static Codec<Unit> CODEC;
	public static PacketCodec<ByteBuf, Unit> PACKET_CODEC;
}
