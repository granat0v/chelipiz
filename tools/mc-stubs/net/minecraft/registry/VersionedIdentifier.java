package net.minecraft.registry;

import io.netty.buffer.ByteBuf;
import net.minecraft.SharedConstants;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record VersionedIdentifier(String namespace, String id, String version) {
	public static PacketCodec<ByteBuf, VersionedIdentifier> PACKET_CODEC;
	public static String DEFAULT_NAMESPACE;
	public static VersionedIdentifier createVanilla(String path) { throw new UnsupportedOperationException(); }
	public boolean isVanilla() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
