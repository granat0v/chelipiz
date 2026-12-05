package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import net.minecraft.network.encoding.VarInts;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class PacketInflater extends ByteToMessageDecoder {
	public static int MAX_UNCOMPRESSED_SIZE;
	public static int MAXIMUM_PACKET_SIZE;
	private Inflater inflater;
	private int compressionThreshold;
	private boolean rejectsBadPackets;
	public PacketInflater(int compressionThreshold, boolean rejectsBadPackets) { throw new UnsupportedOperationException(); }
	protected void decode(ChannelHandlerContext ctx, ByteBuf buf, List<Object> output) throws Exception { throw new UnsupportedOperationException(); }
	private void setInputBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
	private ByteBuf inflate(ChannelHandlerContext ctx, int expectedSize) throws DataFormatException { throw new UnsupportedOperationException(); }
	public void setCompressionThreshold(int compressionThreshold, boolean rejectsBadPackets) { throw new UnsupportedOperationException(); }
	public PacketInflater() {}
}
