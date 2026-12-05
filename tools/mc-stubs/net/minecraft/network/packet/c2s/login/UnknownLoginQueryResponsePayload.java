package net.minecraft.network.packet.c2s.login;

import net.minecraft.network.PacketByteBuf;

public record UnknownLoginQueryResponsePayload() implements LoginQueryResponsePayload {
	public static UnknownLoginQueryResponsePayload INSTANCE;
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
}
