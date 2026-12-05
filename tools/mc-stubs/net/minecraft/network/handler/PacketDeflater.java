package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.minecraft.network.encoding.VarInts;
import java.util.zip.Deflater;

public class PacketDeflater extends MessageToByteEncoder<ByteBuf> {
	private static int MAX_PACKET_SIZE;
	private static int DEFLATE_BUFFER_SIZE;
	private byte[] deflateBuffer;
	private Deflater deflater;
	private int compressionThreshold;
	public PacketDeflater(int compressionThreshold) { throw new UnsupportedOperationException(); }
	protected void encode(ChannelHandlerContext ctx, ByteBuf input, ByteBuf output) { throw new UnsupportedOperationException(); }
	public int getCompressionThreshold() { throw new UnsupportedOperationException(); }
	public void setCompressionThreshold(int compressionThreshold) { throw new UnsupportedOperationException(); }
	public PacketDeflater() {}
}
