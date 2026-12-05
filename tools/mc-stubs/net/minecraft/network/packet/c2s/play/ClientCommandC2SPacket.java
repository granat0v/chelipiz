package net.minecraft.network.packet.c2s.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ClientCommandC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ClientCommandC2SPacket> CODEC;
	private int entityId;
	private ClientCommandC2SPacket.Mode mode;
	private int mountJumpHeight;
	public ClientCommandC2SPacket(Entity entity, ClientCommandC2SPacket.Mode mode) { throw new UnsupportedOperationException(); }
	public ClientCommandC2SPacket(Entity entity, ClientCommandC2SPacket.Mode mode, int mountJumpHeight) { throw new UnsupportedOperationException(); }
	public ClientCommandC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ClientCommandC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public ClientCommandC2SPacket.Mode getMode() { throw new UnsupportedOperationException(); }
	public int getMountJumpHeight() { throw new UnsupportedOperationException(); }
	public static enum Mode {
		STOP_SLEEPING, START_SPRINTING, STOP_SPRINTING, START_RIDING_JUMP, STOP_RIDING_JUMP, OPEN_INVENTORY, START_FALL_FLYING;
	}
	public ClientCommandC2SPacket() {}
}
