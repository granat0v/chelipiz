package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import net.minecraft.network.OpaqueByteBufHolder;

public class PacketSizeLogHandler extends ChannelInboundHandlerAdapter {
	private PacketSizeLogger logger;
	public PacketSizeLogHandler(PacketSizeLogger logger) { throw new UnsupportedOperationException(); }
	public void channelRead(ChannelHandlerContext ctx, Object msg) { throw new UnsupportedOperationException(); }
	public PacketSizeLogHandler() {}
}
