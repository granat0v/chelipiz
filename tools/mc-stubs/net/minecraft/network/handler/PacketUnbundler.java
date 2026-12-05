package net.minecraft.network.handler;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import net.minecraft.network.packet.Packet;
import java.util.List;

public class PacketUnbundler extends MessageToMessageEncoder<Packet<?>> {
	private PacketBundleHandler bundleHandler;
	public PacketUnbundler(PacketBundleHandler bundleHandler) { throw new UnsupportedOperationException(); }
	protected void encode(ChannelHandlerContext ctx, Packet<?> packet, List<Object> output) throws Exception { throw new UnsupportedOperationException(); }
	public PacketUnbundler() {}
}
