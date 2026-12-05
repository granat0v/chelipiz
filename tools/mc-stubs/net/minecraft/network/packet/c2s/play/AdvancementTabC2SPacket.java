package net.minecraft.network.packet.c2s.play;

import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class AdvancementTabC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, AdvancementTabC2SPacket> CODEC;
	private AdvancementTabC2SPacket.Action action;
	private Identifier tabToOpen;
	public AdvancementTabC2SPacket(AdvancementTabC2SPacket.Action action, Identifier tab) { throw new UnsupportedOperationException(); }
	public static AdvancementTabC2SPacket open(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public static AdvancementTabC2SPacket close() { throw new UnsupportedOperationException(); }
	public AdvancementTabC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<AdvancementTabC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public AdvancementTabC2SPacket.Action getAction() { throw new UnsupportedOperationException(); }
	public Identifier getTabToOpen() { throw new UnsupportedOperationException(); }
	public static enum Action {
		OPENED_TAB, CLOSED_SCREEN;
	}
	public AdvancementTabC2SPacket() {}
}
