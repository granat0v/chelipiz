package net.minecraft.server.network;

import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import net.fabricmc.fabric.api.networking.v1.FabricServerConfigurationNetworkHandler;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.listener.ServerConfigurationPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerLinksS2CPacket;
import net.minecraft.network.packet.s2c.config.FeaturesS2CPacket;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.ServerLinks;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ServerConfigurationNetworkHandler extends ServerCommonNetworkHandler implements ServerConfigurationPacketListener, TickablePacketListener, FabricServerConfigurationNetworkHandler {
	private static Logger LOGGER;
	private static Text INVALID_PLAYER_DATA_TEXT;
	private static Text CONFIGURATION_ERROR_TEXT;
	private GameProfile profile;
	private Queue<ServerPlayerConfigurationTask> tasks;
	private ServerPlayerConfigurationTask currentTask;
	private SyncedClientOptions syncedOptions;
	private SynchronizeRegistriesTask synchronizedRegistriesTask;
	private PrepareSpawnTask prepareSpawnTask;
	public ServerConfigurationNetworkHandler(MinecraftServer minecraftServer, ClientConnection clientConnection, ConnectedClientData connectedClientData) { throw new UnsupportedOperationException(); }
	protected GameProfile getProfile() { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public void sendConfigurations() { throw new UnsupportedOperationException(); }
	public void endConfiguration() { throw new UnsupportedOperationException(); }
	private void queueSendResourcePackTask() { throw new UnsupportedOperationException(); }
	public void onClientOptions(ClientOptionsC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onResourcePackStatus(ResourcePackStatusC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onSelectKnownPacks(SelectKnownPacksC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onAcceptCodeOfConduct(AcceptCodeOfConductC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onReady(ReadyC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void pollTask() { throw new UnsupportedOperationException(); }
	private void onTaskFinished(ServerPlayerConfigurationTask.Key key) { throw new UnsupportedOperationException(); }
	public ServerConfigurationNetworkHandler() {}
}
