package net.minecraft.client.resource.server;

import com.google.common.collect.Lists;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.mojang.logging.LogUtils;
import com.mojang.util.UndashedUuid;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.GameVersion;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.RunArgs;
import net.minecraft.client.realms.SizeUnit;
import net.minecraft.client.session.Session;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.resource.*;
import net.minecraft.text.Text;
import net.minecraft.util.Downloader;
import net.minecraft.util.NetworkUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.Proxy;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public class ServerResourcePackLoader implements AutoCloseable {
	private static Text SERVER_NAME_TEXT;
	private static Pattern SHA1_PATTERN;
	static Logger LOGGER;
	private static ResourcePackProvider NOOP_PROVIDER;
	private static ResourcePackPosition POSITION;
	private static PackStateChangeCallback DEBUG_PACK_STATE_CHANGE_CALLBACK;
	public MinecraftClient client;
	private ResourcePackProvider packProvider;
	private ReloadScheduler.ReloadContext reloadContext;
	public ServerResourcePackManager manager;
	private Downloader downloader;
	private ResourcePackSource packSource;
	public PackStateChangeCallback packStateChangeCallback;
	private int packIndex;
	public ServerResourcePackLoader(MinecraftClient client, Path downloadsDirectory, RunArgs.Network runArgs) { throw new UnsupportedOperationException(); }
	NetworkUtils.DownloadListener createListener(int entryCount) { throw new UnsupportedOperationException(); }
	private DownloadQueuer createDownloadQueuer(Downloader downloader, Executor executor, Session session, Proxy proxy) { throw new UnsupportedOperationException(); }
	private Runnable createPackChangeCallback(Executor executor) { throw new UnsupportedOperationException(); }
	private ReloadScheduler getReloadScheduler() { throw new UnsupportedOperationException(); }
	private List<ResourcePackProfile> toProfiles(List<ReloadScheduler.PackInfo> packs) { throw new UnsupportedOperationException(); }
	public ResourcePackProvider getPassthroughPackProvider() { throw new UnsupportedOperationException(); }
	private static ResourcePackProvider getPackProvider(List<ResourcePackProfile> serverPacks) { throw new UnsupportedOperationException(); }
	private void reload(ReloadScheduler.ReloadContext context) { throw new UnsupportedOperationException(); }
	public void onReloadFailure() { throw new UnsupportedOperationException(); }
	public void onForcedReloadFailure() { throw new UnsupportedOperationException(); }
	public void onReloadSuccess() { throw new UnsupportedOperationException(); }
	private static HashCode toHashCode(String hash) { throw new UnsupportedOperationException(); }
	public void addResourcePack(UUID id, URL url, String hash) { throw new UnsupportedOperationException(); }
	public void addResourcePack(UUID id, Path path) { throw new UnsupportedOperationException(); }
	public void remove(UUID id) { throw new UnsupportedOperationException(); }
	public void removeAll() { throw new UnsupportedOperationException(); }
	private static PackStateChangeCallback getStateChangeCallback(ClientConnection connection) { throw new UnsupportedOperationException(); }
	public void init(ClientConnection connection, ServerResourcePackManager.AcceptanceStatus acceptanceStatus) { throw new UnsupportedOperationException(); }
	public void initWorldPack() { throw new UnsupportedOperationException(); }
	public void acceptAll() { throw new UnsupportedOperationException(); }
	public void declineAll() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> getPackLoadFuture(UUID id) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public ServerResourcePackLoader() {}
}
