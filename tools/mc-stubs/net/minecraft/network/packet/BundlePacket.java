package net.minecraft.network.packet;

import net.minecraft.network.listener.PacketListener;

public abstract class BundlePacket<T> implements Packet<T> {
	private Iterable<Packet<? super T>> packets;
	public BundlePacket(Iterable<Packet<? super T>> packets) { throw new UnsupportedOperationException(); }
	public final Iterable<Packet<? super T>> getPackets() { throw new UnsupportedOperationException(); }
	public abstract PacketType<? extends BundlePacket<T>> getPacketType();
	public BundlePacket() {}
}
