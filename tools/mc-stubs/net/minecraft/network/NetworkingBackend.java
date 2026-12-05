package net.minecraft.network;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.channel.*;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollIoHandler;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueIoHandler;
import io.netty.channel.kqueue.KQueueServerSocketChannel;
import io.netty.channel.kqueue.KQueueSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalIoHandler;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioIoHandler;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.jspecify.annotations.Nullable;
import java.util.concurrent.ThreadFactory;

public abstract class NetworkingBackend {
	private static NetworkingBackend NIO;
	private static NetworkingBackend EPOLL;
	private static NetworkingBackend KQUEUE;
	private static NetworkingBackend LOCAL;
	private String name;
	private Class<? extends Channel> channelClass;
	private Class<? extends ServerChannel> serverChannelClass;
	private EventLoopGroup eventLoopGroup;
	public NetworkingBackend(String name, Class<? extends Channel> channelClass, Class<? extends ServerChannel> serverChannelClass) { throw new UnsupportedOperationException(); }
	public static NetworkingBackend remote(boolean useNativeTransport) { throw new UnsupportedOperationException(); }
	public static NetworkingBackend local() { throw new UnsupportedOperationException(); }
	public Class<? extends Channel> getChannelClass() { throw new UnsupportedOperationException(); }
	public Class<? extends ServerChannel> getServerChannelClass() { throw new UnsupportedOperationException(); }
	public EventLoopGroup getEventLoopGroup() { throw new UnsupportedOperationException(); }
	private ThreadFactory createThreadFactory() { throw new UnsupportedOperationException(); }
	private EventLoopGroup createEventLoopGroup() { throw new UnsupportedOperationException(); }
	protected abstract IoHandlerFactory newFactory();
	public NetworkingBackend() {}
}
