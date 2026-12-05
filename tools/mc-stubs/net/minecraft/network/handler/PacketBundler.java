package net.minecraft.network.handler;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.MessageToMessageDecoder;
import net.minecraft.network.packet.Packet;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class PacketBundler extends MessageToMessageDecoder<Packet<?>> {
	private PacketBundleHandler handler;
	private PacketBundleHandler.Bundler currentBundler;
	public PacketBundler(PacketBundleHandler handler) { throw new UnsupportedOperationException(); }
	protected void decode(ChannelHandlerContext context, Packet<?> packet, List<Object> out) throws Exception { throw new UnsupportedOperationException(); }
	private static void ensureNotTransitioning(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public PacketBundler() {}
}
