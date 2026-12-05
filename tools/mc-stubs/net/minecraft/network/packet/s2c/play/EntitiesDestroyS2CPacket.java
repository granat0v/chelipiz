package net.minecraft.network.packet.s2c.play;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class EntitiesDestroyS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntitiesDestroyS2CPacket> CODEC;
	private IntList entityIds;
	public EntitiesDestroyS2CPacket(IntList entityIds) { throw new UnsupportedOperationException(); }
	public EntitiesDestroyS2CPacket(int... entityIds) { throw new UnsupportedOperationException(); }
	public EntitiesDestroyS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntitiesDestroyS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public IntList getEntityIds() { throw new UnsupportedOperationException(); }
	public EntitiesDestroyS2CPacket() {}
}
