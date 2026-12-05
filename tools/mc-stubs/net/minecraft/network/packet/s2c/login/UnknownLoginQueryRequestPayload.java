package net.minecraft.network.packet.s2c.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public record UnknownLoginQueryRequestPayload(Identifier id) implements LoginQueryRequestPayload {
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
}
