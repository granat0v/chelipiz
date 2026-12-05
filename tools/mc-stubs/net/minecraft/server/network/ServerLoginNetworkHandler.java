package net.minecraft.server.network;

import com.google.common.primitives.Ints;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
import net.minecraft.network.packet.s2c.login.LoginCompressionS2CPacket;
import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
import net.minecraft.network.packet.s2c.login.LoginHelloS2CPacket;
import net.minecraft.network.packet.s2c.login.LoginSuccessS2CPacket;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.dedicated.management.ActivityNotifier;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Uuids;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.Validate;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.PrivateKey;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class ServerLoginNetworkHandler implements ServerLoginPacketListener, TickablePacketListener {
	private static AtomicInteger NEXT_AUTHENTICATOR_THREAD_ID;
	static Logger LOGGER;
	private static int TIMEOUT_TICKS;
	private byte[] nonce;
	public MinecraftServer server;
	public ClientConnection connection;
	public ActivityNotifier activityNotifier;
	private ServerLoginNetworkHandler.State state;
	private int loginTicks;
	public String profileName;
	private GameProfile profile;
	private String serverId;
	private boolean transferred;
	public ServerLoginNetworkHandler(MinecraftServer server, ClientConnection connection, boolean transferred) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public void disconnect(Text reason) { throw new UnsupportedOperationException(); }
	private boolean hasPlayerWithId(GameProfile profile) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public String getConnectionInfo() { throw new UnsupportedOperationException(); }
	public void onHello(LoginHelloC2SPacket packet) { throw new UnsupportedOperationException(); }
	void startVerify(GameProfile profile) { throw new UnsupportedOperationException(); }
	private void tickVerify(GameProfile profile) { throw new UnsupportedOperationException(); }
	private void sendSuccessPacket(GameProfile profile) { throw new UnsupportedOperationException(); }
	public void onKey(LoginKeyC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onQueryResponse(LoginQueryResponseC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onEnterConfiguration(EnterConfigurationC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) { throw new UnsupportedOperationException(); }
	public void onCookieResponse(CookieResponseC2SPacket packet) { throw new UnsupportedOperationException(); }
	static enum State {
		HELLO, KEY, AUTHENTICATING, NEGOTIATING, VERIFYING, WAITING_FOR_DUPE_DISCONNECT, PROTOCOL_SWITCHING, ACCEPTED;
	}
	public ServerLoginNetworkHandler() {}
}
