package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class RequestCommandCompletionsC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, RequestCommandCompletionsC2SPacket> CODEC;
	private int completionId;
	private String partialCommand;
	public RequestCommandCompletionsC2SPacket(int completionId, String partialCommand) { throw new UnsupportedOperationException(); }
	public RequestCommandCompletionsC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<RequestCommandCompletionsC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getCompletionId() { throw new UnsupportedOperationException(); }
	public String getPartialCommand() { throw new UnsupportedOperationException(); }
	public RequestCommandCompletionsC2SPacket() {}
}
