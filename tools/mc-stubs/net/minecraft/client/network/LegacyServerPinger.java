package net.minecraft.client.network;

import com.google.common.base.Splitter;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.handler.LegacyQueries;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public class LegacyServerPinger extends SimpleChannelInboundHandler<ByteBuf> {
	private static byte PING_PACKET_ID;
	private static byte PING_PAYLOAD;
	private static byte PLUGIN_MESSAGE_ID;
	private static byte PROTOCOL_VERSION;
	private static short DISCONNECT_PACKET_ID;
	private static Splitter RESPONSE_SPLITTER;
	private ServerAddress serverAddress;
	private ResponseHandler handler;
	public LegacyServerPinger(ServerAddress serverAddress, ResponseHandler handler) { throw new UnsupportedOperationException(); }
	public void channelActive(ChannelHandlerContext context) throws Exception { throw new UnsupportedOperationException(); }
	protected void channelRead0(ChannelHandlerContext context, ByteBuf buf) { throw new UnsupportedOperationException(); }
	public void exceptionCaught(ChannelHandlerContext context, Throwable throwable) { throw new UnsupportedOperationException(); }
	public interface ResponseHandler {
		void handleResponse(int protocolVersion, String version, String label, int currentPlayers, int maxPlayers);
	}
	public LegacyServerPinger() {}
}
