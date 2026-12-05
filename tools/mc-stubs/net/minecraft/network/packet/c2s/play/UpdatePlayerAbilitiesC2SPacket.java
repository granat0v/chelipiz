package net.minecraft.network.packet.c2s.play;

import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class UpdatePlayerAbilitiesC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdatePlayerAbilitiesC2SPacket> CODEC;
	private static int FLYING_MASK;
	private boolean flying;
	public UpdatePlayerAbilitiesC2SPacket(PlayerAbilities abilities) { throw new UnsupportedOperationException(); }
	public UpdatePlayerAbilitiesC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdatePlayerAbilitiesC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isFlying() { throw new UnsupportedOperationException(); }
	public UpdatePlayerAbilitiesC2SPacket() {}
}
