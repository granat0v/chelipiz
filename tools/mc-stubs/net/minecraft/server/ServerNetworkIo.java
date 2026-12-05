package net.minecraft.server;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.local.LocalAddress;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.util.HashedWheelTimer;
import io.netty.util.Timeout;
import io.netty.util.Timer;
import net.minecraft.SharedConstants;
import net.minecraft.network.*;
import net.minecraft.network.handler.LegacyQueryHandler;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.server.network.LocalServerHandshakeNetworkHandler;
import net.minecraft.server.network.ServerHandshakeNetworkHandler;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ServerNetworkIo {
	private static Logger LOGGER;
	private static int READ_TIMEOUT_SECONDS;
	public MinecraftServer server;
	public boolean active;
	private List<ChannelFuture> channels;
	public List<ClientConnection> connections;
	public ServerNetworkIo(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public void bind(InetAddress address, int port) throws IOException { throw new UnsupportedOperationException(); }
	public SocketAddress bindLocal() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public List<ClientConnection> getConnections() { throw new UnsupportedOperationException(); }
	static class DelayingChannelInboundHandler extends ChannelInboundHandlerAdapter {
		private static Timer TIMER;
		private int baseDelay;
		private int extraDelay;
		private List<DelayingChannelInboundHandler.Packet> packets;
		public DelayingChannelInboundHandler(int baseDelay, int extraDelay) { throw new UnsupportedOperationException(); }
		public void channelRead(ChannelHandlerContext context, Object message) { throw new UnsupportedOperationException(); }
		private void delay(ChannelHandlerContext context, Object message) { throw new UnsupportedOperationException(); }
		private void forward(Timeout timeout) { throw new UnsupportedOperationException(); }
		static class Packet {
			public ChannelHandlerContext context;
			public Object message;
			public Packet(ChannelHandlerContext context, Object message) { throw new UnsupportedOperationException(); }
			public Packet() {}
		}
		public DelayingChannelInboundHandler() {}
	}
	public ServerNetworkIo() {}
}
