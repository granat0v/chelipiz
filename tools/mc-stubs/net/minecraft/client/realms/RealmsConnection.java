package net.minecraft.client.realms;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.QuickPlayLogger;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientLoginNetworkHandler;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.resource.server.ServerResourcePackManager;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.util.Objects;

public class RealmsConnection {
	static Logger LOGGER;
	public Screen onlineScreen;
	public boolean aborted;
	public ClientConnection connection;
	public RealmsConnection(Screen onlineScreen) { throw new UnsupportedOperationException(); }
	public void connect(RealmsServer server, ServerAddress address) { throw new UnsupportedOperationException(); }
	public void abort() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public RealmsConnection() {}
}
