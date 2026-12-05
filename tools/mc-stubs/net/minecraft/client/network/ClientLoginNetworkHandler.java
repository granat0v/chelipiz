package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.*;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
import net.minecraft.network.packet.s2c.common.CookieRequestS2CPacket;
import net.minecraft.network.packet.s2c.login.*;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.ServerLinks;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.math.BigInteger;
import java.security.PublicKey;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public class ClientLoginNetworkHandler implements ClientLoginPacketListener {
	private static Logger LOGGER;
	private MinecraftClient client;
	private ServerInfo serverInfo;
	private Screen parentScreen;
	private Consumer<Text> statusConsumer;
	private ClientConnection connection;
	private boolean newWorld;
	private Duration worldLoadTime;
	private String minigameName;
	private ClientChunkLoadProgress clientChunkLoadProgress;
	private Map<Identifier, byte[]> serverCookies;
	private boolean hasCookies;
	private Map<UUID, PlayerListEntry> playersByUuid;
	private boolean seenInsecureChatWarning;
	private AtomicReference<ClientLoginNetworkHandler.State> state;
	public ClientLoginNetworkHandler(ClientConnection connection, MinecraftClient client, ServerInfo serverInfo, Screen parentScreen, boolean newWorld, Duration worldLoadTime, Consumer<Text> statusConsumer, ClientChunkLoadProgress clientChunkLoadProgress, CookieStorage cookieStorage) { throw new UnsupportedOperationException(); }
	public void onHello(LoginHelloS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSuccess(LoginSuccessS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public void onDisconnect(LoginDisconnectS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCompression(LoginCompressionS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onQueryRequest(LoginQueryRequestS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void setMinigameName(String minigameName) { throw new UnsupportedOperationException(); }
	public void onCookieRequest(CookieRequestS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) { throw new UnsupportedOperationException(); }
	private void switchTo(ClientLoginNetworkHandler.State newState) { throw new UnsupportedOperationException(); }
	private void setupEncryption(LoginKeyC2SPacket keyPacket, Cipher decryptionCipher, Cipher encryptionCipher) { throw new UnsupportedOperationException(); }
	private Text joinServerSession(String serverId) { throw new UnsupportedOperationException(); }
	enum State {
		CONNECTING, AUTHORIZING, ENCRYPTING, JOINING;
		State() {}
		public Text name;
		public Set<ClientLoginNetworkHandler.State> prevStates;
		State(Text name, Set<ClientLoginNetworkHandler.State> prevStates) { throw new UnsupportedOperationException(); }
	}
	public ClientLoginNetworkHandler() {}
}
