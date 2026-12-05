package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import net.minecraft.network.encoding.VarInts;

public class SizePrepender extends MessageToByteEncoder<ByteBuf> {
	public static int MAX_PREPEND_LENGTH;
	protected void encode(ChannelHandlerContext ctx, ByteBuf input, ByteBuf output) { throw new UnsupportedOperationException(); }
}
