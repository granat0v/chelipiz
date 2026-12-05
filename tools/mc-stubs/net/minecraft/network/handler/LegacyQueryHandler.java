package net.minecraft.network.handler;

import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import net.minecraft.network.QueryableServer;
import org.slf4j.Logger;
import java.net.SocketAddress;
import java.util.Locale;

public class LegacyQueryHandler extends ChannelInboundHandlerAdapter {
	private static Logger LOGGER;
	private static int RESPONSE_PACKET_ID;
	private static int MIN_PROTOCOL_VERSION;
	private static int MAX_PORT;
	private QueryableServer server;
	public LegacyQueryHandler(QueryableServer server) { throw new UnsupportedOperationException(); }
	public void channelRead(ChannelHandlerContext ctx, Object msg) { throw new UnsupportedOperationException(); }
	private static boolean isLegacyQuery(ByteBuf buf) { throw new UnsupportedOperationException(); }
	private static String getResponseFor1_2(QueryableServer server) { throw new UnsupportedOperationException(); }
	private static String getResponse(QueryableServer server) { throw new UnsupportedOperationException(); }
	private static void reply(ChannelHandlerContext context, ByteBuf buf) { throw new UnsupportedOperationException(); }
	private static ByteBuf createBuf(ByteBufAllocator allocator, String response) { throw new UnsupportedOperationException(); }
	public LegacyQueryHandler() {}
}
