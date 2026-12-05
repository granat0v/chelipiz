package net.minecraft.network.packet;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Identifier;

public record UnknownCustomPayload(Identifier id) implements CustomPayload {
	public static <T extends PacketByteBuf>PacketCodec<T, UnknownCustomPayload> createCodec(Identifier id, int maxBytes) { throw new UnsupportedOperationException(); }
	public CustomPayload.Id<UnknownCustomPayload> getId() { throw new UnsupportedOperationException(); }
}
