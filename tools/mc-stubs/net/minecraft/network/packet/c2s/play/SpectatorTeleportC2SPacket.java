package net.minecraft.network.packet.c2s.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class SpectatorTeleportC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, SpectatorTeleportC2SPacket> CODEC;
	private UUID targetUuid;
	public SpectatorTeleportC2SPacket(UUID targetUuid) { throw new UnsupportedOperationException(); }
	public SpectatorTeleportC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SpectatorTeleportC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Entity getTarget(ServerWorld world) { throw new UnsupportedOperationException(); }
	public SpectatorTeleportC2SPacket() {}
}
