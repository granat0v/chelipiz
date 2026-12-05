package net.minecraft.client.network;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.dialog.DialogNetworkAccess;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.client.gui.screen.dialog.DialogScreens;
import net.minecraft.client.gui.screen.dialog.WaitingForResponseScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.resource.server.ServerResourcePackLoader;
import net.minecraft.client.session.telemetry.WorldSession;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.nbt.NbtElement;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.listener.ServerPacketListener;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.UnknownCustomPayload;
import net.minecraft.network.packet.c2s.common.*;
import net.minecraft.network.packet.s2c.common.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.ServerLinks;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.crash.ReportType;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;
import java.util.function.BooleanSupplier;

public abstract class ClientCommonNetworkHandler implements ClientCommonPacketListener {
	private static Text LOST_CONNECTION_TEXT;
	private static Logger LOGGER;
	protected MinecraftClient client;
	protected ClientConnection connection;
	protected ServerInfo serverInfo;
	protected String brand;
	protected WorldSession worldSession;
	protected Screen postDisconnectScreen;
	protected boolean transferring;
	protected Map<Identifier, byte[]> serverCookies;
	protected Map<String, String> customReportDetails;
	protected Map<UUID, PlayerListEntry> seenPlayers;
	protected boolean seenInsecureChatWarning;
	private List<ClientCommonNetworkHandler.QueuedPacket> queuedPackets;
	private ServerLinks serverLinks;
	public ClientCommonNetworkHandler(MinecraftClient client, ClientConnection connection, ClientConnectionState connectionState) { throw new UnsupportedOperationException(); }
	public ServerLinks getServerLinks() { throw new UnsupportedOperationException(); }
	public void onPacketException(Packet packet, Exception exception) { throw new UnsupportedOperationException(); }
	public DisconnectionInfo createDisconnectionInfo(Text reason, Throwable exception) { throw new UnsupportedOperationException(); }
	public boolean accepts(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void onKeepAlive(KeepAliveS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onPing(CommonPingS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCustomPayload(CustomPayloadS2CPacket packet) { throw new UnsupportedOperationException(); }
	protected abstract void onCustomPayload(CustomPayload payload);
	public void onResourcePackSend(ResourcePackSendS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onResourcePackRemove(ResourcePackRemoveS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCookieRequest(CookieRequestS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onStoreCookie(StoreCookieS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onCustomReportDetails(CustomReportDetailsS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onServerLinks(ServerLinksS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onShowDialog(ShowDialogS2CPacket packet) { throw new UnsupportedOperationException(); }
	protected abstract DialogNetworkAccess createDialogNetworkAccess();
	public void showDialog(RegistryEntry<Dialog> dialog, Screen previousScreen) { throw new UnsupportedOperationException(); }
	protected void showDialog(RegistryEntry<Dialog> dialog, DialogNetworkAccess networkAccess, Screen previousScreen) { throw new UnsupportedOperationException(); }
	public void onClearDialog(ClearDialogS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void clearDialog() { throw new UnsupportedOperationException(); }
	public void onServerTransfer(ServerTransferS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void onDisconnect(DisconnectS2CPacket packet) { throw new UnsupportedOperationException(); }
	protected void sendQueuedPackets() { throw new UnsupportedOperationException(); }
	public void sendPacket(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) { throw new UnsupportedOperationException(); }
	public String getBrand() { throw new UnsupportedOperationException(); }
	protected Screen createDisconnectedScreen(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	private void send(Packet<? extends ServerPacketListener> packet, BooleanSupplier sendCondition, Duration expiry) { throw new UnsupportedOperationException(); }
	private Optional<Path> savePacketErrorReport(Packet packet, Throwable exception) { throw new UnsupportedOperationException(); }
	private Screen createConfirmServerResourcePackScreen(UUID id, URL url, String hash, boolean required, Text prompt) { throw new UnsupportedOperationException(); }
	private static URL getParsedResourcePackUrl(String url) { throw new UnsupportedOperationException(); }
	static Text getPrompt(Text requirementPrompt, Text customPrompt) { throw new UnsupportedOperationException(); }
	protected abstract class CommonDialogNetworkAccess implements DialogNetworkAccess {
		public void disconnect(Text reason) { throw new UnsupportedOperationException(); }
		public void showDialog(RegistryEntry<Dialog> dialog, Screen afterActionScreen) { throw new UnsupportedOperationException(); }
		public void sendCustomClickActionPacket(Identifier id, Optional<NbtElement> payload) { throw new UnsupportedOperationException(); }
		public ServerLinks getServerLinks() { throw new UnsupportedOperationException(); }
	}
	class ConfirmServerResourcePackScreen extends ConfirmScreen {
		private List<ClientCommonNetworkHandler.ConfirmServerResourcePackScreen.Pack> packs;
		private Screen parent;
		public ConfirmServerResourcePackScreen(MinecraftClient client, Screen parent, List<ClientCommonNetworkHandler.ConfirmServerResourcePackScreen.Pack> pack, boolean required, Text prompt) { throw new UnsupportedOperationException(); }
		public ClientCommonNetworkHandler.ConfirmServerResourcePackScreen add(MinecraftClient client, UUID id, URL url, String hash, boolean required, Text prompt) { throw new UnsupportedOperationException(); }
		record Pack(UUID id, URL url, String hash) {
		}
		public ConfirmServerResourcePackScreen() {}
	}
	record QueuedPacket(Packet<? extends ServerPacketListener> packet, BooleanSupplier sendCondition, long expirationTime) {
	}
	public ClientCommonNetworkHandler() {}
}
