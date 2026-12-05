package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.data.DataTracker;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import java.util.ArrayList;
import java.util.List;

public record EntityTrackerUpdateS2CPacket(int id, List<DataTracker.SerializedEntry<?>> trackedValues) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntityTrackerUpdateS2CPacket> CODEC;
	public static int MARKER_ID;
	private static void write(List<DataTracker.SerializedEntry<?>> trackedValues, RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private static List<DataTracker.SerializedEntry<?>> read(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityTrackerUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
