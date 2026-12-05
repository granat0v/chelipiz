package net.minecraft.server.network;

import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.*;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.profiler.Profilers;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public abstract class ServerCommonNetworkHandler implements ServerCommonPacketListener {
	private static Logger LOGGER;
	public static int KEEP_ALIVE_INTERVAL;
	private static int TRANSITION_TIMEOUT;
	private static Text TIMEOUT_TEXT;
	static Text UNEXPECTED_QUERY_RESPONSE_TEXT;
	protected MinecraftServer server;
	protected ClientConnection connection;
	private boolean transferred;
	private long lastKeepAliveTime;
	private boolean waitingForKeepAlive;
	private long keepAliveId;
	private long transitionStartTime;
	private boolean transitioning;
	private int latency;
	private boolean flushDisabled;
	public ServerCommonNetworkHandler(MinecraftServer server, ClientConnection connection, ConnectedClientData clientData) { throw new UnsupportedOperationException(); }
	private void markTransitionTime() { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public void onPacketException(Packet packet, Exception exception) throws CrashException { throw new UnsupportedOperationException(); }
	public void onKeepAlive(KeepAliveC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPong(CommonPongC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCustomPayload(CustomPayloadC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCustomClickAction(CustomClickActionC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onResourcePackStatus(ResourcePackStatusC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCookieResponse(CookieResponseC2SPacket packet) { throw new UnsupportedOperationException(); }
	protected void baseTick() { throw new UnsupportedOperationException(); }
	private boolean checkTransitionTimeout(long time) { throw new UnsupportedOperationException(); }
	public void disableFlush() { throw new UnsupportedOperationException(); }
	public void enableFlush() { throw new UnsupportedOperationException(); }
	public void sendPacket(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void send(Packet<?> packet, ChannelFutureListener channelFutureListener) { throw new UnsupportedOperationException(); }
	public void disconnect(Text reason) { throw new UnsupportedOperationException(); }
	public void disconnect(DisconnectionInfo disconnectionInfo) { throw new UnsupportedOperationException(); }
	protected boolean isHost() { throw new UnsupportedOperationException(); }
	protected abstract GameProfile getProfile();
	public GameProfile getDebugProfile() { throw new UnsupportedOperationException(); }
	public int getLatency() { throw new UnsupportedOperationException(); }
	protected ConnectedClientData createClientData(SyncedClientOptions syncedOptions) { throw new UnsupportedOperationException(); }
	public ServerCommonNetworkHandler() {}
}
