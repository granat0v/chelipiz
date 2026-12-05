package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class SideValidatingDispatchingCodecBuilder<B, L> {
	private PacketCodecDispatcher.Builder<B, Packet<? super L>, PacketType<? extends Packet<? super L>>> backingBuilder;
	private NetworkSide side;
	public SideValidatingDispatchingCodecBuilder(NetworkSide side) { throw new UnsupportedOperationException(); }
	public <T extends Packet<? super L>>SideValidatingDispatchingCodecBuilder<B, L> add(PacketType<T> id, PacketCodec<? super B, T> codec) { throw new UnsupportedOperationException(); }
	public PacketCodec<B, Packet<? super L>> build() { throw new UnsupportedOperationException(); }
	public SideValidatingDispatchingCodecBuilder() {}
}
