package net.minecraft.client.gui.screen.multiplayer;

import com.mojang.logging.LogUtils;
import io.netty.channel.ChannelFuture;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.QuickPlay;
import net.minecraft.client.QuickPlayLogger;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.*;
import net.minecraft.client.resource.server.ServerResourcePackManager;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.network.state.LoginStates;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class ConnectScreen extends Screen {
	private static AtomicInteger CONNECTOR_THREADS_COUNT;
	static Logger LOGGER;
	private static long NARRATOR_INTERVAL;
	private static int CANCEL_BUTTON_Y_OFFSET;
	private static int CANCEL_BUTTON_WIDTH;
	private static int CANCEL_BUTTON_HEIGHT;
	private static int STATUS_Y_OFFSET;
	private static int TEXT_COLOR_WHITE;
	public static Text ABORTED_TEXT;
	public static Text UNKNOWN_HOST_TEXT;
	public ClientConnection connection;
	public ChannelFuture future;
	public boolean connectingCancelled;
	public Screen parent;
	private Text status;
	private long lastNarrationTime;
	public Text failureErrorMessage;
	public ConnectScreen(Screen parent, Text failureErrorMessage) { throw new UnsupportedOperationException(); }
	public static void connect(Screen screen, MinecraftClient client, ServerAddress address, ServerInfo info, boolean quickPlay, CookieStorage cookieStorage) { throw new UnsupportedOperationException(); }
	private void connect(MinecraftClient client, ServerAddress address, ServerInfo info, CookieStorage cookieStorage) { throw new UnsupportedOperationException(); }
	private void setStatus(Text status) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public ConnectScreen() {}
}
