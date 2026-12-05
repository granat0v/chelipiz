package net.minecraft.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.ResourceIndex;
import net.minecraft.client.session.Session;
import net.minecraft.util.StringHelper;
import org.jspecify.annotations.Nullable;
import java.io.File;
import java.net.Proxy;
import java.nio.file.Path;

public class RunArgs {
	public Network network;
	public WindowSettings windowSettings;
	public Directories directories;
	public Game game;
	public QuickPlay quickPlay;
	public RunArgs(Network network, WindowSettings windowSettings, Directories dirs, Game game, QuickPlay quickPlay) { throw new UnsupportedOperationException(); }
	public static class Network {
		public Session session;
		public Proxy netProxy;
		public Network(Session session, Proxy proxy) { throw new UnsupportedOperationException(); }
		public Network() {}
	}
	public static class Directories {
		public File runDir;
		public File resourcePackDir;
		public File assetDir;
		public String assetIndex;
		public Directories(File runDir, File resPackDir, File assetDir, String assetIndex) { throw new UnsupportedOperationException(); }
		public Path getAssetDir() { throw new UnsupportedOperationException(); }
		public Directories() {}
	}
	public static class Game {
		public boolean demo;
		public String version;
		public String versionType;
		public boolean multiplayerDisabled;
		public boolean onlineChatDisabled;
		public boolean tracyEnabled;
		public boolean renderDebugLabels;
		public boolean offlineDeveloperMode;
		public Game(boolean demo, String version, String versionType, boolean multiplayerDisabled, boolean onlineChatDisabled, boolean tracyEnabled, boolean renderDebugLabels, boolean offlineDeveloperMode) { throw new UnsupportedOperationException(); }
		public Game() {}
	}
	public record QuickPlay(String logPath, QuickPlayVariant variant) {
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public interface QuickPlayVariant {
		public static final QuickPlayVariant DEFAULT = null;
		boolean isEnabled();
	}
	public record DisabledQuickPlay() implements QuickPlayVariant {
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public record SingleplayerQuickPlay(String worldId) implements QuickPlayVariant {
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public record MultiplayerQuickPlay(String serverAddress) implements QuickPlayVariant {
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public record RealmsQuickPlay(String realmId) implements QuickPlayVariant {
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public RunArgs() {}
}
