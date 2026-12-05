package net.minecraft.network.packet.s2c.play;

import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class ScreenHandlerSlotUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ScreenHandlerSlotUpdateS2CPacket> CODEC;
	private int syncId;
	private int revision;
	private int slot;
	private ItemStack stack;
	public ScreenHandlerSlotUpdateS2CPacket(int syncId, int revision, int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ScreenHandlerSlotUpdateS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ScreenHandlerSlotUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSyncId() { throw new UnsupportedOperationException(); }
	public int getSlot() { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public int getRevision() { throw new UnsupportedOperationException(); }
	public ScreenHandlerSlotUpdateS2CPacket() {}
}
