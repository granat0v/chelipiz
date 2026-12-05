package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public class OpenScreenS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, OpenScreenS2CPacket> CODEC;
	private int syncId;
	private ScreenHandlerType<?> screenHandlerId;
	private Text name;
	public OpenScreenS2CPacket(int syncId, ScreenHandlerType<?> screenHandlerId, Text name) { throw new UnsupportedOperationException(); }
	public PacketType<OpenScreenS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSyncId() { throw new UnsupportedOperationException(); }
	public ScreenHandlerType<?> getScreenHandlerType() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public OpenScreenS2CPacket() {}
}
