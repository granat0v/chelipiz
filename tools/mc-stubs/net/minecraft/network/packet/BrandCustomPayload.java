package net.minecraft.network.packet;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record BrandCustomPayload(String brand) implements CustomPayload {
	public static PacketCodec<PacketByteBuf, BrandCustomPayload> CODEC;
	public static CustomPayload.Id<BrandCustomPayload> ID;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public CustomPayload.Id<BrandCustomPayload> getId() { throw new UnsupportedOperationException(); }
}
