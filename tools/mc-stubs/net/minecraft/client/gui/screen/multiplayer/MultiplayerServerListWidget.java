package net.minecraft.client.gui.screen.multiplayer;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.LoadingWidget;
import net.minecraft.client.gui.widget.SquareWidgetEntry;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.LanServerInfo;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

public class MultiplayerServerListWidget extends AlwaysSelectedEntryListWidget<MultiplayerServerListWidget.Entry> {
	static Identifier INCOMPATIBLE_TEXTURE;
	static Identifier UNREACHABLE_TEXTURE;
	static Identifier PING_1_TEXTURE;
	static Identifier PING_2_TEXTURE;
	static Identifier PING_3_TEXTURE;
	static Identifier PING_4_TEXTURE;
	static Identifier PING_5_TEXTURE;
	static Identifier PINGING_1_TEXTURE;
	static Identifier PINGING_2_TEXTURE;
	static Identifier PINGING_3_TEXTURE;
	static Identifier PINGING_4_TEXTURE;
	static Identifier PINGING_5_TEXTURE;
	static Identifier JOIN_HIGHLIGHTED_TEXTURE;
	static Identifier JOIN_TEXTURE;
	static Identifier MOVE_UP_HIGHLIGHTED_TEXTURE;
	static Identifier MOVE_UP_TEXTURE;
	static Identifier MOVE_DOWN_HIGHLIGHTED_TEXTURE;
	static Identifier MOVE_DOWN_TEXTURE;
	static Logger LOGGER;
	static ThreadPoolExecutor SERVER_PINGER_THREAD_POOL;
	static Text LAN_SCANNING_TEXT;
	static Text CANNOT_RESOLVE_TEXT;
	static Text CANNOT_CONNECT_TEXT;
	static Text INCOMPATIBLE_TEXT;
	static Text NO_CONNECTION_TEXT;
	static Text PINGING_TEXT;
	static Text ONLINE_TEXT;
	private MultiplayerScreen screen;
	private List<ServerEntry> servers;
	private Entry scanningEntry;
	private List<LanServerEntry> lanServers;
	public MultiplayerServerListWidget(MultiplayerScreen screen, MinecraftClient client, int width, int height, int top, int bottom) { throw new UnsupportedOperationException(); }
	private void updateEntries() { throw new UnsupportedOperationException(); }
	public void setSelected(Entry entry) { throw new UnsupportedOperationException(); }
	public void setServers(ServerList serverList) { throw new UnsupportedOperationException(); }
	public void setLanServers(List<LanServerInfo> newLanServers) { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	public void onRemoved() { throw new UnsupportedOperationException(); }
	public abstract static class Entry extends AlwaysSelectedEntryListWidget.Entry<Entry> implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
		abstract boolean isOfSameType(Entry entry);
		public abstract void connect();
	}
	public static class LanServerEntry extends Entry {
		private static int LAN_ICON_SIZE;
		private static int TEXT_OFFSET_X;
		private static int TITLE_OFFSET_Y;
		private static int MOTD_OFFSET_Y;
		private static int ADDRESS_OFFSET_Y;
		private static int TEXT_COLOR_GRAY;
		private static Text TITLE_TEXT;
		private static Text HIDDEN_ADDRESS_TEXT;
		private MultiplayerScreen screen;
		protected MinecraftClient client;
		protected LanServerInfo server;
		public LanServerEntry(MultiplayerScreen screen, LanServerInfo server) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public void connect() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public Text getMotdNarration() { throw new UnsupportedOperationException(); }
		boolean isOfSameType(Entry entry) { throw new UnsupportedOperationException(); }
		public LanServerEntry() {}
	}
	public static class ScanningEntry extends Entry {
		private MinecraftClient client;
		private LoadingWidget loadingWidget;
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		boolean isOfSameType(Entry entry) { throw new UnsupportedOperationException(); }
		public void connect() { throw new UnsupportedOperationException(); }
	}
	public class ServerEntry extends Entry implements SquareWidgetEntry {
		private static int SERVER_ICON_SIZE;
		private static int PADDING;
		private static int ICON_PADDING;
		private static int TEXT_PADDING;
		private static int ICON_HEIGHT;
		private static int OVERLAY_COLOR;
		private static int TEXT_COLOR_WHITE;
		private static int TEXT_COLOR_GRAY;
		private static long PING_EXCELLENT;
		private static long PING_GOOD;
		private static long PING_MEDIUM;
		private static long PING_BAD;
		private static int PING_ANIM_PERIOD;
		private static int PING_ANIM_HALF;
		private MultiplayerScreen screen;
		private MinecraftClient client;
		private ServerInfo server;
		private WorldIcon icon;
		private byte [] favicon;
		private List<Text> playerListSummary;
		private Identifier statusIconTexture;
		private Text statusTooltipText;
		public ServerEntry(MultiplayerScreen screen, ServerInfo server) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		private void update() { throw new UnsupportedOperationException(); }
		public void saveFile() { throw new UnsupportedOperationException(); }
		protected void draw(DrawContext context, int x, int y, Identifier textureId) { throw new UnsupportedOperationException(); }
		private boolean uploadFavicon(byte [] bytes) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public void connect() { throw new UnsupportedOperationException(); }
		private void swapEntries(int fromIndex, int toIndex) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public ServerInfo getServer() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		boolean isOfSameType(Entry entry) { throw new UnsupportedOperationException(); }
		public ServerEntry() {}
	}
	public MultiplayerServerListWidget() {}
}
