package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.debug.DebugSubscriptionType;

public record BlockValueDebugS2CPacket(BlockPos blockPos, DebugSubscriptionType.OptionalValue<?> update) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, BlockValueDebugS2CPacket> PACKET_CODEC;
	public PacketType<BlockValueDebugS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
