package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import net.minecraft.network.encoding.VarInts;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class SplitterHandler extends ByteToMessageDecoder {
	private static int LENGTH_BYTES;
	private ByteBuf reusableBuf;
	private PacketSizeLogger packetSizeLogger;
	public SplitterHandler(PacketSizeLogger packetSizeLogger) { throw new UnsupportedOperationException(); }
	protected void handlerRemoved0(ChannelHandlerContext ctx) { throw new UnsupportedOperationException(); }
	protected void decode(ChannelHandlerContext ctx, ByteBuf buf, List<Object> output) { throw new UnsupportedOperationException(); }
	private static boolean tryReadLengthHeader(ByteBuf source, ByteBuf sizeBuf) { throw new UnsupportedOperationException(); }
	public SplitterHandler() {}
}
