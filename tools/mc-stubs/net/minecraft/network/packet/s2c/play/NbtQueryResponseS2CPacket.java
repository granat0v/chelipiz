package net.minecraft.network.packet.s2c.play;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import org.jspecify.annotations.Nullable;

public class NbtQueryResponseS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, NbtQueryResponseS2CPacket> CODEC;
	private int transactionId;
	private NbtCompound nbt;
	public NbtQueryResponseS2CPacket(int transactionId, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtQueryResponseS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<NbtQueryResponseS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getTransactionId() { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public boolean isWritingErrorSkippable() { throw new UnsupportedOperationException(); }
	public NbtQueryResponseS2CPacket() {}
}
