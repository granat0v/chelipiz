package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.dialog.DialogNetworkAccess;
import net.minecraft.client.gui.screen.multiplayer.CodeOfConductScreen;
import net.minecraft.client.resource.ClientDataPackManager;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.config.*;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.LifecycledResourceManager;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.function.Function;

public class ClientConfigurationNetworkHandler extends ClientCommonNetworkHandler implements ClientConfigurationPacketListener, TickablePacketListener {
	static Logger LOGGER;
	public static Text CODE_OF_CONDUCT_DISCONNECT_REASON;
	private ClientChunkLoadProgress chunkLoadProgress;
	private GameProfile profile;
	private FeatureSet enabledFeatures;
	private DynamicRegistryManager.Immutable registryManager;
	private ClientRegistries clientRegistries;
	private ClientDataPackManager dataPackManager;
	protected ChatHud.ChatState chatState;
	private boolean receivedCodeOfConduct;
	public ClientConfigurationNetworkHandler(MinecraftClient minecraftClient, ClientConnection clientConnection, ClientConnectionState connectionState) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	protected void onCustomPayload(CustomPayload payload) { throw new UnsupportedOperationException(); }
	public void onDynamicRegistries(DynamicRegistriesS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSynchronizeTags(SynchronizeTagsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onFeatures(FeaturesS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onSelectKnownPacks(SelectKnownPacksS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onResetChat(ResetChatS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCodeOfConduct(CodeOfConductS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onReady(ReadyS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	protected DialogNetworkAccess createDialogNetworkAccess() { throw new UnsupportedOperationException(); }
	private <T>T openClientDataPack(Function<ResourceFactory, T> opener) { throw new UnsupportedOperationException(); }
	public ClientConfigurationNetworkHandler() {}
}
