package net.minecraft.network;

import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalServerChannel;
import io.netty.handler.flow.FlowControlHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import net.minecraft.SharedConstants;
import net.minecraft.network.encryption.PacketDecryptor;
import net.minecraft.network.encryption.PacketEncryptor;
import net.minecraft.network.handler.*;
import net.minecraft.network.listener.*;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
import net.minecraft.network.state.HandshakeStates;
import net.minecraft.network.state.LoginStates;
import net.minecraft.network.state.NetworkState;
import net.minecraft.network.state.QueryStates;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import javax.crypto.Cipher;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;

public class ClientConnection extends SimpleChannelInboundHandler<Packet<?>> {
	private static float PACKET_COUNTER_LERP_WEIGHT;
	private static int STATS_UPDATE_INTERVAL_TICKS;
	private static int READ_TIMEOUT_SECONDS;
	private static Logger LOGGER;
	public static Marker NETWORK_MARKER;
	public static Marker NETWORK_PACKETS_MARKER;
	public static Marker PACKET_RECEIVED_MARKER;
	public static Marker PACKET_SENT_MARKER;
	private static NetworkState<ServerHandshakePacketListener> C2S_HANDSHAKE_STATE;
	private NetworkSide side;
	private boolean duringLogin;
	private Queue<Consumer<ClientConnection>> queuedTasks;
	private Channel channel;
	private SocketAddress address;
	private PacketListener prePlayStateListener;
	private PacketListener packetListener;
	private DisconnectionInfo disconnectionInfo;
	private boolean encrypted;
	private boolean disconnected;
	private int packetsReceivedCounter;
	private int packetsSentCounter;
	private float averagePacketsReceived;
	private float averagePacketsSent;
	private int ticks;
	private boolean errored;
	private DisconnectionInfo pendingDisconnectionInfo;
	public PacketSizeLogger packetSizeLogger;
	public ClientConnection(NetworkSide side) { throw new UnsupportedOperationException(); }
	public void channelActive(ChannelHandlerContext context) throws Exception { throw new UnsupportedOperationException(); }
	public void channelInactive(ChannelHandlerContext context) { throw new UnsupportedOperationException(); }
	public void exceptionCaught(ChannelHandlerContext context, Throwable ex) { throw new UnsupportedOperationException(); }
	protected void channelRead0(ChannelHandlerContext context, Packet<?> packet) { throw new UnsupportedOperationException(); }
	private static <T extends PacketListener>void handlePacket(Packet<T> packet, PacketListener listener) { throw new UnsupportedOperationException(); }
	public <T extends PacketListener>void transitionInbound(NetworkState<T> state, T packetListener) { throw new UnsupportedOperationException(); }
	public void transitionOutbound(NetworkState<?> newState) { throw new UnsupportedOperationException(); }
	public void setInitialPacketListener(PacketListener packetListener) { throw new UnsupportedOperationException(); }
	public void connect(String address, int port, ClientQueryPacketListener listener) { throw new UnsupportedOperationException(); }
	public void connect(String address, int port, ClientLoginPacketListener listener) { throw new UnsupportedOperationException(); }
	public <S extends ServerPacketListener, C extends ClientPacketListener>void connect(String address, int port, NetworkState<S> outboundState, NetworkState<C> inboundState, C prePlayStateListener, boolean transfer) { throw new UnsupportedOperationException(); }
	public void send(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void send(Packet<?> packet, ChannelFutureListener listener) { throw new UnsupportedOperationException(); }
	public void send(Packet<?> packet, ChannelFutureListener listener, boolean flush) { throw new UnsupportedOperationException(); }
	public void submit(Consumer<ClientConnection> task) { throw new UnsupportedOperationException(); }
	public void flush() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updateStats() { throw new UnsupportedOperationException(); }
	public SocketAddress getAddress() { throw new UnsupportedOperationException(); }
	public String getAddressAsString(boolean logIps) { throw new UnsupportedOperationException(); }
	public void disconnect(Text disconnectReason) { throw new UnsupportedOperationException(); }
	public void disconnect(DisconnectionInfo disconnectionInfo) { throw new UnsupportedOperationException(); }
	public boolean isLocal() { throw new UnsupportedOperationException(); }
	public NetworkSide getSide() { throw new UnsupportedOperationException(); }
	public NetworkSide getOppositeSide() { throw new UnsupportedOperationException(); }
	public static ClientConnection connect(InetSocketAddress address, NetworkingBackend backend, MultiValueDebugSampleLogImpl packetSizeLog) { throw new UnsupportedOperationException(); }
	public static ChannelFuture connect(InetSocketAddress address, NetworkingBackend backend, ClientConnection connection) { throw new UnsupportedOperationException(); }
	public void addFlowControlHandler(ChannelPipeline pipeline) { throw new UnsupportedOperationException(); }
	public static void addHandlers(ChannelPipeline pipeline, NetworkSide side, boolean local, PacketSizeLogger packetSizeLogger) { throw new UnsupportedOperationException(); }
	public static void addLocalValidator(ChannelPipeline pipeline, NetworkSide side) { throw new UnsupportedOperationException(); }
	public static ClientConnection connectLocal(SocketAddress address) { throw new UnsupportedOperationException(); }
	public void setupEncryption(Cipher decryptionCipher, Cipher encryptionCipher) { throw new UnsupportedOperationException(); }
	public boolean isEncrypted() { throw new UnsupportedOperationException(); }
	public boolean isOpen() { throw new UnsupportedOperationException(); }
	public boolean isChannelAbsent() { throw new UnsupportedOperationException(); }
	public PacketListener getPacketListener() { throw new UnsupportedOperationException(); }
	public DisconnectionInfo getDisconnectionInfo() { throw new UnsupportedOperationException(); }
	public void tryDisableAutoRead() { throw new UnsupportedOperationException(); }
	public void setCompressionThreshold(int compressionThreshold, boolean rejectsBadPackets) { throw new UnsupportedOperationException(); }
	public void handleDisconnection() { throw new UnsupportedOperationException(); }
	public float getAveragePacketsReceived() { throw new UnsupportedOperationException(); }
	public float getAveragePacketsSent() { throw new UnsupportedOperationException(); }
	public void resetPacketSizeLog(MultiValueDebugSampleLogImpl log) { throw new UnsupportedOperationException(); }
	private <S extends ServerPacketListener, C extends ClientPacketListener>void connect(String address, int port, NetworkState<S> outboundState, NetworkState<C> inboundState, C prePlayStateListener, ConnectionIntent intent) { throw new UnsupportedOperationException(); }
	private void sendImmediately(Packet<?> packet, ChannelFutureListener listener, boolean flush) { throw new UnsupportedOperationException(); }
	private void sendInternal(Packet<?> packet, ChannelFutureListener listener, boolean flush) { throw new UnsupportedOperationException(); }
	private void flushInternal() { throw new UnsupportedOperationException(); }
	private void handleQueuedTasks() { throw new UnsupportedOperationException(); }
	private void validatePacketListener(NetworkState<?> state, PacketListener listener) { throw new UnsupportedOperationException(); }
	private static void syncUninterruptibly(ChannelFuture future) { throw new UnsupportedOperationException(); }
	private static ChannelOutboundHandler getPrepender(boolean local) { throw new UnsupportedOperationException(); }
	private static ChannelInboundHandler getSplitter(PacketSizeLogger packetSizeLogger, boolean local) { throw new UnsupportedOperationException(); }
	private static String getOutboundHandlerName(boolean sendingSide) { throw new UnsupportedOperationException(); }
	private static String getInboundHandlerName(boolean receivingSide) { throw new UnsupportedOperationException(); }
	public ClientConnection() {}
}
