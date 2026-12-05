package net.minecraft.client.resource.server;

import com.google.common.hash.HashCode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Downloader;
import org.jspecify.annotations.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;

public class ServerResourcePackManager {
	private DownloadQueuer queuer;
	public PackStateChangeCallback stateChangeCallback;
	private ReloadScheduler reloadScheduler;
	private Runnable packChangeCallback;
	private ServerResourcePackManager.AcceptanceStatus acceptanceStatus;
	public List<ServerResourcePackManager.PackEntry> packs;
	public ServerResourcePackManager(DownloadQueuer queuer, PackStateChangeCallback stateChangeCallback, ReloadScheduler reloadScheduler, Runnable packChangeCallback, ServerResourcePackManager.AcceptanceStatus acceptanceStatus) { throw new UnsupportedOperationException(); }
	void onPackChanged() { throw new UnsupportedOperationException(); }
	private void markReplaced(UUID id) { throw new UnsupportedOperationException(); }
	public void addResourcePack(UUID id, URL url, HashCode hashCode) { throw new UnsupportedOperationException(); }
	public void addResourcePack(UUID id, Path path) { throw new UnsupportedOperationException(); }
	private void onAdd(UUID id, ServerResourcePackManager.PackEntry pack) { throw new UnsupportedOperationException(); }
	private void accept(ServerResourcePackManager.PackEntry pack) { throw new UnsupportedOperationException(); }
	private ServerResourcePackManager.PackEntry get(UUID id) { throw new UnsupportedOperationException(); }
	public void remove(UUID id) { throw new UnsupportedOperationException(); }
	public void removeAll() { throw new UnsupportedOperationException(); }
	public void acceptAll() { throw new UnsupportedOperationException(); }
	public void declineAll() { throw new UnsupportedOperationException(); }
	public void resetAcceptanceStatus() { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private void removeInactivePacks() { throw new UnsupportedOperationException(); }
	private void onDownload(Collection<ServerResourcePackManager.PackEntry> packs, Downloader.DownloadResult result) { throw new UnsupportedOperationException(); }
	private boolean enqueueDownloads() { throw new UnsupportedOperationException(); }
	private void applyDownloadedPacks() { throw new UnsupportedOperationException(); }
	public static enum AcceptanceStatus {
		PENDING, ALLOWED, DECLINED;
	}
	static enum DiscardReason {
		DOWNLOAD_FAILED, ACTIVATION_FAILED, DECLINED, DISCARDED, SERVER_REMOVED, SERVER_REPLACED;
		DiscardReason() {}
		public PackStateChangeCallback.FinishState state;
		DiscardReason(PackStateChangeCallback.FinishState state) { throw new UnsupportedOperationException(); }
	}
	static enum LoadStatus {
		REQUESTED, PENDING, DONE;
	}
	static class PackEntry {
		public UUID id;
		public URL url;
		public HashCode hashCode;
		public Path path;
		public ServerResourcePackManager.DiscardReason discardReason;
		public ServerResourcePackManager.LoadStatus loadStatus;
		public ServerResourcePackManager.Status status;
		public boolean accepted;
		public PackEntry(UUID id, URL url, HashCode hashCode) { throw new UnsupportedOperationException(); }
		public void discard(ServerResourcePackManager.DiscardReason reason) { throw new UnsupportedOperationException(); }
		public boolean isDiscarded() { throw new UnsupportedOperationException(); }
		public PackEntry() {}
	}
	static enum Status {
		INACTIVE, PENDING, ACTIVE;
	}
	public ServerResourcePackManager() {}
}
