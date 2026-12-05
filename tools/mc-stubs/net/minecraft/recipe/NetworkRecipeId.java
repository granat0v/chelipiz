package net.minecraft.recipe;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record NetworkRecipeId(int index) {
	public static PacketCodec<ByteBuf, NetworkRecipeId> PACKET_CODEC;
}
