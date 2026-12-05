package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record MapColorComponent(int rgb) {
	private static int DEFAULT_MAP_COLOR;
	public static Codec<MapColorComponent> CODEC;
	public static PacketCodec<ByteBuf, MapColorComponent> PACKET_CODEC;
	public static MapColorComponent DEFAULT;
}
