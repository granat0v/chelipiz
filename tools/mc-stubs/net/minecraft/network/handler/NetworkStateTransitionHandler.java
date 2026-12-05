package net.minecraft.network.handler;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.packet.Packet;

public interface NetworkStateTransitionHandler {
	static void onDecoded(ChannelHandlerContext context, Packet<?> packet) { throw new UnsupportedOperationException(); }
	static void onEncoded(ChannelHandlerContext context, Packet<?> packet) { throw new UnsupportedOperationException(); }
}
