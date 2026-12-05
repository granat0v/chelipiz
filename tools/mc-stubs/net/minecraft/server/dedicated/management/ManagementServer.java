package net.minecraft.server.dedicated.management;

import com.google.common.collect.Sets;
import com.google.common.net.HostAndPort;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.ssl.SslContext;
import net.minecraft.server.dedicated.management.dispatch.ManagementHandlerDispatcher;
import net.minecraft.server.dedicated.management.network.BearerAuthenticationHandler;
import net.minecraft.server.dedicated.management.network.JsonElementToWebSocketFrameEncoder;
import net.minecraft.server.dedicated.management.network.ManagementConnectionHandler;
import net.minecraft.server.dedicated.management.network.WebSocketFrameToJsonElementDecoder;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.util.Set;
import java.util.function.Consumer;

public class ManagementServer {
	private static Logger LOGGER;
	private HostAndPort address;
	public BearerAuthenticationHandler authHandler;
	private Channel channel;
	private NioEventLoopGroup eventLoopGroup;
	private Set<ManagementConnectionHandler> connectionHandlers;
	public ManagementServer(HostAndPort address, BearerAuthenticationHandler authHandler) { throw new UnsupportedOperationException(); }
	public ManagementServer(HostAndPort address, BearerAuthenticationHandler authHandler, NioEventLoopGroup eventLoopGroup) { throw new UnsupportedOperationException(); }
	public void onConnectionOpen(ManagementConnectionHandler handler) { throw new UnsupportedOperationException(); }
	public void onConnectionClose(ManagementConnectionHandler handler) { throw new UnsupportedOperationException(); }
	public void listenUnencrypted(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public void listenEncrypted(ManagementHandlerDispatcher dispatcher, SslContext sslContext) { throw new UnsupportedOperationException(); }
	private void listen(ManagementHandlerDispatcher dispatcher, SslContext sslContext) { throw new UnsupportedOperationException(); }
	public void stop(boolean shutdownEventLoop) throws InterruptedException { throw new UnsupportedOperationException(); }
	public void processTimeouts() { throw new UnsupportedOperationException(); }
	public int getPort() { throw new UnsupportedOperationException(); }
	public void forEachConnection(Consumer<ManagementConnectionHandler> task) { throw new UnsupportedOperationException(); }
	public ManagementServer() {}
}
