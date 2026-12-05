package net.minecraft.network.packet.s2c.query;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientQueryPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.StatusPackets;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.server.ServerMetadata;

public record QueryResponseS2CPacket(ServerMetadata metadata) implements Packet<ClientQueryPacketListener> {
	private static RegistryOps<JsonElement> OPS;
	public static PacketCodec<ByteBuf, QueryResponseS2CPacket> CODEC;
	public PacketType<QueryResponseS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientQueryPacketListener clientQueryPacketListener) { throw new UnsupportedOperationException(); }
}
