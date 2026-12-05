package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class SelectAdvancementTabS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, SelectAdvancementTabS2CPacket> CODEC;
	private Identifier tabId;
	public SelectAdvancementTabS2CPacket(Identifier tabId) { throw new UnsupportedOperationException(); }
	public SelectAdvancementTabS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SelectAdvancementTabS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Identifier getTabId() { throw new UnsupportedOperationException(); }
	public SelectAdvancementTabS2CPacket() {}
}
