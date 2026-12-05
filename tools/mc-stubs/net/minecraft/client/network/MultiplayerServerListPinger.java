package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.network.listener.ClientQueryPacketListener;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.ServerMetadata;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.*;

public class MultiplayerServerListPinger {
	private static Logger LOGGER;
	private static Text CANNOT_CONNECT_TEXT;
	private List<ClientConnection> clientConnections;
	public void add(ServerInfo entry, Runnable saver, Runnable pingCallback, NetworkingBackend backend) throws UnknownHostException { throw new UnsupportedOperationException(); }
	void showError(Text error, ServerInfo info) { throw new UnsupportedOperationException(); }
	void ping(InetSocketAddress socketAddress, ServerAddress address, ServerInfo serverInfo, NetworkingBackend backend) { throw new UnsupportedOperationException(); }
	public static Text createPlayerCountText(int current, int max) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void cancel() { throw new UnsupportedOperationException(); }
}
