package net.minecraft.network.packet;

import net.minecraft.network.listener.PacketListener;

public abstract class BundleSplitterPacket<T> implements Packet<T> {
	public final void apply(T listener) { throw new UnsupportedOperationException(); }
	public abstract PacketType<? extends BundleSplitterPacket<T>> getPacketType();
}
