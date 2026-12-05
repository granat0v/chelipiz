package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class UpdateDifficultyLockC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateDifficultyLockC2SPacket> CODEC;
	private boolean difficultyLocked;
	public UpdateDifficultyLockC2SPacket(boolean difficultyLocked) { throw new UnsupportedOperationException(); }
	public UpdateDifficultyLockC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateDifficultyLockC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isDifficultyLocked() { throw new UnsupportedOperationException(); }
	public UpdateDifficultyLockC2SPacket() {}
}
